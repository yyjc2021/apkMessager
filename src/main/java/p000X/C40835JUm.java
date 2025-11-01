package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JUm */
/* loaded from: classes8.dex */
public final class C40835JUm {
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C45141yZ A00(C44101wk c44101wk, @Prop FbUserSession fbUserSession, @Prop ENZ enz, @Prop Integer num, int i) {
        HT4 ht4A0K;
        String strA0m;
        C37977I2w c37977I2w;
        HT4 ht4A0J;
        Iterator<E> it;
        HT4 ht4;
        HT4 ht4A0J2;
        HT4 ht42;
        HT4 ht4A0J3;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(fbUserSession, enz, num);
        String strA13 = null;
        GraphQLResult graphQLResult = enz.A02;
        String strA0r = null;
        if (graphQLResult != null && (ht42 = (HT4) ((AbstractC1519679d) graphQLResult).A03) != null && (ht4A0J3 = C18N.A0J(ht42, C37980I2z.class, -993080230, 529437944)) != null) {
            ht4A0K = AbstractC165647oU.A0K(ht4A0J3, C37977I2w.class, -1390327732, -87543132);
            if (ht4A0K != null) {
                strA0m = ht4A0K.A0m();
            }
            String strValueOf = String.valueOf(strA0m);
            String strValueOf2 = String.valueOf(ht4A0K == null ? ht4A0K.A0l() : null);
            String strValueOf3 = String.valueOf(ht4A0K == null ? ht4A0K.A0t(114586) : null);
            if (ht4A0K != null) {
                strA0r = AbstractC165617oR.A0r(ht4A0K.getTimeValue(766686014));
                Iterator<E> it2 = AbstractC165607oQ.A0x(ht4A0K, C37971I2q.class, 1596155767, 975462258).iterator();
                while (it2.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                    if (C24750yX.areEqual(AbstractC165647oU.A0K(ht4A0V, C37969I2o.class, -688669213, -779045620).A0t(-1411074055), 1 - num.intValue() != 0 ? AbstractC93724aA.A00(55) : "256002347743983")) {
                        strA13 = AbstractC36437HSs.A13(AbstractC165647oU.A0K(ht4A0V, C37969I2o.class, -688669213, -779045620), 131835469);
                    }
                }
            }
            J8Z j8z = new J8Z();
            j8z.A00 = strA0r;
            j8z.A01 = strA13;
            j8z.A02 = strValueOf2;
            j8z.A03 = strValueOf;
            j8z.A04 = strValueOf3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c37977I2w = (graphQLResult != null || (ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03) == null || (ht4A0J2 = C18N.A0J(ht4, C37980I2z.class, -993080230, 529437944)) == null) ? null : (C37977I2w) AbstractC165607oQ.A0H(ht4A0J2, C37977I2w.class, -1390327732, -87543132);
            C3LT c3lt = (C3LT) C272118f.A01(131764);
            C3LT c3lt2 = (C3LT) C272118f.A01(131768);
            C3LT c3lt3 = (C3LT) C272118f.A01(131769);
            List list = c3lt.A03;
            C24750yX.A0B(list);
            List list2 = c3lt2.A03;
            C24750yX.A0B(list2);
            ArrayList arrayListA0e = AbstractC12100Xa.A0e(list2, list);
            List list3 = c3lt3.A03;
            C24750yX.A0B(list3);
            ArrayList arrayListA0e2 = AbstractC12100Xa.A0e(list3, arrayListA0e);
            C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
            C2Pu c2Pu = new C2Pu();
            IK1 ik1 = new IK1();
            ik1.A00 = j8z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2Pu.A00 = ik1.makeShallowCopy();
            C45141yZ c45141yZ = c45131yYA0W.A00;
            List list4 = c45141yZ.A00;
            list4.add(c2Pu);
            C2Pu c2Pu2 = new C2Pu();
            Context contextA00 = C41681s6.A00(c44101wk);
            IMD imd = new IMD();
            imd.A01 = j8z;
            imd.A00 = contextA00;
            imd.A03 = num;
            imd.A02 = C27791Ba.A00(contextA00, 147610);
            AbstractC36440HSv.A15(imd, c2Pu2, list4);
            C2Pu c2Pu3 = new C2Pu();
            C40584JKa c40584JKa = new C40584JKa(c44101wk);
            ILU ilu = new ILU();
            ilu.A02 = c37977I2w;
            ilu.A00 = i;
            ilu.A01 = c40584JKa;
            AbstractC36440HSv.A15(ilu, c2Pu3, list4);
            if (c37977I2w != null && (ht4A0J = C18N.A0J(c37977I2w, C37976I2v.class, -1249574770, 514477624)) != null) {
                it = AbstractC22353AkE.A0p(ht4A0J, C37975I2u.class, -316513771).iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    C38743IXg c38743IXg = new C38743IXg();
                    c38743IXg.A02 = fbUserSession;
                    c38743IXg.A03 = (C37975I2u) next;
                    c38743IXg.A00 = i2;
                    c38743IXg.A01 = i;
                    c38743IXg.A04 = arrayListA0e2;
                    c45131yYA0W.A01(c38743IXg);
                    i2 = i3;
                }
            }
            return c45141yZ;
        }
        ht4A0K = null;
        strA0m = null;
        String strValueOf4 = String.valueOf(strA0m);
        String strValueOf22 = String.valueOf(ht4A0K == null ? ht4A0K.A0l() : null);
        String strValueOf32 = String.valueOf(ht4A0K == null ? ht4A0K.A0t(114586) : null);
        if (ht4A0K != null) {
        }
        J8Z j8z2 = new J8Z();
        j8z2.A00 = strA0r;
        j8z2.A01 = strA13;
        j8z2.A02 = strValueOf22;
        j8z2.A03 = strValueOf4;
        j8z2.A04 = strValueOf32;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (graphQLResult != null) {
        }
        C3LT c3lt4 = (C3LT) C272118f.A01(131764);
        C3LT c3lt22 = (C3LT) C272118f.A01(131768);
        C3LT c3lt32 = (C3LT) C272118f.A01(131769);
        List list5 = c3lt4.A03;
        C24750yX.A0B(list5);
        List list22 = c3lt22.A03;
        C24750yX.A0B(list22);
        ArrayList arrayListA0e3 = AbstractC12100Xa.A0e(list22, list5);
        List list32 = c3lt32.A03;
        C24750yX.A0B(list32);
        ArrayList arrayListA0e22 = AbstractC12100Xa.A0e(list32, arrayListA0e3);
        C45131yY c45131yYA0W2 = AbstractC22352AkD.A0W();
        C2Pu c2Pu4 = new C2Pu();
        IK1 ik12 = new IK1();
        ik12.A00 = j8z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2Pu4.A00 = ik12.makeShallowCopy();
        C45141yZ c45141yZ2 = c45131yYA0W2.A00;
        List list42 = c45141yZ2.A00;
        list42.add(c2Pu4);
        C2Pu c2Pu22 = new C2Pu();
        Context contextA002 = C41681s6.A00(c44101wk);
        IMD imd2 = new IMD();
        imd2.A01 = j8z2;
        imd2.A00 = contextA002;
        imd2.A03 = num;
        imd2.A02 = C27791Ba.A00(contextA002, 147610);
        AbstractC36440HSv.A15(imd2, c2Pu22, list42);
        C2Pu c2Pu32 = new C2Pu();
        C40584JKa c40584JKa2 = new C40584JKa(c44101wk);
        ILU ilu2 = new ILU();
        ilu2.A02 = c37977I2w;
        ilu2.A00 = i;
        ilu2.A01 = c40584JKa2;
        AbstractC36440HSv.A15(ilu2, c2Pu32, list42);
        if (c37977I2w != null) {
            it = AbstractC22353AkE.A0p(ht4A0J, C37975I2u.class, -316513771).iterator();
            int i22 = 0;
            while (it.hasNext()) {
            }
        }
        return c45141yZ2;
    }
}
