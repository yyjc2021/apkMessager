package com.facebook.zero.rewritenative;

import com.facebook.common.dextricks.Constants;
import com.facebook.jni.HybridData;
import p000X.C1EN;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class ZeroNativeDataBuilder {
    public HybridData mHybridData;
    public String mFullEligibilityHash = "";
    public int mFeaturesVector = -1;
    public int mWhitelistVector = -1;
    public int mRuleVector = -1;
    public C1EN mFlatBufferBuilder = new C1EN(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);

    static {
        C20050pB.loadLibrary("rewritenativeinterceptor");
    }

    public static native HybridData initHybrid(byte[] bArr, String str);

    public void buildNative() {
        if (this.mFeaturesVector == -1) {
            this.mFlatBufferBuilder.A0D(4, 0, 4);
            this.mFeaturesVector = this.mFlatBufferBuilder.A03();
        }
        if (this.mWhitelistVector == -1) {
            this.mFlatBufferBuilder.A0D(4, 0, 4);
            this.mWhitelistVector = this.mFlatBufferBuilder.A03();
        }
        int iA03 = this.mRuleVector;
        if (iA03 == -1) {
            this.mFlatBufferBuilder.A0D(4, 0, 4);
            iA03 = this.mFlatBufferBuilder.A03();
            this.mRuleVector = iA03;
        }
        C1EN c1en = this.mFlatBufferBuilder;
        int i = this.mFeaturesVector;
        int i2 = this.mWhitelistVector;
        c1en.A08(3);
        c1en.A0A(2, iA03);
        c1en.A0A(1, i2);
        c1en.A0A(0, i);
        this.mFlatBufferBuilder.A07(c1en.A02());
        C1EN c1en2 = this.mFlatBufferBuilder;
        int i3 = c1en2.A03;
        byte[] bArr = new byte[c1en2.A06.capacity() - c1en2.A03];
        c1en2.A06.position(i3);
        c1en2.A06.get(bArr);
        this.mHybridData = initHybrid(bArr, this.mFullEligibilityHash);
    }
}
