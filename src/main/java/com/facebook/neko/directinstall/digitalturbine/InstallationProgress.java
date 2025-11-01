package com.facebook.neko.directinstall.digitalturbine;

import kotlinx.serialization.Serializable;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C50242OIc;

@Serializable
/* loaded from: classes9.dex */
public final class InstallationProgress extends C0JW {
    public static final Companion Companion = new Companion();
    public AIDLInstallationProgress A00;
    public DTApplication A01;

    public final class Companion {
        public final C47R serializer() {
            return C50242OIc.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InstallationProgress) {
                InstallationProgress installationProgress = (InstallationProgress) obj;
                if (!C24750yX.areEqual(this.A00, installationProgress.A00) || !C24750yX.areEqual(this.A01, installationProgress.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InstallationProgress(progress=");
        sbA0k.append(this.A00);
        sbA0k.append(", application=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
