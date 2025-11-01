package p000X;

import android.content.Context;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.util.TypedValue;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.ComponentTree;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.Timer;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.8sI */
/* loaded from: classes5.dex */
public final class C187658sI extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f518$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C187658sI(Object obj, int i) {
        super(0);
        this.f518$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static C4JC A00(C187658sI c187658sI) {
        return (C4JC) ((AnonymousClass498) c187658sI.A00).A03.getValue();
    }

    public static Object A01(C479229a c479229a, Object obj, Object[] objArr, int i) {
        return C2J4.A00(c479229a, new C187658sI(obj, i), objArr);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws IOException {
        C188658uq c188658uq;
        InterfaceC22180Ah9 interfaceC22180Ah9;
        C113045Rr c113045Rr;
        ThreadKey threadKey;
        Integer num;
        switch (this.f518$t) {
            case 0:
                return new SpannableString((CharSequence) this.A00);
            case 1:
                C24311Bdk c24311Bdk = (C24311Bdk) this.A00;
                return new C38577IQt(c24311Bdk.A01, c24311Bdk.A00, c24311Bdk.A02);
            case 2:
                C186328po c186328po = ((C188298uG) this.A00).A04.A03;
                if (c186328po == null || (num = (Integer) c186328po.A00) == null) {
                    return null;
                }
                return new C186418px((CharSequence) c186328po.A01, num, (String) null);
            case 3:
                return new C167377sO(C41681s6.A00(((C9NR) this.A00).A00));
            case 4:
                return new C167377sO(C41681s6.A00(((C9N8) this.A00).A00));
            case 5:
            case 23:
            default:
                return new C167377sO(AbstractC480329m.A00((C479229a) this.A00));
            case 6:
                EnumC78663l7 enumC78663l7 = ((C9O1) this.A00).A00;
                if (enumC78663l7 == null) {
                    enumC78663l7 = EnumC78663l7.A0i;
                }
                return new C78673l8(null, enumC78663l7, C0RG.A00, C0RG.A0T);
            case 7:
                String str = ((C9O1) this.A00).A01;
                Integer num2 = C0RG.A1O;
                Integer num3 = C0RG.A0h;
                C29Y c29y = C29X.A02;
                return new C9NZ(C61682qx.A00(null, C0RG.A1G, 0, C9O1.A02), C29W.A08, str, num2, num3, 2, true);
            case 8:
                return new C9NZ(null, C29W.A08, ((C196569Nz) this.A00).A00, C0RG.A0N, C0RG.A0h, 1, true);
            case 9:
                C166177pb c166177pb = (C166177pb) this.A00;
                return new C84X(c166177pb.A00, c166177pb.A03, c166177pb.A01.Az7());
            case 10:
                C166177pb c166177pb2 = (C166177pb) this.A00;
                return new C84V(c166177pb2.A01, c166177pb2.A03, c166177pb2.A06);
            case 11:
                C166177pb c166177pb3 = (C166177pb) this.A00;
                return new C84W(c166177pb3.A00, c166177pb3.A01, c166177pb3.A03, c166177pb3.A05, c166177pb3.A06);
            case 12:
                C166177pb c166177pb4 = (C166177pb) this.A00;
                return new C9X2(c166177pb4.A00, c166177pb4.A01, c166177pb4.A03, c166177pb4.A06);
            case 13:
                C166177pb c166177pb5 = (C166177pb) this.A00;
                final MigColorScheme migColorScheme = c166177pb5.A01;
                final InterfaceC22548AnS interfaceC22548AnS = c166177pb5.A02;
                return new C2YB(migColorScheme, interfaceC22548AnS) { // from class: X.8xe
                    public final MigColorScheme A00;
                    public final InterfaceC22548AnS A01;

                    {
                        this.A00 = migColorScheme;
                        this.A01 = interfaceC22548AnS;
                    }

                    @Override // p000X.C2YB
                    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                        C139916gh c139916gh = (C139916gh) obj;
                        boolean zA0Q = C24750yX.A0Q(0, c41681s6, c139916gh);
                        int iApplyDimension = (int) TypedValue.applyDimension(zA0Q ? 1 : 0, 180.0f, C18O.A08(c41681s6.A0C));
                        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                        c26uA01.A2V();
                        c26uA01.A2U();
                        c26uA01.A2P(new C78673l8(null, c139916gh.A00, C0RG.A0C, C0RG.A0T));
                        InterfaceC22548AnS interfaceC22548AnS2 = this.A01;
                        final String str2 = c139916gh.A01;
                        final int iCsH = interfaceC22548AnS2.CsH(C0RG.A0h);
                        final long jA0B = AbstractC165627oS.A0B();
                        c26uA01.A2P(new C1H4(str2, iCsH, jA0B) { // from class: X.8xh
                            public final int A00;
                            public final long A01;
                            public final String A02;

                            {
                                C24750yX.A0G(str2, 1);
                                this.A02 = str2;
                                this.A00 = iCsH;
                                this.A01 = jA0B;
                            }

                            @Override // p000X.C1H4
                            public C1GB render(C479229a c479229a) {
                                C24750yX.A0G(c479229a, 0);
                                C28u c28u = C28u.CENTER;
                                C29Y c29y2 = C29X.A02;
                                C29X c29xA00 = C61682qx.A00(null, C0RG.A1O, 0, this.A01);
                                C41681s6 c41681s62 = c479229a.A06;
                                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                                C29X c29xA01 = C61692qy.A01(null, C0RG.A00, c28u, 1);
                                int i = this.A00;
                                String str3 = this.A02;
                                long jA0A = AbstractC165637oT.A0A(14.0f);
                                Typeface typeface = Typeface.DEFAULT;
                                long jA04 = AbstractC165617oR.A04();
                                C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, str3, 0, i);
                                AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA0A);
                                AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
                                c2imA0Y.A2Q();
                                AbstractC165647oU.A18(c2imA0Y, false);
                                AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, false);
                                AbstractC165637oT.A14(null, c2h4A0V, c29xA01, c2imA0Y);
                                return C2H5.A0B(c41681s62, c2h4A0V, c29xA00);
                            }
                        });
                        c26uA01.A19(iApplyDimension);
                        c26uA01.A0T();
                        c26uA01.A0K();
                        c26uA01.A1Q(new ColorDrawable(this.A00.BCC()));
                        return c26uA01.A00;
                    }
                };
            case 14:
                C166177pb c166177pb6 = (C166177pb) this.A00;
                return new C9X1(c166177pb6.A00, c166177pb6.A01);
            case 15:
                return new C9X0(((C166177pb) this.A00).A01);
            case 16:
                C1725384a c1725384a = new C1725384a();
                C1725484b c1725484b = new C1725484b();
                C1725584c c1725584c = new C1725584c();
                MigColorScheme migColorScheme2 = ((C166177pb) this.A00).A01;
                return AbstractC16250gj.A1H(c1725384a, c1725484b, c1725584c, new C1725684d(migColorScheme2), new C1725784e(migColorScheme2));
            case 17:
                return AbstractC16250gj.A1H(new C1725484b(), new C1725584c(), new C1725684d(((C166177pb) this.A00).A01));
            case 18:
                C38990Ie3 c38990Ie3 = (C38990Ie3) this.A00;
                c38990Ie3.A00 = new Path();
                c38990Ie3.invalidate();
                return C0Es.A00;
            case 19:
                ((C38990Ie3) this.A00).A00();
                return C0Es.A00;
            case 20:
                return ComponentTree.A02(((C479229a) this.A00).A06).A00();
            case 21:
                return Integer.valueOf(AbstractC165607oQ.A09(((C479229a) this.A00).A06).getDimensionPixelSize(C01882._name_removed__res_0x7f190043));
            case 22:
                AbstractC42831uN.A04(null, (C4D0) this.A00);
                return C0Es.A00;
            case 24:
                C200539es c200539es = (C200539es) this.A00;
                c113045Rr = (C113045Rr) C273418w.A0D(c200539es.A02);
                threadKey = c200539es.A03;
                break;
            case 25:
                C5OF c5of = (C5OF) this.A00;
                c113045Rr = (C113045Rr) C273418w.A0D(c5of.A01);
                threadKey = c5of.A02;
                break;
            case 26:
                return new KA6(this.A00, 4);
            case 27:
                C8uC c8uC = (C8uC) this.A00;
                Long l = c8uC.A07;
                if (l != null && (c188658uq = c8uC.A05) != null && (interfaceC22180Ah9 = c188658uq.A00) != null) {
                    interfaceC22180Ah9.DIV(EnumC1728985n.A02, l.longValue(), false);
                }
                return new C2JO(new C8sD(39));
            case 28:
                return ((C8uC) this.A00).A02;
            case 29:
                C8uC c8uC2 = (C8uC) this.A00;
                C6J9 c6j9 = c8uC2.A03;
                Object objA02 = c6j9.A02(c8uC2.A08);
                if (objA02 != null) {
                    return C5LL.A01(((C2CD) objA02).A05, c6j9.A06);
                }
                throw AnonymousClass001.A0O();
            case 30:
                C24750yX.A0B(((C188288uF) this.A00).A01.A01);
                return ((C45801zo) C272118f.A01(67699)).A02(C01892.__static_fb_ic_play_filled_24, -1);
            case 31:
                ((AbstractC36482HUz) this.A00).A0L();
                return C0Es.A00;
            case 32:
                C1075453g c1075453g = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                Timer timer = (Timer) c1075453g.A00;
                if (timer != null) {
                    timer.cancel();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((C41787JnY) this.A00).A01.CKt();
                return C0Es.A00;
            case 34:
                ((C41787JnY) this.A00).A01.CKu();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                NFV nfv = (NFV) this.A00;
                return new O1A(AbstractC165607oQ.A0C(nfv.A0D), (C1OB) nfv.A09.getValue());
            case 36:
                C273418w.A0D(((NFV) this.A00).A01);
                return "256002347743983";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                NFV nfv2 = (NFV) this.A00;
                C72203Tm c72203Tm = (C72203Tm) C273418w.A0D(AbstractC29061Hl.A02((AnonymousClass473) nfv2.A0D.getValue(), 131850));
                C02P c02p = ((C02S) C273418w.A0D(nfv2.A01)).A02;
                C24750yX.A0C(c02p);
                String canonicalPath = c72203Tm.AZS(c02p == C02P.A0Q ? 1066260021 : 1299897096).getCanonicalPath();
                C24750yX.A0F(canonicalPath);
                return new O1B(new C48327MzM(AbstractC165607oQ.A0C(nfv2.A0D)), new C204329mr(), canonicalPath, ((FbUserSessionImpl) AbstractC165607oQ.A0C(nfv2.A0D)).A02);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                NFV nfv3 = (NFV) this.A00;
                return new C48063Msx(AbstractC165607oQ.A0C(nfv3.A0D), C18P.A0P(), (C1OB) nfv3.A09.getValue());
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C1OB c1obA02 = C1O9.A02(AbstractC165607oQ.A0C(((NFV) this.A00).A0D));
                C24750yX.A0C(c1obA02);
                return c1obA02;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                NFV nfv4 = (NFV) this.A00;
                Context context = nfv4.A00;
                C24750yX.A0G(context, 1);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                OV5 ov5A00 = NFV.A00(nfv4);
                nfv4.A0D.getValue();
                return N9C.A00(context, ov5A00, C18O.A0l(C1CO.A08(), "MD5", 36884302964786701L));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return C273318u.A05(((NFV) this.A00).A00, 115533);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C4JC c4jcA06 = A00(this).A06("autoflex_paid_mode_banner_dismiss_timestamp");
                C24750yX.A0C(c4jcA06);
                return c4jcA06;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C4JC c4jcA062 = A00(this).A06("autoflex_paid_mode_banner_tooltip_impression_count");
                C24750yX.A0C(c4jcA062);
                return c4jcA062;
            case 44:
                return ((C29051Hk) C273418w.A0D(((AnonymousClass498) this.A00).A00)).A04((C28051Cd) AnonymousClass498.A0F.getValue(), "clearable/");
            case 45:
                C4JC c4jcA063 = A00(this).A06("dialtone_disable_free_to_paid_timeout_and_refresh");
                C24750yX.A0C(c4jcA063);
                return c4jcA063;
            case 46:
                C4JC c4jcA064 = A00(this).A06("dialtone_enter_data_mode_timestamp");
                C24750yX.A0C(c4jcA064);
                return c4jcA064;
            case 47:
                C4JC c4jcA065 = A00(this).A06("switch_to_dialtone_once_already");
                C24750yX.A0C(c4jcA065);
                return c4jcA065;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C4JC c4jcA066 = A00(this).A06("dialtone_optout_upgrade_dialog");
                C24750yX.A0C(c4jcA066);
                return c4jcA066;
            case 49:
                C4JC c4jcA067 = A00(this).A06("dialtone_qp_zb_toggle_time");
                C24750yX.A0C(c4jcA067);
                return c4jcA067;
        }
        return c113045Rr.A00(AbstractC84463wF.A01(), threadKey.A15() ? 4096 : 0, threadKey.A0x());
    }
}
