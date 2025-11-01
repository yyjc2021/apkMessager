package com.facebook.neko.directinstall.digitalturbine;

import kotlinx.serialization.Serializable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.OIW;

@Serializable
/* loaded from: classes9.dex */
public final class DTGenericError extends C0JW {
    public static final Companion Companion = new Companion();
    public int A00;
    public String A01;

    public final class Companion {
        public final C47R serializer() {
            return OIW.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DTGenericError) {
                DTGenericError dTGenericError = (DTGenericError) obj;
                if (this.A00 != dTGenericError.A00 || !C24750yX.areEqual(this.A01, dTGenericError.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, this.A00 * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DTGenericError(code=");
        sbA0k.append(this.A00);
        sbA0k.append(", message=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
