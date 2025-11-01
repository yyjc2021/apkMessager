package com.facebook.webrtc.lite;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165597oP;
import p000X.AbstractC22364AkP;
import p000X.AbstractC56223RyW;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C1RM;
import p000X.C44895LAt;
import p000X.InterfaceC881448s;

/* loaded from: classes9.dex */
public class SignalMessageProcessingInfo {
    public static InterfaceC881448s CONVERTER = new C44895LAt(4);
    public static long sMcfTypeId;
    public final long callId;
    public final boolean didReceiveDuplicateCall;
    public final boolean didReceiveNewCallInvite;
    public final String serverInfoData;
    public final int status;

    public SignalMessageProcessingInfo(long j, String str, boolean z, boolean z2, int i) {
        Object objValueOf = Long.valueOf(j);
        if (objValueOf == null || (objValueOf = Boolean.valueOf(z)) == null || (objValueOf = Boolean.valueOf(z2)) == null || (objValueOf = Integer.valueOf(i)) == null) {
            C1RM.A00(objValueOf);
            throw C0RU.createAndThrow();
        }
        this.callId = j;
        this.serverInfoData = str;
        this.didReceiveNewCallInvite = z;
        this.didReceiveDuplicateCall = z2;
        this.status = i;
    }

    public static native SignalMessageProcessingInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SignalMessageProcessingInfo) {
                SignalMessageProcessingInfo signalMessageProcessingInfo = (SignalMessageProcessingInfo) obj;
                if (this.callId == signalMessageProcessingInfo.callId) {
                    String str = this.serverInfoData;
                    String str2 = signalMessageProcessingInfo.serverInfoData;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.didReceiveNewCallInvite != signalMessageProcessingInfo.didReceiveNewCallInvite || this.didReceiveDuplicateCall != signalMessageProcessingInfo.didReceiveDuplicateCall || this.status != signalMessageProcessingInfo.status) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC22364AkP.A00(this.callId, 527) + C18P.A05(this.serverInfoData)) * 31) + (this.didReceiveNewCallInvite ? 1 : 0)) * 31) + (this.didReceiveDuplicateCall ? 1 : 0)) * 31) + this.status;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SignalMessageProcessingInfo{callId=");
        sbA0k.append(this.callId);
        sbA0k.append(AbstractC165597oP.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS));
        sbA0k.append(this.serverInfoData);
        sbA0k.append(",didReceiveNewCallInvite=");
        sbA0k.append(this.didReceiveNewCallInvite);
        sbA0k.append(",didReceiveDuplicateCall=");
        sbA0k.append(this.didReceiveDuplicateCall);
        sbA0k.append(AbstractC56223RyW.A00(19));
        sbA0k.append(this.status);
        return C18O.A0n(sbA0k);
    }
}
