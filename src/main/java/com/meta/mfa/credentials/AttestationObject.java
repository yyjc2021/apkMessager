package com.meta.mfa.credentials;

import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C18Q;
import p000X.C47R;
import p000X.C50257OIt;
import p000X.C50258OIu;
import p000X.C55073RZm;
import p000X.MNK;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class AttestationObject {
    public static final Companion Companion = new Companion();
    public final AttestationStatement attStmt;
    public final byte[] authData;
    public final String fmt;

    public final class Companion {
        public final C47R serializer() {
            return C50257OIt.A00;
        }
    }

    public AttestationObject(String str, AttestationStatement attestationStatement, byte[] bArr) {
        C18Q.A0W(str, attestationStatement, bArr);
        this.fmt = str;
        this.attStmt = attestationStatement;
        this.authData = bArr;
    }

    public static /* synthetic */ void getAttStmt$annotations() {
    }

    public static /* synthetic */ void getAuthData$annotations() {
    }

    public static /* synthetic */ void getFmt$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(AttestationObject attestationObject, OZ0 oz0, SerialDescriptor serialDescriptor) {
        oz0.ARA(attestationObject.fmt, serialDescriptor, 0);
        oz0.AR6(attestationObject.attStmt, C50258OIu.A00, serialDescriptor, 1);
        oz0.AR6(attestationObject.authData, C55073RZm.A00, serialDescriptor, 2);
    }

    public final AttestationStatement getAttStmt() {
        return this.attStmt;
    }

    public final byte[] getAuthData() {
        return this.authData;
    }

    public final String getFmt() {
        return this.fmt;
    }

    public /* synthetic */ AttestationObject(int i, String str, AttestationStatement attestationStatement, byte[] bArr, MNK mnk) {
        if (7 != (i & 7)) {
            AbstractC33497Fqa.A00(C50257OIt.A01, i, 7);
            throw C0RU.createAndThrow();
        }
        this.fmt = str;
        this.attStmt = attestationStatement;
        this.authData = bArr;
    }
}
