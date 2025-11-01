package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AnonymousClass451;
import p000X.AnonymousClass469;
import p000X.C1082456h;
import p000X.C1E5;
import p000X.C4S3;

/* loaded from: classes4.dex */
public final class MoreExecutors {
    public static Executor directExecutor() {
        return C1E5.A01;
    }

    public static AnonymousClass469 listeningDecorator(ExecutorService delegate) {
        return delegate instanceof AnonymousClass469 ? (AnonymousClass469) delegate : delegate instanceof ScheduledExecutorService ? new C4S3((ScheduledExecutorService) delegate) : new C1082456h(delegate);
    }

    public static AnonymousClass451 listeningDecorator(ScheduledExecutorService delegate) {
        if (delegate instanceof AnonymousClass451) {
            return (AnonymousClass451) delegate;
        }
        return new C4S3(delegate);
    }
}
