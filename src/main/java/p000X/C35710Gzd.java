package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.search.lists.model.SearchViewerThreadModel;

/* renamed from: X.Gzd */
/* loaded from: classes7.dex */
public final class C35710Gzd implements InterfaceC16100gU {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ SearchViewerThreadModel A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C35710Gzd(ThreadKey threadKey, SearchViewerThreadModel searchViewerThreadModel, String str, String str2, String str3, String str4) {
        this.A04 = str;
        this.A03 = str2;
        this.A02 = str3;
        this.A05 = str4;
        this.A00 = threadKey;
        this.A01 = searchViewerThreadModel;
    }

    @Override // p000X.InterfaceC16100gU
    public Intent DJr(Context context, Uri uri) {
        C24750yX.A0I(uri, context);
        Intent intentA0C = AbstractC93734aB.A0C();
        intentA0C.setPackage(context.getPackageName());
        intentA0C.setData(uri);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("search_query", this.A04);
        bundleA0G.putString(AbstractC93724aA.A00(77), this.A03);
        bundleA0G.putString("message_search_entry_type", this.A02);
        bundleA0G.putString("session_id", this.A05);
        ECF.A1K(bundleA0G, this.A00);
        bundleA0G.putParcelable("search_viewer_thread_model", this.A01);
        bundleA0G.putString("message_id", null);
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (classLoaderA0Q != null) {
            bundleA0G.setClassLoader(classLoaderA0Q);
        }
        intentA0C.putExtras(bundleA0G);
        return intentA0C;
    }
}
