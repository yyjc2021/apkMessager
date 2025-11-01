package com.facebook.zero.common;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes2.dex */
public class ZeroTrafficEnforcementConfigSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new ZeroTrafficEnforcementConfigSerializer(), ZeroTrafficEnforcementConfig.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        ZeroTrafficEnforcementConfig zeroTrafficEnforcementConfig = (ZeroTrafficEnforcementConfig) obj;
        if (zeroTrafficEnforcementConfig == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "subnets_whitelist", zeroTrafficEnforcementConfig.mSubnetsWhiteList);
        double d = zeroTrafficEnforcementConfig.mPassRate;
        c4mk.A16("pass_rate");
        c4mk.A0o(d);
        boolean z = zeroTrafficEnforcementConfig.mTorqueEnabled;
        c4mk.A16("torque_enabled");
        c4mk.A1D(z);
        c4mk.A0j();
    }
}
