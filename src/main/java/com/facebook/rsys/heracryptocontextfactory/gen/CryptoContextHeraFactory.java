package com.facebook.rsys.heracryptocontextfactory.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.crypto.gen.CryptoContextHolder;
import p000X.AbstractC58283T7u;

/* loaded from: classes11.dex */
public abstract class CryptoContextHeraFactory {

    public final class CProxy extends CryptoContextHeraFactory {
        static {
            AbstractC58283T7u.A00();
        }

        public static native CryptoContextHolder createContextHolder(long j, IdentityStoreProxyCallbacks identityStoreProxyCallbacks);

        public static native CryptoContextHeraFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
