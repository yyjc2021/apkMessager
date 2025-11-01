package p000X;

import android.text.SpannableStringBuilder;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kok */
/* loaded from: classes8.dex */
public final class C43989Kok extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2607$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43989Kok(Object obj, int i) {
        super(1);
        this.f2607$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C43989Kok c43989Kok) {
        C24750yX.A0G(obj, 0);
        return c43989Kok.A00;
    }

    public static C43989Kok A01(Object obj, int i) {
        return new C43989Kok(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C2JG c2jg;
        Function1 function1;
        J14 j14;
        AbstractC37452Hqt abstractC37452HqtA1B;
        AbstractC37452Hqt abstractC37452HqtA1B2;
        J14 c39548Iqp;
        boolean zA1U;
        InterfaceC44176KsK interfaceC44176KsK;
        Function1 function12;
        SpannableStringBuilder spannableStringBuilder;
        C2H4 c2h4;
        int i;
        IKH ikh;
        C0K4 c0k4;
        Function1 function13;
        C39546Iqn c39546Iqn;
        Function1 function14;
        Object c39548Iqp2;
        switch (this.f2607$t) {
            case 0:
                IQ3 iq3 = (IQ3) this.A00;
                long j = IQ3.A0A;
                Function1 function15 = iq3.A05;
                c39548Iqp2 = iq3.A03;
                function14 = function15;
                function14.invoke(c39548Iqp2);
                return C0Es.A00;
            case 1:
                IQ3 iq32 = (IQ3) this.A00;
                long j2 = IQ3.A0A;
                Function1 function16 = iq32.A04;
                C40341JAk c40341JAk = iq32.A03;
                String strValueOf = String.valueOf(c40341JAk.A06);
                String str = c40341JAk.A04;
                String strValueOf2 = String.valueOf(iq32.A00);
                C18P.A1I(strValueOf, str);
                C42827KMy c42827KMy = new C42827KMy();
                c42827KMy.A00 = strValueOf;
                c42827KMy.A01 = str;
                c42827KMy.A02 = strValueOf2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39548Iqp2 = c42827KMy;
                function14 = function16;
                function14.invoke(c39548Iqp2);
                return C0Es.A00;
            case 2:
                C38535IPc c38535IPc = (C38535IPc) this.A00;
                long j3 = C38535IPc.A05;
                Function1 function17 = c38535IPc.A03;
                String str2 = c38535IPc.A02;
                C24750yX.A0G(str2, 1);
                C42819KMq c42819KMq = new C42819KMq();
                c42819KMq.A00 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function17.invoke(c42819KMq);
                c38535IPc.A04.invoke(str2);
                return C0Es.A00;
            case 3:
                C38535IPc c38535IPc2 = (C38535IPc) this.A00;
                long j4 = C38535IPc.A05;
                Function1 function18 = c38535IPc2.A03;
                String str3 = c38535IPc2.A02;
                C24750yX.A0G(str3, 1);
                C42818KMp c42818KMp = new C42818KMp();
                c42818KMp.A00 = str3;
                c39546Iqn = c42818KMp;
                function13 = function18;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39548Iqp2 = c39546Iqn;
                function14 = function13;
                function14.invoke(c39548Iqp2);
                return C0Es.A00;
            case 4:
            case 10:
                abstractC37452HqtA1B2 = AbstractC36435HSq.A1B(((AbstractC39621IsB) this.A00).A06);
                abstractC37452HqtA1B2.A08(c39548Iqp);
                return C0Es.A00;
            case 5:
            case 7:
                j14 = (J14) obj;
                c0k4 = ((AbstractC39621IsB) A00(j14, this)).A06;
                abstractC37452HqtA1B = AbstractC36435HSq.A1B(c0k4);
                abstractC37452HqtA1B.A08(j14);
                return C0Es.A00;
            case 6:
                List listA0x = AbstractC22355AkG.A0x(obj);
                AbstractC37452Hqt abstractC37452HqtA1B3 = AbstractC36435HSq.A1B(((AbstractC39621IsB) this.A00).A06);
                int size = listA0x.size();
                if (abstractC37452HqtA1B3 instanceof C39563Ir4) {
                    ((C39563Ir4) abstractC37452HqtA1B3).A00 = size;
                } else {
                    ((C39562Ir3) abstractC37452HqtA1B3).A00 = size;
                }
                return C0Es.A00;
            case 8:
                AbstractC39621IsB abstractC39621IsB = (AbstractC39621IsB) this.A00;
                boolean z = AbstractC36439HSu.A0l(abstractC39621IsB.A05).A0F;
                abstractC37452HqtA1B2 = AbstractC36435HSq.A1B(abstractC39621IsB.A06);
                c39548Iqp = !z ? C39559Ir0.A00 : C39550Iqr.A00;
                abstractC37452HqtA1B2.A08(c39548Iqp);
                return C0Es.A00;
            case 9:
                j14 = (J14) obj;
                c0k4 = ((C39643IsX) A00(j14, this)).A0B;
                abstractC37452HqtA1B = AbstractC36435HSq.A1B(c0k4);
                abstractC37452HqtA1B.A08(j14);
                return C0Es.A00;
            case 11:
                Function1 function19 = (Function1) this.A00;
                C24750yX.A0G(function19, 0);
                C39643IsX c39643IsX = new C39643IsX();
                c39643IsX.A00 = function19;
                return c39643IsX;
            case 12:
            case 15:
            case 19:
                j14 = (J14) obj;
                abstractC37452HqtA1B = AbstractC36435HSq.A1B(((C39654Isi) A00(j14, this)).A06);
                abstractC37452HqtA1B.A08(j14);
                return C0Es.A00;
            case 13:
                C39654Isi c39654Isi = (C39654Isi) this.A00;
                AnonymousClass473 anonymousClass473 = ((AbstractC41978Jt9) c39654Isi).A01;
                C41782JnS c41782JnS = c39654Isi.A01;
                boolean z2 = c39654Isi.A0D;
                C43989Kok c43989KokA01 = A01(c39654Isi, 12);
                C18P.A1I(anonymousClass473, c41782JnS);
                IP9 ip9 = new IP9();
                ip9.A00 = anonymousClass473;
                ip9.A01 = c41782JnS;
                ip9.A03 = z2;
                ip9.A02 = c43989KokA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ip9;
            case 14:
                ((C39562Ir3) ((C39654Isi) this.A00).A06.getValue()).A00 = AbstractC22355AkG.A0x(obj).size();
                return C0Es.A00;
            case 16:
                C39654Isi c39654Isi2 = (C39654Isi) this.A00;
                AnonymousClass473 anonymousClass4732 = ((AbstractC41978Jt9) c39654Isi2).A01;
                String str4 = c39654Isi2.A04;
                AbstractC37452Hqt abstractC37452HqtA1B4 = AbstractC36435HSq.A1B(c39654Isi2.A06);
                C41916Jrg c41916Jrg = (C41916Jrg) c39654Isi2.A05.getValue();
                AbstractC22363AkO.A1U(anonymousClass4732, str4, abstractC37452HqtA1B4, c41916Jrg);
                IPA ipa = new IPA();
                ipa.A00 = anonymousClass4732;
                ipa.A03 = str4;
                ipa.A02 = abstractC37452HqtA1B4;
                ipa.A01 = c41916Jrg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ipa;
            case 17:
                AbstractC37452Hqt abstractC37452HqtA1B5 = AbstractC36435HSq.A1B(((C39654Isi) this.A00).A06);
                C24750yX.A0G(abstractC37452HqtA1B5, 1);
                IKG ikg = new IKG();
                ikg.A00 = abstractC37452HqtA1B5;
                ikh = ikg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ikh;
            case 18:
                AbstractC37452Hqt abstractC37452HqtA1B6 = AbstractC36435HSq.A1B(((C39654Isi) this.A00).A06);
                C24750yX.A0G(abstractC37452HqtA1B6, 1);
                IKH ikh2 = new IKH();
                ikh2.A00 = abstractC37452HqtA1B6;
                ikh = ikh2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ikh;
            case 20:
            case 23:
            case 25:
            case 29:
            default:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("getValue");
            case 21:
                throw AnonymousClass001.A0R("foaUserSession");
            case 22:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("getValue");
            case 24:
                throw AnonymousClass001.A0R("getValue");
            case 26:
                throw AnonymousClass001.A0R("foaUserSession");
            case 27:
                throw AnonymousClass001.A0R("getValue");
            case 28:
                throw AnonymousClass001.A0R("getValue");
            case 30:
                spannableStringBuilder = (SpannableStringBuilder) obj;
                c2h4 = (C2H4) A00(spannableStringBuilder, this);
                i = 2132025551;
                spannableStringBuilder.append((CharSequence) AbstractC480029j.A08(c2h4, i));
                return C0Es.A00;
            case 31:
                spannableStringBuilder = (SpannableStringBuilder) obj;
                c2h4 = (C2H4) A00(spannableStringBuilder, this);
                i = 2132025552;
                spannableStringBuilder.append((CharSequence) AbstractC480029j.A08(c2h4, i));
                return C0Es.A00;
            case 32:
                spannableStringBuilder = (SpannableStringBuilder) obj;
                c2h4 = (C2H4) A00(spannableStringBuilder, this);
                i = 2132025612;
                spannableStringBuilder.append((CharSequence) AbstractC480029j.A08(c2h4, i));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                zA1U = AnonymousClass001.A1U(obj);
                Function1 function110 = ((IP9) this.A00).A02;
                interfaceC44176KsK = zA1U ? KNL.A00 : KNM.A00;
                function12 = function110;
                function12.invoke(new C39548Iqp(interfaceC44176KsK));
                C39544Iql c39544Iql = new C39544Iql();
                c39544Iql.A00 = zA1U;
                c39546Iqn = c39544Iql;
                function13 = function12;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39548Iqp2 = c39546Iqn;
                function14 = function13;
                function14.invoke(c39548Iqp2);
                return C0Es.A00;
            case 34:
                return this.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((C2JG) A00(obj, this)).A05(A01(obj, 34));
                return C0Es.A00;
            case 36:
                C29X c29x = (C29X) obj;
                return new C38527IOu(c29x, KP6.A00, A00(c29x, this) instanceof KNC);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                zA1U = AnonymousClass001.A1U(obj);
                interfaceC44176KsK = zA1U ? KNL.A00 : KNM.A00;
                function12 = null;
                function12.invoke(new C39548Iqp(interfaceC44176KsK));
                C39544Iql c39544Iql2 = new C39544Iql();
                c39544Iql2.A00 = zA1U;
                c39546Iqn = c39544Iql2;
                function13 = function12;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39548Iqp2 = c39546Iqn;
                function14 = function13;
                function14.invoke(c39548Iqp2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                j14 = (J14) obj;
                abstractC37452HqtA1B = ((IPA) A00(j14, this)).A02;
                abstractC37452HqtA1B.A08(j14);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                abstractC37452HqtA1B2 = ((IPA) this.A00).A02;
                c39548Iqp = new C39548Iqp(zA1U2 ? KNL.A00 : KNM.A00);
                abstractC37452HqtA1B2.A08(c39548Iqp);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C24750yX.A0G(obj, 0);
                if (!obj.equals(C39536Iqd.A00)) {
                    Function1 function111 = ((IRF) this.A00).A04;
                    function111.invoke(C39556Iqx.A00);
                    InterfaceC09250Jq interfaceC09250JqACl = AbstractC69163Ep.A00().ACl("memu_onboarding", 164832702);
                    interfaceC09250JqACl.A8d("camera_init", false);
                    interfaceC09250JqACl.report();
                    c39548Iqp2 = new C39548Iqp(KNO.A00);
                    function14 = function111;
                    function14.invoke(c39548Iqp2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                JSONObject jSONObject = (JSONObject) obj;
                Function1 function112 = ((IRF) A00(jSONObject, this)).A04;
                C39546Iqn c39546Iqn2 = new C39546Iqn();
                c39546Iqn2.A00 = jSONObject;
                c39546Iqn = c39546Iqn2;
                function13 = function112;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39548Iqp2 = c39546Iqn;
                function14 = function13;
                function14.invoke(c39548Iqp2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                j14 = (J14) obj;
                abstractC37452HqtA1B = ((IKH) A00(j14, this)).A00;
                abstractC37452HqtA1B.A08(j14);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c2jg = (C2JG) this.A00;
                function1 = C43928Knc.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case 44:
                c2jg = (C2JG) this.A00;
                function1 = C43929Knd.A00;
                c2jg.A05(function1);
                return C0Es.A00;
        }
    }
}
