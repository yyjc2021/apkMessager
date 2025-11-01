package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bzp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25637Bzp extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C22648ApA A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EDp A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC32435FKc A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public C25637Bzp() {
        super("FriendsTabActiveNowSection");
        this.A06 = true;
    }

    public static final C2Pu A00(C44101wk c44101wk, MigColorScheme migColorScheme, int i) throws Resources.NotFoundException {
        Object[] objArrA1a;
        String str;
        String string = AbstractC165607oQ.A09(c44101wk).getString(2132022937);
        if (i == 0) {
            objArrA1a = new Object[]{string};
            str = "%s";
        } else {
            objArrA1a = AnonymousClass001.A1a(string, i);
            str = "%s (%d)";
        }
        String strA00 = StringLocaleUtil.A00(str, objArrA1a);
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C113425Ts c113425TsA05 = C113415Tr.A05(c44101wk);
        c113425TsA05.A2S(strA00);
        c113425TsA05.A2R(migColorScheme);
        c51502PvA00.A04(c113425TsA05);
        return c51502PvA00.A01();
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C25521Bxx) abstractC64162vT2).A00 = ((C25521Bxx) abstractC64162vT).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C25521Bxx c25521Bxx = (C25521Bxx) super.A03;
        Object objA05 = AbstractC272018e.A05(132363);
        if (objA05 != null) {
            c25521Bxx.A00 = (NPK) objA05;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C51502Pv c51502PvA00;
        C26u c26uA0V;
        C2Pu c2PuA01;
        C25521Bxx c25521Bxx = (C25521Bxx) super.A03;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        EnumC32435FKc enumC32435FKc = this.A03;
        ImmutableList immutableList = this.A05;
        EDp eDp = this.A02;
        C22648ApA c22648ApA = this.A01;
        boolean z = this.A06;
        NPK npk = c25521Bxx.A00;
        boolean zA0Q = C24750yX.A0Q(0, c44101wk, fbUserSession);
        C24750yX.A0G(migColorScheme, 2);
        AbstractC22363AkO.A0u(3, enumC32435FKc, immutableList, eDp, c22648ApA);
        C24750yX.A0G(npk, 8);
        C35991gy c35991gy = (C35991gy) C272118f.A01(67888);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        int iOrdinal = enumC32435FKc.ordinal();
        if (iOrdinal == 0) {
            C26u c26uA00 = C26D.A00(c44101wk);
            C22876At8 c22876At8A05 = C22877At9.A05(c44101wk);
            c22876At8A05.A2Q(migColorScheme);
            c26uA00.A2P(c22876At8A05.A2N());
            c26uA00.A0a(50.0f);
            c26uA00.A1O(C01882._name_removed__res_0x7f190083);
            c26uA00.A2U();
            C26T c26t = c26uA00.A00;
            c51502PvA00 = C2Pu.A00(c44101wk);
            c26uA0V = AbstractC165607oQ.A0V(c26t, c44101wk);
        } else if (iOrdinal == zA0Q) {
            if (c35991gy.A00()) {
                C58502jj c58502jj = (C58502jj) C272118f.A01(67412);
                int size = immutableList.size();
                synchronized (c58502jj.A03) {
                    c58502jj.A01 = size;
                }
            }
            if (immutableList.isEmpty()) {
                EnumC46611MHt enumC46611MHt = EnumC46611MHt.A0u;
                String str = ((FbUserSessionImpl) fbUserSession).A02;
                C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) npk.A02.get()), C1OD.A04, AbstractC44809L6o.A00(24));
                if (c62112rgA00.isSampled()) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    if (!AbstractC29281Ij.A0A(str)) {
                        mapA0w.put(NHM.A00(C0RG.A15), str);
                    }
                    AbstractC22352AkD.A1D(c62112rgA00, enumC46611MHt.name);
                    c62112rgA00.A6Z("extra", mapA0w);
                    c62112rgA00.Beo();
                }
            }
            if (z) {
                c45131yYA0W.A01(A00(c44101wk, migColorScheme, immutableList.size()));
            }
            if (!immutableList.isEmpty()) {
                C25615BzT c25615BzT = new C25615BzT();
                c25615BzT.A00 = fbUserSession;
                List listA0t = c25615BzT.A02;
                if (listA0t == Collections.EMPTY_LIST) {
                    listA0t = AnonymousClass001.A0t();
                    c25615BzT.A02 = listA0t;
                }
                listA0t.add(immutableList);
                c25615BzT.A01 = c22648ApA;
                c25615BzT.A07 = "active_entities";
                c2PuA01 = c25615BzT;
                return AbstractC22356AkH.A0O(c45131yYA0W, c2PuA01);
            }
            C24105BaQ c24105BaQ = new C24105BaQ();
            c24105BaQ.A00 = fbUserSession;
            c24105BaQ.A01 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51502PvA00 = C2Pu.A00(c44101wk);
            c26uA0V = AbstractC165607oQ.A0V(c24105BaQ, c44101wk);
        } else {
            if (iOrdinal != 2) {
                throw AnonymousClass001.A0P("Invalid loader state");
            }
            if (z) {
                c45131yYA0W.A01(A00(c44101wk, migColorScheme, immutableList.size()));
            }
            C24189Bbm c24189Bbm = new C24189Bbm();
            c24189Bbm.A00 = fbUserSession;
            c24189Bbm.A02 = migColorScheme;
            c24189Bbm.A01 = eDp;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51502PvA00 = C2Pu.A00(c44101wk);
            c26uA0V = AbstractC165607oQ.A0V(c24189Bbm, c44101wk);
        }
        c51502PvA00.A04(c26uA0V);
        c2PuA01 = c51502PvA00.A01();
        return AbstractC22356AkH.A0O(c45131yYA0W, c2PuA01);
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C25521Bxx();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25637Bzp c25637Bzp = (C25637Bzp) abstractC874845h;
                ImmutableList immutableList = this.A05;
                ImmutableList immutableList2 = c25637Bzp.A05;
                if (immutableList == null) {
                    if (immutableList2 != null) {
                        return false;
                    }
                }
                EDp eDp = this.A02;
                EDp eDp2 = c25637Bzp.A02;
                if (eDp != null) {
                    if (!eDp.equals(eDp2)) {
                        return false;
                    }
                } else if (eDp2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25637Bzp.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                EnumC32435FKc enumC32435FKc = this.A03;
                EnumC32435FKc enumC32435FKc2 = c25637Bzp.A03;
                if (enumC32435FKc != null) {
                    if (!enumC32435FKc.equals(enumC32435FKc2)) {
                        return false;
                    }
                } else if (enumC32435FKc2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A04;
                MigColorScheme migColorScheme2 = c25637Bzp.A04;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                C22648ApA c22648ApA = this.A01;
                C22648ApA c22648ApA2 = c25637Bzp.A01;
                if (c22648ApA != null) {
                    if (!c22648ApA.equals(c22648ApA2)) {
                        return false;
                    }
                } else if (c22648ApA2 != null) {
                    return false;
                }
                if (this.A06 != c25637Bzp.A06) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
