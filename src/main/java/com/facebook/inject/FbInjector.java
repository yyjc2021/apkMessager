package com.facebook.inject;

import android.app.Application;
import android.content.Context;
import com.facebook.inject.FbInjector;
import p000X.AnonymousClass001;
import p000X.AnonymousClass468;
import p000X.C0M4;
import p000X.C18U;
import p000X.C18W;
import p000X.C45U;

/* loaded from: classes.dex */
public abstract class FbInjector implements C45U {
    public static final C18U A00 = new C0M4() { // from class: X.18U
        @Override // p000X.C0M4, p000X.InterfaceC12750aj
        public /* bridge */ /* synthetic */ Object get() {
            return FbInjector.A02;
        }
    };
    public static final C18W A01 = new C18W(A01());
    public static volatile Context A02;

    public static Context A00() {
        if (A02 == null) {
            int i = 0;
            while (A02 == null) {
                try {
                    Thread.sleep(1L);
                    i++;
                    if (i >= 5 && A02 == null) {
                        throw AnonymousClass001.A0P("Application is Null, was FbInjector.setApplication() called?");
                    }
                } catch (InterruptedException e) {
                    throw AnonymousClass001.A0U(e);
                }
            }
        }
        return A02;
    }

    public static AnonymousClass468 A01() {
        return new AnonymousClass468() { // from class: X.18V
            @Override // p000X.AnonymousClass468
            public /* bridge */ /* synthetic */ Object Bdr(Object obj) {
                Context context = (Context) obj;
                if (FbInjector.A02 == null) {
                    FbInjector.A02 = context.getApplicationContext();
                    if (FbInjector.A02 == null) {
                        throw AnonymousClass001.A0P("An application must be set on the injector ```FbInjector.setApplication(app)``` before you can start performing injections");
                    }
                }
                return new C271718a(context, new C18X(FbInjector.A02));
            }
        };
    }

    public static FbInjector get(Context context) {
        return (FbInjector) A01.A00(context);
    }

    public static void setApplication(Application application) {
        if (application == null) {
            throw AnonymousClass001.A0P("SetApplication called with a null application");
        }
        A02 = application;
    }
}
