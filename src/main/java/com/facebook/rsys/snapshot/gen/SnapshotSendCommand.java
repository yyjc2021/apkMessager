package com.facebook.rsys.snapshot.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class SnapshotSendCommand {
    public static InterfaceC881448s CONVERTER = S1J.A00(98);
    public static long sMcfTypeId;
    public final String sendSnapshotURI;
    public final String threadID;

    public SnapshotSendCommand(String str, String str2) {
        C1RM.A00(str);
        C1RM.A00(str2);
        this.sendSnapshotURI = str;
        this.threadID = str2;
    }

    public static native SnapshotSendCommand createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SnapshotSendCommand) {
                SnapshotSendCommand snapshotSendCommand = (SnapshotSendCommand) obj;
                if (!this.sendSnapshotURI.equals(snapshotSendCommand.sendSnapshotURI) || !this.threadID.equals(snapshotSendCommand.threadID)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.threadID, AnonymousClass001.A04(this.sendSnapshotURI, 527));
    }

    public String toString() {
        return AbstractC10760Rg.A12("SnapshotSendCommand{sendSnapshotURI=", this.sendSnapshotURI, ",threadID=", this.threadID, "}");
    }
}
