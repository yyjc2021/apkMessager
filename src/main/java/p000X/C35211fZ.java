package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.debug.activitytracer.ActivityTracer;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1fZ */
/* loaded from: classes2.dex */
public final class C35211fZ {
    public final Context A00;
    public final C273418w A05 = C273518x.A00(65723);
    public final C1SJ A01 = (C1SJ) C272118f.A01(16618);
    public final C35221fa A02 = (C35221fa) C272118f.A01(16658);
    public final C273418w A04 = C273318u.A00(67523);
    public final C35231fb A06 = (C35231fb) AbstractC272018e.A05(16659);
    public final ActivityTracer A03 = (ActivityTracer) C272118f.A01(16660);

    public C35211fZ() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
    }

    public static final C81163pn A00(FbUserSession fbUserSession, C35211fZ c35211fZ, String str, String str2) {
        C81163pn c81163pnA03 = c35211fZ.A03.A03(fbUserSession, StringFormatUtil.formatStrLocaleSafe("Navigation from %s to %s", str, str2));
        if (c81163pnA03 == null) {
            return null;
        }
        c81163pnA03.A04(str);
        c81163pnA03.A03(str2);
        return c81163pnA03;
    }

    public final void A01(Activity activity, FbUserSession fbUserSession, String str, String str2, Map map) {
        C24750yX.A0G(fbUserSession, 0);
        String str3 = (String) C28231Dh.A01(this.A00, 98401);
        A00(fbUserSession, this, str, str2);
        this.A01.A08(activity, fbUserSession, str, str2, str3, map);
    }

    public final void A02(FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2) {
        String str3;
        long j;
        String strA00;
        C24750yX.A0I(fbUserSession, threadKey);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("trigger", str2);
        C35221fa c35221fa = this.A02;
        c35221fa.A06("trigger", str2);
        mapA0w.put("thread_key", threadKey.toString());
        c35221fa.A06("thread_key", threadKey.toString());
        if (ThreadKey.A0q(threadKey)) {
            j = threadKey.A02;
            str3 = "contact_id";
            mapA0w.put("contact_id", String.valueOf(j));
            strA00 = AbstractC93724aA.A00(324);
        } else {
            str3 = "thread_fbid";
            if (!ThreadKey.A0m(threadKey)) {
                if (ThreadKey.A0u(threadKey)) {
                    j = threadKey.A04;
                    mapA0w.put("thread_fbid", String.valueOf(j));
                    strA00 = "phone_contact";
                }
                A06(fbUserSession, str, AbstractC140986ic.A00(threadKey, null, null, null), mapA0w);
            }
            j = threadKey.A04;
            mapA0w.put("thread_fbid", String.valueOf(j));
            strA00 = "thread";
        }
        mapA0w.put("row_type", strA00);
        c35221fa.A06(str3, String.valueOf(j));
        c35221fa.A06("row_type", strA00);
        A06(fbUserSession, str, AbstractC140986ic.A00(threadKey, null, null, null), mapA0w);
    }

    public final void A03(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        ActivityTracer activityTracer = this.A03;
        C81163pn c81163pn = activityTracer.A00;
        if (c81163pn == null || c81163pn.A01 != str) {
            return;
        }
        C27791Ba.A02(this.A00, 98401);
        ((C1CI) activityTracer.A02.get()).A01();
        activityTracer.A01.post(new Runnable() { // from class: X.42f
            public static final String __redex_internal_original_name = "ActivityTracer$2";
            public final /* synthetic */ FbUserSession A00;
            public final /* synthetic */ ActivityTracer A01;

            public RunnableC868342f(FbUserSession fbUserSession2, ActivityTracer activityTracer2) {
                activityTracer = activityTracer2;
                fbUserSession = fbUserSession2;
            }

            @Override // java.lang.Runnable
            public void run() {
                ActivityTracer activityTracer2 = activityTracer;
                C81163pn c81163pn2 = activityTracer2.A00;
                if (c81163pn2 != null) {
                    C0GD c0gd = c81163pn2.A04;
                    long jNanoTime = c0gd.A00;
                    if (jNanoTime == -1) {
                        jNanoTime = System.nanoTime();
                    }
                    c81163pn2.A00 = (jNanoTime - c0gd.A02) / 1000000;
                    ActivityTracer.A02(activityTracer2, "draw");
                }
            }
        });
    }

    public final void A04(FbUserSession fbUserSession, String str) {
        this.A01.A0C(fbUserSession, str);
        this.A02.A07("click_point", str);
    }

    public final void A05(FbUserSession fbUserSession, String str, long j) {
        C24750yX.A0G(fbUserSession, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("thread_id", str);
        C81163pn c81163pnA00 = A00(fbUserSession, this, "fb4a", "thread");
        if (c81163pnA00 != null) {
            c81163pnA00.A00(j);
        }
        this.A01.A08(null, fbUserSession, "fb4a", "thread", "app", mapA0w);
    }

    public final void A06(FbUserSession fbUserSession, String str, String str2, Map map) {
        A01(null, fbUserSession, str, str2, map);
    }

    public final void A07(String str, Object obj) {
        C24750yX.A0G(obj, 1);
        C81163pn c81163pn = this.A03.A00;
        if (c81163pn != null) {
            c81163pn.A01(obj, str);
        }
    }
}
