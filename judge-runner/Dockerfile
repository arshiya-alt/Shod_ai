FROM eclipse-temurin:17-jdk

# create user
RUN useradd -m -s /bin/bash runner

WORKDIR /runner

# copy with owner + permissions in one go (BuildKit feature)
COPY --chown=runner:runner --chmod=0755 run.sh /runner/run.sh

# normalize line endings (Windows -> Unix), harmless if already LF
RUN sed -i 's/\r$//' /runner/run.sh

USER runner
ENTRYPOINT ["/bin/bash","-lc"]



