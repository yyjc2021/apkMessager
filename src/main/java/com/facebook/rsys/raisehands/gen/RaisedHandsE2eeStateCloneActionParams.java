package com.facebook.rsys.raisehands.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class RaisedHandsE2eeStateCloneActionParams {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(30);
    public static long sMcfTypeId;
    public final ArrayList operationalRaisedHandsQueue;

    public RaisedHandsE2eeStateCloneActionParams(ArrayList arrayList) {
        C1RM.A00(arrayList);
        this.operationalRaisedHandsQueue = arrayList;
    }

    public static native RaisedHandsE2eeStateCloneActionParams createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RaisedHandsE2eeStateCloneActionParams) {
            return this.operationalRaisedHandsQueue.equals(((RaisedHandsE2eeStateCloneActionParams) obj).operationalRaisedHandsQueue);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A07(this.operationalRaisedHandsQueue, 527);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RaisedHandsE2eeStateCloneActionParams{operationalRaisedHandsQueue=");
        return AbstractC165637oT.A0v(this.operationalRaisedHandsQueue, sbA0k);
    }
}
