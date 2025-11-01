package com.facebook.rsys.state.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C1RM;
import p000X.C62742si;
import p000X.InterfaceC881448s;

/* loaded from: classes2.dex */
public class State {
    public static InterfaceC881448s CONVERTER = new C62742si(1);
    public static long sMcfTypeId;
    public final int callState;
    public final boolean isActive;
    public final String localCallId;
    public final String selfUserId;

    public State(String str, String str2, int i, boolean z) {
        if (str != null) {
            Object objValueOf = Integer.valueOf(i);
            if (objValueOf != null && (objValueOf = Boolean.valueOf(z)) != null) {
                this.selfUserId = str;
                this.localCallId = str2;
                this.callState = i;
                this.isActive = z;
                return;
            }
            C1RM.A00(objValueOf);
        } else {
            C1RM.A00(str);
        }
        throw C0RU.createAndThrow();
    }

    public static native State createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof State) {
                State state = (State) obj;
                if (this.selfUserId.equals(state.selfUserId)) {
                    String str = this.localCallId;
                    String str2 = state.localCallId;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.callState != state.callState || this.isActive != state.isActive) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass001.A04(this.selfUserId, 527) + C18P.A05(this.localCallId)) * 31) + this.callState) * 31) + (this.isActive ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("State{selfUserId=");
        sbA0k.append(this.selfUserId);
        sbA0k.append(",localCallId=");
        sbA0k.append(this.localCallId);
        sbA0k.append(",callState=");
        sbA0k.append(this.callState);
        sbA0k.append(",isActive=");
        sbA0k.append(this.isActive);
        return C18O.A0n(sbA0k);
    }
}
