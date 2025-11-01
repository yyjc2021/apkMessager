package com.facebook.neko.directinstall.digitalturbine;

import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C50240OIa;

@Serializable
/* loaded from: classes9.dex */
public final class DTInstallationResponse extends C0JW {
    public static final Companion Companion = new Companion();
    public DTApplication A00;
    public String A01;

    public final class Companion {
        public final C47R serializer() {
            return C50240OIa.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DTInstallationResponse) {
                DTInstallationResponse dTInstallationResponse = (DTInstallationResponse) obj;
                if (!C24750yX.areEqual(this.A01, dTInstallationResponse.A01) || !C24750yX.areEqual(this.A00, dTInstallationResponse.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DTInstallationResponse(taskId=");
        sbA0k.append(this.A01);
        sbA0k.append(", data=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
