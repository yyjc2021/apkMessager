package com.facebook.rsys.appstate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class AppstateModel {
    public static InterfaceC881448s CONVERTER = new C187028r1(2);
    public static long sMcfTypeId;
    public final int backgroundedStatus;
    public final boolean isInAppBackgrounded;
    public final boolean isPictureInPicture;
    public final boolean isScreenOff;

    public AppstateModel(int i, boolean z, boolean z2, boolean z3) {
        Object objValueOf = Integer.valueOf(i);
        if (objValueOf == null || (objValueOf = Boolean.valueOf(z)) == null || (objValueOf = Boolean.valueOf(z2)) == null || (objValueOf = Boolean.valueOf(z3)) == null) {
            C1RM.A00(objValueOf);
            throw C0RU.createAndThrow();
        }
        this.backgroundedStatus = i;
        this.isPictureInPicture = z;
        this.isScreenOff = z2;
        this.isInAppBackgrounded = z3;
    }

    public static native AppstateModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AppstateModel) {
                AppstateModel appstateModel = (AppstateModel) obj;
                if (this.backgroundedStatus != appstateModel.backgroundedStatus || this.isPictureInPicture != appstateModel.isPictureInPicture || this.isScreenOff != appstateModel.isScreenOff || this.isInAppBackgrounded != appstateModel.isInAppBackgrounded) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((527 + this.backgroundedStatus) * 31) + (this.isPictureInPicture ? 1 : 0)) * 31) + (this.isScreenOff ? 1 : 0)) * 31) + (this.isInAppBackgrounded ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AppstateModel{backgroundedStatus=");
        sbA0k.append(this.backgroundedStatus);
        sbA0k.append(",isPictureInPicture=");
        sbA0k.append(this.isPictureInPicture);
        sbA0k.append(",isScreenOff=");
        sbA0k.append(this.isScreenOff);
        sbA0k.append(",isInAppBackgrounded=");
        return AbstractC165647oU.A0c(sbA0k, this.isInAppBackgrounded);
    }
}
