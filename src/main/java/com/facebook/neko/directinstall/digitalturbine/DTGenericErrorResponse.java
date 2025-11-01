package com.facebook.neko.directinstall.digitalturbine;

import kotlinx.serialization.Serializable;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.OIX;

@Serializable
/* loaded from: classes9.dex */
public final class DTGenericErrorResponse extends C0JW {
    public static final Companion Companion = new Companion();
    public DTGenericError A00;

    public final class Companion {
        public final C47R serializer() {
            return OIX.A00;
        }
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof DTGenericErrorResponse) && C24750yX.areEqual(this.A00, ((DTGenericErrorResponse) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DTGenericErrorResponse(data=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
