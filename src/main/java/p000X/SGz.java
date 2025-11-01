package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.inject.FbInjector;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SGz extends AbstractC878046y {
    public static final SKE A00(Object obj) {
        FbFragmentActivity fbFragmentActivity;
        Context context = (Context) obj;
        WeakReference weakReference = TH3.A0a;
        C24750yX.A0G(context, 1);
        Context context2 = context;
        SKE ske = new SKE();
        ((TH3) ske).A05 = context;
        C273318u.A01(context, 65552);
        ske.A08 = C273318u.A00(115194);
        C273318u.A01(context, 98713);
        Integer num = C0RG.A0C;
        ske.A0N = AnonymousClass016.A00(num, C59958U1w.A00);
        TY4 ty4 = null;
        if (!(context instanceof Activity)) {
            context2 = null;
        }
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(context2);
        ske.A0D = weakReferenceA1C;
        ske.A0C = TH3.A0a;
        ske.A0H = AnonymousClass001.A0w();
        ske.A0I = AnonymousClass001.A0w();
        C17700kr c17700kr = C17700kr.A00;
        ske.A0F = c17700kr;
        ske.A0G = c17700kr;
        ske.A0E = c17700kr;
        ske.A0J = new LinkedHashSet();
        ((TH3) ske).A04 = -1;
        ((TH3) ske).A00 = 0.5d;
        ske.A0O = A01(num, ske, 23);
        ske.A0M = A01(num, ske, 22);
        ske.A0T = A01(num, ske, 27);
        ske.A0S = A01(num, ske, 26);
        ske.A0V = A01(num, ske, 29);
        ske.A0U = A01(num, ske, 28);
        ske.A00();
        AbstractC165637oT.A12(FbInjector.A00());
        ske.A0X = C18N.A1X(C1CO.A08(), 36312123128943044L);
        ske.A0K = A01(num, ske, 20);
        ske.A0L = A01(num, ske, 21);
        ske.A0P = AnonymousClass016.A00(num, C59959U1x.A00);
        ske.A0R = A01(num, ske, 25);
        ske.A0Q = A01(num, ske, 24);
        ((TH3) ske).A06 = new TY1(ske, 1);
        if (ske.A03()) {
            if (C18N.A1X(C41894JrF.A00(ske.A00()), 72339240821457388L)) {
                SAF saf = new SAF(ske);
                Object obj2 = weakReferenceA1C.get();
                if ((obj2 instanceof FbFragmentActivity) && (fbFragmentActivity = (FbFragmentActivity) obj2) != null) {
                    fbFragmentActivity.A5G(saf);
                }
            }
            ske.A07 = new C22862Asu(ske, 17);
            ske.A0B = new C59390TnW(ske);
            TB4 tb4 = new TB4(ske);
            TY7 ty7 = new TY7();
            ty7.A00 = AbstractC93734aB.A1C(tb4);
            ty7.A01 = AbstractC93734aB.A1C(null);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ske.A09 = ty7;
            TB5 tb5 = new TB5(ske);
            ty4 = new TY4();
            ty4.A00 = tb5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            ske.A07 = null;
            ske.A0B = null;
            ske.A09 = null;
        }
        ske.A0A = ty4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ske.A04 = AbstractC16250gj.A1H("dialtone_banner", "title_bar_tab_bar_container");
        ske.A00 = new C0SJ(0);
        C27791Ba.A00(context, 163953);
        C59544Ts0 c59544Ts0 = new C59544Ts0(ske);
        ske.A02 = c59544Ts0;
        C59543Trz c59543Trz = new C59543Trz(ske);
        ske.A01 = c59543Trz;
        ske.A06 = new InterfaceC44382Kvk[]{c59544Ts0, c59543Trz};
        ske.A05 = A01(num, ske, 30);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ske;
    }

    public static C0K4 A01(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22377Akd(obj, i));
    }
}
