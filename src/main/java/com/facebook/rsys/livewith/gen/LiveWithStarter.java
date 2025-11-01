package com.facebook.rsys.livewith.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient;
import com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback;
import java.util.ArrayList;
import p000X.AbstractC58285T7w;

/* loaded from: classes5.dex */
public abstract class LiveWithStarter {

    public final class CProxy extends LiveWithStarter {
        static {
            AbstractC58285T7w.A00();
        }

        public static native LiveWithStarter createFromMcfType(McfReference mcfReference);

        public static native void liveSwap(CallManagerCallClient callManagerCallClient, String str, String str2, CallContext callContext, boolean z, int i, int i2, InitCallCallback initCallCallback, FeatureHolder featureHolder, ArrayList arrayList);

        public static native long nativeGetMcfTypeId();
    }
}
