package com.facebook.neko.directinstall.digitalturbine;

import kotlinx.serialization.Serializable;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.OIZ;

@Serializable
/* loaded from: classes9.dex */
public final class DTInstallationErrorResponse extends C0JW {
    public static final Companion Companion = new Companion();
    public DTInstallationError A00;
    public String A01;

    public final class Companion {
        public final C47R serializer() {
            return OIZ.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DTInstallationErrorResponse) {
                DTInstallationErrorResponse dTInstallationErrorResponse = (DTInstallationErrorResponse) obj;
                if (!C24750yX.areEqual(this.A00, dTInstallationErrorResponse.A00) || !C24750yX.areEqual(this.A01, dTInstallationErrorResponse.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + C18P.A05(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DTInstallationErrorResponse(data=");
        sbA0k.append(this.A00);
        sbA0k.append(", taskId=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
