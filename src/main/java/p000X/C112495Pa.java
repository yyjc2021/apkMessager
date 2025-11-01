package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: X.5Pa */
/* loaded from: classes4.dex */
public final class C112495Pa {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02 = C273518x.A00(100507);

    public C112495Pa() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = C273318u.A01(contextA00, 67037);
        this.A00 = C273518x.A00(16422);
    }

    public static final C7D7 A00(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        int size;
        C7D7 c7d7 = new C7D7();
        c7d7.A07("id", C18O.A0g(threadKey));
        c7d7.A07("key", threadKey.A0y());
        c7d7.A01(AbstractC77253iK.A00(threadKey), "type");
        C4uf c4uf = (C4uf) C1C7.A05(fbUserSession, 49198);
        if (str != null) {
            size = AbstractC872744d.A00(c4uf, threadKey, str);
        } else {
            Set set = (Set) c4uf.A03(AbstractC104354uk.A01(threadKey));
            size = set != null ? set.size() : 0;
        }
        c7d7.A06("unread_count", C18N.A0l(size));
        return c7d7;
    }

    public static final LO7 A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        LO7 lo7 = new LO7();
        lo7.A07("id", C18O.A0g(threadKey));
        lo7.A07("key", threadKey.A0y());
        lo7.A01(AbstractC77253iK.A00(threadKey), "type");
        Set set = (Set) ((C4uf) C1C7.A05(fbUserSession, 49198)).A03(AbstractC104354uk.A01(threadKey));
        lo7.A06("unread_count", C18N.A0l(set != null ? set.size() : 0));
        return lo7;
    }

    public static final /* synthetic */ C113995Wk A02(C112495Pa c112495Pa) {
        return (C113995Wk) c112495Pa.A02.A00.get();
    }

    public static void A03(C0Ma c0Ma, FbUserSession fbUserSession, ThreadKey threadKey) {
        c0Ma.A09(A00(fbUserSession, threadKey, null), "thread");
        c0Ma.A0B("bubbles_affected_count", 1L);
    }

    public static final void A04(final C56332fO c56332fO, final C112495Pa c112495Pa, String str, int i) {
        c56332fO.A00.A69(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, 2);
        c56332fO.A00.A69("action", Integer.valueOf(i));
        c56332fO.A0C("action_trigger", str);
        c56332fO.A0B("device_width", Long.valueOf(Resources.getSystem().getDisplayMetrics().widthPixels));
        c56332fO.A0B("device_height", Long.valueOf(Resources.getSystem().getDisplayMetrics().heightPixels));
        int i2 = Resources.getSystem().getConfiguration().orientation;
        c56332fO.A08(i2 != 1 ? i2 != 2 ? EnumC112575Pj.UNKNOWN : EnumC112575Pj.LANDSCAPE : EnumC112575Pj.PORTRAIT, "device_rotation");
        ((Executor) c112495Pa.A00.A00.get()).execute(new Runnable() { // from class: X.5Pk
            public static final String __redex_internal_original_name = "BubblesLogger$logEvent$1";

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    c56332fO.A0B("bubbles_active_count", Long.valueOf(C112495Pa.A02(c112495Pa).A01().size()));
                } catch (RuntimeException e) {
                    C18960nH.A0Q("BubblesLogger", e, "Getting bubbles active count failed.");
                }
                c56332fO.Beo();
            }
        });
    }

    public final void A05(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C56332fO c56332fOA05 = C56332fO.A05(C18P.A0J(fbUserSession));
        if (C0JZ.A00(c56332fOA05)) {
            A03(c56332fOA05, fbUserSession, threadKey);
            A04(c56332fOA05, this, str, 6);
        }
    }

    public final void A06(FbUserSession fbUserSession, String str, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C56332fO c56332fOA05 = C56332fO.A05(AbstractC93754aD.A0K());
        if (c56332fOA05.A00.isSampled()) {
            int i2 = 2;
            if (i != 0) {
                if (i == 1) {
                    i2 = 8;
                } else {
                    if (i != 2) {
                        throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("Unexpected app permission type: %d", Integer.valueOf(i)));
                    }
                    i2 = 4;
                }
            }
            c56332fOA05.A0B("settings_app_permission_mask", Long.valueOf(i2));
            c56332fOA05.A0A("permitted", Boolean.valueOf(((C48202Ak) this.A01.A00.get()).A01()));
            A04(c56332fOA05, this, str, 7);
        }
    }

    public final void A07(FbUserSession fbUserSession, boolean z, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C56332fO c56332fOA05 = C56332fO.A05(AbstractC93754aD.A0K());
        if (c56332fOA05.A00.isSampled()) {
            c56332fOA05.A0B("settings_os_permission_mask", Long.valueOf(z ? 4 : 2));
            c56332fOA05.A0A("permitted", Boolean.valueOf(((C48202Ak) this.A01.A00.get()).A01()));
            A04(c56332fOA05, this, str, 8);
        }
    }
}
