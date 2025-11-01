package com.facebook.pushlite.hpke;

import kotlinx.serialization.Serializable;
import p000X.AbstractC33497Fqa;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C44841L8a;
import p000X.C47R;

@Serializable
/* loaded from: classes9.dex */
public final class JsonKeypair extends C0JW {
    public static final Companion Companion = new Companion();
    public final String A00;
    public final String A01;
    public final String A02;

    public final class Companion {
        public final C47R serializer() {
            return C44841L8a.A00;
        }
    }

    public /* synthetic */ JsonKeypair(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            AbstractC33497Fqa.A00(C44841L8a.A01, i, 7);
            throw C0RU.createAndThrow();
        }
        this.A00 = str;
        this.A02 = str2;
        this.A01 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JsonKeypair) {
                JsonKeypair jsonKeypair = (JsonKeypair) obj;
                if (!C24750yX.areEqual(this.A00, jsonKeypair.A00) || !C24750yX.areEqual(this.A02, jsonKeypair.A02) || !C24750yX.areEqual(this.A01, jsonKeypair.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A00)));
    }

    public JsonKeypair(String str, String str2, String str3) {
        C24750yX.A0J(str2, str3);
        this.A00 = str;
        this.A02 = str2;
        this.A01 = str3;
    }
}
