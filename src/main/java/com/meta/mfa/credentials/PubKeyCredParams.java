package com.meta.mfa.credentials;

import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C47R;
import p000X.MNK;
import p000X.OJ6;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class PubKeyCredParams {
    public static final Companion Companion = new Companion();
    public final int alg;
    public final String type;

    public final class Companion {
        public final C47R serializer() {
            return OJ6.A00;
        }
    }

    public PubKeyCredParams(String str, int i) {
        C24750yX.A0G(str, 1);
        this.type = str;
        this.alg = i;
    }

    public static /* synthetic */ void getAlg$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(PubKeyCredParams pubKeyCredParams, OZ0 oz0, SerialDescriptor serialDescriptor) {
        oz0.ARA(pubKeyCredParams.type, serialDescriptor, 0);
        oz0.AR1(serialDescriptor, 1, pubKeyCredParams.alg);
    }

    public final int getAlg() {
        return this.alg;
    }

    public final String getType() {
        return this.type;
    }

    public /* synthetic */ PubKeyCredParams(int i, String str, int i2, MNK mnk) {
        if (3 != (i & 3)) {
            AbstractC33497Fqa.A00(OJ6.A01, i, 3);
            throw C0RU.createAndThrow();
        }
        this.type = str;
        this.alg = i2;
    }
}
