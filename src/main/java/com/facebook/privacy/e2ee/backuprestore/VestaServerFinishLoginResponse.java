package com.facebook.privacy.e2ee.backuprestore;

import java.util.Arrays;
import p000X.AbstractC56225RyY;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class VestaServerFinishLoginResponse {
    public final byte[] _loginPayload;
    public final Integer attemptsRemaining;
    public final boolean loginSuccess;

    public VestaServerFinishLoginResponse(byte[] bArr, boolean z, Integer num) {
        this.loginSuccess = z;
        this.attemptsRemaining = num;
        this._loginPayload = bArr == null ? null : Arrays.copyOf(bArr, bArr.length);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                VestaServerFinishLoginResponse vestaServerFinishLoginResponse = (VestaServerFinishLoginResponse) obj;
                Integer num = this.attemptsRemaining;
                Integer num2 = vestaServerFinishLoginResponse.attemptsRemaining;
                boolean zA1T = num == null ? AnonymousClass001.A1T(num2) : num.equals(num2);
                byte[] bArr = this._loginPayload;
                byte[] bArr2 = vestaServerFinishLoginResponse._loginPayload;
                boolean zA1T2 = bArr == null ? AnonymousClass001.A1T(bArr2) : Arrays.equals(bArr, bArr2);
                if (this.loginSuccess != vestaServerFinishLoginResponse.loginSuccess || !zA1T2 || !zA1T) {
                }
            }
            return false;
        }
        return true;
    }

    public final Integer getAttemptsRemaining() {
        return this.attemptsRemaining;
    }

    public final byte[] getLoginPayload() {
        byte[] bArr = this._loginPayload;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final boolean getLoginSuccess() {
        return this.loginSuccess;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56225RyY.A0N(this._loginPayload) * 31, this.loginSuccess) + AbstractC93734aB.A02(this.attemptsRemaining);
    }
}
