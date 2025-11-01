package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.EzK */
/* loaded from: classes7.dex */
public final class C32120EzK extends AbstractC874845h {
    public static final InterfaceC163557ke A0A = new C52P(48, 56);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public HMU A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FN5 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    public C32120EzK() {
        super("SearchCapSection");
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C32079Eyd) abstractC64162vT2).A00 = ((C32079Eyd) abstractC64162vT).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C32079Eyd c32079Eyd = (C32079Eyd) super.A03;
        Object objA05 = AbstractC272018e.A05(81997);
        if (objA05 != null) {
            c32079Eyd.A00 = (EMK) objA05;
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) throws Resources.NotFoundException {
        int i;
        int i2;
        C2Pu c2PuA01;
        C2Pu c2PuA012;
        C22600AoJ c22600AoJ;
        C32079Eyd c32079Eyd = (C32079Eyd) super.A03;
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A04;
        boolean z = this.A07;
        boolean z2 = this.A06;
        MigColorScheme migColorScheme = this.A03;
        FN5 fn5 = this.A02;
        String str = this.A05;
        boolean z3 = this.A09;
        boolean z4 = this.A08;
        EMK emk = c32079Eyd.A00;
        C51502Pv c51502PvA00 = null;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(immutableList, 2);
        AbstractC93754aD.A1M(migColorScheme, fn5);
        C24750yX.A0G(emk, 10);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        AbstractC33288Fn3 abstractC33288Fn3 = AbstractC33288Fn3.$redex_init_class;
        int iOrdinal = fn5.ordinal();
        Context context = c44101wk.A0C;
        Resources resources = context.getResources();
        if (iOrdinal != 13) {
            i = 2132026069;
            if (iOrdinal != 12) {
                i = 2132026057;
            }
        } else {
            i = 2132026068;
        }
        String strA0k = AbstractC93744aC.A0k(resources, i);
        boolean zA00 = C0DB.A00(immutableList);
        if (iOrdinal != 13) {
            i2 = 2132032687;
            if (iOrdinal != 12) {
                i2 = 2132032690;
            }
        } else {
            i2 = 2132032677;
        }
        if (z3) {
            c2PuA01 = null;
        } else {
            C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
            EGQ egqA05 = EGP.A05(c44101wk);
            egqA05.A2P(AbstractC22353AkE.A00());
            egqA05.A15(0);
            c51502PvA002.A04(egqA05);
            c2PuA01 = c51502PvA002.A01();
        }
        c45131yYA0W.A01(c2PuA01);
        if (zA00 && z4) {
            C51502Pv c51502PvA003 = C2Pu.A00(c44101wk);
            C58H c58hA05 = C58G.A05(c44101wk);
            emk.A01 = strA0k.hashCode();
            emk.A07 = strA0k;
            emk.A04 = migColorScheme;
            c58hA05.A2P(emk.A01());
            c51502PvA003.A05(c58hA05.A2N());
            ((C4DK) c51502PvA003).A00.A07 = "section_header_key";
            c2PuA012 = c51502PvA003.A01();
        } else {
            c2PuA012 = null;
        }
        c45131yYA0W.A01(c2PuA012);
        if (zA00) {
            c22600AoJ = new C22600AoJ();
            c22600AoJ.A00 = fbUserSession;
            ECJ.A0n(c22600AoJ).add(immutableList);
            c22600AoJ.A02 = true;
            c22600AoJ.A07 = "results";
        } else {
            c22600AoJ = null;
        }
        c45131yYA0W.A01(c22600AoJ);
        if (z) {
            C22600AoJ c22600AoJ2 = new C22600AoJ();
            String[] strArr = {"fbUserSession"};
            BitSet bitSetA16 = ECG.A16(1);
            c22600AoJ2.A00 = fbUserSession;
            bitSetA16.set(0);
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) A0A);
            if (immutableListM411of != null) {
                ECJ.A0n(c22600AoJ2).add(immutableListM411of);
            }
            c22600AoJ2.A07 = "loading";
            List list = c45131yYA0W.A00.A00;
            C4DK.A00(bitSetA16, strArr, 1);
            list.add(c22600AoJ2);
        }
        if (z2 && !zA00) {
            c51502PvA00 = C2Pu.A00(c44101wk);
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            C29Y c29y = C29X.A02;
            c51502PvA00.A05(new C25069Bpy(fbUserSession, AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A06, 0, Double.doubleToRawLongBits(30.0d)), 0, C18O.A05(context.getResources().getBoolean(R.bool._name_removed__res_0x7f050002) ? EnumC45451zD.A06 : EnumC45451zD.A04)), null, migColorScheme, str, i2, false, true));
        }
        c45131yYA0W.A00(c51502PvA00);
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C32079Eyd();
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C32120EzK c32120EzK = (C32120EzK) abstractC874845h;
                ImmutableList immutableList = this.A04;
                ImmutableList immutableList2 = c32120EzK.A04;
                if (immutableList != null) {
                    if (immutableList.equals(immutableList2)) {
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A03;
                MigColorScheme migColorScheme2 = c32120EzK.A03;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32120EzK.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A06 == c32120EzK.A06) {
                    HMU hmu = this.A01;
                    HMU hmu2 = c32120EzK.A01;
                    if (hmu != null) {
                        if (!hmu.equals(hmu2)) {
                            return false;
                        }
                    } else if (hmu2 != null) {
                        return false;
                    }
                    String str = this.A05;
                    String str2 = c32120EzK.A05;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    FN5 fn5 = this.A02;
                    FN5 fn52 = c32120EzK.A02;
                    if (fn5 != null) {
                        if (!fn5.equals(fn52)) {
                            return false;
                        }
                    } else if (fn52 != null) {
                        return false;
                    }
                    if (this.A07 != c32120EzK.A07 || this.A08 != c32120EzK.A08 || this.A09 != c32120EzK.A09) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
