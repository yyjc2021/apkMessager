package com.facebook.rsys.livewith.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC56225RyY;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class LiveWithModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(52);
    public static long sMcfTypeId;
    public final int callType;
    public final ArrayList guests;
    public final int role;
    public final int state;

    public LiveWithModel(int i, int i2, int i3, ArrayList arrayList) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        AbstractC56225RyY.A15(i3);
        C1RM.A00(arrayList);
        this.callType = i;
        this.role = i2;
        this.state = i3;
        this.guests = arrayList;
    }

    public static native LiveWithModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LiveWithModel) {
                LiveWithModel liveWithModel = (LiveWithModel) obj;
                if (this.callType != liveWithModel.callType || this.role != liveWithModel.role || this.state != liveWithModel.state || !this.guests.equals(liveWithModel.guests)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.guests, (((((527 + this.callType) * 31) + this.role) * 31) + this.state) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LiveWithModel{callType=");
        sbA0k.append(this.callType);
        sbA0k.append(",role=");
        sbA0k.append(this.role);
        sbA0k.append(",state=");
        sbA0k.append(this.state);
        sbA0k.append(",guests=");
        return AbstractC165637oT.A0v(this.guests, sbA0k);
    }
}
