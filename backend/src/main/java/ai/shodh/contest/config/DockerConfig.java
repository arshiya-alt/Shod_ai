package ai.shodh.contest.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;


@Configuration
public class DockerConfig {
@Value("${judge.image:shodh/judge-runner:latest}")
public String runnerImage;


@Value("${judge.timeLimitSeconds:2}")
public int timeLimitSeconds;


@Value("${judge.memoryLimit:256m}")
public String memoryLimit;
}
