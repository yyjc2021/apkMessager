package com.facebook.rsys.raisehands.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class RaisedHandsQueuerModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(70);
    public static long sMcfTypeId;
    public final boolean isNewState;
    public final long startTime;
    public final int state;
    public final String userId;

    public RaisedHandsQueuerModel(String str, long j, boolean z, int i) {
        C1RM.A00(str);
        C1RM.A00(Long.valueOf(j));
        AbstractC165627oS.A1Q(Boolean.valueOf(z), i);
        this.userId = str;
        this.startTime = j;
        this.isNewState = z;
        this.state = i;
    }

    public static native RaisedHandsQueuerModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RaisedHandsQueuerModel) {
                RaisedHandsQueuerModel raisedHandsQueuerModel = (RaisedHandsQueuerModel) obj;
                if (!this.userId.equals(raisedHandsQueuerModel.userId) || this.startTime != raisedHandsQueuerModel.startTime || this.isNewState != raisedHandsQueuerModel.isNewState || this.state != raisedHandsQueuerModel.state) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A01(this.startTime, AnonymousClass001.A04(this.userId, 527)) + (this.isNewState ? 1 : 0)) * 31) + this.state;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RaisedHandsQueuerModel{userId=");
        sbA0k.append(this.userId);
        sbA0k.append(",startTime=");
        sbA0k.append(this.startTime);
        sbA0k.append(",isNewState=");
        sbA0k.append(this.isNewState);
        sbA0k.append(",state=");
        sbA0k.append(this.state);
        return C18O.A0n(sbA0k);
    }
}
