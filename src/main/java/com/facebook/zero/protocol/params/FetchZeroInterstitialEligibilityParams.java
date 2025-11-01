package com.facebook.zero.protocol.params;

import android.os.Parcelable;
import com.google.common.base.Objects;
import p000X.C36455HTq;

/* loaded from: classes8.dex */
public final class FetchZeroInterstitialEligibilityParams extends ZeroRequestBaseParams {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(93);

    public boolean equals(Object obj) {
        if (!(obj instanceof FetchZeroInterstitialEligibilityParams)) {
            return false;
        }
        ZeroRequestBaseParams zeroRequestBaseParams = (ZeroRequestBaseParams) obj;
        return Objects.equal(this.A00, zeroRequestBaseParams.A00) && Objects.equal(this.A01, zeroRequestBaseParams.A01);
    }

    public String toString() {
        return ZeroRequestBaseParams.A00(this, FetchZeroInterstitialEligibilityParams.class).toString();
    }
}
