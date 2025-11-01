package com.facebook.privacy.e2ee.backupregister;

import com.facebook.privacy.e2ee.genericimpl.backup.common.VestaFleetKeyListBundleResponsePayload;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
import p000X.AbstractC56224RyX;
import p000X.AnonymousClass001;
import p000X.C18Q;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class VestaServerBeginRegisterResponse {
    public final byte[] _islandEd25519Pub;
    public final byte[] _islandEd25519PubSignature;
    public final byte[] _islandRsaPub;
    public final byte[] _islandRsaPubSignature;
    public final byte[] _opaqueChallenge;
    public final byte[] _opaquePub;
    public final byte[] _opaquePubSignature;
    public final byte[] _opaqueR2;
    public final byte[] _opaqueR2Sig;
    public final VestaFleetKeyListBundleResponsePayload _vestaFleetKeyListBundle;

    public VestaServerBeginRegisterResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8, byte[] bArr9, VestaFleetKeyListBundleResponsePayload vestaFleetKeyListBundleResponsePayload) {
        C18Q.A0W(bArr, bArr2, bArr3);
        this._opaqueR2 = AbstractC44814L6t.A1a(bArr);
        this._opaqueChallenge = AbstractC44814L6t.A1a(bArr3);
        this._opaqueR2Sig = AbstractC44814L6t.A1a(bArr2);
        this._islandRsaPub = AbstractC56224RyX.A1Y(bArr4);
        this._islandRsaPubSignature = AbstractC56224RyX.A1Y(bArr5);
        this._opaquePub = AbstractC56224RyX.A1Y(bArr6);
        this._opaquePubSignature = AbstractC56224RyX.A1Y(bArr7);
        this._islandEd25519Pub = AbstractC56224RyX.A1Y(bArr8);
        this._islandEd25519PubSignature = bArr9 != null ? Arrays.copyOf(bArr9, bArr9.length) : null;
        this._vestaFleetKeyListBundle = vestaFleetKeyListBundleResponsePayload;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                VestaServerBeginRegisterResponse vestaServerBeginRegisterResponse = (VestaServerBeginRegisterResponse) obj;
                if (!Arrays.equals(this._opaqueR2, vestaServerBeginRegisterResponse._opaqueR2) || !Arrays.equals(this._opaqueR2Sig, vestaServerBeginRegisterResponse._opaqueR2Sig) || !Arrays.equals(this._opaqueChallenge, vestaServerBeginRegisterResponse._opaqueChallenge)) {
                }
            }
            return false;
        }
        return true;
    }

    public final byte[] getIslandEd25519Pub() {
        byte[] bArr = this._islandEd25519Pub;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public final byte[] getIslandEd25519PubSignature() {
        byte[] bArr = this._islandEd25519PubSignature;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public final byte[] getIslandRsaPub() {
        byte[] bArr = this._islandRsaPub;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public final byte[] getIslandRsaPubSignature() {
        byte[] bArr = this._islandRsaPubSignature;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public final byte[] getNonNullIslandEd25519Pub() {
        byte[] islandEd25519Pub = getIslandEd25519Pub();
        if (islandEd25519Pub != null) {
            return islandEd25519Pub;
        }
        throw AnonymousClass001.A0P("islandEd25519Pub is null");
    }

    public final byte[] getNonNullIslandRsaPub() {
        byte[] islandRsaPub = getIslandRsaPub();
        if (islandRsaPub != null) {
            return islandRsaPub;
        }
        throw AnonymousClass001.A0P("islandRsaPub is null");
    }

    public final byte[] getOpaqueChallenge() {
        return AbstractC44814L6t.A1a(this._opaqueChallenge);
    }

    public final byte[] getOpaquePub() {
        byte[] bArr = this._opaquePub;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public final byte[] getOpaquePubSignature() {
        byte[] bArr = this._opaquePubSignature;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public final byte[] getOpaqueR2() {
        return AbstractC44814L6t.A1a(this._opaqueR2);
    }

    public final byte[] getOpaqueR2Sig() {
        return AbstractC44814L6t.A1a(this._opaqueR2Sig);
    }

    public final VestaFleetKeyListBundleResponsePayload getVestaFleetKeyListBundle() {
        return this._vestaFleetKeyListBundle;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this._opaqueR2);
        int iA0F = iHashCode + AbstractC50865Og0.A0F(this._opaqueR2Sig, iHashCode * 31);
        return iA0F + AbstractC50865Og0.A0F(this._opaqueChallenge, iA0F * 31);
    }

    public /* synthetic */ VestaServerBeginRegisterResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8, byte[] bArr9, VestaFleetKeyListBundleResponsePayload vestaFleetKeyListBundleResponsePayload, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, bArr2, bArr3, (i & 8) != 0 ? null : bArr4, (i & 16) != 0 ? null : bArr5, (i & 32) != 0 ? null : bArr6, (i & 64) != 0 ? null : bArr7, (i & 128) != 0 ? null : bArr8, (i & 256) != 0 ? null : bArr9, (i & 512) != 0 ? null : vestaFleetKeyListBundleResponsePayload);
    }
}
