package com.facebook.rsys.snapshot.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class SnapshotDeleteCommand {
    public static InterfaceC881448s CONVERTER = S1J.A00(91);
    public static long sMcfTypeId;
    public final String snapshotURI;

    public SnapshotDeleteCommand(String str) {
        this.snapshotURI = str;
    }

    public static native SnapshotDeleteCommand createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SnapshotDeleteCommand) {
                String str = this.snapshotURI;
                String str2 = ((SnapshotDeleteCommand) obj).snapshotURI;
                if (str != null ? !str.equals(str2) : str2 != null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 527 + C18P.A05(this.snapshotURI);
    }

    public String toString() {
        return AbstractC10760Rg.A0k("SnapshotDeleteCommand{snapshotURI=", this.snapshotURI, "}");
    }
}
