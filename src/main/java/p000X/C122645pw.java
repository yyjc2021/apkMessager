package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C122645pw implements InterfaceC30531Og {
    public boolean A00;
    public final Context A01;
    public final C273418w A02;
    public final C0K4 A03 = AnonymousClass016.A00(C0RG.A0C, new C29102DnB(this, 45));
    public final FbUserSession A04;

    @NeverInline
    public C122645pw(FbUserSession fbUserSession, Context context) {
        this.A01 = context;
        this.A04 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 82326);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zA0V = C24750yX.A0V(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy")) {
                throw C18P.A0c(str);
            }
            this.A01.unregisterReceiver((BroadcastReceiver) this.A03.getValue());
            JewelDataProvider jewelDataProvider = (JewelDataProvider) C273418w.A0D(this.A02);
            JewelDataProvider.A05(jewelDataProvider);
            if (C18N.A1X(C1CO.A08(), 36323646524313974L)) {
                C81143pl c81143pl = jewelDataProvider.A0H;
                InterfaceC880948m interfaceC880948m = c81143pl.A00;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                c81143pl.A00 = null;
            }
            JewelDataProvider.A05(jewelDataProvider);
            if (C34821em.A00()) {
                C48167Mv9 c48167Mv9 = (C48167Mv9) C273418w.A0D(jewelDataProvider.A0B);
                ((C23K) C273418w.A0D(c48167Mv9.A03)).A01(c48167Mv9.A05);
                return;
            }
            return;
        }
        C09a.A00();
        C23940wd.A04(this.A01, (C0L5) this.A03.getValue());
        if (!this.A00) {
            ((JewelDataProvider) C273418w.A0D(this.A02)).A08();
            this.A00 = zA0V;
        }
        JewelDataProvider jewelDataProvider2 = (JewelDataProvider) C273418w.A0D(this.A02);
        JewelDataProvider.A05(jewelDataProvider2);
        if (C18N.A1X(C1CO.A08(), 36323646524313974L)) {
            C81143pl c81143pl2 = jewelDataProvider2.A0H;
            if (c81143pl2.A00 == null) {
                c81143pl2.A00 = AbstractC42681u7.A02(null, null, new C22494AmY(c81143pl2, null, 21), AbstractC93754aD.A10(), 3);
            }
        }
        JewelDataProvider.A05(jewelDataProvider2);
        if (C34821em.A00()) {
            C48167Mv9 c48167Mv92 = (C48167Mv9) C273418w.A0D(jewelDataProvider2.A0B);
            ((C23K) C273418w.A0D(c48167Mv92.A03)).A00(c48167Mv92.A05);
        }
    }
}
