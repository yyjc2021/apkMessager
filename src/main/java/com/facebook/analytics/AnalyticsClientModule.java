package com.facebook.analytics;

import android.content.Context;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18t;
import p000X.C272118f;
import p000X.C35271fg;
import p000X.C62512sL;

/* loaded from: classes2.dex */
public abstract class AnalyticsClientModule {
    public static final C18t A00 = new C18t(C0RG.A0j, new C62512sL(0));

    public class AnalyticsClientModuleSelendroidInjector {
        public final Context A00;

        public AnalyticsClientModuleSelendroidInjector(Context context) {
            this.A00 = context;
        }

        public C35271fg getAnalyticsLogger() {
            return (C35271fg) C272118f.A01(16519);
        }
    }

    public AnalyticsClientModule() {
        throw C0RU.createAndThrow();
    }
}
