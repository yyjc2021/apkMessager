package com.facebook.papaya.p085fb.client.transport;

import android.content.Context;
import android.os.Bundle;
import android.preference.PreferenceManager;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.papaya.client.transport.ITransport;
import com.facebook.tigon.iface.TigonServiceHolder;
import p000X.AbstractC118225hH;
import p000X.AbstractC93754aD;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C118235hJ;
import p000X.C18N;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes4.dex */
public final class FBTransport extends ITransport {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(FBTransport.class, "tigonServiceHolder", "getTigonServiceHolder()Lcom/facebook/tigon/nativeservice/NativeTigonServiceHolder;")};
    public static final C118235hJ Companion = new C118235hJ();
    public final C0M4 executor;
    public final C273418w tigonServiceHolder$delegate;

    public FBTransport(Context context, Bundle bundle) {
        C18P.A1I(context, bundle);
        this.tigonServiceHolder$delegate = C273518x.A00(49160);
        C20050pB.loadLibrary("papaya-fb-transport");
        if (!bundle.containsKey("access_token")) {
            throw C18N.A0k();
        }
        C273418w c273418wA00 = C273318u.A00(16417);
        this.executor = c273418wA00;
        TigonServiceHolder tigonServiceHolder = (TigonServiceHolder) C273418w.A0D(this.tigonServiceHolder$delegate);
        AndroidAsyncExecutorFactory androidAsyncExecutorFactory = AndroidAsyncExecutorFactory.$redex_init_class;
        AndroidAsyncExecutorFactory androidAsyncExecutorFactory2 = new AndroidAsyncExecutorFactory(AbstractC93754aD.A0z(c273418wA00));
        String absolutePath = context.getFilesDir().getAbsolutePath();
        C24750yX.A0C(absolutePath);
        String string = bundle.getString("access_token");
        String string2 = PreferenceManager.getDefaultSharedPreferences(context).getString("fbtransport_tier", "PROD");
        String string3 = bundle.getString("base_url_override", "");
        C24750yX.A0C(string3);
        int i = bundle.getInt("acs_config", AbstractC118225hH.A00(C0RG.A00));
        String string4 = bundle.getString("acs_access_token", "");
        C24750yX.A0C(string4);
        initHybrid(tigonServiceHolder, androidAsyncExecutorFactory2, absolutePath, string, string2, string3, i, string4);
    }

    private final native void initHybrid(TigonServiceHolder tigonServiceHolder, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, String str, String str2, String str3, String str4, int i, String str5);
}
