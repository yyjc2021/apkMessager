package com.meta.mfa.credentials;

import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C18Q;
import p000X.C47R;
import p000X.C55073RZm;
import p000X.MNK;
import p000X.OJC;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class User {
    public static final Companion Companion = new Companion();
    public final String displayName;

    /* renamed from: id */
    public final byte[] f3857id;
    public final String name;

    public final class Companion {
        public final C47R serializer() {
            return OJC.A00;
        }
    }

    public User(byte[] bArr, String str, String str2) {
        C18Q.A0W(bArr, str, str2);
        this.f3857id = bArr;
        this.name = str;
        this.displayName = str2;
    }

    public static /* synthetic */ void getDisplayName$annotations() {
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(User user, OZ0 oz0, SerialDescriptor serialDescriptor) {
        oz0.AR6(user.f3857id, C55073RZm.A00, serialDescriptor, 0);
        oz0.ARA(user.name, serialDescriptor, 1);
        oz0.ARA(user.displayName, serialDescriptor, 2);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final byte[] getId() {
        return this.f3857id;
    }

    public final String getName() {
        return this.name;
    }

    public /* synthetic */ User(int i, byte[] bArr, String str, String str2, MNK mnk) {
        if (7 != (i & 7)) {
            AbstractC33497Fqa.A00(OJC.A01, i, 7);
            throw C0RU.createAndThrow();
        }
        this.f3857id = bArr;
        this.name = str;
        this.displayName = str2;
    }
}
