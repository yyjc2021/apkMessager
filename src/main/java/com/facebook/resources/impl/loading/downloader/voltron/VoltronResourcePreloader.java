package com.facebook.resources.impl.loading.downloader.voltron;

import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;
import p000X.C0M4;
import p000X.C1D3;
import p000X.C271818c;
import p000X.C273518x;
import p000X.C55132dK;

/* loaded from: classes4.dex */
public final class VoltronResourcePreloader {
    public final C0M4 A01 = new C271818c(16469);
    public final C0M4 A00 = new C271818c(16810);
    public final C0M4 A02 = C273518x.A00(131091);

    @NeverInline
    public VoltronResourcePreloader() {
    }

    public boolean A00() {
        Locale localeA03 = ((C1D3) this.A01.get()).A03();
        if (localeA03.equals(Locale.ENGLISH)) {
            return false;
        }
        return ((C55132dK) this.A00.get()).A01(localeA03);
    }
}
