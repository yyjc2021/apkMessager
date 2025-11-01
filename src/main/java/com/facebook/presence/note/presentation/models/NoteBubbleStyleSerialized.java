package com.facebook.presence.note.presentation.models;

import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C36166HHf;
import p000X.C47R;
import p000X.C5IV;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes7.dex */
public final class NoteBubbleStyleSerialized extends C0JW {
    public static final Companion Companion = new Companion();
    public static final C47R[] A03 = {null, new C2WP(C5IV.A01), null};
    public String A01 = null;
    public List A02 = null;
    public Integer A00 = null;

    public final class Companion {
        public final C47R serializer() {
            return C36166HHf.A00;
        }
    }

    public NoteBubbleStyleSerialized() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NoteBubbleStyleSerialized) {
                NoteBubbleStyleSerialized noteBubbleStyleSerialized = (NoteBubbleStyleSerialized) obj;
                if (!C24750yX.areEqual(this.A01, noteBubbleStyleSerialized.A01) || !C24750yX.areEqual(this.A02, noteBubbleStyleSerialized.A02) || !C24750yX.areEqual(this.A00, noteBubbleStyleSerialized.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C18P.A05(this.A01) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A00);
    }
}
