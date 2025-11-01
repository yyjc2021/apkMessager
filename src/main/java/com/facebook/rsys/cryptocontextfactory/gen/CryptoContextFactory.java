package com.facebook.rsys.cryptocontextfactory.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.crypto.gen.CryptoContextHolder;
import p000X.AbstractC177268Rw;
import p000X.C20050pB;
import p000X.C8RY;

/* loaded from: classes5.dex */
public abstract class CryptoContextFactory {

    public final class CProxy extends CryptoContextFactory {
        static {
            if (AbstractC177268Rw.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (C8RY.A00().A01()) {
                C20050pB.loadLibrary("rsyscryptocontextfactoryjniStaging");
            } else {
                C20050pB.loadLibrary("rsyscryptocontextfactoryjniLatest");
            }
            AbstractC177268Rw.A00 = true;
        }

        public static native CryptoContextHolder createContextHolder(long j, Mailbox mailbox);

        public static native CryptoContextHolder createContextHolderWithAccountSession(long j, AccountSession accountSession);

        public static native CryptoContextFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
