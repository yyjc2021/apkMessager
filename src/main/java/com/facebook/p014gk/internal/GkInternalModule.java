package com.facebook.p014gk.internal;

import android.content.Context;
import p000X.C0RU;
import p000X.C272118f;

/* loaded from: classes7.dex */
public abstract class GkInternalModule {

    public class GkInternalModuleSelendroidInjector {
        public final Context A00;

        public GkInternalModuleSelendroidInjector(Context context) {
            this.A00 = context;
        }

        public GkSessionlessFetcher getGkSessionlessFetcher() {
            return (GkSessionlessFetcher) C272118f.A01(100044);
        }
    }

    public GkInternalModule() {
        throw C0RU.createAndThrow();
    }
}
