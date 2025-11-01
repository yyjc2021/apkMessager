package com.facebook.neko.directinstall.digitalturbine;

import kotlinx.serialization.Serializable;
import p000X.AbstractC10760Rg;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.OIU;

@Serializable
/* loaded from: classes9.dex */
public final class DTApplication extends C0JW {
    public static final Companion Companion = new Companion();
    public String A00;

    public final class Companion {
        public final C47R serializer() {
            return OIU.A00;
        }
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof DTApplication) && C24750yX.areEqual(this.A00, ((DTApplication) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0a("DTApplication(packageName=", this.A00, ')');
    }
}
