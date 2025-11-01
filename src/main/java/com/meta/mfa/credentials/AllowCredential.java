package com.meta.mfa.credentials;

import kotlinx.serialization.Serializable;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C50256OIs;
import p000X.MNK;

@Serializable
/* loaded from: classes9.dex */
public final class AllowCredential {
    public static final Companion Companion = new Companion();

    /* renamed from: id */
    public final byte[] f3851id;

    public final class Companion {
        public final C47R serializer() {
            return C50256OIs.A00;
        }
    }

    public AllowCredential(byte[] bArr) {
        C24750yX.A0G(bArr, 1);
        this.f3851id = bArr;
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public final byte[] getId() {
        return this.f3851id;
    }

    public /* synthetic */ AllowCredential(int i, byte[] bArr, MNK mnk) {
        if (1 != (i & 1)) {
            AbstractC33497Fqa.A00(C50256OIs.A01, i, 1);
            throw C0RU.createAndThrow();
        }
        this.f3851id = bArr;
    }
}
