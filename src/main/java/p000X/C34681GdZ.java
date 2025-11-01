package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.GdZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34681GdZ implements CallerContextable {
    public static final CallerContext A0G = CallerContext.A06(C34681GdZ.class);
    public static final String __redex_internal_original_name = "SsoAccountsAsyncFetcher";
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public InterfaceC36370HPv A0B;
    public List A0C;
    public List A0D;
    public boolean A0E;
    public boolean A0F;

    public static String A00(C4JC c4jc, Iterator it) {
        String strA01 = ((C4JC) it.next()).A01();
        C24750yX.A0C(strA01);
        String strA012 = c4jc.A01();
        C24750yX.A0C(strA012);
        return AbstractC18130li.A0D(strA012, strA01);
    }

    public static final void A01(FbUserSession fbUserSession, C34681GdZ c34681GdZ) {
        NPK npk;
        EnumC46611MHt enumC46611MHt;
        C48362N0c c48362N0c = (C48362N0c) C273418w.A0D(c34681GdZ.A09);
        boolean z = c34681GdZ.A0E;
        List list = c34681GdZ.A0C;
        boolean z2 = c34681GdZ.A0F;
        List list2 = c34681GdZ.A0D;
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        C18O.A1M(list, 2, list2);
        C0M4 c0m4 = c48362N0c.A04.A00;
        if (!((C4MQ) c0m4.get()).Ac4(2324154297337535202L) && z2 && z) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.addAll(list);
            arrayListA0t.addAll(list2);
            AbstractC12100Xa.A0i(arrayListA0t);
            C0M4 c0m42 = c48362N0c.A02.A00;
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
            C28051Cd c28051Cd = C1YC.A0R;
            Set setKeySet = fbSharedPreferencesA0R.AmS(c28051Cd).keySet();
            ArrayList arrayListA1S = AnonymousClass177.A1S(setKeySet);
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayListA1S.add(A00(c28051Cd, it));
            }
            List listA0i = AbstractC12100Xa.A0i(arrayListA1S);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj : listA0i) {
                String strBGH = C18N.A0R(c0m42).BGH(C18O.A0K(C1YC.A0k, (String) obj));
                if (strBGH != null && strBGH.length() != 0) {
                    arrayListA0t2.add(obj);
                }
            }
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            ArrayList arrayListA02 = ((C37981kX) C273418w.A0D(c48362N0c.A01)).A02();
            ArrayList<DblLiteCredentials> arrayListA0t4 = AnonymousClass001.A0t();
            Iterator it2 = arrayListA02.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                String str2 = ((DblLiteCredentials) next).userId;
                if (str2 != null && str2.length() != 0) {
                    arrayListA0t4.add(next);
                }
            }
            for (DblLiteCredentials dblLiteCredentials : arrayListA0t4) {
                String strValueOf = String.valueOf(dblLiteCredentials.userId);
                String str3 = dblLiteCredentials.nonce;
                if (str3 != null && str3.length() != 0) {
                    arrayListA0t3.add(strValueOf);
                }
            }
            List listA0q = AbstractC12100Xa.A0q(arrayListA0t2, AbstractC12100Xa.A0x(AbstractC12100Xa.A0i(AbstractC12100Xa.A0f(str, AbstractC12100Xa.A0i(AbstractC12100Xa.A0e(AbstractC12100Xa.A0i(arrayListA0t3), arrayListA0t))))));
            FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m42);
            C28051Cd c28051Cd2 = C1YC.A0i;
            Set setKeySet2 = fbSharedPreferencesA0R2.AmS(c28051Cd2).keySet();
            C24750yX.A0C(setKeySet2);
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(setKeySet2);
            Iterator it3 = setKeySet2.iterator();
            while (it3.hasNext()) {
                arrayListA1S2.add(A00(c28051Cd2, it3));
            }
            List listA0q2 = AbstractC12100Xa.A0q(listA0q, AbstractC12100Xa.A0x(AbstractC12100Xa.A0m(arrayListA1S2)));
            if (listA0q2.isEmpty()) {
                npk = (NPK) C273418w.A0D(c48362N0c.A00);
                enumC46611MHt = EnumC46611MHt.A0L;
            } else {
                InterfaceC36412HRm interfaceC36412HRm = c48362N0c.A05;
                boolean zBRl = interfaceC36412HRm.BRl();
                npk = (NPK) C273418w.A0D(c48362N0c.A00);
                if (!zBRl) {
                    npk.A08(EnumC46611MHt.A0G);
                    if (((C4MQ) c0m4.get()).Ac4(2324154297337600739L)) {
                        Iterator itA0t = C18O.A0t(C18N.A0R(c0m42).AmS(c28051Cd));
                        while (itA0t.hasNext()) {
                            String strA00 = A00(c28051Cd, itA0t);
                            String strA0q = AbstractC93754aD.A0q(C18N.A0R(c0m42), C18O.A0K(C1YC.A0k, strA00));
                            if (listA0q2.contains(strA00) && strA0q.length() > 0 && !interfaceC36412HRm.BRl()) {
                                interfaceC36412HRm.Ctb(new MessengerAccountInfo(MessengerAccountType.A03, null, strA0q, null, null, null, null, strA00, 0, -1L, 0L, true, false, false, false, false, false));
                            }
                        }
                        return;
                    }
                    return;
                }
                enumC46611MHt = EnumC46611MHt.A0M;
            }
            npk.A08(enumC46611MHt);
        }
    }

    public final void A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        ListenableFuture listenableFutureA03 = ((C56S) C273418w.A0D(this.A07)).A03(fbUserSession, false, true);
        C273418w.A0J(this.A0A, ED8.A00(this, fbUserSession, 6), listenableFutureA03);
    }
}
