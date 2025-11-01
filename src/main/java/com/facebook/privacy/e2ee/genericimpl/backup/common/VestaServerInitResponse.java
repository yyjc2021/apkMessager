package com.facebook.privacy.e2ee.genericimpl.backup.common;

import java.util.Arrays;
import p000X.AbstractC22363AkO;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class VestaServerInitResponse {
    public final byte[] _islandRsaPub;
    public final byte[] _islandRsaPubSignature;
    public final byte[] _opaquePub;
    public final byte[] _opaquePubSignature;
    public final boolean isRegistered;
    public final byte[] islandEd25519Pub;
    public final byte[] islandEd25519PubSignature;
    public final Integer loginAttemptsRemaining;
    public final Integer loginTimeoutRemainingSecs;

    public VestaServerInitResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, boolean z, Integer num, Integer num2, byte[] bArr5, byte[] bArr6) {
        AbstractC22363AkO.A1U(bArr, bArr2, bArr3, bArr4);
        C24750yX.A0G(bArr5, 8);
        C24750yX.A0G(bArr6, 9);
        this.isRegistered = z;
        this.loginAttemptsRemaining = num;
        this.loginTimeoutRemainingSecs = num2;
        this._islandRsaPub = AbstractC44814L6t.A1a(bArr);
        this._islandRsaPubSignature = AbstractC44814L6t.A1a(bArr2);
        this._opaquePub = AbstractC44814L6t.A1a(bArr3);
        this._opaquePubSignature = AbstractC44814L6t.A1a(bArr4);
        this.islandEd25519Pub = Arrays.copyOf(bArr5, bArr5.length);
        this.islandEd25519PubSignature = Arrays.copyOf(bArr6, bArr6.length);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                VestaServerInitResponse vestaServerInitResponse = (VestaServerInitResponse) obj;
                Integer num = this.loginAttemptsRemaining;
                Integer num2 = vestaServerInitResponse.loginAttemptsRemaining;
                boolean zA1T = num == null ? AnonymousClass001.A1T(num2) : num.equals(num2);
                Integer num3 = this.loginTimeoutRemainingSecs;
                Integer num4 = vestaServerInitResponse.loginTimeoutRemainingSecs;
                boolean zA1T2 = num3 == null ? AnonymousClass001.A1T(num4) : num3.equals(num4);
                if (!Arrays.equals(this._islandRsaPub, vestaServerInitResponse._islandRsaPub) || !Arrays.equals(this._islandRsaPubSignature, vestaServerInitResponse._islandRsaPubSignature) || !Arrays.equals(this._opaquePub, vestaServerInitResponse._opaquePub) || !Arrays.equals(this._opaquePubSignature, vestaServerInitResponse._opaquePubSignature) || this.isRegistered != vestaServerInitResponse.isRegistered || !zA1T || !zA1T2 || !Arrays.equals(this.islandEd25519Pub, vestaServerInitResponse.islandEd25519Pub) || !Arrays.equals(this.islandEd25519PubSignature, vestaServerInitResponse.islandEd25519PubSignature)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean getIsRegistered() {
        return this.isRegistered;
    }

    public final byte[] getIslandEd25519Pub() {
        return this.islandEd25519Pub;
    }

    public final byte[] getIslandEd25519PubSignature() {
        return this.islandEd25519PubSignature;
    }

    public final byte[] getIslandRsaPub() {
        return AbstractC44814L6t.A1a(this._islandRsaPub);
    }

    public final byte[] getIslandRsaPubSignature() {
        return AbstractC44814L6t.A1a(this._islandRsaPubSignature);
    }

    public final Integer getLoginAttemptsRemaining() {
        return this.loginAttemptsRemaining;
    }

    public final Integer getLoginTimeoutRemainingSecs() {
        return this.loginTimeoutRemainingSecs;
    }

    public final byte[] getOpaquePub() {
        return AbstractC44814L6t.A1a(this._opaquePub);
    }

    public final byte[] getOpaquePubSignature() {
        return AbstractC44814L6t.A1a(this._opaquePubSignature);
    }

    public int hashCode() {
        return AbstractC50865Og0.A0F(this.islandEd25519PubSignature, AbstractC50865Og0.A0F(this.islandEd25519Pub, (((AbstractC56782gY.A01(AbstractC50865Og0.A0F(this._opaquePubSignature, AbstractC50865Og0.A0F(this._opaquePub, AbstractC50865Og0.A0F(this._islandRsaPubSignature, Arrays.hashCode(this._islandRsaPub) * 31) * 31) * 31) * 31, this.isRegistered) + AnonymousClass001.A00(this.loginAttemptsRemaining)) * 31) + AbstractC93734aB.A02(this.loginTimeoutRemainingSecs)) * 31) * 31);
    }

    public final boolean isRegistered() {
        return this.isRegistered;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VestaServerInitResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, boolean z, Integer num, byte[] bArr5, byte[] bArr6) {
        this(bArr, bArr2, bArr3, bArr4, z, num, null, bArr5, bArr6);
        AbstractC22363AkO.A1U(bArr, bArr2, bArr3, bArr4);
        C24750yX.A0G(bArr5, 7);
        C24750yX.A0G(bArr6, 8);
    }
}
