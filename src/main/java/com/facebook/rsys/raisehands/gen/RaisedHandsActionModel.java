package com.facebook.rsys.raisehands.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165597oP;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class RaisedHandsActionModel {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(29);
    public static long sMcfTypeId;
    public final int actionType;
    public final RaisedHandsE2eeStateCloneActionParams e2eeStateCloneActionParams;

    /* renamed from: id */
    public final String f3819id;
    public final ArrayList raisedHandsQueue;

    public RaisedHandsActionModel(String str, int i, RaisedHandsE2eeStateCloneActionParams raisedHandsE2eeStateCloneActionParams, ArrayList arrayList) {
        AbstractC165627oS.A1Q(str, i);
        this.f3819id = str;
        this.actionType = i;
        this.e2eeStateCloneActionParams = raisedHandsE2eeStateCloneActionParams;
        this.raisedHandsQueue = arrayList;
    }

    public static native RaisedHandsActionModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RaisedHandsActionModel) {
                RaisedHandsActionModel raisedHandsActionModel = (RaisedHandsActionModel) obj;
                if (this.f3819id.equals(raisedHandsActionModel.f3819id) && this.actionType == raisedHandsActionModel.actionType) {
                    RaisedHandsE2eeStateCloneActionParams raisedHandsE2eeStateCloneActionParams = this.e2eeStateCloneActionParams;
                    RaisedHandsE2eeStateCloneActionParams raisedHandsE2eeStateCloneActionParams2 = raisedHandsActionModel.e2eeStateCloneActionParams;
                    if (raisedHandsE2eeStateCloneActionParams != null ? raisedHandsE2eeStateCloneActionParams.equals(raisedHandsE2eeStateCloneActionParams2) : raisedHandsE2eeStateCloneActionParams2 == null) {
                        ArrayList arrayList = this.raisedHandsQueue;
                        ArrayList arrayList2 = raisedHandsActionModel.raisedHandsQueue;
                        if (arrayList == null) {
                            if (arrayList2 != null) {
                                return false;
                            }
                        } else if (arrayList.equals(arrayList2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass001.A04(this.f3819id, 527) + this.actionType) * 31) + AnonymousClass001.A00(this.e2eeStateCloneActionParams)) * 31) + AbstractC93734aB.A02(this.raisedHandsQueue);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RaisedHandsActionModel{id=");
        sbA0k.append(this.f3819id);
        sbA0k.append(",actionType=");
        sbA0k.append(this.actionType);
        sbA0k.append(",e2eeStateCloneActionParams=");
        sbA0k.append(this.e2eeStateCloneActionParams);
        sbA0k.append(AbstractC165597oP.A00(264));
        return AbstractC165637oT.A0v(this.raisedHandsQueue, sbA0k);
    }
}
