package com.facebook.rsys.groupexpansion.msys.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.groupexpansion.gen.GroupExpansionProxy;
import p000X.C20050pB;
import p000X.C8PG;
import p000X.C8RY;

/* loaded from: classes5.dex */
public abstract class GroupExpansionMsysProxy {

    public final class CProxy extends GroupExpansionMsysProxy {
        static {
            if (C8PG.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (C8RY.A00().A01()) {
                C20050pB.loadLibrary("rsysgroupexpansionmsysjniStaging");
            } else {
                C20050pB.loadLibrary("rsysgroupexpansionmsysjniLatest");
            }
            C8PG.A00 = true;
        }

        public static native GroupExpansionProxy create(Mailbox mailbox);

        public static native GroupExpansionMsysProxy createFromMcfType(McfReference mcfReference);

        public static native GroupExpansionProxy createWithAccountSession(AccountSession accountSession);

        public static native long nativeGetMcfTypeId();
    }
}
