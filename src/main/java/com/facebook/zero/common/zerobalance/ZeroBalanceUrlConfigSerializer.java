package com.facebook.zero.common.zerobalance;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes11.dex */
public class ZeroBalanceUrlConfigSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new ZeroBalanceUrlConfigSerializer(), ZeroBalanceUrlConfig.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        ZeroBalanceUrlConfig zeroBalanceUrlConfig = (ZeroBalanceUrlConfig) obj;
        if (zeroBalanceUrlConfig == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "timeout_free_url", zeroBalanceUrlConfig.mTimeoutFreeUrl);
        AbstractC39481nm.A0E(c4mk, "redirect_free_url", zeroBalanceUrlConfig.mRedirectedFreeUrl);
        AbstractC39481nm.A0E(c4mk, "timeout_paid_url", zeroBalanceUrlConfig.mTimeoutPaidUrl);
        AbstractC39481nm.A0E(c4mk, "redirect_paid_url", zeroBalanceUrlConfig.mRedirectedPaidUrl);
        AbstractC39481nm.A0E(c4mk, "timeout_external_url", zeroBalanceUrlConfig.mTimeoutExternalUrl);
        AbstractC39481nm.A0E(c4mk, "redirect_external_url", zeroBalanceUrlConfig.mRedirectedExternalUrl);
        int i = zeroBalanceUrlConfig.mPingTimeoutSeconds;
        c4mk.A16("ping_timeout_seconds");
        c4mk.A0q(i);
        int i2 = zeroBalanceUrlConfig.mTimeoutTotalFreePingsRetries;
        c4mk.A16("timeout_total_free_pings_retries");
        c4mk.A0q(i2);
        int i3 = zeroBalanceUrlConfig.mTimeoutTotalPaidPingsRetries;
        c4mk.A16("timeout_total_paid_pings_retries");
        c4mk.A0q(i3);
        int i4 = zeroBalanceUrlConfig.mTimeoutTotalExternalPingsRetries;
        c4mk.A16("timeout_total_external_pings_retries");
        c4mk.A0q(i4);
        int i5 = zeroBalanceUrlConfig.mRedirectTotalPingRetries;
        c4mk.A16("redirect_total_ping_retries");
        c4mk.A0q(i5);
        int i6 = zeroBalanceUrlConfig.mZbDisableInterval;
        c4mk.A16("zb_disable_interval");
        c4mk.A0q(i6);
        c4mk.A0j();
    }
}
