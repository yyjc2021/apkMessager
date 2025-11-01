package com.facebook.rsys.snapshot.gen;

import com.facebook.djinni.msys.infra.McfReference;

/* loaded from: classes5.dex */
public class SnapshotNotifyAbortedCommand {
    public static native SnapshotNotifyAbortedCommand createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public String toString() {
        return "SnapshotNotifyAbortedCommand{}";
    }
}
