package com.facebook.privacy.e2ee.backuprestore;

import com.facebook.privacy.e2ee.genericimpl.backup.common.VestaFleetKeyListBundleResponsePayload;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
import p000X.AbstractC56224RyX;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class VestaServerBeginLoginResponse {
    public final byte[] _islandEd25519Pub;
    public final byte[] _islandEd25519PubSignature;
    public final byte[] _islandRsaPub;
    public final byte[] _islandRsaPubSignature;
    public final byte[] _opaqueL2;
    public final byte[] _opaqueL2Sig;
    public final byte[] _opaquePub;
    public final byte[] _opaquePubSignature;
    public final VestaFleetKeyListBundleResponsePayload _vestaFleetKeyListBundle;
    public final Integer loginAttemptsRemaining;
    public final Integer loginTimeoutSecsOnFailure;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                VestaServerBeginLoginResponse vestaServerBeginLoginResponse = (VestaServerBeginLoginResponse) obj;
                if (!Arrays.equals(this._opaqueL2, vestaServerBeginLoginResponse._opaqueL2) || !Arrays.equals(this._opaqueL2Sig, vestaServerBeginLoginResponse._opaqueL2Sig) || !C24750yX.areEqual(this.loginAttemptsRemaining, vestaServerBeginLoginResponse.loginAttemptsRemaining) || !C24750yX.areEqual(this.loginTimeoutSecsOnFailure, vestaServerBeginLoginResponse.loginTimeoutSecsOnFailure)) {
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

    public final Integer getLoginAttemptsRemaining() {
        return this.loginAttemptsRemaining;
    }

    public final Integer getLoginTimeoutSecsOnFailure() {
        return this.loginTimeoutSecsOnFailure;
    }

    public final byte[] getNonNullIslandEd25519Pub() {
        byte[] islandEd25519Pub = getIslandEd25519Pub();
        if (islandEd25519Pub != null) {
            return islandEd25519Pub;
        }
        throw AnonymousClass001.A0P("islandEd25519Pub is null");
    }

    public final byte[] getOpaqueL2() {
        return AbstractC44814L6t.A1a(this._opaqueL2);
    }

    public final byte[] getOpaqueL2Sig() {
        return AbstractC44814L6t.A1a(this._opaqueL2Sig);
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

    public final VestaFleetKeyListBundleResponsePayload getVestaFleetKeyListBundle() {
        return this._vestaFleetKeyListBundle;
    }

    public int hashCode() {
        return (((AbstractC50865Og0.A0F(this._opaqueL2Sig, Arrays.hashCode(this._opaqueL2) * 31) * 31) + AnonymousClass001.A00(this.loginTimeoutSecsOnFailure)) * 31) + AbstractC93734aB.A02(this.loginAttemptsRemaining);
    }

    public /* synthetic */ VestaServerBeginLoginResponse(byte[] bArr, byte[] bArr2, Integer num, Integer num2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8, VestaFleetKeyListBundleResponsePayload vestaFleetKeyListBundleResponsePayload, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, bArr2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : bArr3, (i & 32) != 0 ? null : bArr4, (i & 64) != 0 ? null : bArr5, (i & 128) != 0 ? null : bArr6, (i & 256) != 0 ? null : bArr7, (i & 512) != 0 ? null : bArr8, (i & 1024) != 0 ? null : vestaFleetKeyListBundleResponsePayload);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VestaServerBeginLoginResponse(byte[] bArr, byte[] bArr2, Integer num, Integer num2) {
        this(bArr, bArr2, num, num2, null, null, null, null, null, null, null);
        C18P.A1I(bArr, bArr2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VestaServerBeginLoginResponse(byte[] bArr, byte[] bArr2, Integer num, Integer num2, byte[] bArr3) {
        this(bArr, bArr2, num, num2, bArr3, null, null, null, null, null, null);
        C18P.A1I(bArr, bArr2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VestaServerBeginLoginResponse(byte[] bArr, byte[] bArr2, Integer num, Integer num2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        this(bArr, bArr2, num, num2, bArr3, bArr4, bArr5, bArr6, null, null, null);
        C18P.A1I(bArr, bArr2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VestaServerBeginLoginResponse(byte[] bArr, byte[] bArr2, Integer num, Integer num2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        this(bArr, bArr2, num, num2, bArr3, bArr4, bArr5, bArr6, bArr7, null, null);
        C18P.A1I(bArr, bArr2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VestaServerBeginLoginResponse(byte[] bArr, byte[] bArr2, Integer num, Integer num2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8) {
        this(bArr, bArr2, num, num2, bArr3, bArr4, bArr5, bArr6, bArr7, bArr8, null);
        C18P.A1I(bArr, bArr2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VestaServerBeginLoginResponse(byte[] bArr, byte[] bArr2, Integer num, Integer num2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this(bArr, bArr2, num, num2, bArr3, bArr4, bArr5, null, null, null, null);
        C18P.A1I(bArr, bArr2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VestaServerBeginLoginResponse(byte[] bArr, byte[] bArr2, Integer num, Integer num2, byte[] bArr3, byte[] bArr4) {
        this(bArr, bArr2, num, num2, bArr3, bArr4, null, null, null, null, null);
        C18P.A1I(bArr, bArr2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VestaServerBeginLoginResponse(byte[] bArr, byte[] bArr2) {
        this(bArr, bArr2, null, null, null, null, null, null, null, null, null);
        C18P.A1I(bArr, bArr2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VestaServerBeginLoginResponse(byte[] bArr, byte[] bArr2, Integer num) {
        this(bArr, bArr2, num, null, null, null, null, null, null, null, null);
        C18P.A1I(bArr, bArr2);
    }

    public VestaServerBeginLoginResponse(byte[] bArr, byte[] bArr2, Integer num, Integer num2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8, VestaFleetKeyListBundleResponsePayload vestaFleetKeyListBundleResponsePayload) {
        C18P.A1I(bArr, bArr2);
        this.loginAttemptsRemaining = num;
        this.loginTimeoutSecsOnFailure = num2;
        this._opaqueL2 = AbstractC44814L6t.A1a(bArr);
        this._opaqueL2Sig = AbstractC44814L6t.A1a(bArr2);
        this._islandRsaPub = AbstractC56224RyX.A1Y(bArr3);
        this._islandRsaPubSignature = AbstractC56224RyX.A1Y(bArr4);
        this._opaquePub = AbstractC56224RyX.A1Y(bArr5);
        this._opaquePubSignature = AbstractC56224RyX.A1Y(bArr6);
        this._islandEd25519Pub = AbstractC56224RyX.A1Y(bArr7);
        this._islandEd25519PubSignature = bArr8 != null ? Arrays.copyOf(bArr8, bArr8.length) : null;
        this._vestaFleetKeyListBundle = vestaFleetKeyListBundleResponsePayload;
    }
}
