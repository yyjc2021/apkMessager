package com.google.android.gms.net;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;
import org.chromium.net.ExperimentalCronetEngine;
import org.chromium.net.ICronetEngineBuilder;
import p000X.AbstractC93744aC;
import p000X.C18N;
import p000X.C1ZW;
import p000X.C46470M7i;
import p000X.C48737NPs;
import p000X.MMB;
import p000X.NKU;

/* loaded from: classes9.dex */
public class PlayServicesCronetProvider extends CronetProvider {
    public PlayServicesCronetProvider(Context context) {
        super(context);
    }

    @Override // org.chromium.net.CronetProvider
    public CronetEngine.Builder createBuilder() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        C48737NPs c48737NPs;
        try {
            NKU.A00(this.mContext);
            try {
                synchronized (NKU.A02) {
                    c48737NPs = NKU.A01;
                }
                C1ZW.A02(c48737NPs);
                ClassLoader classLoader = c48737NPs.A00.getClassLoader();
                C1ZW.A02(classLoader);
                classLoader.loadClass("org.chromium.net.impl.NativeCronetEngineBuilderImpl").asSubclass(ICronetEngineBuilder.class).getConstructor(Context.class).newInstance(this.mContext);
                return new ExperimentalCronetEngine.Builder((ICronetEngineBuilder) null);
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                throw C18N.A0r("Unable to construct the implementation of the Cronet Engine Builder: org.chromium.net.impl.NativeCronetEngineBuilderImpl", e);
            }
        } catch (C46470M7i e2) {
            throw new IllegalStateException("Google Play Services Cronet provider is not enabled. Call com.google.android.gms.net.CronetProviderInstaller.installIfNeeded(Context) to enable it.", e2);
        } catch (MMB e3) {
            throw new IllegalStateException("Google Play Services Cronet provider is unavailable on this device.", e3);
        }
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof PlayServicesCronetProvider) && this.mContext.equals(((CronetProvider) obj).mContext));
    }

    @Override // org.chromium.net.CronetProvider
    public String getName() {
        return "Google-Play-Services-Cronet-Provider";
    }

    @Override // org.chromium.net.CronetProvider
    public String getVersion() {
        String str;
        try {
            NKU.A00(this.mContext);
        } catch (C46470M7i | MMB unused) {
        }
        synchronized (NKU.A02) {
            str = NKU.A00;
        }
        return str;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(PlayServicesCronetProvider.class, this.mContext);
    }

    @Override // org.chromium.net.CronetProvider
    public boolean isEnabled() {
        C48737NPs c48737NPs;
        try {
            NKU.A00(this.mContext);
        } catch (C46470M7i | MMB unused) {
        }
        synchronized (NKU.A02) {
            c48737NPs = NKU.A01;
        }
        return c48737NPs != null;
    }
}
