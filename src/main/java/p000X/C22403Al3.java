package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.aiplugins.search.dialog.AISearchSourceBottomSheetDialogFragment;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestSuggestedAction;
import com.facebook.messaging.aibot.nux.CommunityAiBotMentionsNuxFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.aibot.psi.event.OnPSIQueryResultShared;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Al3 */
/* loaded from: classes6.dex */
public final class C22403Al3 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f883$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22403Al3(int i, Object obj, Object obj2) {
        super(1);
        this.f883$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A00(Object obj, C22403Al3 c22403Al3, int i) {
        C26T c26tA0Y;
        String str;
        String str2;
        ArrayList arrayListA0t;
        float f;
        int iOrdinal;
        String str3;
        int i2;
        ThreadKey threadKeyA0a;
        Function1 function1;
        Object objA00;
        C49412Fr c49412FrA0g;
        Object[] objArr;
        Object obj2;
        int i3;
        Function2 function2;
        String str4;
        Object objA09;
        C25250Bt5 c25250Bt5;
        switch (i) {
            case 28:
                C25502Bxe.A06(AbstractC22353AkE.A0R(c22403Al3.A01), (C57162hE) c22403Al3.A00);
                return C0Es.A00;
            case 29:
                C25503Bxf.A06(AbstractC22353AkE.A0R(c22403Al3.A01), (C57162hE) c22403Al3.A00);
                return C0Es.A00;
            case 30:
                C24462BgB c24462BgB = (C24462BgB) c22403Al3.A01;
                function2 = c24462BgB.A04;
                str4 = c24462BgB.A02.A03;
                objA09 = AbstractC22359AkK.A09(c22403Al3.A00);
                function2.invoke(str4, objA09);
                return C0Es.A00;
            case 31:
                function1 = (Function1) c22403Al3.A01;
                objA00 = c22403Al3.A00;
                function1.invoke(objA00);
                return C0Es.A00;
            case 32:
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) obj;
                boolean zA1b = AbstractC93734aB.A1b(interfaceC881248q);
                C25233Bsk c25233Bsk = (C25233Bsk) c22403Al3.A01;
                MigColorScheme migColorScheme = c25233Bsk.A04;
                int iBHB = migColorScheme.BHB();
                Integer num = C0RG.A00;
                C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2)), num, 100.0f, zA1b ? 1 : 0);
                long jA0E = AbstractC165627oS.A0E();
                Integer num2 = C0RG.A0G;
                C29X c29xA002 = C61682qx.A00(c29xA00, num2, zA1b ? 1 : 0, jA0E);
                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
                C23897BQa c23897BQa = c25233Bsk.A02;
                String str5 = "";
                if ((c23897BQa != null ? Integer.valueOf(c23897BQa.A04) : null) != null && (i2 = c23897BQa.A04) >= 0) {
                    C28u c28u = C28u.SPACE_BETWEEN;
                    C41681s6 c41681s6 = c2h4A0V.A00;
                    C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                    C29X c29xA003 = C61672qw.A00(AbstractC165637oT.A0Q(null, num, migColorScheme.BHB(), 2), num, 100.0f, zA1b ? 1 : 0);
                    C41681s6 c41681s62 = c2h4A0V2.A00;
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                    C41681s6 c41681s63 = c2h4A0V3.A00;
                    C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s63, migColorScheme, zA1b ? 1 : 0);
                    AbstractC22356AkH.A1P(c2heA0n, i2 == 1 ? AbstractC480029j.A08(c2h4A0V3, 2132018388) : AbstractC480029j.A09(c2h4A0V3, DAI.A02(C41681s6.A00(c41681s63), i2), 2132018382));
                    c2heA0n.A2U();
                    AbstractC49322Fi.A00(c2heA0n, AbstractC165637oT.A0O(null, num2, 10.0d, zA1b ? 1 : 0));
                    AbstractC93744aC.A1H(c2h4A0V3, c2heA0n);
                    c2h4A0V2.A00(C2H5.A06(c41681s62, c2h4A0V3, c29xA003));
                    C28u c28u2 = C28u.FLEX_END;
                    C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
                    int i4 = AbstractC93944aY.A00;
                    C141436jZ c141436jZ = new C141436jZ("");
                    c141436jZ.A06 = migColorScheme;
                    c141436jZ.A07 = "UgcInsightsSettingsComponentMigTitleBarActionButton";
                    c141436jZ.A04 = DSI.A01(c25233Bsk, 22);
                    AbstractC22353AkE.A1E(EnumC34131dQ.A4U, AbstractC165617oR.A0D(c25233Bsk.A00), c141436jZ);
                    c141436jZ.A09 = true;
                    c2h4A0V4.A00(new C114015Wm(c141436jZ).A03(c2h4A0V4.A00, migColorScheme.B7P(), 32));
                    c2h4A0V.A00(AbstractC22354AkF.A0c(C2H5.A0P(c41681s62, c2h4A0V4, c28u2), c41681s6, c2h4A0V2, null, c28u));
                }
                C41681s6 c41681s64 = c2h4A0V.A00;
                C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s64, migColorScheme, zA1b ? 1 : 0);
                c2heA0n2.A2I(true);
                if (c23897BQa == null || (str = c23897BQa.A07) == null) {
                    str = ConstantsKt.CAMERA_ID_FRONT;
                }
                if (c23897BQa == null || (str2 = c23897BQa.A09) == null) {
                    str2 = "";
                }
                if (c23897BQa != null && (str3 = c23897BQa.A08) != null) {
                    str5 = str3;
                }
                AbstractC22358AkJ.A1Q(c2heA0n2, AbstractC480029j.A0A(c2h4A0V, new Object[]{str, str2, str5}, 2132018383));
                long jA05 = AbstractC165617oR.A05();
                AbstractC49322Fi.A00(c2heA0n2, AbstractC22362AkN.A0Y(C61682qx.A00(null, num2, zA1b ? 1 : 0, jA05), AbstractC22353AkE.A0m(zA1b ? 1 : 0, AbstractC165627oS.A0H()), zA1b ? 1 : 0, jA05));
                AbstractC93744aC.A1H(c2h4A0V, c2heA0n2);
                C29Y c29y = C29X.A02;
                C29X c29xA0L = AbstractC165637oT.A0L(AbstractC165637oT.A0J(AbstractC93754aD.A0S(num, 100.0f, 0), 220.0d, 0), AbstractC165607oQ.A0r(0, AbstractC165627oS.A0H()), 0, AbstractC165617oR.A05());
                C41681s6 c41681s6AgU2 = c2h4A0V.AgU();
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s6AgU2);
                float f2 = AbstractC22358AkJ.A0J(c2h4A0V5.A00).widthPixels - (2.0f * 24.0f);
                int i5 = (int) (220.0f - 20.0f);
                MigColorScheme migColorScheme2 = c25233Bsk.A04;
                C23897BQa c23897BQa2 = c25233Bsk.A02;
                if (c23897BQa2 == null || !AbstractC18130li.A0Q(c23897BQa2.A06)) {
                    C18960nH.A0E("UgcInsightsSettingsComponent", AbstractC10760Rg.A0Z("getInsightsGraphData: ", c23897BQa2 != null ? c23897BQa2.A06 : null));
                    arrayListA0t = AnonymousClass001.A0t();
                } else {
                    arrayListA0t = c23897BQa2.A0A;
                    if (arrayListA0t.isEmpty()) {
                        int i6 = c23897BQa2.A02;
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        for (int i7 = c23897BQa2.A01; i6 <= i7; i7 -= 86400) {
                            String str6 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(AbstractC22355AkG.A04(i7)));
                            C24750yX.A0C(str6);
                            arrayListA0t2.add(C18O.A0y(str6, 0));
                        }
                        arrayListA0t = AnonymousClass001.A0v(arrayListA0t2);
                    }
                }
                int i8 = (int) f2;
                EnumC25998CMs enumC25998CMs = c25233Bsk.A03;
                if (enumC25998CMs == null || (iOrdinal = enumC25998CMs.ordinal()) == 0) {
                    f = 1.0f;
                } else if (iOrdinal == 1) {
                    f = 2.0f;
                } else if (iOrdinal == 2) {
                    f = 5.0f;
                } else {
                    if (iOrdinal != 3) {
                        throw C18N.A16();
                    }
                    f = 14.0f;
                }
                C24750yX.A0G(migColorScheme2, 1);
                C25254Bt9 c25254Bt9 = new C25254Bt9();
                c25254Bt9.A03 = migColorScheme2;
                c25254Bt9.A04 = arrayListA0t;
                c25254Bt9.A02 = i8;
                c25254Bt9.A01 = i5;
                c25254Bt9.A00 = f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V.A00(AbstractC165617oR.A0J(c25254Bt9, c41681s6AgU2, c2h4A0V5, c29xA0L));
                if (c23897BQa != null) {
                    int i9 = c23897BQa.A03;
                    if (Integer.valueOf(i9) != null && i9 >= 0) {
                        c2h4A0V.A00(C25233Bsk.A06(c2h4A0V, c25233Bsk, AbstractC480029j.A08(c2h4A0V, 2132018381), DAI.A02(C41681s6.A00(c41681s64), i9)));
                    }
                    int i10 = c23897BQa.A00;
                    if (Integer.valueOf(i10) != null && i10 >= 0) {
                        c2h4A0V.A00(C25233Bsk.A06(c2h4A0V, c25233Bsk, AbstractC480029j.A08(c2h4A0V, 2132018372), DAI.A02(C41681s6.A00(c41681s64), i10)));
                    }
                    int i11 = c23897BQa.A05;
                    if (Integer.valueOf(i11) != null && i11 > 0) {
                        c2h4A0V.A00(C25233Bsk.A06(c2h4A0V, c25233Bsk, AbstractC480029j.A08(c2h4A0V, 2132018386), String.valueOf(i11)));
                    }
                }
                return C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA002);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                InterfaceC881248q interfaceC881248q2 = (InterfaceC881248q) obj;
                boolean zA1b2 = AbstractC93734aB.A1b(interfaceC881248q2);
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                C29X c29xA0Q = AbstractC22362AkN.A0Q(AbstractC165637oT.A0K(C61682qx.A00(null, C0RG.A06, zA1b2 ? 1 : 0, C18O.A05(enumC45451zD)), AbstractC22353AkE.A0l(zA1b2 ? 1 : 0, AbstractC22359AkK.A06()), zA1b2 ? 1 : 0, C18O.A05(enumC45451zD)), AbstractC22354AkF.A00(), zA1b2 ? 1 : 0);
                C25233Bsk c25233Bsk2 = (C25233Bsk) c22403Al3.A01;
                MigColorScheme migColorScheme3 = c25233Bsk2.A04;
                int iAb7 = migColorScheme3.Ab7();
                Integer num3 = C0RG.A00;
                C29X c29xA0f = AbstractC22362AkN.A0f(c29xA0Q, num3, iAb7);
                C41681s6 c41681s6AgU3 = interfaceC881248q2.AgU();
                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s6AgU3);
                C41681s6 c41681s65 = c2h4A0V6.A00;
                C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s65);
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
                long jA052 = C18O.A05(enumC45451zD2);
                Integer num4 = C0RG.A0B;
                C29X c29xA004 = C61682qx.A00(null, num4, zA1b2 ? 1 : 0, jA052);
                Integer num5 = C0RG.A01;
                C29X c29xA005 = C61672qw.A00(c29xA004, num5, 1.0f, 1);
                C41681s6 c41681s66 = c2h4A0V7.A00;
                C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s66);
                C29X c29xA0c = AbstractC22362AkN.A0c(AbstractC22363AkO.A0O(null, num3, 32.0d, zA1b2 ? 1 : 0), enumC45451zD, num4, zA1b2 ? 1 : 0);
                C41681s6 c41681s67 = c2h4A0V8.A00;
                C2H4 c2h4A0V9 = AbstractC165627oS.A0V(c41681s67);
                C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V9, zA1b2 ? 1 : 0);
                AbstractC22353AkE.A1D(EnumC34131dQ.A4w, AbstractC165617oR.A0D(c25233Bsk2.A00), c49312FhA0V, migColorScheme3.B7P());
                c49312FhA0V.A0R();
                c49312FhA0V.A0v(4.0f);
                c49312FhA0V.A0G();
                c49312FhA0V.A0a(32.0f);
                c49312FhA0V.A0p(32.0f);
                AbstractC165627oS.A1I(c49312FhA0V.A2N(), c41681s67, c2h4A0V9, c2h4A0V8, c29xA0c);
                long jA053 = C18O.A05(enumC45451zD2);
                long jA0F = AbstractC165627oS.A0F();
                Integer num6 = C0RG.A0H;
                C29X c29xA0M = AbstractC22361AkM.A0M(C61682qx.A00(null, num6, zA1b2 ? 1 : 0, jA0F), AbstractC165607oQ.A0s(num4, zA1b2 ? 1 : 0, jA053), num5, 1.0f, 1);
                C2H4 c2h4A0V10 = AbstractC165627oS.A0V(c41681s67);
                C29X c29xA006 = C61672qw.A00(AbstractC22362AkN.A0c(null, enumC45451zD2, num4, zA1b2 ? 1 : 0), num5, 1.0f, 1);
                C41681s6 c41681s68 = c2h4A0V10.A00;
                C2H4 c2h4A0V11 = AbstractC165627oS.A0V(c41681s68);
                C2HE c2heA0n3 = AbstractC165607oQ.A0n(c2h4A0V11.A00, migColorScheme3, zA1b2 ? 1 : 0);
                AbstractC165607oQ.A1S(c2heA0n3, c2h4A0V11, 2132018393);
                c2heA0n3.A2X();
                c2heA0n3.A2U();
                c2heA0n3.A2R();
                AbstractC165627oS.A1H(c2heA0n3.A2N(), c41681s68, c2h4A0V11, c2h4A0V10, c29xA006);
                C29X c29xA0M2 = AbstractC22361AkM.A0M(AbstractC22363AkO.A0K(null, enumC45451zD2, zA1b2 ? 1 : 0), AbstractC165607oQ.A0s(num4, zA1b2 ? 1 : 0, C18O.A05(enumC45451zD2)), num5, 1.0f, 1);
                C2H4 c2h4A0V12 = AbstractC165627oS.A0V(c41681s68);
                C2HE c2heA0n4 = AbstractC165607oQ.A0n(c2h4A0V12.A00, migColorScheme3, zA1b2 ? 1 : 0);
                AbstractC165607oQ.A1S(c2heA0n4, c2h4A0V12, 2132018390);
                c2heA0n4.A2Z();
                C29V c29v = C29V.A0B;
                c2heA0n4.A2n(c29v);
                c2heA0n4.A2R();
                AbstractC93744aC.A1H(c2h4A0V12, c2heA0n4);
                AbstractC165627oS.A1I(C2H5.A0Y(c41681s68, c2h4A0V12, c29xA0M2), c41681s67, c2h4A0V10, c2h4A0V8, c29xA0M);
                if (c25233Bsk2.A0F) {
                    C29X c29xA0M3 = AbstractC22361AkM.A0M(C61682qx.A00(null, num6, zA1b2 ? 1 : 0, jA0F), AbstractC165607oQ.A0s(num4, zA1b2 ? 1 : 0, C18O.A05(enumC45451zD2)), num5, 1.0f, 1);
                    C2H4 c2h4A0V13 = AbstractC165627oS.A0V(c41681s67);
                    c26tA0Y = AbstractC165607oQ.A0Y(new C9NO(AbstractC165607oQ.A0b(C29962E3d.A00(c25233Bsk2, 6)), null, C9YR.A04, migColorScheme3, AbstractC480029j.A08(c2h4A0V13, 2132018392), true), c41681s67, c2h4A0V13, c29xA0M3);
                } else {
                    c26tA0Y = null;
                }
                AbstractC165627oS.A1H(c26tA0Y, c41681s66, c2h4A0V8, c2h4A0V7, c29xA005);
                C29X c29xA007 = C61672qw.A00(AbstractC22362AkN.A0c(null, enumC45451zD2, num4, zA1b2 ? 1 : 0), num5, 1.0f, 1);
                C2H4 c2h4A0V14 = AbstractC165627oS.A0V(c41681s66);
                AbstractC165627oS.A1H(new C25098BqR(null, c29v, DSI.A01(c25233Bsk2, 23), EnumC94054aj.A02, migColorScheme3, AbstractC480029j.A08(c2h4A0V14, 2132018391), AbstractC480029j.A08(c2h4A0V14, 2132018391), null, null, true), c41681s66, c2h4A0V14, c2h4A0V7, c29xA007);
                AbstractC22353AkE.A1I(c41681s65, c2h4A0V7, c2h4A0V6);
                return C2H5.A0a(c41681s6AgU3, c2h4A0V6, c29xA0f);
            case 34:
                function1 = (Function1) c22403Al3.A00;
                objA00 = c22403Al3.A01;
                function1.invoke(objA00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C25213BsQ c25213BsQ = (C25213BsQ) c22403Al3.A01;
                long j = C25213BsQ.A04;
                function1 = c25213BsQ.A02;
                objA00 = ((CK3) c22403Al3.A00).name();
                function1.invoke(objA00);
                return C0Es.A00;
            case 36:
                C25503Bxf.A07(((C2H4) c22403Al3.A01).A00, (C57162hE) AbstractC22352AkD.A0n(c22403Al3.A00), AbstractC22356AkH.A0v(obj));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24578Bi3 c24578Bi3 = (C24578Bi3) c22403Al3.A01;
                D8F d8f = c24578Bi3.A02;
                long jA0A = AbstractC22360AkL.A0A(c24578Bi3.A04);
                C2ON c2on = c24578Bi3.A00;
                C2JG c2jg = (C2JG) c22403Al3.A00;
                Object objA002 = c2jg.A00();
                C24750yX.A0G(objA002, 2);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d8f.A00), "gen_ai_studio_msgr_creation_client_event");
                if (c62112rgA0A.isSampled()) {
                    AbstractC22361AkM.A1A(c62112rgA0A, "remix_creation_screen_text_box_send_clicked", jA0A);
                    c62112rgA0A.A5q(c2on, "entrypoint");
                    AbstractC22363AkO.A1G(c62112rgA0A, "suggestion_text", objA002);
                }
                function1 = c24578Bi3.A05;
                objA00 = c2jg.A00();
                function1.invoke(objA00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Iterable iterable = (Iterable) obj;
                C24750yX.A0G(iterable, 0);
                Object objA0O = AbstractC12100Xa.A0O(iterable);
                if (objA0O != null) {
                    C24829Bm6 c24829Bm6 = (C24829Bm6) c22403Al3.A01;
                    List list = (List) c22403Al3.A00;
                    if (!objA0O.equals(c24829Bm6.A04)) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (C24750yX.areEqual(((CZ0) next).A01, objA0O)) {
                                    if (next != null) {
                                        c24829Bm6.A0A.invoke(next);
                                    }
                                }
                            }
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C4b5 c4b5 = (C4b5) obj;
                C24750yX.A0G(c4b5, 0);
                C24173BbW c24173BbW = (C24173BbW) c22403Al3.A01;
                C479229a c479229a = (C479229a) c22403Al3.A00;
                View viewA00 = c4b5.A00();
                GQ3 gq3A0f = AbstractC22359AkK.A0f();
                MigColorScheme migColorScheme4 = c24173BbW.A00;
                EOX eoxA01 = gq3A0f.A01(viewA00, migColorScheme4);
                K2O k2o = eoxA01.A04;
                C24750yX.A0C(k2o);
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                AbstractC22359AkK.A18(k2o.add(0, 1, 0, AbstractC480029j.A08(c479229a, 2132026403)), EnumC34131dQ.A31, c45761zkA0O, migColorScheme4);
                AbstractC22359AkK.A18(k2o.add(0, 0, 1, AbstractC480029j.A08(c479229a, 2132026405)), EnumC34131dQ.A6h, c45761zkA0O, migColorScheme4);
                eoxA01.A01 = new C27941DFo(c24173BbW, 0);
                ((JY9) eoxA01).A00 = new C34531Gb3(c24173BbW, 0);
                eoxA01.A00();
                AbstractC165617oR.A1Z(c24173BbW.A02, true);
                eoxA01.A01();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                String str7 = ((C24174BbX) c22403Al3.A01).A00.A01;
                InterfaceC881248q interfaceC881248q3 = (InterfaceC881248q) c22403Al3.A00;
                if (AbstractC18130li.A0Q(str7)) {
                    C18960nH.A0F("DigestPostActionComponent", "URL is blank, cannot launch");
                } else {
                    try {
                        AbstractC10200Or.A01(interfaceC881248q3.AgU().A0C, new Intent("android.intent.action.VIEW", C0C4.A04(str7)));
                    } catch (Exception e) {
                        C18960nH.A0H("DigestPostActionComponent", AbstractC10760Rg.A0Z("Failed to launch URL: ", str7), e);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                MetaAiDigestSuggestedAction metaAiDigestSuggestedAction = (MetaAiDigestSuggestedAction) c22403Al3.A00;
                if (metaAiDigestSuggestedAction != null) {
                    C25089BqI c25089BqI = (C25089BqI) c22403Al3.A01;
                    long j2 = C25089BqI.A09;
                    function2 = c25089BqI.A07;
                    str4 = metaAiDigestSuggestedAction.A01;
                    objA09 = c25089BqI.A02;
                    function2.invoke(str4, objA09);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C25250Bt5 c25250Bt52 = (C25250Bt5) c22403Al3.A01;
                objArr = new Object[]{c25250Bt52.A01};
                obj2 = c22403Al3.A00;
                i3 = 20;
                c25250Bt5 = c25250Bt52;
                C22476AmG.A02(c49412FrA0g, c25250Bt5, obj2, objArr, i3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                function1 = ((C195419Jo) c22403Al3.A01).A01;
                objA00 = ((C2H4) c22403Al3.A00).A00;
                function1.invoke(objA00);
                return C0Es.A00;
            case 44:
                C2J8 c2j8 = (C2J8) c22403Al3.A00;
                C25112Bqf c25112Bqf = (C25112Bqf) c22403Al3.A01;
                FbUserSession fbUserSession = c25112Bqf.A02;
                ThreadKey threadKey = c25112Bqf.A04;
                C24750yX.A0G(fbUserSession, 0);
                C2J8.A0A(null, C2J9.A00(threadKey), c2j8, AbstractC165647oU.A0W(threadKey), "edit_with_ai", 1, 26);
                return C0Es.A00;
            case 45:
                C23098Ax4 c23098Ax4 = ((C24466BgF) c22403Al3.A01).A02;
                Object obj3 = c22403Al3.A00;
                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22434AlY(obj3, c23098Ax4, null, 30), AbstractC22353AkE.A15(c23098Ax4, obj3, 0), 2);
                return C0Es.A00;
            case 46:
                CommunityAiBotMentionsNuxFragment communityAiBotMentionsNuxFragment = (CommunityAiBotMentionsNuxFragment) c22403Al3.A01;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C2J8 c2j82 = communityAiBotMentionsNuxFragment.A02;
                if (c2j82 == null) {
                    C24750yX.A0O("logger");
                    throw C0RU.createAndThrow();
                }
                FbUserSession fbUserSession2 = (FbUserSession) c22403Al3.A00;
                Bundle bundle = communityAiBotMentionsNuxFragment.mArguments;
                C2ON c2onA0H = AbstractC22356AkH.A0H(bundle != null ? bundle.getSerializable("arg_entry_point") : null);
                Bundle bundle2 = communityAiBotMentionsNuxFragment.mArguments;
                if (bundle2 == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle2, "arg_thread_key")) == null) {
                    threadKeyA0a = null;
                }
                c2j82.A0X(c2onA0H, fbUserSession2, threadKeyA0a, false);
                return C0Es.A00;
            case 47:
                if (AnonymousClass001.A1U(obj)) {
                    C42702KHu.A01((C42702KHu) c22403Al3.A01, (OnPSIQueryResultShared) c22403Al3.A00);
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (!C18O.A1Y(obj, false)) {
                    C28358DWb c28358DWb = (C28358DWb) c22403Al3.A01;
                    int i12 = C28358DWb.A0c;
                    if (c28358DWb.A01 == null || c28358DWb.A03 == null) {
                        c28358DWb.AMG(C74E.A04, 100.0f);
                    }
                    C74E c74e = C74E.A04;
                    c28358DWb.A0I = c74e;
                    Fragment fragment = c28358DWb.A03;
                    AbstractC22361AkM.A0x(fragment instanceof C25859CHf ? 1 : 0, fragment);
                    EBH.A00(c28358DWb.A0J);
                    DAV.A02(c28358DWb, true).A09(true);
                    ((C43021uj) C273418w.A0D(c28358DWb.A0D)).A03(true);
                    LinearLayout linearLayout = c28358DWb.A02;
                    if (linearLayout != null) {
                        linearLayout.post(new RunnableC28578Dd6(c28358DWb));
                    }
                    C28358DWb.A08(c28358DWb, c74e);
                    C28358DWb.A03((BT1) c22403Al3.A00, c28358DWb, false);
                }
                return C0Es.A00;
            default:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C25264BtK c25264BtK = (C25264BtK) c22403Al3.A01;
                long j3 = C25264BtK.A01;
                objArr = new Object[]{c25264BtK.A00};
                obj2 = c22403Al3.A00;
                i3 = 22;
                c25250Bt5 = c25264BtK;
                C22476AmG.A02(c49412FrA0g, c25250Bt5, obj2, objArr, i3);
                return C0Es.A00;
        }
    }

    public static Object A01(C22403Al3 c22403Al3) {
        C25227Bse c25227Bse = (C25227Bse) c22403Al3.A01;
        CZN czn = c25227Bse.A08;
        long j = c25227Bse.A02;
        czn.A00(j, c25227Bse.A0G, null);
        C0M4 c0m4 = ((C273418w) c22403Al3.A00).A00;
        D9J d9j = (D9J) c0m4.get();
        long j2 = c25227Bse.A00;
        String str = c25227Bse.A0H;
        String str2 = c25227Bse.A0D;
        int i = c25227Bse.A01;
        CNF cnf = c25227Bse.A06;
        CNE cneA09 = AbstractC22362AkN.A09(c25227Bse.A0B);
        C2ON c2on = c25227Bse.A05;
        d9j.A02(cneA09, c2on, cnf, str, str2, c25227Bse.A0E, i, j2);
        if (c25227Bse.A0J && c25227Bse.A0I) {
            D9J d9j2 = (D9J) c0m4.get();
            String strValueOf = String.valueOf(j);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d9j2.A00), "messenger_ai_home_agent_click");
            if (c62112rgA0A.isSampled()) {
                AbstractC22361AkM.A19(c62112rgA0A, AbstractC22358AkJ.A0t(strValueOf), str, str2);
                c62112rgA0A.A0G("screen_type");
                c62112rgA0A.A7f("extra_section_name", "SUGGESTED");
                AbstractC22356AkH.A16(c2on, c62112rgA0A);
            }
        }
        return C0Es.A00;
    }

    public static C22403Al3 A02(Object obj, Object obj2, int i) {
        return new C22403Al3(i, obj, obj2);
    }

    private final void A03(C30501Oc c30501Oc) {
        C24750yX.A0G(c30501Oc, 0);
        InterfaceC90574Ko interfaceC90574Ko = C30511Od.A00;
        c30501Oc.A00(interfaceC90574Ko);
        c30501Oc.A00(interfaceC90574Ko);
        c30501Oc.A00(interfaceC90574Ko);
        C142616lk c142616lk = (C142616lk) this.A01;
        ThreadKey threadKey = c142616lk.A0u;
        c30501Oc.A00(new C87I(threadKey));
        FbUserSession fbUserSession = c142616lk.A0r;
        c30501Oc.A00(new C6VZ(fbUserSession));
        c30501Oc.A00(new C87J(fbUserSession, threadKey));
        c30501Oc.A00(interfaceC90574Ko);
        c30501Oc.A00((InterfaceC90574Ko) this.A00);
        c30501Oc.A00(new InterfaceC90574Ko(c142616lk.A0o, fbUserSession, threadKey) { // from class: X.87K
            public final Context A00;
            public final FbUserSession A01;
            public final ThreadKey A02;

            public C87K(Context context, FbUserSession fbUserSession2, ThreadKey threadKey2) {
                this.A00 = context;
                this.A01 = fbUserSession2;
                this.A02 = threadKey2;
            }

            @Override // p000X.InterfaceC90574Ko
            public boolean isEnabled() {
                return false;
            }
        });
        c30501Oc.A00(new C144096oG(fbUserSession2));
        c30501Oc.A00(new C87L(fbUserSession2, threadKey2));
        c30501Oc.A00(interfaceC90574Ko);
        c30501Oc.A00(new C87M(fbUserSession2, threadKey2));
        c30501Oc.A00(new C135066Vc(fbUserSession2));
        c30501Oc.A00(interfaceC90574Ko);
        c30501Oc.A00(new C87N(threadKey2));
        c30501Oc.A00(new C144146oL(fbUserSession2, threadKey2));
        c30501Oc.A00(new C144156oM(fbUserSession2));
        c30501Oc.A00(new C87O(threadKey2));
        c30501Oc.A00(new C87P(threadKey2));
        C28402DZn c28402DZn = new C28402DZn();
        c28402DZn.A00 = fbUserSession2;
        c28402DZn.A01 = threadKey2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30501Oc.A00(c28402DZn);
        C28404DZp.A00(fbUserSession2, c30501Oc, interfaceC90574Ko);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C4b5 c4b5A0F;
        C25197Bs2 c25197Bs2;
        D9J d9j;
        long j;
        String str;
        String str2;
        int i;
        CNF cnf;
        CNE cneA09;
        C2ON c2on;
        String str3;
        D9J d9j2;
        long j2;
        String str4;
        String str5;
        int i2;
        CNF cnf2;
        CNE cneA092;
        C2ON c2on2;
        String str6;
        A1L a1l;
        FbUserSession fbUserSession;
        Context contextA09;
        Uri uri;
        String str7;
        String str8;
        C30511Od c30511Od;
        C30501Oc c30501Oc;
        GRX grx;
        int i3;
        int i4 = this.f883$t;
        switch (i4) {
            case 0:
                Map mapA0y = AbstractC22355AkG.A0y(obj);
                C2JH c2jh = (C2JH) this.A00;
                mapA0y.put("state", c2jh);
                Function0 function0 = c2jh.A00;
                mapA0y.put("state.owner", function0 != null ? function0.invoke() : null);
                C81873r0 c81873r0 = (C81873r0) this.A01;
                mapA0y.put("reader.treeId", Integer.valueOf(c81873r0.A00));
                Function1 function1 = c81873r0.A02;
                if (function1 != null) {
                    function1.invoke(mapA0y);
                }
                return C0Es.A00;
            case 1:
                long j3 = ((C41735Jmg) obj).A00;
                C26742Cip c26742Cip = new C26742Cip();
                C41722JmS c41722JmS = (C41722JmS) this.A00;
                Function1 function12 = ((C25272BtS) this.A01).A02;
                BSM bsm = c26742Cip.A00;
                bsm.A00 = j3;
                function12.invoke(c26742Cip);
                return new BTS(c41722JmS, (List) bsm.A01);
            case 2:
                C24750yX.A0G(obj, 0);
                TMx tMx = (TMx) ((Function1) this.A01).invoke(obj);
                if (tMx == null) {
                    tMx = (TMx) ((Function1) this.A00).invoke(obj);
                }
                return new TMx(tMx.A00);
            case 3:
                grx = (GRX) AbstractC29061Hl.A04(AbstractC22354AkF.A03(this.A00), (AnonymousClass473) this.A01, 99908);
                i3 = 63;
                grx.A04(i3);
                return C0Es.A00;
            case 4:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                AbstractC165607oQ.A1O((C41681s6) this.A00);
                grx = (GRX) AbstractC29061Hl.A06(anonymousClass473, 99908);
                i3 = 64;
                grx.A04(i3);
                return C0Es.A00;
            case 5:
                boolean zA1V = false;
                C24750yX.A0G(obj, 0);
                if (obj instanceof C1719880y) {
                    AnonymousClass710 anonymousClass710 = (AnonymousClass710) this.A01;
                    if (anonymousClass710 != null) {
                        zA1V = AbstractC165627oS.A1V(anonymousClass710.A04 ? 1 : 0);
                    }
                } else if (obj instanceof C168887v0) {
                    zA1V = ((AnonymousClass704) this.A00).A02;
                }
                return Boolean.valueOf(zA1V);
            case 6:
                C30501Oc c30501Oc2 = (C30501Oc) obj;
                C24750yX.A0G(c30501Oc2, 0);
                c30511Od = C30511Od.A00;
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                InterfaceC165497o5 interfaceC165497o5 = (InterfaceC165497o5) this.A00;
                c30501Oc2.A00(interfaceC165497o5);
                c30501Oc2.A00(c30511Od);
                C142626ll c142626ll = (C142626ll) this.A01;
                ThreadKey threadKey = c142626ll.A0q;
                FbUserSession fbUserSession2 = c142626ll.A0n;
                c30501Oc2.A00(new C143936o0(fbUserSession2, threadKey));
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(new C143946o1(c142626ll.A0w));
                c30501Oc2.A00(new C143956o2(fbUserSession2, c142626ll.A0u));
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(new C143966o3(c142626ll.A0t));
                c30501Oc2.A00(new C143976o4(threadKey, c142626ll.A0s));
                Context context = c142626ll.A0k;
                c30501Oc2.A00(new C143986o5(context, fbUserSession2, threadKey));
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(new C143996o6(fbUserSession2, threadKey));
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(new C144006o7(fbUserSession2, threadKey));
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(new C144016o8(context, fbUserSession2, threadKey));
                c30501Oc2.A00(new C144026o9(fbUserSession2));
                c30501Oc2.A00(new C39641oA(fbUserSession2));
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(new C39661oC(fbUserSession2));
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(c30511Od);
                c30501Oc2.A00(new C144036oA(fbUserSession2));
                c30501Oc2.A00(new C144046oB(context, fbUserSession2, interfaceC165497o5.B4o()));
                c30501Oc = c30501Oc2;
                c30501Oc.A00(c30511Od);
                return C0Es.A00;
            case 7:
                C30501Oc c30501Oc3 = (C30501Oc) obj;
                C24750yX.A0G(c30501Oc3, 0);
                C30511Od c30511Od2 = C30511Od.A00;
                AbstractC22360AkL.A1L(c30501Oc3, c30511Od2);
                c30501Oc3.A00(c30511Od2);
                C142626ll c142626ll2 = (C142626ll) this.A01;
                ThreadKey threadKey2 = c142626ll2.A0q;
                c30501Oc3.A00(new C144086oF(threadKey2));
                c30501Oc3.A00((InterfaceC90574Ko) this.A00);
                FbUserSession fbUserSession3 = c142626ll2.A0n;
                c30501Oc3.A00(new C144096oG(fbUserSession3));
                c30501Oc3.A00(new C144106oH(fbUserSession3, threadKey2));
                c30501Oc3.A00(new C144116oI(fbUserSession3, threadKey2));
                c30501Oc3.A00(new C144126oJ(fbUserSession3, threadKey2));
                c30501Oc3.A00(c30511Od2);
                c30501Oc3.A00(new C144136oK(fbUserSession3, threadKey2));
                c30501Oc3.A00(new C144146oL(fbUserSession3, threadKey2));
                c30501Oc3.A00(new C144156oM(fbUserSession3));
                C28404DZp.A00(fbUserSession3, c30501Oc3, c30511Od2);
                return C0Es.A00;
            case 8:
                C30501Oc c30501Oc4 = (C30501Oc) obj;
                C24750yX.A0G(c30501Oc4, 0);
                c30511Od = C30511Od.A00;
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                C142616lk c142616lk = (C142616lk) this.A01;
                ThreadKey threadKey3 = c142616lk.A0u;
                FbUserSession fbUserSession4 = c142616lk.A0r;
                c30501Oc4.A00(new C143936o0(fbUserSession4, threadKey3));
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                InterfaceC165497o5 interfaceC165497o52 = (InterfaceC165497o5) this.A00;
                c30501Oc4.A00(interfaceC165497o52);
                c30501Oc4.A00(new C143946o1(c142616lk.A0x));
                Context context2 = c142616lk.A0o;
                c30501Oc4.A00(new C143986o5(context2, fbUserSession4, threadKey3));
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(new C143996o6(fbUserSession4, threadKey3));
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(new C39641oA(fbUserSession4));
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(new C87E(fbUserSession4, threadKey3));
                c30501Oc4.A00(new C39661oC(fbUserSession4));
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(new C87F(fbUserSession4));
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(new C144116oI(fbUserSession4, threadKey3));
                c30501Oc4.A00(new C87G(threadKey3));
                c30501Oc4.A00(new C87G(threadKey3));
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(c30511Od);
                c30501Oc4.A00(new C87H(fbUserSession4));
                c30501Oc4.A00(new C144036oA(fbUserSession4));
                c30501Oc4.A00(new C144046oB(context2, fbUserSession4, interfaceC165497o52.B4o()));
                c30501Oc4.A00(c30511Od);
                c30501Oc = c30501Oc4;
                c30501Oc.A00(c30511Od);
                return C0Es.A00;
            case 9:
                A03((C30501Oc) obj);
                return C0Es.A00;
            case 10:
                AISearchSourceBottomSheetDialogFragment aISearchSourceBottomSheetDialogFragment = (AISearchSourceBottomSheetDialogFragment) this.A01;
                AISearchSourceBottomSheetDialogFragment.A06((C41681s6) this.A00, aISearchSourceBottomSheetDialogFragment, aISearchSourceBottomSheetDialogFragment.A03);
                return C0Es.A00;
            case 11:
                C2H4 c2h4 = (C2H4) this.A00;
                C25193Bry c25193Bry = (C25193Bry) this.A01;
                c25193Bry.A03.invoke();
                a1l = A1L.A00;
                fbUserSession = c25193Bry.A02;
                contextA09 = AbstractC22353AkE.A09(c2h4);
                uri = c25193Bry.A00;
                str7 = null;
                str8 = null;
                a1l.A00(contextA09, uri, fbUserSession, str7, str8);
                return C0Es.A00;
            case 12:
                C2H4 c2h42 = (C2H4) this.A00;
                C25193Bry c25193Bry2 = (C25193Bry) this.A01;
                c25193Bry2.A04.invoke();
                a1l = A1L.A00;
                fbUserSession = c25193Bry2.A02;
                contextA09 = AbstractC22353AkE.A09(c2h42);
                uri = c25193Bry2.A01;
                str7 = null;
                str8 = null;
                a1l.A00(contextA09, uri, fbUserSession, str7, str8);
                return C0Es.A00;
            case 13:
                C2H4 c2h43 = (C2H4) this.A00;
                C9OS c9os = (C9OS) this.A01;
                boolean z = C9OS.A0H;
                c9os.A0E.invoke();
                a1l = A1L.A00;
                fbUserSession = c9os.A04;
                contextA09 = AbstractC22353AkE.A09(c2h43);
                uri = c9os.A02;
                str7 = c9os.A08;
                str8 = c9os.A07;
                a1l.A00(contextA09, uri, fbUserSession, str7, str8);
                return C0Es.A00;
            case 14:
                C2H4 c2h44 = (C2H4) this.A00;
                C9LC c9lc = (C9LC) this.A01;
                c9lc.A04.invoke();
                a1l = A1L.A00;
                fbUserSession = c9lc.A01;
                contextA09 = AbstractC22353AkE.A09(c2h44);
                uri = c9lc.A00;
                str7 = null;
                str8 = null;
                a1l.A00(contextA09, uri, fbUserSession, str7, str8);
                return C0Es.A00;
            case 15:
                C25200BsC c25200BsC = (C25200BsC) this.A01;
                c25200BsC.A07.A00(c25200BsC.A02, c25200BsC.A0E, null);
                d9j2 = (D9J) AbstractC165617oR.A0o(this.A00);
                j2 = c25200BsC.A00;
                str4 = c25200BsC.A0B;
                str5 = c25200BsC.A0C;
                i2 = c25200BsC.A01;
                cnf2 = c25200BsC.A05;
                cneA092 = AbstractC22362AkN.A09(c25200BsC.A09);
                c2on2 = c25200BsC.A04;
                str6 = c25200BsC.A0D;
                d9j2.A02(cneA092, c2on2, cnf2, str4, str5, str6, i2, j2);
                return C0Es.A00;
            case 16:
                d9j = (D9J) AbstractC165617oR.A0o(this.A00);
                C25200BsC c25200BsC2 = (C25200BsC) this.A01;
                j = c25200BsC2.A00;
                str = c25200BsC2.A0B;
                str2 = c25200BsC2.A0C;
                i = c25200BsC2.A01;
                cnf = c25200BsC2.A05;
                cneA09 = AbstractC22362AkN.A09(c25200BsC2.A09);
                c2on = c25200BsC2.A04;
                str3 = c25200BsC2.A0D;
                d9j.A03(cneA09, c2on, cnf, str, str2, str3, i, j);
                return C0Es.A00;
            case 17:
                C24750yX.A0G(obj, 0);
                C25225Bsc c25225Bsc = (C25225Bsc) this.A01;
                c25225Bsc.A09.A00(c25225Bsc.A02, c25225Bsc.A0G, null);
                d9j2 = (D9J) this.A00;
                j2 = c25225Bsc.A00;
                str4 = c25225Bsc.A0D;
                str5 = c25225Bsc.A0E;
                i2 = c25225Bsc.A01;
                cnf2 = c25225Bsc.A06;
                cneA092 = AbstractC22362AkN.A09(c25225Bsc.A0C);
                c2on2 = c25225Bsc.A05;
                str6 = c25225Bsc.A0F;
                d9j2.A02(cneA092, c2on2, cnf2, str4, str5, str6, i2, j2);
                return C0Es.A00;
            case 18:
                d9j = (D9J) this.A00;
                C25225Bsc c25225Bsc2 = (C25225Bsc) this.A01;
                j = c25225Bsc2.A00;
                str = c25225Bsc2.A0D;
                str2 = c25225Bsc2.A0E;
                i = c25225Bsc2.A01;
                cnf = c25225Bsc2.A06;
                cneA09 = AbstractC22362AkN.A09(c25225Bsc2.A0C);
                c2on = c25225Bsc2.A05;
                str3 = c25225Bsc2.A0F;
                d9j.A03(cneA09, c2on, cnf, str, str2, str3, i, j);
                return C0Es.A00;
            case 19:
                DA3 da3 = (DA3) AbstractC165617oR.A0o(this.A00);
                C2ON c2on3 = C2ON.A05;
                C56332fO c56332fOA01 = DA3.A01(da3);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22359AkK.A1E(c2on3, c56332fOA01, "ai_home_create_entry_shown");
                    c56332fOA01.Beo();
                }
                return C0Es.A00;
            case 20:
                CZN czn = ((C24169BbS) this.A01).A01;
                C2ON c2on4 = C2ON.A05;
                czn.A01(c2on4);
                C56332fO c56332fOA012 = DA3.A01((DA3) AbstractC165617oR.A0o(this.A00));
                if (C0JZ.A00(c56332fOA012)) {
                    AbstractC22359AkK.A1E(c2on4, c56332fOA012, "ai_home_create_button_clicked");
                    c56332fOA012.Beo();
                }
                return C0Es.A00;
            case 21:
                return A01(this);
            case 22:
                List<C22795Arn> list = (List) this.A00;
                C25135Br2 c25135Br2 = (C25135Br2) this.A01;
                for (C22795Arn c22795Arn : list) {
                    D9J d9j3 = c25135Br2.A04;
                    String str9 = c22795Arn.A06;
                    String str10 = c22795Arn.A09;
                    C24750yX.A0I(str9, str10);
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d9j3.A00), "messenger_ai_home_topic_impression");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("topic_name", str9);
                        c62112rgA0A.A7f("topic_id", str10);
                        c62112rgA0A.Beo();
                    }
                }
                return C0Es.A00;
            case 23:
                c4b5A0F = (C4b5) obj;
                c25197Bs2 = (C25197Bs2) this.A01;
                C24750yX.A0F(c4b5A0F);
                C25197Bs2.A05(c4b5A0F, c25197Bs2, (C34781ei) this.A00);
                return C0Es.A00;
            case 24:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                c25197Bs2 = (C25197Bs2) this.A01;
                C25197Bs2.A05(c4b5A0F, c25197Bs2, (C34781ei) this.A00);
                return C0Es.A00;
            case 25:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C0CN c0cn = new C0CN();
                Object[] objArrA1a = AbstractC22352AkD.A1a();
                C25276Btd c25276Btd = (C25276Btd) this.A01;
                c49412FrA0g.A02(C22602AoL.A01(c25276Btd, 8), objArrA1a);
                C49352Fl.A01(c25276Btd.A02, c49412FrA0g, new C30002E4r(1, c25276Btd, this.A00, c0cn));
                return C0Es.A00;
            case 26:
                ((C25107Bqa) this.A01).A08.invoke(AbstractC22352AkD.A0n(this.A00));
                return C0Es.A00;
            case 27:
                String strA0v = AbstractC22356AkH.A0v(obj);
                B5Y b5y = (B5Y) this.A01;
                Object obj2 = this.A00;
                C27855DAk.A02("image_upload_file_handle", 400888951);
                ViewModel viewModelA0J = AbstractC22353AkE.A0J(b5y.A0E);
                AbstractC42681u7.A02(null, null, new C29026Dlo(viewModelA0J, new C22476AmG(19, b5y, obj2), C22602AoL.A01(b5y, 9), strA0v, null, 3), ViewModelKt.getViewModelScope(viewModelA0J), 3);
                return C0Es.A00;
            default:
                return A00(obj, this, i4);
        }
    }
}
