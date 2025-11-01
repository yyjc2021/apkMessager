package com.meta.mfa.credentials;

import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C18P;
import p000X.C47R;
import p000X.MNK;
import p000X.OJ7;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class RelyingParty {
    public static final Companion Companion = new Companion();

    /* renamed from: id */
    public final String f3856id;
    public final String name;

    public final class Companion {
        public final C47R serializer() {
            return OJ7.A00;
        }
    }

    public RelyingParty(String str, String str2) {
        C18P.A1I(str, str2);
        this.f3856id = str;
        this.name = str2;
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(RelyingParty relyingParty, OZ0 oz0, SerialDescriptor serialDescriptor) {
        oz0.ARA(relyingParty.f3856id, serialDescriptor, 0);
        oz0.ARA(relyingParty.name, serialDescriptor, 1);
    }

    public final String getId() {
        return this.f3856id;
    }

    public final String getName() {
        return this.name;
    }

    public /* synthetic */ RelyingParty(int i, String str, String str2, MNK mnk) {
        if (3 != (i & 3)) {
            AbstractC33497Fqa.A00(OJ7.A01, i, 3);
            throw C0RU.createAndThrow();
        }
        this.f3856id = str;
        this.name = str2;
    }
}
