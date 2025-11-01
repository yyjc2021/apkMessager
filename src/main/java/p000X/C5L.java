package p000X;

import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C5L extends D96 implements HNP {
    public String A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final Context A06;
    public final LifecycleOwner A07;
    public final FbUserSession A08;
    public final C34631eO A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final CLL A0C;
    public final Map A0D;
    public final Map A0E;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5L(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, CLL cll) throws Resources.NotFoundException {
        String strA0k;
        Resources resourcesA0E;
        int i;
        C18Q.A0W(context, fbUserSession, lifecycleOwner);
        if (cll == CLL.A04) {
            resourcesA0E = AbstractC93754aD.A0E();
            i = 2132030314;
        } else if (cll == CLL.A06) {
            resourcesA0E = AbstractC93754aD.A0E();
            i = 2132030327;
        } else if (cll == CLL.A07) {
            resourcesA0E = AbstractC93754aD.A0E();
            i = 2132030316;
        } else if (cll == CLL.A08) {
            resourcesA0E = AbstractC93754aD.A0E();
            i = 2132030340;
        } else {
            if (cll != CLL.A03) {
                strA0k = "";
                super(fbUserSession, new BTJ(cll, (CharSequence) strA0k, false), false);
                this.A06 = context;
                this.A08 = fbUserSession;
                this.A07 = lifecycleOwner;
                this.A0C = cll;
                this.A0A = AbstractC29061Hl.A02(fbUserSession, 82997);
                this.A0E = C18N.A10();
                this.A0D = C18N.A10();
                this.A0B = C273518x.A00(66949);
                this.A09 = new C34631eO(200L);
            }
            resourcesA0E = AbstractC93754aD.A0E();
            i = 2132030310;
        }
        strA0k = AbstractC93744aC.A0k(resourcesA0E, i);
        super(fbUserSession, new BTJ(cll, (CharSequence) strA0k, false), false);
        this.A06 = context;
        this.A08 = fbUserSession;
        this.A07 = lifecycleOwner;
        this.A0C = cll;
        this.A0A = AbstractC29061Hl.A02(fbUserSession, 82997);
        this.A0E = C18N.A10();
        this.A0D = C18N.A10();
        this.A0B = C273518x.A00(66949);
        this.A09 = new C34631eO(200L);
    }

    public static final void A00(C5L c5l) {
        if (((D96) c5l).A06) {
            return;
        }
        AbstractC42681u7.A02(null, null, new C29021Dlj(c5l, null, C18N.A1X(AbstractC165617oR.A0Q(c5l.A0B), 72342595184436138L) ? C18N.A0B(C1CO.A03(), 72624070160025141L) : 50L), AbstractC43061un.A00(c5l.A07, ((D96) c5l).A00), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0014 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05() {
        HT4 ht4A0J;
        String strA0m;
        String strA0t;
        String strA0t2;
        EnumC81763qp enumC81763qp;
        EnumC25977CLx enumC25977CLxA01;
        String strA0t3;
        C51332Ox c51332OxA00;
        String strA0t4;
        BI3 bi3A0w;
        C23848BOb c23848BObA0w;
        EnumC25977CLx enumC25977CLxA012;
        ArrayList arrayListA1T = AnonymousClass177.A1T(this.A0E.values());
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = arrayListA1T.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            String strA0l = ht4A0V.A0l();
            if (strA0l != null && (ht4A0J = C18N.A0J(ht4A0V, BIC.class, 1885402929, -1322075642)) != null && (strA0m = ht4A0J.A0m()) != null) {
                UserKey userKeyA0a = C18N.A0a(strA0m);
                HT4 ht4A0J2 = C18N.A0J(ht4A0V, BIC.class, 1885402929, -1322075642);
                HT4 ht4A0O = ht4A0J2 != null ? AbstractC22353AkE.A0O(ht4A0J2, BIH.class, -2001844672, 2645995, -320214486) : null;
                String strA0t5 = null;
                if (ht4A0O != null) {
                    strA0t = ht4A0O.A0t(1837164432);
                    strA0t2 = ht4A0O.A0t(1367356604);
                    strA0t5 = ht4A0O.A0t(2004281842);
                } else {
                    strA0t = null;
                    strA0t2 = null;
                }
                BQ3 bq3 = new BQ3();
                bq3.A01 = strA0t;
                bq3.A03 = strA0t2;
                bq3.A02 = strA0t5;
                bq3.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C0M4 c0m4 = super.A02.A00;
                if (AbstractC22360AkL.A1W(c0m4)) {
                    HT4 ht4A0J3 = C18N.A0J(ht4A0V, BIA.class, -1051645780, 1197961420);
                    if (ht4A0J3 == null || (enumC25977CLxA012 = D96.A01(ht4A0J3)) == null) {
                        enumC81763qp = EnumC81763qp.OFFLINE;
                    } else {
                        int iOrdinal = enumC25977CLxA012.ordinal();
                        if (iOrdinal == 1) {
                            enumC81763qp = EnumC81763qp.ACTIVE_NOW;
                        } else if (iOrdinal == 4) {
                            enumC81763qp = EnumC81763qp.RECENTLY_ACTIVE;
                        }
                    }
                } else {
                    enumC81763qp = null;
                }
                C23849BOc c23849BOc = (C23849BOc) this.A0D.get(userKeyA0a.f3830id);
                C23847BOa c23847BOaA0w = (c23849BOc == null || (c23848BObA0w = c23849BOc.A0w()) == null) ? null : c23848BObA0w.A0w();
                CWn cWn = (CWn) C273418w.A0D(super.A03);
                String str = bq3.A02;
                Integer num = (str == null || Long.parseLong(str) < System.currentTimeMillis()) ? C0RG.A00 : C24750yX.areEqual(bq3.A03, "0099FF") ? C0RG.A01 : C0RG.A0C;
                boolean zA1W = AbstractC22360AkL.A1W(c0m4);
                if (c23847BOaA0w == null || (bi3A0w = c23847BOaA0w.A0w()) == null) {
                    enumC25977CLxA01 = null;
                    if (c23847BOaA0w == null) {
                        strA0t3 = null;
                    }
                    c51332OxA00 = cWn.A00(enumC25977CLxA01, userKeyA0a, num, lA0c, strA0t3, zA1W);
                    if (c51332OxA00 == null) {
                        String strA0q = AbstractC22361AkM.A0q(ht4A0V, BIB.class, 1568505326, 216701880);
                        HT4 ht4A0J4 = C18N.A0J(ht4A0V, BIB.class, 1568505326, 216701880);
                        C23976BVw c23976BVwA02 = D96.A02(userKeyA0a, c51332OxA00, strA0l, strA0q, ht4A0J4 != null ? ht4A0J4.A0t(3575610) : null);
                        c23976BVwA02.A01 = bq3;
                        c23976BVwA02.A00 = enumC81763qp;
                        c23976BVwA02.A06 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(c23976BVwA02);
                    }
                } else {
                    enumC25977CLxA01 = D96.A01(bi3A0w);
                }
                strA0t3 = c23847BOaA0w.A0t(715085077);
                BI3 bi3A0w2 = c23847BOaA0w.A0w();
                Long lA0c = (bi3A0w2 == null || (strA0t4 = bi3A0w2.A0t(-223172897)) == null) ? null : C18O.A0c(strA0t4);
                c51332OxA00 = cWn.A00(enumC25977CLxA01, userKeyA0a, num, lA0c, strA0t3, zA1W);
                if (c51332OxA00 == null) {
                }
            }
        }
        boolean z = !this.A02;
        int size = arrayListA0t.size();
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A0B);
        FbUserSession fbUserSession = this.A08;
        boolean z2 = true;
        boolean zA1W2 = AbstractC22357AkI.A1W(size, C18N.A08(C1CO.A03(), 72624070160418359L));
        int iOrdinal2 = this.A0C.ordinal();
        if (iOrdinal2 == 1) {
            z2 = zA1W2;
        } else if ((iOrdinal2 != 3 && iOrdinal2 != 5 && iOrdinal2 != 4 && iOrdinal2 != 6) || this.A05 || !zA1W2 || !((C34841eo) c0m4A0I.get()).A05(fbUserSession)) {
            z2 = false;
        }
        A03(new BSb(null, null, arrayListA0t, 444, z, z2, false, this.A05, this.A01));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x008e  */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.E6l] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.BVw] */
    @Override // p000X.HNP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DJO(C23976BVw c23976BVw) {
        EnumC25977CLx enumC25977CLxA01;
        String strA0t;
        InterfaceC78183kB interfaceC78183kBA00;
        String strA0t2;
        BI3 bi3A0w;
        C23848BOb c23848BObA0w;
        C0WC c0wc = super.A04;
        BSb bSbA00 = BTS.A00(c0wc);
        List<??> list = BTS.A00(c0wc).A04;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (?? A02 : list) {
            if (A02 instanceof C23976BVw) {
                C23976BVw c23976BVw2 = (C23976BVw) A02;
                if (C24750yX.areEqual(c23976BVw2.A02, c23976BVw.A02)) {
                    Map map = this.A0D;
                    UserKey userKey = c23976BVw2.A02;
                    C23849BOc c23849BOc = (C23849BOc) map.get(userKey.f3830id);
                    Long lA0c = null;
                    C23847BOa c23847BOaA0w = (c23849BOc == null || (c23848BObA0w = c23849BOc.A0w()) == null) ? null : c23848BObA0w.A0w();
                    CWn cWn = (CWn) C273418w.A0D(super.A03);
                    Integer num = C0RG.A0C;
                    boolean zA1W = AbstractC22360AkL.A1W(super.A02.A00);
                    if (c23847BOaA0w == null || (bi3A0w = c23847BOaA0w.A0w()) == null) {
                        enumC25977CLxA01 = null;
                        if (c23847BOaA0w == null) {
                            strA0t = null;
                        }
                        interfaceC78183kBA00 = cWn.A00(enumC25977CLxA01, userKey, num, lA0c, strA0t, zA1W);
                        if (interfaceC78183kBA00 == null) {
                            interfaceC78183kBA00 = c23976BVw2.A03;
                        }
                        UserKey userKey2 = c23976BVw2.A02;
                        CharSequence charSequence = c23976BVw2.A05;
                        CharSequence charSequence2 = c23976BVw2.A04;
                        String str = c23976BVw2.A07;
                        BQ3 bq3 = c23976BVw2.A01;
                        EnumC81763qp enumC81763qp = c23976BVw2.A00;
                        Double d = c23976BVw2.A06;
                        C24750yX.A0G(userKey2, 0);
                        AbstractC22360AkL.A1N(charSequence, interfaceC78183kBA00);
                        A02 = D96.A02(userKey2, interfaceC78183kBA00, charSequence, charSequence2, str);
                        A02.A01 = bq3;
                        A02.A00 = enumC81763qp;
                        A02.A06 = d;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        enumC25977CLxA01 = D96.A01(bi3A0w);
                    }
                    strA0t = c23847BOaA0w.A0t(715085077);
                    BI3 bi3A0w2 = c23847BOaA0w.A0w();
                    if (bi3A0w2 != null && (strA0t2 = bi3A0w2.A0t(-223172897)) != null) {
                        lA0c = C18O.A0c(strA0t2);
                    }
                    interfaceC78183kBA00 = cWn.A00(enumC25977CLxA01, userKey, num, lA0c, strA0t, zA1W);
                    if (interfaceC78183kBA00 == null) {
                    }
                    UserKey userKey22 = c23976BVw2.A02;
                    CharSequence charSequence3 = c23976BVw2.A05;
                    CharSequence charSequence22 = c23976BVw2.A04;
                    String str2 = c23976BVw2.A07;
                    BQ3 bq32 = c23976BVw2.A01;
                    EnumC81763qp enumC81763qp2 = c23976BVw2.A00;
                    Double d2 = c23976BVw2.A06;
                    C24750yX.A0G(userKey22, 0);
                    AbstractC22360AkL.A1N(charSequence3, interfaceC78183kBA00);
                    A02 = D96.A02(userKey22, interfaceC78183kBA00, charSequence3, charSequence22, str2);
                    A02.A01 = bq32;
                    A02.A00 = enumC81763qp2;
                    A02.A06 = d2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
            arrayListA1R.add(A02);
        }
        A03(BSb.A00(bSbA00, null, arrayListA1R, 2046, false, false));
    }
}
