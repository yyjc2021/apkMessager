package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.F4r */
/* loaded from: classes7.dex */
public final class C32192F4r extends GSH implements CallerContextable {
    public static final String __redex_internal_original_name = "StartCallRequestHandler";
    public final C273418w A00 = C273518x.A00(16399);

    public static final SettableFuture A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C32192F4r c32192F4r, ImmutableList immutableList, String str, String str2, boolean z) {
        SettableFuture settableFutureA0f = C18N.A0f();
        if (threadKey.A11()) {
            ListenableFuture listenableFutureA00 = ((G6t) AbstractC272018e.A05(81977)).A00(fbUserSession, threadKey);
            C273418w.A0J(c32192F4r.A00, new C35952H8q(context, fbUserSession, AbstractC29061Hl.A02(fbUserSession, 66124), threadKey, immutableList, settableFutureA0f, str, str2, 2, z), listenableFutureA00);
            return settableFutureA0f;
        }
        AnonymousClass463 anonymousClass463 = (AnonymousClass463) AbstractC29061Hl.A06(fbUserSession, 66124);
        C1920293f c1920293f = new C1920293f(threadKey, immutableList, AbstractC93744aC.A0n(threadKey), "stella_call", null, "stella", str, str2, z, false, false);
        GSJ.A01(str).A04();
        settableFutureA0f.setFuture(anonymousClass463.A0F(context, fbUserSession, c1920293f));
        return settableFutureA0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00a3  */
    @Override // p000X.GSH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) throws JSONException {
        String str;
        FN3 fn3;
        ListenableFuture listenableFutureA09;
        C24750yX.A0G(context, 0);
        C18P.A1J(c32759Fb1, fbUserSession);
        if (jSONObject == null) {
            ListenableFuture listenableFutureA01 = GSH.A01();
            C24750yX.A0C(listenableFutureA01);
            return listenableFutureA01;
        }
        String str2 = c32759Fb1.A03;
        GSJ gsjA00 = GSJ.A00(context, FKA.A01, str2, c32759Fb1.A01, 60L);
        gsjA00.A05();
        JSONArray jSONArray = jSONObject.getJSONArray("recipient_id");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArray.getString(i);
            C24750yX.A0C(string);
            arrayListA0t.add(string);
        }
        boolean z = jSONObject.getBoolean("is_group_thread");
        boolean z2 = jSONObject.getBoolean("is_e2ee");
        boolean zOptBoolean = AbstractC95784e6.A00(context) ? jSONObject.optBoolean("is_video_call", false) : false;
        C24750yX.A0B(str2);
        WarpLog.Companion companion = WarpLog.Companion;
        companion.m478d("WARP.PermissionHelper", "Checking audio permission...");
        if (AbstractC08530Ft.A00(context, AnonymousClass000.A00(17)) == 0) {
            if (zOptBoolean) {
                companion.m478d("WARP.PermissionHelper", "Checking camera permission...");
                if (AbstractC08530Ft.A00(context, "android.permission.CAMERA") != 0) {
                    C18960nH.A0E(__redex_internal_original_name, "Camera permission not granted");
                    fn3 = FN3.A0J;
                } else if (!((C8BY) C1C7.A05(fbUserSession, 66419)).A0w(zOptBoolean)) {
                    str = "Permission check from RP Failed";
                } else if (arrayListA0t.isEmpty()) {
                    fn3 = FN3.A0A;
                } else {
                    C48402Bh c48402BhA00 = ((C32873Fdl) AbstractC272018e.A07(context, 100383)).A00(C18N.A0B(C1CO.A08(), 36594332542896297L));
                    C35935H7z c35935H7z = new C35935H7z(context, fbUserSession, this, str2, arrayListA0t, zOptBoolean, z, z2);
                    C0M4 c0m4 = this.A00.A00;
                    listenableFutureA09 = C2AA.A02(ECW.A01(new C29975E3q(fbUserSession, 33), 54), C2AA.A00(c35935H7z, c48402BhA00, (Executor) c0m4.get()), (Executor) c0m4.get());
                }
                listenableFutureA09 = C1E6.A09(GSH.error(fn3));
            }
            C1E6.A0D(ED8.A00(gsjA00, fbUserSession, 61), listenableFutureA09);
            return listenableFutureA09;
        }
        str = "Audio permission not granted";
        C18960nH.A0E(__redex_internal_original_name, str);
        fn3 = FN3.A0Q;
        listenableFutureA09 = C1E6.A09(GSH.error(fn3));
        C1E6.A0D(ED8.A00(gsjA00, fbUserSession, 61), listenableFutureA09);
        return listenableFutureA09;
    }
}
