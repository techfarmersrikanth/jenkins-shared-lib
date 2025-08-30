package org.devops

class Logger {
    static void info(script, String msg) {
        script.echo "INFO: ${msg}"
    }

    static void warn(script, String msg) {
        script.echo "WARNING: ${msg}"
    }

    static void error(script, String msg) {
        script.echo "ERROR: ${msg}"
    }
}
