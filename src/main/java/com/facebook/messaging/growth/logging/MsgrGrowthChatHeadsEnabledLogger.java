package com.facebook.messaging.growth.logging;

import android.content.Context;
import com.facebook.inject.FbInjector;
import p000X.AbstractC18840mw;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.C02P;
import p000X.C0M4;
import p000X.C1NF;
import p000X.C1OD;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C45U;
import p000X.C62112rg;
import p000X.InterfaceC76673fl;
import p000X.L77;

/* loaded from: classes4.dex */
public final class MsgrGrowthChatHeadsEnabledLogger {
    public InterfaceC76673fl A00;
    public final Context A01;
    public final C02P A02;
    public final C0M4 A03 = new C271818c(16709);
    public final C0M4 A04;

    public MsgrGrowthChatHeadsEnabledLogger(C45U c45u) {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A02 = (C02P) C272118f.A01(131141);
        this.A04 = new C271818c(65777);
        this.A00 = c45u.BBz();
    }

    public static void A00(MsgrGrowthChatHeadsEnabledLogger msgrGrowthChatHeadsEnabledLogger, String str) {
        String installerPackageName;
        if (msgrGrowthChatHeadsEnabledLogger.A02 == C02P.A0Q) {
            C0M4 c0m4 = msgrGrowthChatHeadsEnabledLogger.A03;
            if (((AbstractC18840mw) c0m4.get()).A01("com.facebook.katana", 0) != null) {
                C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "msgr_growth_chat_heads_enabled");
                if (c62112rgA00.isSampled()) {
                    Boolean bool = (Boolean) AbstractC272018e.A09(msgrGrowthChatHeadsEnabledLogger.A00, 98399);
                    boolean zA0B = ((L77) msgrGrowthChatHeadsEnabledLogger.A04.get()).A0B();
                    AbstractC18840mw abstractC18840mw = (AbstractC18840mw) c0m4.get();
                    try {
                        installerPackageName = abstractC18840mw.A01.getInstallerPackageName(msgrGrowthChatHeadsEnabledLogger.A01.getPackageName());
                    } catch (IllegalArgumentException unused) {
                        installerPackageName = null;
                    }
                    c62112rgA00.A7f("trigger", str);
                    c62112rgA00.A5N("chat_heads_enabled", bool);
                    c62112rgA00.A5N("can_draw_overlays", Boolean.valueOf(zA0B));
                    c62112rgA00.A7f("installer_name", installerPackageName);
                    c62112rgA00.Beo();
                }
            }
        }
    }

    public void A01() {
        A00(this, "content_provider");
    }
}
