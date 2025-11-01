package p000X;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.audio.gen.AudioModel;
import com.facebook.rsys.audio.gen.EnableAudioParameters;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.rowselector.event.ActivateRowSelectorPluginEvent;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.SelectTextEvent;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.E3r */
/* loaded from: classes6.dex */
public final class C29976E3r extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1568$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29976E3r(Object obj, int i) {
        super(1);
        this.f1568$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C29976E3r c29976E3r) {
        C24750yX.A0G(obj, 0);
        return c29976E3r.A00;
    }

    public static C29976E3r A01(Object obj, int i) {
        return new C29976E3r(obj, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:757:0x094d, code lost:
    
        if (r1 != 3) goto L797;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:657:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:663:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x09b5  */
    /* JADX WARN: Removed duplicated region for block: B:846:0x0311 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        boolean z;
        boolean z2;
        C10610Qo c10610QoA00;
        boolean z3;
        C2JG c2jg;
        Boolean boolValueOf;
        C2H4 c2h4;
        U9Q c2o6;
        C29X c29xA0X;
        ImageView.ScaleType scaleType;
        C49312Fh c49312FhA0g;
        C26T c26tA0F;
        Function0 function0;
        EB0 eb0;
        List listA0t;
        String[] strArrA1b;
        List listA0t2;
        long j;
        String strA0t;
        C89744Gn c89744GnA0E;
        C4b5 c4b5A0F;
        View.OnClickListener onClickListener;
        int i;
        int i2;
        switch (this.f1568$t) {
            case 0:
                c2h4 = (C2H4) obj;
                boolean zA1b = AbstractC93734aB.A1b(c2h4);
                C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, AbstractC165617oR.A06()), zA1b ? 1 : 0, AbstractC165627oS.A0G());
                C24705Bk6 c24705Bk6 = (C24705Bk6) this.A00;
                C41681s6 c41681s6 = c2h4.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132027015);
                C29T c29t = C29T.A03;
                if (c24705Bk6.A05.isEmpty()) {
                    c2o6 = C29V.A09;
                } else {
                    int iAw8 = C29V.A09.Aw8();
                    c2o6 = new C2O6(iAw8, iAw8);
                }
                c2h4A0V2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, C29W.A02, EnumC49722Gy.A04, c2o6, null, c29t, c24705Bk6.A01, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
                C29X c29xA0K = AbstractC22362AkN.A0K(null, 8.0d, zA1b ? 1 : 0);
                C28u c28u = C28u.CENTER;
                Integer num = C0RG.A00;
                C29X c29xA01 = C61692qy.A01(c29xA0K, num, c28u, 1);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                int i3 = 0;
                do {
                    InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
                    String str = (String) AbstractC12100Xa.A0a(c24705Bk6.A05, i3);
                    C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                    Drawable drawableAlc = str != null ? interfaceC77103i2A0x.Alc(str, AbstractC165637oT.A05(c2h4A0V3, 32.0d)) : null;
                    if (drawableAlc == null) {
                        Drawable drawableA0A = c45761zkA0O.A0A(EnumC34131dQ.A35, EnumC45781zm.A0G.Aw8());
                        long jA0D = AbstractC165627oS.A0D();
                        c29xA0X = AbstractC165637oT.A0N(C61682qx.A00(null, C0RG.A0C, zA1b ? 1 : 0, jA0D), AbstractC165607oQ.A0s(num, zA1b ? 1 : 0, jA0D), num, c28u, 1);
                        if (str != null) {
                            c29xA0X = AbstractC165637oT.A0U(c29xA0X, str, zA1b ? 1 : 0);
                        }
                        scaleType = ImageView.ScaleType.FIT_CENTER;
                        c49312FhA0g = AbstractC165607oQ.A0g(drawableA0A, c2h4A0V3.A00, zA1b ? 1 : 0);
                    } else {
                        C29X c29xA0J = AbstractC22362AkN.A0J(AbstractC22363AkO.A0O(null, num, 32.0d, zA1b ? 1 : 0), 4.0d, zA1b ? 1 : 0);
                        C41681s6 c41681s64 = c2h4A0V3.A00;
                        c29xA0X = AbstractC165627oS.A0X(c41681s64, c29xA0J, EnumC51922Rv.GLOBAL, AbstractC10760Rg.A0V("mood_emoji_animation_key_", i3));
                        scaleType = ImageView.ScaleType.FIT_CENTER;
                        c49312FhA0g = AbstractC165607oQ.A0g(drawableAlc, c41681s64, zA1b ? 1 : 0);
                    }
                    AbstractC22357AkI.A19(scaleType, c29xA0X, c49312FhA0g);
                    AbstractC165607oQ.A1Q(c2h4A0V3, c49312FhA0g);
                    i3++;
                } while (i3 < 3);
                AbstractC165627oS.A1G(C2H5.A0Y(c41681s63, c2h4A0V3, c29xA01), c41681s62, c2h4A0V2, c2h4A0V);
                c26tA0F = C2H5.A0F(c41681s6, c2h4A0V, c29xA0L);
                c2h4.A00(c26tA0F);
                return C0Es.A00;
            case 1:
                C24705Bk6 c24705Bk62 = (C24705Bk6) this.A00;
                List list = c24705Bk62.A05;
                c24705Bk62.A03.CT2(!list.isEmpty() ? AbstractC12100Xa.A0t(list, 1) : C17700kr.A00);
                return C0Es.A00;
            case 2:
                function0 = ((C24153BbC) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 3:
                C24706Bk7 c24706Bk7 = (C24706Bk7) this.A00;
                NotePrompt notePrompt = c24706Bk7.A03;
                User user = notePrompt.A06;
                long jA0A = AbstractC93754aD.A0A(AbstractC22357AkI.A0i(user));
                if (c24706Bk7.A06) {
                    c24706Bk7.A04.A0G(C2KO.A05, C2KS.A0i, notePrompt.A03, jA0A);
                    C27368CtZ c27368CtZ = c24706Bk7.A05.A00;
                    AbstractC26556Cfe.A00(c27368CtZ.A00, c27368CtZ.A02, c27368CtZ.A03, c27368CtZ.A06, new C22464Am4(c27368CtZ, 13), c27368CtZ.A07.A03);
                } else {
                    C81433qH.A02(EnumC81693qi.A1f, EnumC131656Hr.A0h, C2KN.A0N, C2KO.A05, null, EnumC81763qp.OFFLINE, C2KS.A06, c24706Bk7.A04, null, Long.valueOf(notePrompt.A03), jA0A, 0L, false);
                    C27368CtZ c27368CtZ2 = c24706Bk7.A05.A00;
                    C27368CtZ.A00(null, c27368CtZ2);
                    ((C34156G9t) AbstractC272018e.A05(99174)).A00(c27368CtZ2.A00, c27368CtZ2.A03, user, "PromptResponseCreationFragment");
                }
                return C0Es.A00;
            case 4:
            case 27:
                C24750yX.A0G(obj, 0);
                return C0Es.A00;
            case 5:
                C24562Bhn c24562Bhn = (C24562Bhn) this.A00;
                C2QP c2qp = c24562Bhn.A03;
                FbUserSession fbUserSession = c24562Bhn.A00;
                Integer num2 = C0RG.A0N;
                C78483kl c78483kl = c24562Bhn.A02;
                Integer numValueOf = Integer.valueOf(c78483kl.AxD().A02);
                NotePrompt notePrompt2 = c78483kl.A01;
                C2QP.A05(fbUserSession, new C23917BQu(notePrompt2.A03, 1), null, null, null, null, null, c2qp, num2, numValueOf, Long.valueOf(AbstractC22358AkJ.A0B(notePrompt2.A06)), false, true, false, false);
                c24562Bhn.A01.CHp(c24562Bhn.A02);
                return C0Es.A00;
            case 6:
                z = false;
                C24750yX.A0G(obj, 0);
                return Boolean.valueOf(z);
            case 7:
                C24562Bhn c24562Bhn2 = (C24562Bhn) this.A00;
                C2QP c2qp2 = c24562Bhn2.A03;
                FbUserSession fbUserSession2 = c24562Bhn2.A00;
                Integer num3 = C0RG.A00;
                C78483kl c78483kl2 = c24562Bhn2.A02;
                Integer numValueOf2 = Integer.valueOf(c78483kl2.AxD().A02);
                NotePrompt notePrompt3 = c78483kl2.A01;
                C2QP.A05(fbUserSession2, new C23917BQu(notePrompt3.A03, 1), null, null, null, null, null, c2qp2, num3, numValueOf2, Long.valueOf(AbstractC22358AkJ.A0B(notePrompt3.A06)), false, true, false, false);
                return C0Es.A00;
            case 8:
                EBA eba = ((C25075Bq4) this.A00).A04;
                if (eba != null) {
                    eba.BuT();
                }
                return C0Es.A00;
            case 9:
                c2h4 = (C2H4) obj;
                C24750yX.A0G(c2h4, 0);
                C25075Bq4 c25075Bq4 = (C25075Bq4) this.A00;
                GIFMetadata gIFMetadata = c25075Bq4.A02;
                Uri uri = gIFMetadata.A02;
                C2F8 c2f8A01 = C2F8.A01(uri);
                C2CA c2ca = new C2CA();
                c2ca.A08 = true;
                c2ca.A00 = ProcessErrorMonitorANRDetector.START_DELAY_MS;
                c2f8A01.A04 = new C2C8(c2ca);
                C2CD c2cdA04 = c2f8A01.A04();
                float f = gIFMetadata.A00;
                float f2 = gIFMetadata.A01;
                if (c25075Bq4.A06 != null) {
                    float f3 = f2 / f;
                    float fIntValue = (r0.intValue() / C18O.A08(AbstractC480329m.A00(c2h4)).density) * 0.4f;
                    if (fIntValue < f) {
                        f2 = fIntValue * f3;
                        f = fIntValue;
                    }
                }
                C41681s6 c41681s65 = c2h4.A00;
                float f4 = (AbstractC22358AkJ.A0J(c41681s65).widthPixels / C18O.A08(AbstractC480329m.A00(c2h4)).density) * 0.8f;
                if (f4 < f2) {
                    f = (f / f2) * f4;
                    f2 = f4;
                }
                C53E c53eA06 = C53C.A06(c41681s65);
                c53eA06.A2T(C25075Bq4.A08);
                c53eA06.A0a(f - 12.0f);
                c53eA06.A0p(f2 - 12.0f);
                c53eA06.A2S(C5LL.A04(C5LL.A01(uri, null), C53Y.A01(c2cdA04), null));
                C53G c53gA0E = AbstractC165607oQ.A0E();
                c53gA0E.A0J = true;
                AbstractC22352AkD.A1F(c53gA0E);
                AbstractC165617oR.A18(c53eA06, c53gA0E);
                C53C c53cA0E = AbstractC165617oR.A0E(c53eA06);
                C65w c65wA05 = C1289865v.A05(c41681s65);
                c65wA05.A2Q(c25075Bq4.A00);
                c65wA05.A2R(c53cA0E);
                c65wA05.A2P(c25075Bq4.A01.AeB());
                C1289865v c1289865v = c65wA05.A01;
                c1289865v.A07 = true;
                C1289965x c1289965x = new C1289965x();
                c1289965x.A00(AbstractC165637oT.A05(c2h4, 18.0d));
                c1289865v.A05 = new C1290065y(c1289965x);
                C1289865v c1289865vA2N = c65wA05.A2N();
                C29Y c29y = C29X.A02;
                c26tA0F = C2H5.A0F(c41681s65, AbstractC22360AkL.A0O(c1289865vA2N, c41681s65), AbstractC22362AkN.A0P(null, 6.0d, 0));
                c2h4.A00(c26tA0F);
                return C0Es.A00;
            case 10:
                C25075Bq4 c25075Bq42 = (C25075Bq4) this.A00;
                c25075Bq42.A03.Bl1(C2KO.A04, c25075Bq42.A05);
                return C0Es.A00;
            case 11:
                function0 = ((C24960BoD) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 12:
                C49412Fr c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                c49412Fr.A02(C29989E4e.A00, AbstractC22352AkD.A1a());
                C25256BtC c25256BtC = (C25256BtC) this.A00;
                c49412Fr.A02(new C22446Alm(c25256BtC, 47), new Object[]{c25256BtC.A01});
                c49412Fr.A02(new C22446Alm(c25256BtC, 48), new Object[]{c25256BtC.A03});
                c49412Fr.A02(new C22446Alm(c25256BtC, 49), AbstractC93744aC.A1a(c25256BtC.A05));
                c49412Fr.A02(new C22461Am1(c25256BtC, 0), new Object[]{c25256BtC.A02});
                return C0Es.A00;
            case 13:
                C24564Bhp c24564Bhp = (C24564Bhp) this.A00;
                int i4 = ((C70B) c24564Bhp.A02.AW9(C70B.class)).A00;
                EB0 eb02 = c24564Bhp.A01;
                if (eb02 != null) {
                    eb02.C85(i4);
                }
                AbstractC167517se.A02(c24564Bhp.A03, ActivateRowSelectorPluginEvent.A03);
                return C0Es.A00;
            case 14:
                ((C25122Bqp) A00(obj, this)).A0A.invoke(obj);
                return C0Es.A00;
            case 15:
                C170877yM c170877yM = (C170877yM) obj;
                C25122Bqp c25122Bqp = (C25122Bqp) A00(c170877yM, this);
                c25122Bqp.A0A.invoke(c170877yM);
                ComposerEvent composerEventA01 = c170877yM.A01();
                if (composerEventA01 instanceof SelectTextEvent) {
                    ComposerEvent composerEventA012 = c170877yM.A01();
                    C24750yX.A0K(composerEventA012, "null cannot be cast to non-null type com.facebook.xapp.messaging.composer.text.event.SelectTextEvent");
                    if (((SelectTextEvent) composerEventA012).A01 == 0) {
                        ComposerEvent composerEventA013 = c170877yM.A01();
                        C24750yX.A0K(composerEventA013, "null cannot be cast to non-null type com.facebook.xapp.messaging.composer.text.event.SelectTextEvent");
                        if (((SelectTextEvent) composerEventA013).A00 == 0) {
                            EB0 eb03 = c25122Bqp.A03;
                            if (eb03 != null) {
                                eb03.CZN();
                            }
                        } else {
                            EB0 eb04 = c25122Bqp.A03;
                            if (eb04 != null) {
                                eb04.CZO();
                            }
                        }
                    }
                } else if ((composerEventA01 instanceof ActivateText) && (eb0 = c25122Bqp.A03) != null) {
                    eb0.AGU();
                }
                return C0Es.A00;
            case 16:
                Matrix matrix = (Matrix) obj;
                ((Path) A00(matrix, this)).transform(matrix);
                return C0Es.A00;
            case 17:
            case 18:
                ((C03G) A00(obj, this)).element = obj;
                return C0Es.A00;
            case 19:
                String strA0v = AbstractC22356AkH.A0v(obj);
                DUT dut = (DUT) this.A00;
                int length = strA0v.length();
                if (length < 11 || length > 17 || (c10610QoA00 = C03L.A00(strA0v, dut.A00)) == null) {
                    z2 = false;
                } else {
                    String strA00 = c10610QoA00.A00();
                    int length2 = strA00.length();
                    int i5 = 0;
                    int i6 = 0;
                    int i7 = 0;
                    for (int i8 = 0; i8 < length2; i8++) {
                        char cCodePointAt = (char) strA00.codePointAt(i8);
                        if (cCodePointAt == '-') {
                            i7++;
                        } else if (cCodePointAt == ':') {
                            i6++;
                        } else if (Character.isDigit(cCodePointAt)) {
                            i5++;
                        }
                    }
                    if (i5 != length2 && ((1 > i6 || i6 >= 5) && (1 > i7 || i7 >= 5))) {
                        z2 = true;
                    }
                }
                if (z2) {
                    return CKM.A03;
                }
                return null;
            case 20:
                String str2 = (String) obj;
                C24750yX.A0G(str2, 0);
                List listA04 = AbstractC22352AkD.A0y(":").A04(str2, 0);
                if (listA04.isEmpty()) {
                    listA0t = C17700kr.A00;
                    strArrA1b = C18N.A1b(listA0t, 0);
                    if (strArrA1b.length == 2) {
                    }
                } else {
                    ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                    while (listIteratorA0z.hasPrevious()) {
                        if (C18P.A09(listIteratorA0z) != 0) {
                            listA0t = C18P.A0t(listA04, listIteratorA0z);
                            strArrA1b = C18N.A1b(listA0t, 0);
                            if (strArrA1b.length == 2) {
                                int i9 = Integer.parseInt(strArrA1b[0]);
                                List listA0x = AbstractC93744aC.A0x(strArrA1b[1], InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                                if (listA0x.isEmpty()) {
                                    listA0t2 = C17700kr.A00;
                                    j = 0;
                                    while (i < r1) {
                                    }
                                    if (j != 0) {
                                    }
                                } else {
                                    ListIterator listIteratorA0z2 = AbstractC93744aC.A0z(listA0x);
                                    while (listIteratorA0z2.hasPrevious()) {
                                        if (C18P.A09(listIteratorA0z2) != 0) {
                                            listA0t2 = C18P.A0t(listA0x, listIteratorA0z2);
                                            j = 0;
                                            for (String str3 : C18N.A1b(listA0t2, 0)) {
                                                long j2 = 0;
                                                if (str3 != null) {
                                                    int length3 = str3.length() - 1;
                                                    int i10 = 0;
                                                    boolean z4 = false;
                                                    while (i10 <= length3) {
                                                        int i11 = length3;
                                                        if (!z4) {
                                                            i11 = i10;
                                                        }
                                                        boolean zA1K = AbstractC93764aE.A1K(str3, i11);
                                                        if (z4) {
                                                            if (!zA1K) {
                                                                strA0t = AbstractC93754aD.A0t(str3.subSequence(i10, length3 + 1).toString());
                                                                switch (strA0t.hashCode()) {
                                                                    case -2129307915:
                                                                        if (strA0t.equals("NAVIGATION_DATA")) {
                                                                            j2 = QplEventsProvider.TRIGGER_EVENT_FLAG;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -2093934753:
                                                                        if (strA0t.equals("INSTALL_SOURCE")) {
                                                                            j2 = 70368744177664L;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -1964062749:
                                                                        if (strA0t.equals("MOBILEBOOST_USAGE")) {
                                                                            j2 = 8388608;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -1822146064:
                                                                        if (strA0t.equals("YOGA_STATS")) {
                                                                            j2 = 2097152;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -1771237995:
                                                                        if (strA0t.equals("ENDPOINT")) {
                                                                            j2 = 268435456;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -1726528474:
                                                                        if (strA0t.equals("IO_STATS")) {
                                                                            j2 = 512;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -1609001043:
                                                                        if (strA0t.equals("MEMORY_STATS_OBJECT_COUNT")) {
                                                                            j2 = 36028797018963968L;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -1459860282:
                                                                        if (strA0t.equals("NT_STATS")) {
                                                                            j2 = 524288;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -1330171427:
                                                                        if (strA0t.equals("USER_PERCEPTIBLE_SCOPES")) {
                                                                            j2 = 1125899906842624L;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -1272256340:
                                                                        if (strA0t.equals("DATA_USAGE")) {
                                                                            j2 = OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -1266624834:
                                                                        if (strA0t.equals("LITHO_STATS")) {
                                                                            j2 = OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_NEEDED;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -985198781:
                                                                        if (strA0t.equals("DEVICE_PRESSURE_STATUS")) {
                                                                            j2 = QplEventsProvider.SUSPECT_TIMESTAMP_FLAG;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -866856178:
                                                                        if (strA0t.equals("NETWORK_STATS")) {
                                                                            j2 = 1;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -853405605:
                                                                        if (strA0t.equals("ACT_INFO")) {
                                                                            j2 = 8589934592L;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -842266824:
                                                                        if (strA0t.equals("BPF_STATS")) {
                                                                            j2 = 2147483648L;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -605708560:
                                                                        if (strA0t.equals("DETAILED_MEMORY_STATS")) {
                                                                            j2 = OdexSchemeArtXdex.STATE_PGO_ATTEMPTED;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -430672083:
                                                                        if (strA0t.equals("BLOKS_STATS")) {
                                                                            j2 = 1152921504606846976L;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -199656589:
                                                                        if (strA0t.equals("LOCALE_INFO")) {
                                                                            j2 = 2199023255552L;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -43441168:
                                                                        if (strA0t.equals("CS_STATS")) {
                                                                            j2 = OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case -28812351:
                                                                        if (strA0t.equals("MEMORY_STATS")) {
                                                                            j2 = 16;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 27346540:
                                                                        if (strA0t.equals("NETWORK_DETAILED_INFO")) {
                                                                            j2 = OdexSchemeArtXdex.STATE_PGO_NEEDED;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 269895273:
                                                                        if (strA0t.equals("PERF_EVENT_INFO")) {
                                                                            j2 = 4294967296L;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 571448759:
                                                                        if (strA0t.equals("THERMAL_STATS")) {
                                                                            j2 = 1048576;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 718373536:
                                                                        if (strA0t.equals("MQD_STATS")) {
                                                                            j2 = 9007199254740992L;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 984674983:
                                                                        if (strA0t.equals("FB4A_STARTUP_STATS")) {
                                                                            j2 = 134217728;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 995951645:
                                                                        if (strA0t.equals("STARTUP_STATS")) {
                                                                            j2 = OdexSchemeArtXdex.STATE_DEX2OAT_CLASSPATH_SET;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 1033951821:
                                                                        if (strA0t.equals("MSYS_INFO")) {
                                                                            j2 = 549755813888L;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 1141024406:
                                                                        if (strA0t.equals("FREE_MODE_STATS")) {
                                                                            j2 = 4398046511104L;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 1201328941:
                                                                        if (strA0t.equals("MCC_STATS")) {
                                                                            j2 = 4194304;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 1611131492:
                                                                        if (strA0t.equals("ACTIVE_TTRC_MARKERS")) {
                                                                            j2 = 536870912;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 1944958125:
                                                                        if (strA0t.equals("MOBILE_INFRA_MEMORY_STATS")) {
                                                                            j2 = 2251799813685248L;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 1969582070:
                                                                        if (strA0t.equals("DEX_INFO")) {
                                                                            j2 = OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 1977378860:
                                                                        if (strA0t.equals("STALL_TIME")) {
                                                                            j2 = 64;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 2072899336:
                                                                        if (strA0t.equals("CPU_STATS")) {
                                                                            j2 = 256;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                }
                                                            } else {
                                                                length3--;
                                                            }
                                                        } else if (zA1K) {
                                                            i10++;
                                                        } else {
                                                            z4 = true;
                                                        }
                                                    }
                                                    strA0t = AbstractC93754aD.A0t(str3.subSequence(i10, length3 + 1).toString());
                                                    switch (strA0t.hashCode()) {
                                                        case -2129307915:
                                                            break;
                                                        case -2093934753:
                                                            break;
                                                        case -1964062749:
                                                            break;
                                                        case -1822146064:
                                                            break;
                                                        case -1771237995:
                                                            break;
                                                        case -1726528474:
                                                            break;
                                                        case -1609001043:
                                                            break;
                                                        case -1459860282:
                                                            break;
                                                        case -1330171427:
                                                            break;
                                                        case -1272256340:
                                                            break;
                                                        case -1266624834:
                                                            break;
                                                        case -985198781:
                                                            break;
                                                        case -866856178:
                                                            break;
                                                        case -853405605:
                                                            break;
                                                        case -842266824:
                                                            break;
                                                        case -605708560:
                                                            break;
                                                        case -430672083:
                                                            break;
                                                        case -199656589:
                                                            break;
                                                        case -43441168:
                                                            break;
                                                        case -28812351:
                                                            break;
                                                        case 27346540:
                                                            break;
                                                        case 269895273:
                                                            break;
                                                        case 571448759:
                                                            break;
                                                        case 718373536:
                                                            break;
                                                        case 984674983:
                                                            break;
                                                        case 995951645:
                                                            break;
                                                        case 1033951821:
                                                            break;
                                                        case 1141024406:
                                                            break;
                                                        case 1201328941:
                                                            break;
                                                        case 1611131492:
                                                            break;
                                                        case 1944958125:
                                                            break;
                                                        case 1969582070:
                                                            break;
                                                        case 1977378860:
                                                            break;
                                                        case 2072899336:
                                                            break;
                                                    }
                                                }
                                                j |= j2;
                                            }
                                            if (j != 0) {
                                                C03G c03g = (C03G) this.A00;
                                                Object obj2 = c03g.element;
                                                Object obj3 = obj2;
                                                if (obj2 == null) {
                                                    TreeMap treeMap = new TreeMap();
                                                    c03g.element = treeMap;
                                                    obj3 = treeMap;
                                                }
                                                ((Map) obj3).put(Integer.valueOf(i9), Long.valueOf(j));
                                            }
                                        }
                                    }
                                    listA0t2 = C17700kr.A00;
                                    j = 0;
                                    while (i < r1) {
                                    }
                                    if (j != 0) {
                                    }
                                }
                            }
                        }
                    }
                    listA0t = C17700kr.A00;
                    strArrA1b = C18N.A1b(listA0t, 0);
                    if (strArrA1b.length == 2) {
                    }
                }
                return C0Es.A00;
            case 21:
                function0 = ((C24154BbD) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 22:
                c89744GnA0E = ((C24301Bda) A00(obj, this)).A00;
                c89744GnA0E.A00(obj);
                return C0Es.A00;
            case 23:
                throw AnonymousClass001.A0R("clickHandler");
            case 24:
                D3R d3r = (D3R) this.A00;
                AbstractC22357AkI.A1V(d3r.A04);
                D3R.A01(d3r, false);
                return C0Es.A00;
            case 25:
                c89744GnA0E = ((C24961BoE) A00(obj, this)).A00;
                c89744GnA0E.A00(obj);
                return C0Es.A00;
            case 26:
                c89744GnA0E = ((C25029BpK) A00(obj, this)).A04;
                c89744GnA0E.A00(obj);
                return C0Es.A00;
            case 28:
                C24750yX.A0G(obj, 0);
                c89744GnA0E = null;
                c89744GnA0E.A00(obj);
                return C0Es.A00;
            case 29:
                z = false;
                int iA01 = AbstractC22359AkK.A01((C112665Pu) obj);
                z3 = true;
                if (iA01 != 0) {
                    if (iA01 != 1) {
                        break;
                    }
                    c2jg = (C2JG) this.A00;
                    boolValueOf = Boolean.valueOf(z);
                    c2jg.A03(boolValueOf);
                    return Boolean.valueOf(z);
                }
                c2jg = (C2JG) this.A00;
                boolValueOf = Boolean.valueOf(z3);
                c2jg.A03(boolValueOf);
                return Boolean.valueOf(z);
            case 30:
                z3 = false;
                int iA012 = AbstractC22359AkK.A01((C112665Pu) obj);
                z = true;
                if (iA012 != 0) {
                    if (iA012 != 1 && iA012 != 3) {
                        z = false;
                        return Boolean.valueOf(z);
                    }
                    c2jg = (C2JG) this.A00;
                    boolValueOf = Boolean.valueOf(z3);
                    c2jg.A03(boolValueOf);
                    return Boolean.valueOf(z);
                }
                c2jg = (C2JG) this.A00;
                boolValueOf = Boolean.valueOf(z);
                c2jg.A03(boolValueOf);
                return Boolean.valueOf(z);
            case 31:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = ((IQB) this.A00).A01;
                if (onClickListener != null) {
                    AbstractC22354AkF.A15(onClickListener, c4b5A0F);
                }
                return C0Es.A00;
            case 32:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = ((IQB) this.A00).A00;
                if (onClickListener != null) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c4b5A0F = (C4b5) obj;
                C25010Bp1 c25010Bp1 = (C25010Bp1) this.A00;
                ArrayList arrayList = C25010Bp1.A05;
                onClickListener = c25010Bp1.A01;
                if (onClickListener != null) {
                }
                return C0Es.A00;
            case 34:
                EB9 eb9 = ((C25212BsP) this.A00).A00;
                if (eb9 != null) {
                    eb9.Bvx();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
                EB9 eb92 = ((C25212BsP) this.A00).A00;
                if (eb92 != null) {
                    eb92.BwL();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                EB9 eb93 = ((C25212BsP) this.A00).A00;
                if (eb93 != null) {
                    eb93.CUC();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C27257CrV c27257CrV = ((C38551IPs) this.A00).A01;
                N11 n11 = c27257CrV.A01;
                String str4 = c27257CrV.A02;
                FbUserSession fbUserSession3 = c27257CrV.A00;
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C24750yX.A0G(str4, 0);
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str4, "ent_app_id");
                C06T.A00(c06tA0Q, "YES", "iarc_rating_viewed_status");
                n11.A02.get();
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23799BMe.class, "QuicksilverGameRatingViewedMutation", null, "input", "fbandroid", 280114897, 384, 1616777841L, 1616777841L, false, true));
                C1OB c1ob = (C1OB) C1C7.A02(null, fbUserSession3, 16586);
                AbstractC93734aB.A1N(c99824lLA02, 216762292783668L);
                c1ob.A06(c99824lLA02);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ((Runnable) this.A00).run();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                NFY nfy = (NFY) this.A00;
                if (!nfy.A0Q) {
                    NFY.A01(EnumC46648MKa.MAIN_ONBOARDING_VIEW, nfy, "dismiss");
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            default:
                c89744GnA0E = ((C41681s6) A00(obj, this)).A0E(C38670IUl.class, "LandingPageSurveyOpenEndedQuestionComponent", 1345852158);
                c89744GnA0E.A00(obj);
                return C0Es.A00;
            case 44:
                ((InterfaceC09350Kg) A00(obj, this)).resumeWith(obj);
                return C0Es.A00;
            case 45:
                C189608wU c189608wUA0T = AbstractC165617oR.A0T(obj);
                AXA axa = AXA.A00;
                Object obj4 = this.A00;
                C22461Am1 c22461Am1 = new C22461Am1(obj4, 11);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 1648170822);
                try {
                    C28343DVm c28343DVm = new C28343DVm(c22461Am1, 22);
                    C06A c06a = c189608wUA0T.A03;
                    C06A c06aA08 = AbstractC22361AkM.A08(c189608wUA0T, axa, c28343DVm, (List) AbstractC165637oT.A0u(CallModel.class, c06a));
                    C02M.A00(429573234);
                    AXB axb = AXB.A00;
                    C22461Am1 c22461Am12 = new C22461Am1(obj4, 12);
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -1063894283);
                    try {
                        AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a), axb, new C28343DVm(c22461Am12, 23), c06aA08);
                        i2 = -1202756062;
                        C02M.A00(i2);
                        return C0Es.A00;
                    } catch (Throwable th) {
                        th = th;
                        i = -1135071020;
                        C02M.A00(i);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = -749030799;
                }
            case 46:
                C189608wU c189608wUA0T2 = AbstractC165617oR.A0T(obj);
                C30021E5k c30021E5k = new C072509z() { // from class: X.E5k
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj5) {
                        return ((CallModel) obj5).remoteParticipants;
                    }
                };
                C22461Am1 c22461Am13 = new C22461Am1(this.A00, 13);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 658256459);
                try {
                    C189608wU.A01(c189608wUA0T2, AbstractC165637oT.A0u(CallModel.class, c189608wUA0T2.A03), c30021E5k, new C28343DVm(c22461Am13, 24));
                    i2 = -1368530287;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th3) {
                    C02M.A00(-934759630);
                    throw th3;
                }
            case 47:
                C189608wU c189608wUA0T3 = AbstractC165617oR.A0T(obj);
                C30022E5l c30022E5l = new C072509z() { // from class: X.E5l
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj5) {
                        return AbstractC22355AkG.A0p(obj5);
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1792710486);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -1796190477);
                    try {
                        C06A c06a2 = c189608wUA0T3.A03;
                        C06A c06aA09 = AbstractC22361AkM.A09(c189608wUA0T3, c30022E5l, null, (List) AbstractC165637oT.A0u(State.class, c06a2));
                        C02M.A00(-1808376375);
                        C02M.A00(357904481);
                        C30023E5m c30023E5m = new C072509z() { // from class: X.E5m
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj5) {
                                return AbstractC22363AkO.A0j(obj5);
                            }
                        };
                        C02M.A05("SubscriptionInitializerV3.selectProperty", 561554489);
                        try {
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 51872192);
                            try {
                                AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a2), c30023E5m, null, c06aA09);
                                C02M.A00(-834089980);
                                C02M.A00(795974710);
                                C30024E5n c30024E5n = new C072509z() { // from class: X.E5n
                                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                    public Object get(Object obj5) {
                                        return Boolean.valueOf(((AudioModel) obj5).audioBufferingStarted);
                                    }
                                };
                                Object obj5 = this.A00;
                                C22461Am1 c22461Am14 = new C22461Am1(obj5, 15);
                                C02M.A05("SubscriptionInitializerV3.selectProperty", 1406989774);
                                try {
                                    AbstractC165637oT.A1Q(AbstractC165637oT.A0u(AudioModel.class, c06a2), c30024E5n, new C28343DVm(c22461Am14, 25), c06aA09);
                                    C02M.A00(1217054975);
                                    C28345DVo c28345DVo = new C28345DVo(obj5, 1);
                                    if (c189608wUA0T3.A00 != null) {
                                        throw AbstractC165607oQ.A10();
                                    }
                                    c189608wUA0T3.A00 = c28345DVo;
                                    return C0Es.A00;
                                } catch (Throwable th4) {
                                    th = th4;
                                    i = 1499603393;
                                    C02M.A00(i);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                C02M.A00(2000545991);
                                throw th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            i = 344520904;
                        }
                    } catch (Throwable th7) {
                        C02M.A00(1739294607);
                        throw th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    i = 800926256;
                }
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (AnonymousClass001.A1U(obj)) {
                    ((MetaAiRsysSdkRealTimeSession) this.A00).A04.A02("no_mic_access");
                }
                return C0Es.A00;
            case 49:
                InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) obj;
                C24750yX.A0G(interfaceC186928qq, 0);
                AudioApi audioApi = (AudioApi) InterfaceC186928qq.A00(AudioApi.CONVERTER, interfaceC186928qq);
                if (audioApi != null) {
                    audioApi.enableAudio(AbstractC16250gj.A1D((EnableAudioParameters) this.A00));
                }
                return C0Es.A00;
        }
    }
}
