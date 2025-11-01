package com.facebook.presence.model.upi;

import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C47R;
import p000X.C55100RaH;
import p000X.C55101RaI;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes10.dex */
public final class PresenceResponse extends C0JW {
    public static final Companion Companion = new Companion();
    public static final C47R[] A05 = {(C47R) PresenceDataStatus.A00.getValue(), new C2WP(C55100RaH.A00), null, null, (C47R) PresenceResponseType.A00.getValue()};
    public PresenceDataStatus A00 = null;
    public List A04 = null;
    public String A02 = null;
    public String A03 = null;
    public PresenceResponseType A01 = null;

    public final class Companion {
        public final C47R serializer() {
            return C55101RaI.A00;
        }
    }

    public PresenceResponse() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PresenceResponse) {
                PresenceResponse presenceResponse = (PresenceResponse) obj;
                if (this.A00 != presenceResponse.A00 || !C24750yX.areEqual(this.A04, presenceResponse.A04) || !C24750yX.areEqual(this.A02, presenceResponse.A02) || !C24750yX.areEqual(this.A03, presenceResponse.A03) || this.A01 != presenceResponse.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A04)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A02(this.A01);
    }
}
