package com.meta.mfa.credentials;

import java.util.List;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C47R;
import p000X.C50258OIu;
import p000X.C55447Ri1;
import p000X.MNK;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class AttestationStatement {
    public final int alg;
    public final byte[] sig;
    public final List x5c;
    public static final Companion Companion = new Companion();
    public static final C47R[] $childSerializers = {null, null, new C2WP(C55447Ri1.A00)};

    public final class Companion {
        public final C47R serializer() {
            return C50258OIu.A00;
        }
    }

    public AttestationStatement(int i, byte[] bArr, List list) {
        C24750yX.A0J(bArr, list);
        this.alg = i;
        this.sig = bArr;
        this.x5c = list;
    }

    public static /* synthetic */ void getAlg$annotations() {
    }

    public static /* synthetic */ void getSig$annotations() {
    }

    public static /* synthetic */ void getX5c$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(AttestationStatement attestationStatement, OZ0 oz0, SerialDescriptor serialDescriptor) {
        C47R[] c47rArr = $childSerializers;
        oz0.AR1(serialDescriptor, 0, attestationStatement.alg);
        oz0.AR6(attestationStatement.sig, C55447Ri1.A00, serialDescriptor, 1);
        oz0.AR6(attestationStatement.x5c, c47rArr[2], serialDescriptor, 2);
    }

    public final int getAlg() {
        return this.alg;
    }

    public final byte[] getSig() {
        return this.sig;
    }

    public final List getX5c() {
        return this.x5c;
    }

    public /* synthetic */ AttestationStatement(int i, int i2, byte[] bArr, List list, MNK mnk) {
        if (7 != (i & 7)) {
            AbstractC33497Fqa.A00(C50258OIu.A01, i, 7);
            throw C0RU.createAndThrow();
        }
        this.alg = i2;
        this.sig = bArr;
        this.x5c = list;
    }
}
