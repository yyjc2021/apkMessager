package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.customthreads.threadsettings.picker.ThreadCustomizationPickerFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemePayload;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bzn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25635Bzn extends AbstractC874845h {
    public static final C53292Zf A0B = new C53292Zf(3.0f, 3.0f, 0.0f, 40.5f, 2.5f, 11, 50, 17, 23, 35);

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27533Cwp A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableMap A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    public C25635Bzn() {
        super("ThreadCustomizationPickerThemeSection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cc A[PHI: r8
      0x00cc: PHI (r8v4 android.net.Uri) = (r8v2 android.net.Uri), (r8v5 android.net.Uri) binds: [B:52:0x012a, B:35:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x022b  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        ThreadThemeInfo threadThemeInfo;
        boolean z;
        boolean z2;
        String str;
        Uri uri;
        E7D e7dA00;
        C1083556v c1083556vA00;
        String str2;
        Long lA0g;
        C58G c58gA0R;
        Drawable drawableA01;
        String string;
        Uri uri2;
        boolean z3;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            CSO cso = (CSO) c89744Gn.A03[0];
            C25635Bzn c25635Bzn = (C25635Bzn) c4aq;
            C27533Cwp c27533Cwp = c25635Bzn.A02;
            boolean z4 = c25635Bzn.A07;
            C18P.A1J(c27533Cwp, cso);
            Integer num = cso.A01;
            if (num == C0RG.A00 && (threadThemeInfo = cso.A00) != null) {
                c27533Cwp.A00(threadThemeInfo, z4);
                return null;
            }
            if (num == C0RG.A01) {
                ThreadCustomizationPickerFragment threadCustomizationPickerFragment = c27533Cwp.A00;
                boolean z5 = c27533Cwp.A03;
                C27596CyH c27596CyH = threadCustomizationPickerFragment.A09;
                if (c27596CyH != null) {
                    C6UJ c6uj = c27596CyH.A03;
                    InterfaceC1519378y interfaceC1519378y = c6uj.A09;
                    ThreadKey threadKeyBIw = interfaceC1519378y.BIw();
                    if (threadKeyBIw != null) {
                        ((C27431Cuy) C273418w.A0D(c6uj.A04)).A00(threadKeyBIw);
                    }
                    C6XG c6xg = (C6XG) AbstractC22358AkJ.A0u(c6uj.A0A.A00, 68549);
                    AbstractC26362CcE.A00(interfaceC1519378y.BIw(), c6uj.A06.BJM().BIk(), c6xg.A00 != null ? String.valueOf(c6xg.A00) : null, null, C29292DqH.A00, z5, z4, false, false).A0x(c27596CyH.A01, "GeneratedThemeCreationFragment");
                    return null;
                }
            }
        } else if (i == 1463818325) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq2 = c1gf.A01;
            C44101wk c44101wk = (C44101wk) c1gf.A00;
            CSO cso2 = (CSO) ((C2QO) obj).A01;
            C25635Bzn c25635Bzn2 = (C25635Bzn) c4aq2;
            FbUserSession fbUserSession = c25635Bzn2.A01;
            ThreadThemeInfo threadThemeInfo2 = c25635Bzn2.A04;
            MigColorScheme migColorScheme = c25635Bzn2.A03;
            ImmutableMap immutableMap = c25635Bzn2.A06;
            int i2 = c25635Bzn2.A00;
            boolean z6 = c25635Bzn2.A09;
            C24750yX.A0G(c44101wk, 0);
            AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, immutableMap);
            C24750yX.A0G(cso2, 7);
            C271918d c271918dA00 = C271918d.A00(69528);
            long j = threadThemeInfo2 == null ? -1L : threadThemeInfo2.A0S;
            ThreadThemeInfo threadThemeInfo3 = cso2.A00;
            Integer num2 = cso2.A01;
            Integer num3 = C0RG.A00;
            if (num2 != num3 || threadThemeInfo3 == null) {
                z = false;
            } else {
                z = true;
                if (j != threadThemeInfo3.A0S) {
                }
            }
            if (num2 != num3 || threadThemeInfo3 == null) {
                z2 = false;
            } else {
                z2 = true;
                if (!"INTERACTIVE".equals(threadThemeInfo3.BLV())) {
                }
            }
            if (z6) {
                if (num2 == num3 && threadThemeInfo3 != null && threadThemeInfo3.A0W == null) {
                    int[] iArrA02 = ((A4p) c271918dA00.get()).A02(migColorScheme, threadThemeInfo3);
                    Context contextA00 = C41681s6.A00(c44101wk);
                    Resources resources = contextA00.getResources();
                    drawableA01 = D8A.A01(iArrA02, C0CS.A00(contextA00, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f1900f8)), C0CS.A00(contextA00, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002d)));
                } else {
                    drawableA01 = null;
                }
                Integer num4 = cso2.A01;
                Integer num5 = C0RG.A01;
                if (num4 == num5) {
                    string = c44101wk.A0P(2132021281);
                } else {
                    ThreadThemeInfo threadThemeInfo4 = cso2.A00;
                    if (threadThemeInfo4 == null || (string = threadThemeInfo4.A0f) == null || string.length() == 0) {
                        string = c44101wk.A0C.getString(2132021249);
                    }
                }
                C24750yX.A0C(string);
                C27772D3i c27772D3i = new C27772D3i(C41681s6.A00(c44101wk), migColorScheme);
                if (num2 != num3 || threadThemeInfo3 == null) {
                    uri2 = null;
                    if (threadThemeInfo3 == null) {
                        z3 = false;
                        Drawable drawable = num2 != num5 ? c27772D3i.A0P : null;
                        C25188Brt c25188Brt = new C25188Brt();
                        c25188Brt.A03 = c27772D3i;
                        c25188Brt.A04 = string;
                        c25188Brt.A02 = uri2;
                        c25188Brt.A01 = drawableA01;
                        c25188Brt.A08 = z;
                        c25188Brt.A06 = z3;
                        c25188Brt.A07 = false;
                        c25188Brt.A00 = drawable;
                        c25188Brt.A05 = false;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c58gA0R = c25188Brt;
                    }
                } else {
                    uri2 = threadThemeInfo3.A0Y;
                }
                Uri uri3 = threadThemeInfo3.A0V;
                z3 = true;
                if (uri3 == null) {
                }
                if (num2 != num5) {
                }
                C25188Brt c25188Brt2 = new C25188Brt();
                c25188Brt2.A03 = c27772D3i;
                c25188Brt2.A04 = string;
                c25188Brt2.A02 = uri2;
                c25188Brt2.A01 = drawableA01;
                c25188Brt2.A08 = z;
                c25188Brt2.A06 = z3;
                c25188Brt2.A07 = false;
                c25188Brt2.A00 = drawable;
                c25188Brt2.A05 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c58gA0R = c25188Brt2;
            } else {
                C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession, 16670);
                if (threadThemeInfo3 == null) {
                    c58gA0R = null;
                } else {
                    C27650CzL c27650CzL = new C27650CzL();
                    c27650CzL.A00 = threadThemeInfo3.A0T;
                    c27650CzL.A03(migColorScheme);
                    String str3 = threadThemeInfo3.A0f;
                    c27650CzL.A06(str3);
                    if (threadThemeInfo3.A0S == 540603320823089L && z && !immutableMap.isEmpty()) {
                        String strLocaleSafe = ServerW3CShippingAddressConstants.CITY;
                        str = "";
                        if (!immutableMap.isEmpty()) {
                            ThreadThemePayload threadThemePayload = (ThreadThemePayload) immutableMap.get("view_as_user");
                            long jLongValue = (threadThemePayload == null || (str2 = threadThemePayload.A03) == null || (lA0g = AbstractC18180ln.A0g(str2)) == null) ? 0L : lA0g.longValue();
                            if (jLongValue != 0) {
                                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s,%d", ServerW3CShippingAddressConstants.CITY, Long.valueOf(jLongValue));
                                C24750yX.A0F(strLocaleSafe);
                            }
                            ThreadThemePayload threadThemePayload2 = (ThreadThemePayload) immutableMap.get(strLocaleSafe);
                            if (threadThemePayload2 != null) {
                                long j2 = threadThemePayload2.A00;
                                if (j2 == 0 || j2 >= System.currentTimeMillis()) {
                                    str = threadThemePayload2.A03;
                                    C24750yX.A0C(str);
                                }
                            }
                        }
                        if (str.length() == 0) {
                        }
                        c27650CzL.A03 = AbstractC22743Aqr.A01(str, 2);
                        c27650CzL.A07 = CKD.NO_EMOJI;
                        A4p a4p = (A4p) c271918dA00.get();
                        uri = threadThemeInfo3.A0X;
                        if (uri == null) {
                        }
                        c27650CzL.A01(e7dA00);
                        if (z) {
                        }
                        c27650CzL.A02(c1083556vA00);
                        InterfaceC163557ke interfaceC163557keA00 = c27650CzL.A00();
                        C24750yX.A0C(interfaceC163557keA00);
                        c58gA0R = AbstractC22359AkK.A0R(c44101wk, interfaceC163557keA00);
                    } else {
                        str = threadThemeInfo3.A0h;
                        c27650CzL.A03 = AbstractC22743Aqr.A01(str, 2);
                        c27650CzL.A07 = CKD.NO_EMOJI;
                        A4p a4p2 = (A4p) c271918dA00.get();
                        uri = threadThemeInfo3.A0X;
                        if (uri == null) {
                            AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                            anonymousClass572.A03(c36571hz.A0E(uri, EnumC51172Oe.A0T));
                            anonymousClass572.A02(migColorScheme);
                            anonymousClass572.A01(A0B);
                            e7dA00 = anonymousClass572.A00();
                        } else {
                            e7dA00 = C158027b5.A00(D8A.A00(a4p2.A02(migColorScheme, threadThemeInfo3), C0CS.A00(C41681s6.A00(c44101wk), 18.0f)), "", 0, 0);
                        }
                        c27650CzL.A01(e7dA00);
                        if (z) {
                            c1083556vA00 = null;
                        } else {
                            C24750yX.A0C(str3);
                            c1083556vA00 = AbstractC22601AoK.A00(EnumC34131dQ.A1o, EnumC45771zl.SIZE_32, EnumC45781zm.A0J, migColorScheme, AbstractC165617oR.A0u(c44101wk, str3, 2132021274));
                        }
                        c27650CzL.A02(c1083556vA00);
                        InterfaceC163557ke interfaceC163557keA002 = c27650CzL.A00();
                        C24750yX.A0C(interfaceC163557keA002);
                        c58gA0R = AbstractC22359AkK.A0R(c44101wk, interfaceC163557keA002);
                    }
                }
            }
            C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
            anonymousClass273A01.A2S(EnumC49622Gn.SPACE_EVENLY);
            anonymousClass273A01.A2P(c58gA0R);
            anonymousClass273A01.A1a((!z || z6 || z2) ? AbstractC90174Ip.A0F(c44101wk, C25635Bzn.class, "ThreadCustomizationPickerThemeSection", new Object[]{cso2}, -1351902487) : null);
            c2q5A0X.A03(anonymousClass273A01);
            c2q5A0X.A00(z6 ? 1 : i2);
            return new C2Q6(c2q5A0X);
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A05;
        MigColorScheme migColorScheme = this.A03;
        int i = this.A00;
        boolean z = this.A0A;
        boolean z2 = this.A09;
        boolean z3 = this.A08;
        AbstractC93764aE.A0j(0, c44101wk, immutableList, migColorScheme);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C2Pu c2PuA01 = null;
        if (z2 && z3) {
            Integer num = C0RG.A01;
            C24750yX.A0G(num, 1);
            CSO cso = new CSO();
            cso.A01 = num;
            cso.A00 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(cso);
        }
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) c4ggA0e.next();
            Integer num2 = C0RG.A00;
            C24750yX.A0G(num2, 1);
            CSO cso2 = new CSO();
            cso2.A01 = num2;
            cso2.A00 = threadThemeInfo;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(cso2);
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        if (z) {
            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
            int i2 = AbstractC26699Ci7.A00;
            C2HE c2heA0o = AbstractC165607oQ.A0o(c44101wk, false);
            AbstractC165607oQ.A1P(c44101wk, c2heA0o, 2132021292);
            AbstractC22352AkD.A1O(c2heA0o);
            c2heA0o.A2V();
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A11(AbstractC26699Ci7.A02);
            c2heA0o.A10(AbstractC26699Ci7.A01);
            c51502PvA00.A05(c2heA0o.A2N());
            c51502PvA00.A01.A04 = Integer.valueOf(i);
            c2PuA01 = c51502PvA00.A01();
        }
        c45131yYA0W.A01(c2PuA01);
        return AbstractC22362AkN.A0h(c45131yYA0W, c44101wk, AbstractC22353AkE.A0U(c44101wk, arrayListA0t), C25635Bzn.class, "ThreadCustomizationPickerThemeSection");
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25635Bzn c25635Bzn = (C25635Bzn) abstractC874845h;
                MigColorScheme migColorScheme = this.A03;
                MigColorScheme migColorScheme2 = c25635Bzn.A03;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c25635Bzn.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A07 == c25635Bzn.A07 && this.A08 == c25635Bzn.A08 && this.A09 == c25635Bzn.A09) {
                    C27533Cwp c27533Cwp = this.A02;
                    C27533Cwp c27533Cwp2 = c25635Bzn.A02;
                    if (c27533Cwp != null) {
                        if (!c27533Cwp.equals(c27533Cwp2)) {
                            return false;
                        }
                    } else if (c27533Cwp2 != null) {
                        return false;
                    }
                    if (this.A00 == c25635Bzn.A00 && this.A0A == c25635Bzn.A0A) {
                        ImmutableList immutableList = this.A05;
                        ImmutableList immutableList2 = c25635Bzn.A05;
                        if (immutableList != null) {
                            if (!immutableList.equals(immutableList2)) {
                                return false;
                            }
                        } else if (immutableList2 != null) {
                            return false;
                        }
                        ImmutableMap immutableMap = this.A06;
                        ImmutableMap immutableMap2 = c25635Bzn.A06;
                        if (immutableMap != null) {
                            if (!immutableMap.equals(immutableMap2)) {
                                return false;
                            }
                        } else if (immutableMap2 != null) {
                            return false;
                        }
                        ThreadThemeInfo threadThemeInfo = this.A04;
                        ThreadThemeInfo threadThemeInfo2 = c25635Bzn.A04;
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
