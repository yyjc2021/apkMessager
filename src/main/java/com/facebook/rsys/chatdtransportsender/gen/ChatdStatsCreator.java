package com.facebook.rsys.chatdtransportsender.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.AccountSession;
import p000X.C8R1;

/* loaded from: classes5.dex */
public abstract class ChatdStatsCreator {

    public final class CProxy extends ChatdStatsCreator {
        static {
            C8R1.A00();
        }

        public static native ChatdStats create(AccountSession accountSession);

        public static native ChatdStatsCreator createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
