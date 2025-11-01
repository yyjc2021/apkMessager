package com.facebook.neko.directinstall.digitalturbine;

import kotlinx.serialization.Serializable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C47R;
import p000X.OId;

@Serializable
/* loaded from: classes9.dex */
public final class InstallationProgressData extends C0JW {
    public static final Companion Companion = new Companion();
    public double A00;
    public int A01;
    public InstallationProgress A02;
    public String A03;

    public final class Companion {
        public final C47R serializer() {
            return OId.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InstallationProgressData) {
                InstallationProgressData installationProgressData = (InstallationProgressData) obj;
                if (!C24750yX.areEqual(this.A02, installationProgressData.A02) || !C24750yX.areEqual(this.A03, installationProgressData.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, C18N.A06(this.A02));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InstallationProgressData(data=");
        sbA0k.append(this.A02);
        sbA0k.append(", taskId=");
        return AbstractC22360AkL.A0t(this.A03, sbA0k);
    }
}
