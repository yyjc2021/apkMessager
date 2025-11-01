package com.facebook.rsys.snapshot.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class PlatformSnapshotModel {
    public final int snapshotContentType;
    public final String snapshotId;

    public PlatformSnapshotModel(String str, int i) {
        AbstractC165627oS.A1Q(str, i);
        this.snapshotId = str;
        this.snapshotContentType = i;
    }

    public static native PlatformSnapshotModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PlatformSnapshotModel) {
                PlatformSnapshotModel platformSnapshotModel = (PlatformSnapshotModel) obj;
                if (!this.snapshotId.equals(platformSnapshotModel.snapshotId) || this.snapshotContentType != platformSnapshotModel.snapshotContentType) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.snapshotId, 527) + this.snapshotContentType;
    }

    public String toString() {
        return AbstractC10760Rg.A0J(this.snapshotContentType, "PlatformSnapshotModel{snapshotId=", this.snapshotId, ",snapshotContentType=", "}");
    }
}
