package com.facebook.analytics.mobileconfigreliability;

import com.facebook.analytics.mobileconfigreliability.MobileConfigSampledAccessListenerImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.smartcapture.logging.CardDataLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC27721At;
import p000X.AbstractC32601aJ;
import p000X.C0M4;
import p000X.C1NF;
import p000X.C1OD;
import p000X.C271818c;
import p000X.C62112rg;
import p000X.InterfaceC12540aG;

/* loaded from: classes2.dex */
public final class MobileConfigSampledAccessListenerImpl {
    public volatile boolean A04;
    public final C0M4 A03 = new C271818c(16518);
    public final ArrayList A02 = new ArrayList();
    public AtomicReference A00 = new AtomicReference("");
    public final Object A01 = new Object();

    public static void A00(MobileConfigSampledAccessListenerImpl mobileConfigSampledAccessListenerImpl, String str, String str2, String str3, long j, boolean z) {
        int i;
        int[] iArr;
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) mobileConfigSampledAccessListenerImpl.A03.get()), C1OD.A04, "mobile_config_sampled_access");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A6X("internal_sampling_rate", Long.valueOf(CardDataLogger.RECORD_ID));
            c62112rgA00.A5N("is_default_fallback", Boolean.valueOf(z));
            c62112rgA00.A7f("param_specifier", Long.toString(j));
            c62112rgA00.A7f("status", str);
            c62112rgA00.A7f("start_type", str2);
            c62112rgA00.A7f("client_value", str3);
            c62112rgA00.A5N("is_using_translation_table", true);
            int i2 = (int) ((j >>> 54) & 63);
            int i3 = (int) ((j >>> 32) & QplEventsProvider.ACTION_ID_MASK);
            if (i2 < 3) {
                i2 = 1;
            }
            try {
                try {
                    iArr = AbstractC27721At.A00[i2];
                } catch (IndexOutOfBoundsException unused) {
                    iArr = new int[0];
                }
                i = iArr[i3];
            } catch (IndexOutOfBoundsException unused2) {
                i = -1;
            }
            c62112rgA00.A6X(FalcoACSProvider.CONFIG_ID, Long.valueOf(i));
            c62112rgA00.A6X("param_id", Long.valueOf(AbstractC32601aJ.A00(j)));
            c62112rgA00.A7f("markers", (String) mobileConfigSampledAccessListenerImpl.A00.get());
            c62112rgA00.Beo();
        }
    }

    public void A01(Integer num) {
        int i;
        synchronized (this.A01) {
            AtomicReference atomicReference = this.A00;
            Object obj = atomicReference.get();
            switch (num.intValue()) {
                case 0:
                    i = 1;
                    break;
                case 1:
                    i = 2;
                    break;
                case 2:
                    i = 3;
                    break;
                case 3:
                    i = 4;
                    break;
                case 4:
                    i = 5;
                    break;
                case 5:
                    i = 6;
                    break;
                case 6:
                    i = 7;
                    break;
                case 7:
                    i = 8;
                    break;
                case 8:
                    i = 9;
                    break;
                default:
                    i = 10;
                    break;
            }
            atomicReference.set(StringFormatUtil.formatStrLocaleSafe("%s%d,", obj, Integer.valueOf(i)));
        }
    }

    @NeverInline
    public void A02(final String str, final long j, final String str2, final String str3, final boolean z) {
        if (this.A04) {
            A00(this, str, str2, str3, j, z);
            return;
        }
        synchronized (this.A01) {
            this.A02.add(new Runnable() { // from class: X.3pL
                public static final String __redex_internal_original_name = "MobileConfigSampledAccessListenerImpl$1";

                @Override // java.lang.Runnable
                public void run() {
                    MobileConfigSampledAccessListenerImpl.A00(this.A01, str, str2, str3, j, z);
                }
            });
        }
    }
}
