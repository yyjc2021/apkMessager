package com.facebook.papaya.client.engine.impl;

import android.content.Context;
import android.os.Bundle;
import com.facebook.papaya.client.engine.IEngineFactory;
import com.facebook.papaya.client.executor.IExecutorFactory;
import com.facebook.papaya.client.model_loader.IModelLoader;
import com.facebook.papaya.client.transport.ITransport;
import com.facebook.papaya.client.type.PapayaRestrictions;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C18Q;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public final class EngineFactory extends IEngineFactory {
    public EngineFactory(Context context, Map map, Bundle bundle, Map map2, List list, ITransport iTransport, IModelLoader iModelLoader) {
        C18Q.A0J(1, context, map, bundle, map2);
        AbstractC93754aD.A1M(list, iTransport);
        C20050pB.loadLibrary("papaya-engine");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(map2);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            mapA0w.put(entryA13.getKey(), ((PapayaRestrictions) entryA13.getValue()).A00());
        }
        ImmutableMap.Builder builderA0O = C18O.A0O();
        Iterator itA122 = AnonymousClass001.A12(map);
        while (itA122.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA122);
            String strA0j = AnonymousClass001.A0j(entryA132);
            try {
                builderA0O.put(strA0j, (IExecutorFactory) ((Class) entryA132.getValue()).getConstructor(Context.class, Bundle.class).newInstance(context, bundle.getBundle(strA0j)));
            } catch (Exception e) {
                C18960nH.A0Q("PapayaEngineFactory", e, "Failed to instantiate ExecutorFactory implementation");
            }
        }
        initHybrid(iTransport, AbstractC93744aC.A0R(builderA0O), mapA0w, iModelLoader);
    }

    private final native void initHybrid(ITransport iTransport, Map map, Map map2, IModelLoader iModelLoader);
}
