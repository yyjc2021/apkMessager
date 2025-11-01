package com.facebook.papaya.p085fb.client.transport.batch;

import android.content.Context;
import android.os.Bundle;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.papaya.client.transport.batch.ITransport;
import com.facebook.tigon.iface.TigonServiceHolder;
import java.io.IOException;
import p000X.AbstractC118225hH;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C47292Mff;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FBTransport extends ITransport {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(FBTransport.class, "tigonServiceHolder", "getTigonServiceHolder()Lcom/facebook/tigon/nativeservice/NativeTigonServiceHolder;"), new C072509z(FBTransport.class, "fbSharedPreferences", "getFbSharedPreferences()Lcom/facebook/prefs/shared/FbSharedPreferences;")};
    public static final C47292Mff Companion = new C47292Mff();
    public final C0M4 executor;
    public final C273418w fbSharedPreferences$delegate;
    public final C273418w tigonServiceHolder$delegate;

    public FBTransport(Context context, Bundle bundle) throws IOException {
        C18P.A1I(context, bundle);
        this.context = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.tigonServiceHolder$delegate = C273518x.A00(49160);
        this.fbSharedPreferences$delegate = C18N.A0L();
        C20050pB.loadLibrary("papaya-fb-transport-batch");
        if (!bundle.containsKey("access_token")) {
            throw C18N.A0k();
        }
        C273418w c273418wA00 = C273318u.A00(16417);
        this.executor = c273418wA00;
        TigonServiceHolder tigonServiceHolder = (TigonServiceHolder) C273418w.A0D(this.tigonServiceHolder$delegate);
        AndroidAsyncExecutorFactory androidAsyncExecutorFactory = AndroidAsyncExecutorFactory.$redex_init_class;
        AndroidAsyncExecutorFactory androidAsyncExecutorFactory2 = new AndroidAsyncExecutorFactory(AbstractC93754aD.A0z(c273418wA00));
        String strA0e = AbstractC44811L6q.A0e(context.getFilesDir());
        String string = bundle.getString("access_token");
        String strBGH = C273418w.A0B(this.fbSharedPreferences$delegate).BGH(new C28051Cd(AbstractC93724aA.A00(1164)));
        initHybrid(tigonServiceHolder, androidAsyncExecutorFactory2, strA0e, string, strBGH == null ? "PROD" : strBGH, AbstractC44810L6p.A0i(bundle, "base_url_override", ""), bundle.getInt("acs_config", AbstractC118225hH.A00(C0RG.A00)), AbstractC44810L6p.A0i(bundle, AbstractC93724aA.A00(926), ""));
    }

    private final native void initHybrid(TigonServiceHolder tigonServiceHolder, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, String str, String str2, String str3, String str4, int i, String str5);
}
