package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.Aq9 */
/* loaded from: classes6.dex */
public final class C22709Aq9 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C27228Cqx A08;
    public final Set A09;
    public final Context A0A;

    public C22709Aq9(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A0A = contextA0H;
        this.A06 = C27791Ba.A00(contextA0H, 132693);
        this.A07 = C27791Ba.A00(contextA0H, 132782);
        this.A02 = C273318u.A00(83310);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 67469);
        this.A01 = AbstractC93734aB.A0W();
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 67894);
        Context contextA0H2 = C18P.A0H();
        C24750yX.A0C(contextA0H2);
        this.A05 = C273318u.A01(contextA0H2, 82935);
        this.A09 = new CopyOnWriteArraySet();
        this.A08 = new C27228Cqx();
    }

    public static final void A00(BOE boe, E7V e7v, C22709Aq9 c22709Aq9, ImmutableList immutableList) {
        C27792D4l c27792D4lA02 = ((C22539AnJ) C273418w.A0D(c22709Aq9.A02)).A02(CO6.A0Q, c22709Aq9.A00);
        c27792D4lA02.A01 = EnumC26023CNx.A06;
        c27792D4lA02.A01();
        ((NP2) C273418w.A0D(c22709Aq9.A07)).A0G(immutableList);
        String strA0m = boe.A0m();
        if (strA0m != null) {
            C8QA c8qa = (C8QA) C273418w.A0D(c22709Aq9.A04);
            synchronized (c8qa) {
                c8qa.A0F.add(strA0m);
            }
        }
        C273418w.A07(c22709Aq9.A01).A06(new RunnableC28591DdJ(e7v));
    }

    public static final void A01(C22709Aq9 c22709Aq9, Throwable th) {
        Iterator it = c22709Aq9.A09.iterator();
        while (it.hasNext()) {
            ((E7W) it.next()).CJj();
        }
        C27792D4l c27792D4lA02 = ((C22539AnJ) C273418w.A0D(c22709Aq9.A02)).A02(CO6.A0F, c22709Aq9.A00);
        c27792D4lA02.A01 = EnumC26023CNx.A06;
        c27792D4lA02.A05 = th;
        c27792D4lA02.A01();
    }

    public final void A02(BOE boe, E7V e7v) {
        C23863BOq c23863BOqA0w;
        String str;
        ImmutableList immutableListA0d;
        C23863BOq c23863BOqA0w2;
        BOC bocA0x;
        C23523BBo c23523BBoA0w;
        BOD bodA0w;
        C23863BOq c23863BOqA0w3;
        BOC bocA0x2;
        C23523BBo c23523BBoA0w2;
        HT4 ht4A0J;
        C24750yX.A0G(boe, 0);
        if (!A03(boe)) {
            C273418w.A07(this.A01).A06(new RunnableC28590DdI(e7v));
            return;
        }
        if (!C18N.A1X(C273418w.A09(this.A03), 36313544762465591L) && !C18N.A1X(C1CO.A08(), 36313544763710778L)) {
            BOD bodA0w2 = boe.A0w();
            if (bodA0w2 == null || (ht4A0J = C18N.A0J(bodA0w2, C23528BBt.class, 869853039, -1369045499)) == null) {
                A01(this, new Throwable("Permissions list null"));
                return;
            }
            if (!AbstractC26356Cc8.A00(boe)) {
                A01(this, new Throwable("App fragment invalid"));
                return;
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG c4ggA0h = AbstractC93754aD.A0h(ht4A0J, C23527BBs.class, 102977279, 1896928868);
            C24750yX.A0C(c4ggA0h);
            while (c4ggA0h.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                if (ht4A0V != null) {
                    GraphQLStringDefUtil graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
                    String strA00 = AbstractC93724aA.A00(113);
                    if (ht4A0V.A0v(graphQLStringDefUtilA00, strA00, -517618225) != null) {
                        arrayListA0t.add(String.valueOf(ht4A0V.A0v(GraphQLStringDefUtil.A00(), strA00, -517618225)));
                    }
                }
            }
            ImmutableList immutableListA0d2 = C18N.A0d(arrayListA0t);
            ((C26179CWi) C273418w.A0D(this.A06)).A00(this.A00, new C28307DUb(boe, e7v, this, immutableListA0d2), immutableListA0d2, boe.A0m(), false);
            return;
        }
        BOD bodA0w3 = boe.A0w();
        String strA0t = null;
        if (bodA0w3 == null || (c23863BOqA0w = bodA0w3.A0w()) == null) {
            A01(this, new Throwable("Scope empty when accepting permissions"));
            return;
        }
        ImmutableList immutableListA0R = AbstractC93764aE.A0R(c23863BOqA0w, 109264468);
        C27228Cqx c27228Cqx = this.A08;
        BOE boe2 = c27228Cqx.A00;
        str = "FRIENDS_AND_MUTUAL_GAME_PLAYERS";
        if (C24750yX.areEqual(boe2 != null ? boe2.A0m() : null, boe.A0m())) {
            List list = c27228Cqx.A02;
            immutableListA0d = list != null ? C18N.A0d(list) : immutableListA0R;
            String str2 = c27228Cqx.A01;
            str = str2 != null ? str2 : "FRIENDS_AND_MUTUAL_GAME_PLAYERS";
            BOD bodA0w4 = boe.A0w();
            if (bodA0w4 != null && (c23863BOqA0w2 = bodA0w4.A0w()) != null && (bocA0x = c23863BOqA0w2.A0x()) != null && (c23523BBoA0w = bocA0x.A0w()) != null && c23523BBoA0w.A0t(-428636735) != null && (bodA0w = boe.A0w()) != null && (c23863BOqA0w3 = bodA0w.A0w()) != null && (bocA0x2 = c23863BOqA0w3.A0x()) != null && (c23523BBoA0w2 = bocA0x2.A0w()) != null) {
                strA0t = c23523BBoA0w2.A0t(-428636735);
            }
        } else {
            immutableListA0d = immutableListA0R;
        }
        ((CWj) C273418w.A0D(this.A05)).A00(null, this.A00, new DIZ(boe, e7v, this, immutableListA0d), boe.A0m(), str, strA0t, immutableListA0d, immutableListA0R);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A03(BOE boe) {
        boolean z;
        HT4 ht4A0J;
        C23863BOq c23863BOqA0w;
        boolean zContains;
        C24750yX.A0G(boe, 0);
        BOD bodA0w = boe.A0w();
        String strA0m = boe.A0m();
        if (strA0m != null) {
            C8QA c8qa = (C8QA) C273418w.A0D(this.A04);
            synchronized (c8qa) {
                zContains = c8qa.A0F.contains(strA0m);
            }
            if (zContains) {
                return false;
            }
        }
        BOD bodA0w2 = boe.A0w();
        if (bodA0w2 != null && bodA0w2.getBooleanValue(296874887)) {
            return false;
        }
        if (!C18N.A1X(C273418w.A09(this.A03), 36313544762465591L)) {
            z = C18N.A1X(C1CO.A08(), 36313544763710778L);
        }
        ImmutableList immutableListA0c = null;
        if (z) {
            if (bodA0w != null && (c23863BOqA0w = bodA0w.A0w()) != null) {
                immutableListA0c = c23863BOqA0w.A0Z(109264468);
                C24750yX.A0C(immutableListA0c);
            }
        } else if (bodA0w != null && (ht4A0J = C18N.A0J(bodA0w, C23528BBt.class, 869853039, -1369045499)) != null) {
            immutableListA0c = ht4A0J.A0c(102977279, C23527BBs.class, 1896928868);
            C24750yX.A0C(immutableListA0c);
        }
        return C0DB.A00(immutableListA0c);
    }
}
