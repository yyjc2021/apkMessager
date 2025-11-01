package com.facebook.p014gk.sessionless;

import android.content.Context;
import com.facebook.p014gk.store.GatekeeperWriter;
import p000X.AbstractC272018e;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class GkSessionlessModule {

    /* loaded from: classes9.dex */
    public final class GkSessionlessModuleSelendroidInjector {
        public final Context A00;

        public GkSessionlessModuleSelendroidInjector(Context context) {
            C24750yX.A0G(context, 1);
            this.A00 = context;
        }

        public final GatekeeperWriter getGatekeeperWriter() {
            return (GatekeeperWriter) AbstractC272018e.A05(69102);
        }
    }
}
