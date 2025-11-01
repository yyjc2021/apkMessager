package com.facebook.neko.directinstall.digitalturbine;

import kotlinx.serialization.Serializable;
import p000X.AbstractC93764aE;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.HHY;

@Serializable
/* loaded from: classes7.dex */
public final class DTSession extends C0JW {
    public static final Companion Companion = new Companion();
    public String A00;

    public final class Companion {
        public final C47R serializer() {
            return HHY.A00;
        }
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof DTSession) && C24750yX.areEqual(this.A00, ((DTSession) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("DTSession(token=", this.A00);
    }
}
