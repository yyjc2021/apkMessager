package p000X;

import android.net.Uri;
import java.util.HashMap;

/* renamed from: X.KcG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43286KcG extends HashMap<String, String> {
    public final /* synthetic */ C41761Jn6 this$0;
    public final /* synthetic */ String val$action;
    public final /* synthetic */ Uri val$staticMapUrl;

    public C43286KcG(Uri uri, C41761Jn6 c41761Jn6, String str) {
        this.this$0 = c41761Jn6;
        this.val$action = str;
        this.val$staticMapUrl = uri;
        put("action", str);
        put("map_uri", uri.toString());
    }
}
