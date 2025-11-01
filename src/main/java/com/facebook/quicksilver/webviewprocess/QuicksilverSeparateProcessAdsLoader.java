package com.facebook.quicksilver.webviewprocess;

import android.content.Context;
import java.io.IOException;
import p000X.AnonymousClass000;
import p000X.AnonymousClass025;
import p000X.AnonymousClass026;
import p000X.C02I;
import p000X.C18960nH;

/* loaded from: classes5.dex */
public final class QuicksilverSeparateProcessAdsLoader {
    public static boolean A00;

    public static final void A00(Context context) {
        if (A00) {
            return;
        }
        try {
            C02I.A05.A00(context, AnonymousClass026.A00(context), AnonymousClass025.A01.A00(context)).A03(AnonymousClass000.A00(72));
            A00 = true;
        } catch (IOException e) {
            C18960nH.A0Q("QuicksilverSeparateProcessAdsLoader", e, "Got IOException while loading instantgamesads voltron package from IG separate process");
        }
    }

    public static final boolean A01() {
        return A00;
    }
}
