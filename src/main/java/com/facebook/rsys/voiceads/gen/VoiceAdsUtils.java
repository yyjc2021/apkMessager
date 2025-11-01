package com.facebook.rsys.voiceads.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.outgoingcallconfig.gen.StateSyncMessage;
import p000X.AbstractC53304QBj;

/* loaded from: classes10.dex */
public abstract class VoiceAdsUtils {

    public final class CProxy extends VoiceAdsUtils {
        static {
            AbstractC53304QBj.A00();
        }

        public static native VoiceAdsUtils createFromMcfType(McfReference mcfReference);

        public static native StateSyncMessage createInitialStateSyncMessage(AdContext adContext, String str, String str2);

        public static native long nativeGetMcfTypeId();
    }
}
