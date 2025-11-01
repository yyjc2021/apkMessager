package p000X;

import android.content.Context;
import android.view.ViewManager;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.NLs */
/* loaded from: classes9.dex */
public final class C48705NLs {
    public static final Set A06 = AbstractC23750vr.A07("MOBILE", "MQTT", "CHATD", "DGW");
    public WeakReference A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final SortedMap A05;

    public C48705NLs() {
        Context contextA0D = C18N.A0D();
        this.A01 = contextA0D;
        this.A04 = C27791Ba.A00(contextA0D, 131208);
        this.A03 = C273318u.A00(16396);
        this.A02 = C273518x.A00(98850);
        C08540Fu c08540FuA0E = C05A.A0E();
        C24750yX.A0G(c08540FuA0E, 0);
        this.A05 = new TreeMap(c08540FuA0E);
    }

    public static final void A00(C48705NLs c48705NLs) {
        WeakReference weakReference = c48705NLs.A00;
        if (weakReference == null || weakReference.get() == null) {
            M0Y m0y = new M0Y(c48705NLs.A01, null, 0);
            C08540Fu c08540FuA0E = C05A.A0E();
            C24750yX.A0G(c08540FuA0E, 0);
            m0y.A00 = new TreeMap(c08540FuA0E);
            m0y.setOrientation(1);
            m0y.removeAllViews();
            Iterator it = m0y.A00.keySet().iterator();
            while (it.hasNext()) {
                it.next();
                C46430M0b c46430M0b = new C46430M0b(AbstractC93734aB.A0B(m0y));
                LinearLayout.LayoutParams layoutParamsA0X = AbstractC36438HSt.A0X();
                layoutParamsA0X.gravity = 8388613;
                m0y.addView(c46430M0b, layoutParamsA0X);
            }
            M0Y.A00(m0y);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 24, -3);
            layoutParams.gravity = 8388661;
            ((ViewManager) C273418w.A0D(c48705NLs.A04)).addView(m0y, layoutParams);
            c48705NLs.A00 = AbstractC93734aB.A1C(m0y);
        }
    }

    public final void A01(FbUserSession fbUserSession, String str) {
        this.A05.remove(str);
        AbstractC93754aD.A0I(this.A03).post(new ODJ(fbUserSession, this, str));
    }

    public final void A02(FbUserSession fbUserSession, String str, String str2) {
        C24750yX.A0G(fbUserSession, 0);
        G92 g92 = (G92) C273418w.A0D(this.A02);
        if (g92.A00() && C273418w.A0B(g92.A00).Ac7(C18O.A0K(AbstractC33559Frd.A01, str), false)) {
            this.A05.put(str, str2);
            AbstractC93754aD.A0I(this.A03).post(new ODI(this, str, str2));
        }
    }

    public final void A03(String str) {
        SortedMap sortedMap = this.A05;
        Object obj = sortedMap.get(str);
        if (obj == null) {
            obj = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        sortedMap.put(str, obj);
        AbstractC93754aD.A0I(this.A03).post(new OB2(this, str));
    }
}
