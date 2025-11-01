package com.facebook.rsys.livewith.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class LiveWithGuest {
    public static InterfaceC881448s CONVERTER = S1J.A00(51);
    public static long sMcfTypeId;
    public final int state;
    public final String userId;

    public LiveWithGuest(String str, int i) {
        AbstractC165627oS.A1Q(str, i);
        this.userId = str;
        this.state = i;
    }

    public static native LiveWithGuest createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LiveWithGuest) {
                LiveWithGuest liveWithGuest = (LiveWithGuest) obj;
                if (!this.userId.equals(liveWithGuest.userId) || this.state != liveWithGuest.state) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.userId, 527) + this.state;
    }

    public String toString() {
        return AbstractC10760Rg.A0J(this.state, "LiveWithGuest{userId=", this.userId, ",state=", "}");
    }
}
