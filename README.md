# WebServer

One Java socket server written three ways, to see how each one copes when many clients connect at once.

**Website and simulation:** [bishal7448.github.io/WebServer/](https://bishal7448.github.io/WebServer/)

## The three versions

| Folder | How a client is served | Good at | Watch out for |
| :--- | :--- | :--- | :--- |
| [`SingleThreaded`](SingleThreaded) | On the main thread, one after another | Simple to read | Every client waits for the one in front |
| [`MultiThreaded`](MultiThreaded) | A new `Thread` for each client | Short waits under moderate load | Thread count has no limit |
| [`ThreadPool`](ThreadPool) | A fixed pool of 10 threads | Steady memory use | Extra clients wait in a queue |

All three listen on port `8010`. The multi-threaded server also reads `utils/data.txt` for every request, so it does more work per client.

## Run it

You need JDK 11 or later.

```bash
git clone https://github.com/bishal7448/WebServer.git
cd WebServer/MultiThreaded
javac *.java
java Server     # terminal 1
java Client     # terminal 2, opens 100 connections
```

`SingleThreaded` works the same way with one client. `ThreadPool` has no client of its own, so use the one from `MultiThreaded` or JMeter.

The first two servers stop accepting after 10 seconds without a connection, so start the client soon after the server.

## Load tests

Tested with Apache JMeter 5.6.3. The plan is in `MultiThreaded/Thread Group.jmx`.

| Server | Requests | Average response | Throughput |
| :--- | ---: | ---: | ---: |
| ThreadPool | 60,000 | 0 ms (rounded) | about 60,008 per minute |
| MultiThreaded | 264,713 when captured | 11 ms, deviation 197 ms | about 46,015 per minute |

The two runs used different load settings, so this is not a direct comparison.

| ThreadPool | MultiThreaded |
| :---: | :---: |
| ![ThreadPool result](ThreadPool/Jemter%20deviation%20%26%20throughput%20result.png) | ![MultiThreaded result](MultiThreaded/Jemter%20deviation%20%26%20throughput%20result.png) |

## Notes

![Server design notes](Notes/server.png)
