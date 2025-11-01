package com.facebook.neko.directinstall.digitalturbine;

import kotlinx.serialization.Serializable;
import p000X.AbstractC123145qx;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C47R;
import p000X.OIT;

@Serializable
/* loaded from: classes9.dex */
public final class AIDLInstallationProgress extends C0JW {
    public static final Companion Companion = new Companion();
    public double A00;
    public int A01;
    public int A02;

    public final class Companion {
        public final C47R serializer() {
            return OIT.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AIDLInstallationProgress) {
                AIDLInstallationProgress aIDLInstallationProgress = (AIDLInstallationProgress) obj;
                if (Double.compare(this.A00, aIDLInstallationProgress.A00) != 0 || this.A01 != aIDLInstallationProgress.A01 || this.A02 != aIDLInstallationProgress.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((AbstractC123145qx.A00(this.A00) * 31) + this.A01) * 31) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AIDLInstallationProgress(value=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC93724aA.A00(52));
        sbA0k.append(this.A01);
        sbA0k.append(", status=");
        return AbstractC36440HSv.A0h(sbA0k, this.A02);
    }
}
