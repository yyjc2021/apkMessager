package com.facebook.content;

import android.content.Context;
import p000X.C0RU;
import p000X.C272118f;

/* loaded from: classes7.dex */
public abstract class ContentModule {

    public class ContentModuleSelendroidInjector {
        public final Context A00;

        public ContentModuleSelendroidInjector(Context context) {
            this.A00 = context;
        }

        public SecureContextHelper getSecureContextHelper() {
            return (SecureContextHelper) C272118f.A01(100653);
        }
    }

    public ContentModule() {
        throw C0RU.createAndThrow();
    }
}
