package org.fluxorium.impl.util.task;

public interface CancellationToken {
    boolean isCancelled();

    void setCancelled();
}
