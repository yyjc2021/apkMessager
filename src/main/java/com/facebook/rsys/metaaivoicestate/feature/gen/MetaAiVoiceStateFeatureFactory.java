package com.facebook.rsys.metaaivoicestate.feature.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.base.gen.FeatureHolder;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiMediaStatsProxy;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiWearableAppEventsProxy;
import p000X.AbstractC165647oU;
import p000X.AbstractC198919ac;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public abstract class MetaAiVoiceStateFeatureFactory {

    public final class CProxy extends MetaAiVoiceStateFeatureFactory {
        static {
            if (AbstractC198919ac.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (AbstractC165647oU.A1L()) {
                C20050pB.loadLibrary("rsysfeaturemetaaivoicestatejniStaging");
            } else {
                C20050pB.loadLibrary("rsysfeaturemetaaivoicestatejniLatest");
            }
            AbstractC198919ac.A00 = true;
        }

        public static native FeatureHolder create(MetaAiVoiceStateProxy metaAiVoiceStateProxy, MetaAiMediaStatsProxy metaAiMediaStatsProxy, MetaAiWearableAppEventsProxy metaAiWearableAppEventsProxy, String str);

        public static native MetaAiVoiceStateFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
