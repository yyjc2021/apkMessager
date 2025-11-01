package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class CoplayOutputState {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(7);
    public static long sMcfTypeId;
    public final int action;
    public final boolean dmaGamingNotConsented;
    public final int e2eeDisclaimerStatus;
    public final ArrayList eligibleParticipants;
    public final String errorMessage;
    public final CoplayMatchState matchState;

    public CoplayOutputState(CoplayMatchState coplayMatchState, ArrayList arrayList, int i, String str, int i2, boolean z) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        AbstractC165607oQ.A1W(z);
        this.matchState = coplayMatchState;
        this.eligibleParticipants = arrayList;
        this.action = i;
        this.errorMessage = str;
        this.e2eeDisclaimerStatus = i2;
        this.dmaGamingNotConsented = z;
    }

    public static native CoplayOutputState createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CoplayOutputState) {
                CoplayOutputState coplayOutputState = (CoplayOutputState) obj;
                CoplayMatchState coplayMatchState = this.matchState;
                CoplayMatchState coplayMatchState2 = coplayOutputState.matchState;
                if (coplayMatchState != null ? coplayMatchState.equals(coplayMatchState2) : coplayMatchState2 == null) {
                    ArrayList arrayList = this.eligibleParticipants;
                    ArrayList arrayList2 = coplayOutputState.eligibleParticipants;
                    if (arrayList == null) {
                        if (arrayList2 != null) {
                            return false;
                        }
                    } else if (arrayList.equals(arrayList2)) {
                    }
                    if (this.action == coplayOutputState.action) {
                        String str = this.errorMessage;
                        String str2 = coplayOutputState.errorMessage;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                        if (this.e2eeDisclaimerStatus != coplayOutputState.e2eeDisclaimerStatus || this.dmaGamingNotConsented != coplayOutputState.dmaGamingNotConsented) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((527 + AnonymousClass001.A00(this.matchState)) * 31) + AnonymousClass001.A00(this.eligibleParticipants)) * 31) + this.action) * 31) + AbstractC93734aB.A04(this.errorMessage)) * 31) + this.e2eeDisclaimerStatus) * 31) + (this.dmaGamingNotConsented ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CoplayOutputState{matchState=");
        sbA0k.append(this.matchState);
        sbA0k.append(",eligibleParticipants=");
        sbA0k.append(this.eligibleParticipants);
        sbA0k.append(",action=");
        sbA0k.append(this.action);
        sbA0k.append(",errorMessage=");
        sbA0k.append(this.errorMessage);
        sbA0k.append(",e2eeDisclaimerStatus=");
        sbA0k.append(this.e2eeDisclaimerStatus);
        sbA0k.append(",dmaGamingNotConsented=");
        return AbstractC165647oU.A0c(sbA0k, this.dmaGamingNotConsented);
    }
}
