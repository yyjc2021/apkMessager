package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bzm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25634Bzm extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27533Cwp A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A05;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    public C25634Bzm() {
        super("ThreadCustomizationPickerColorSection");
    }

    public static final int A00(int i, int i2, int i3, int i4, int i5) {
        return i == 0 ? i5 : i2 - ((i3 - i4) - A00(i - 1, i2, i3, i4, i5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        AnonymousClass273 anonymousClass273;
        Bu3 bu3;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) AbstractC22354AkF.A0v(c89744Gn);
            C25634Bzm c25634Bzm = (C25634Bzm) c4aq;
            C27533Cwp c27533Cwp = c25634Bzm.A03;
            boolean z = c25634Bzm.A07;
            C18P.A1J(c27533Cwp, threadThemeInfo);
            c27533Cwp.A00(threadThemeInfo, z);
        } else if (i == 1463818325) {
            C2QO c2qo = (C2QO) obj;
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq2 = c1gf.A01;
            C44101wk c44101wk = (C44101wk) c1gf.A00;
            ThreadThemeInfo threadThemeInfo2 = (ThreadThemeInfo) c2qo.A01;
            int i2 = c2qo.A00;
            C25634Bzm c25634Bzm2 = (C25634Bzm) c4aq2;
            FbUserSession fbUserSession = c25634Bzm2.A02;
            int i3 = c25634Bzm2.A00;
            ThreadThemeInfo threadThemeInfo3 = c25634Bzm2.A05;
            MigColorScheme migColorScheme = c25634Bzm2.A04;
            int i4 = c25634Bzm2.A01;
            boolean z2 = c25634Bzm2.A08;
            C24750yX.A0G(c44101wk, 0);
            C18O.A1M(fbUserSession, 1, migColorScheme);
            C24750yX.A0G(threadThemeInfo2, 7);
            C271918d c271918dA00 = C271918d.A00(69528);
            long j = threadThemeInfo3 == null ? -1L : threadThemeInfo3.A0T;
            if (z2) {
                int[] iArrA02 = ((A4p) c271918dA00.get()).A02(migColorScheme, threadThemeInfo2);
                Context contextA00 = C41681s6.A00(c44101wk);
                Resources resources = contextA00.getResources();
                Drawable drawableA01 = D8A.A01(iArrA02, C0CS.A00(contextA00, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f1900f8)), C0CS.A00(contextA00, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002d)));
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
                anonymousClass273A01.A2S(EnumC49622Gn.SPACE_EVENLY);
                anonymousClass273A01.A1a(AbstractC90174Ip.A0F(c44101wk, C25634Bzm.class, "ThreadCustomizationPickerColorSection", new Object[]{threadThemeInfo2}, -1351902487));
                C27772D3i c27772D3i = new C27772D3i(contextA00, migColorScheme);
                String str = threadThemeInfo2.A0f;
                C24750yX.A0C(str);
                Uri uri = threadThemeInfo2.A0W;
                boolean zA1O = AnonymousClass001.A1O((j > threadThemeInfo2.A0T ? 1 : (j == threadThemeInfo2.A0T ? 0 : -1)));
                boolean zA1S = AnonymousClass001.A1S(threadThemeInfo2.A0V);
                C25188Brt c25188Brt = new C25188Brt();
                c25188Brt.A03 = c27772D3i;
                c25188Brt.A04 = str;
                c25188Brt.A02 = uri;
                c25188Brt.A01 = drawableA01;
                c25188Brt.A08 = zA1O;
                c25188Brt.A06 = zA1S;
                c25188Brt.A07 = false;
                c25188Brt.A00 = null;
                c25188Brt.A05 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bu3 = c25188Brt;
                anonymousClass273 = anonymousClass273A01;
            } else {
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c44101wk, null);
                anonymousClass273A012.A1J(i3);
                anonymousClass273A012.A2S(EnumC49622Gn.FLEX_START);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
                int i5 = i2 % i4;
                Context contextA002 = C41681s6.A00(c44101wk);
                int iA00 = C0CS.A00(contextA002, AbstractC26639Ch8.A00);
                int iA002 = C0CS.A00(contextA002, 66.0f);
                int i6 = ((i3 * i4) - (iA002 * i4)) - (iA00 * 2);
                if (i4 != 1) {
                    i4--;
                }
                anonymousClass273A012.A20(anonymousClass277, A00(i5, i6 / i4, i3, iA002, iA00));
                Bu3 bu32 = new Bu3();
                BXL bxl = new BXL(bu32, c44101wk, 0, 0);
                bxl.A03 = new String[]{"colorScheme", "fbUserSession", "isSelected", "threadThemeInfo"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                bxl.A02 = bitSetA1D;
                bxl.A01 = bu32;
                bxl.A00 = c44101wk;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bu32.A00 = fbUserSession;
                bitSetA1D.set(1);
                bu32.A02 = threadThemeInfo2;
                bitSetA1D.set(3);
                bxl.A2L(C18O.A0f(contextA002, threadThemeInfo2.A0f, 2132034003));
                Bu3 bu33 = bxl.A01;
                bu33.A01 = migColorScheme;
                BitSet bitSet = bxl.A02;
                bitSet.set(0);
                bu33.A03 = j == threadThemeInfo2.A0T;
                bitSet.set(2);
                bxl.A1a(AbstractC90174Ip.A0F(c44101wk, C25634Bzm.class, "ThreadCustomizationPickerColorSection", new Object[]{threadThemeInfo2}, -1351902487));
                AbstractC88894Cm.A05(bxl.A02, bxl.A03, 4);
                bxl.A0D();
                bu3 = bxl.A01;
                anonymousClass273 = anonymousClass273A012;
            }
            anonymousClass273.A2P(bu3);
            C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
            c2q5A0X.A03(anonymousClass273);
            return new C2Q6(c2q5A0X);
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C2Pu c2PuA01;
        ImmutableList immutableList = this.A06;
        MigColorScheme migColorScheme = this.A04;
        int i = this.A01;
        boolean z = this.A09;
        AbstractC93764aE.A0j(0, c44101wk, immutableList, migColorScheme);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        if (z) {
            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
            int i2 = AbstractC26699Ci7.A00;
            C2HE c2heA0o = AbstractC165607oQ.A0o(c44101wk, false);
            AbstractC165607oQ.A1P(c44101wk, c2heA0o, 2132021291);
            AbstractC22352AkD.A1O(c2heA0o);
            c2heA0o.A2V();
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A11(AbstractC26699Ci7.A02);
            c2heA0o.A10(AbstractC26699Ci7.A01);
            c51502PvA00.A05(c2heA0o.A2N());
            c51502PvA00.A01.A04 = Integer.valueOf(i);
            c2PuA01 = c51502PvA00.A01();
        } else {
            c2PuA01 = null;
        }
        c45131yYA0W.A01(c2PuA01);
        return AbstractC22362AkN.A0h(c45131yYA0W, c44101wk, AbstractC22353AkE.A0U(c44101wk, immutableList), C25634Bzm.class, "ThreadCustomizationPickerColorSection");
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25634Bzm c25634Bzm = (C25634Bzm) abstractC874845h;
                ImmutableList immutableList = this.A06;
                ImmutableList immutableList2 = c25634Bzm.A06;
                if (immutableList != null) {
                    if (immutableList.equals(immutableList2)) {
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A04;
                MigColorScheme migColorScheme2 = c25634Bzm.A04;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A02;
                FbUserSession fbUserSession2 = c25634Bzm.A02;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A07 == c25634Bzm.A07 && this.A08 == c25634Bzm.A08 && this.A00 == c25634Bzm.A00) {
                    C27533Cwp c27533Cwp = this.A03;
                    C27533Cwp c27533Cwp2 = c25634Bzm.A03;
                    if (c27533Cwp != null) {
                        if (!c27533Cwp.equals(c27533Cwp2)) {
                            return false;
                        }
                    } else if (c27533Cwp2 != null) {
                        return false;
                    }
                    if (this.A01 == c25634Bzm.A01 && this.A09 == c25634Bzm.A09) {
                        ThreadThemeInfo threadThemeInfo = this.A05;
                        ThreadThemeInfo threadThemeInfo2 = c25634Bzm.A05;
                        if (threadThemeInfo != null) {
                            if (!threadThemeInfo.equals(threadThemeInfo2)) {
                                return false;
                            }
                        } else if (threadThemeInfo2 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
