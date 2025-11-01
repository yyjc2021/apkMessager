package com.facebook.neko.directinstall.digitalturbine;

import kotlinx.serialization.Serializable;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.OIY;

@Serializable
/* loaded from: classes9.dex */
public final class DTInstallationError extends C0JW {
    public static final Companion Companion = new Companion();
    public int A00;
    public DTApplication A01;
    public String A02;

    public final class Companion {
        public final C47R serializer() {
            return OIY.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DTInstallationError) {
                DTInstallationError dTInstallationError = (DTInstallationError) obj;
                if (this.A00 != dTInstallationError.A00 || !C24750yX.areEqual(this.A02, dTInstallationError.A02) || !C24750yX.areEqual(this.A01, dTInstallationError.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A02, this.A00 * 31) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DTInstallationError(code=");
        sbA0k.append(this.A00);
        sbA0k.append(", message=");
        sbA0k.append(this.A02);
        sbA0k.append(", application=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
