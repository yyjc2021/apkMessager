package com.facebook.papaya.p085fb.client.executor.analytics.genericwithdataloading;

import android.content.Context;
import android.os.Bundle;
import com.facebook.papaya.client.executor.IExecutorFactory;
import com.facebook.papaya.store.Manager;
import com.facebook.papaya.store.PapayaStore;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC10760Rg;
import p000X.C18O;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.QVH;

/* loaded from: classes10.dex */
public final class GenericAnalyticsExecutorFactoryWithDataloading extends IExecutorFactory {
    public GenericAnalyticsExecutorFactoryWithDataloading(Context context, Bundle bundle) {
        String str;
        Map map;
        PapayaStore papayaStore;
        C24750yX.A0G(bundle, 2);
        C20050pB.loadLibrary("papaya-fb-fa-generic-executor-dataloading");
        C20050pB.loadLibrary("torch-code-gen", 16);
        boolean z = bundle.getBoolean("reuse_data", false);
        boolean z2 = bundle.getBoolean("use_pre_registered_store", false);
        ImmutableMap immutableMap = null;
        if (bundle.getBoolean("encryption_enabled")) {
            QVH.A00();
            immutableMap = QVH.A00;
            QVH.A00();
            str = QVH.A01;
        } else {
            str = null;
        }
        String string = bundle.getString("data_namespace", "default");
        if (z2) {
            String string2 = bundle.getString("data_directory_file_path", "");
            C24750yX.A0F(string2);
            Preconditions.checkArgument(C18O.A1T(string2.length()));
            long j = bundle.getLong("maximum_size_on_disk", 0L);
            Preconditions.checkArgument(j >= 0);
            String strA0m = AbstractC10760Rg.A0m(string2, string, ".db", '/');
            synchronized (Manager.class) {
                map = Manager.sStores;
                papayaStore = (PapayaStore) map.get(strA0m);
            }
            if (papayaStore == null) {
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                Long lValueOf = Long.valueOf(j);
                synchronized (Manager.class) {
                    if (!map.containsKey(strA0m)) {
                        map.put(strA0m, Manager.nativeRegisterStore(strA0m, scheduledExecutorServiceNewSingleThreadScheduledExecutor, immutableMap, str, lValueOf));
                    }
                    Preconditions.checkNotNull((PapayaStore) map.get(strA0m));
                }
            }
        }
        C24750yX.A0F(string);
        initHybrid(new GenericAnalyticsDatasetFactory(z, immutableMap, str, string, z2));
    }

    private final native void initHybrid(GenericAnalyticsDatasetFactory genericAnalyticsDatasetFactory);
}
