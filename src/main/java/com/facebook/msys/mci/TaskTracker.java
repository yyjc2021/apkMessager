package com.facebook.msys.mci;

import java.io.IOException;
import java.io.Writer;
import p000X.AbstractC10760Rg;
import p000X.C18Q;
import p000X.C30861Py;

/* loaded from: classes2.dex */
public class TaskTracker {
    public static final TaskTracker TRACKER_CRYPTO;
    public static final TaskTracker TRACKER_DATABASE;
    public static final TaskTracker TRACKER_DATABASE_READ_ONLY;
    public static final TaskTracker TRACKER_MAIN;
    public static final TaskTracker TRACKER_MPS;
    public static final TaskTracker TRACKER_NETWORK;
    public static final TaskTracker TRACKER_UTILITY;
    public final int mExecutionContext;
    public final String mQueueName;

    static {
        C30861Py.A00();
        TRACKER_MAIN = new TaskTracker(1, "Main");
        TRACKER_DATABASE = new TaskTracker(2, "Database");
        TRACKER_NETWORK = new TaskTracker(3, "Network");
        TRACKER_UTILITY = new TaskTracker(4, "Utility");
        TRACKER_CRYPTO = new TaskTracker(5, "Crypto");
        TRACKER_DATABASE_READ_ONLY = new TaskTracker(6, "DatabaseReadOnly");
        TRACKER_MPS = new TaskTracker(7, "MPS");
    }

    public TaskTracker(int i, String str) {
        this.mExecutionContext = i;
        this.mQueueName = str;
    }

    public static native long nativeGetLong(int i, int i2);

    public static native String nativeGetString(int i, int i2);

    public static native int nativeGetTaskCount(int i);

    public static void printTaskTracker(Writer writer, TaskTracker taskTracker) throws IOException {
        writer.write(AbstractC10760Rg.A0Z(taskTracker.mQueueName, "\n"));
        writer.write(AbstractC10760Rg.A0Z(AbstractC10760Rg.A0V("  TaskCount: ", nativeGetTaskCount(taskTracker.mExecutionContext)), "\n"));
        writer.write(AbstractC10760Rg.A0Z(AbstractC10760Rg.A0Z("  PreviousTaskName: ", nativeGetString(taskTracker.mExecutionContext, 0)), "\n"));
        C18Q.A0V(writer, "  PreviousTaskStartTimeMs: ", taskTracker.mExecutionContext, 0);
        C18Q.A0V(writer, "  PreviousTaskStartUpTimeMs: ", taskTracker.mExecutionContext, 6);
        C18Q.A0V(writer, "  PreviousTaskRunningTimeMs: ", taskTracker.mExecutionContext, 1);
        C18Q.A0V(writer, "  PreviousTaskUpRunningTimeMs: ", taskTracker.mExecutionContext, 2);
        writer.write(AbstractC10760Rg.A0Z(AbstractC10760Rg.A0Z("  CurrentTaskName: ", nativeGetString(taskTracker.mExecutionContext, 1)), "\n"));
        C18Q.A0V(writer, "  CurrentTaskStartTimeMs: ", taskTracker.mExecutionContext, 3);
        C18Q.A0V(writer, "  CurrentTaskStartUpTimeMs: ", taskTracker.mExecutionContext, 7);
        C18Q.A0V(writer, "  CurrentTaskRunningTimeMs: ", taskTracker.mExecutionContext, 4);
        C18Q.A0V(writer, "  CurrentTaskUpRunningTimeMs: ", taskTracker.mExecutionContext, 5);
        writer.write(AbstractC10760Rg.A0Z("", "\n"));
    }
}
