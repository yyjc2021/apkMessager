package p000X;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.TextView;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerSaveHelper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dsp.core.ColorData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.consent.bloks.messenger.MsgConsentFlowDialogFragment;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.secure.securewebview.SecureWebView;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HU8 extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2119$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HU8(Handler handler, C45441zC c45441zC, C25188Brt c25188Brt, int i) {
        super(0);
        this.f2119$t = i;
        this.A02 = c25188Brt;
        if (2 - i != 0) {
            this.A01 = c45441zC;
            this.A00 = handler;
        } else {
            this.A00 = c45441zC;
            this.A01 = handler;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Object A00(C118825ig c118825ig, Object obj, Object obj2) {
        C42747KJu c42747KJu = (C42747KJu) obj2;
        switch (c42747KJu.f2452$t) {
            case 0:
                C24750yX.A0G(c118825ig, 0);
                K3O k3o = (K3O) c42747KJu.A00;
                k3o.A02 = c118825ig;
                if (k3o.A04 == C0RG.A01) {
                    C36687Hba.A03.A06(k3o);
                    return obj;
                }
                return obj;
            case 1:
            case 2:
                C24750yX.A0G(c118825ig, 0);
                AbstractC22352AkD.A1V(c42747KJu.A00, c118825ig);
                return obj;
            case 3:
                C24750yX.A0G(c118825ig, 0);
                ((MsgConsentFlowDialogFragment) c42747KJu.A00).A01 = c118825ig;
                return obj;
            case 4:
                C24750yX.A0G(c118825ig, 0);
                C37771HxB c37771HxB = (C37771HxB) c42747KJu.A00;
                String str = C37771HxB.__redex_internal_original_name;
                c37771HxB.A03 = c118825ig;
                return obj;
            default:
                return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A01(HU8 hu8) {
        EnumC49622Gn enumC49622Gn;
        C28u c28u;
        C29X c29xA0Q;
        C41681s6 c41681s6;
        IMW imw;
        C2H4 c2h4;
        E70 e70 = (E70) hu8.A00;
        if (e70 instanceof C28552Dcg) {
            enumC49622Gn = EnumC49622Gn.FLEX_START;
            c28u = C28u.CENTER;
            C29Y c29y = C29X.A02;
            c29xA0Q = AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0);
            C38418IKp c38418IKp = (C38418IKp) hu8.A02;
            c41681s6 = ((C479229a) hu8.A01).A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            String str = ((C28552Dcg) e70).A00;
            C29X c29xA00 = AbstractC22362AkN.A0Q(null, 24.0d, 0).A00(c38418IKp.A00);
            InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(str, null);
            ILC ilc = new ILC();
            ilc.A00 = interfaceC162197iLA02;
            ilc.A01 = c29xA00;
            c2h4 = c2h4A0V;
            imw = ilc;
        } else if (e70 instanceof KLS) {
            enumC49622Gn = EnumC49622Gn.FLEX_START;
            c28u = C28u.CENTER;
            C29Y c29y2 = C29X.A02;
            c29xA0Q = AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0);
            c41681s6 = ((C479229a) hu8.A01).A06;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            KLS kls = (KLS) e70;
            List list = kls.A00;
            Function1 function1 = kls.A01;
            C29X c29xA0Q2 = AbstractC22362AkN.A0Q(null, 0.0d, 0);
            C18P.A1I(list, function1);
            C38437ILi c38437ILi = new C38437ILi();
            c38437ILi.A01 = list;
            c38437ILi.A02 = function1;
            c38437ILi.A00 = c29xA0Q2;
            c2h4 = c2h4A0V2;
            imw = c38437ILi;
        } else {
            if (!(e70 instanceof C28551Dcf)) {
                EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_START;
                C29Y c29y3 = C29X.A02;
                C29X c29xA0Q3 = AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0);
                C41681s6 c41681s62 = ((C479229a) hu8.A01).A06;
                return C2H5.A0O(c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA0Q3, enumC49622Gn2);
            }
            C28551Dcf c28551Dcf = (C28551Dcf) e70;
            List list2 = c28551Dcf.A02;
            if (list2 == null || list2.isEmpty()) {
                EnumC49622Gn enumC49622Gn3 = EnumC49622Gn.FLEX_START;
                C29Y c29y4 = C29X.A02;
                C29X c29xA0Q4 = AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0);
                C41681s6 c41681s63 = ((C479229a) hu8.A01).A06;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                String str2 = c28551Dcf.A00;
                boolean z = c28551Dcf.A04;
                C29X c29xA0Q5 = AbstractC22362AkN.A0Q(null, 24.0d, 0);
                Function2 function2 = c28551Dcf.A03;
                IMM imm = new IMM();
                imm.A01 = str2;
                imm.A03 = z;
                imm.A00 = c29xA0Q5;
                imm.A02 = function2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC22354AkF.A0Z(imm, c41681s63, c2h4A0V3, c29xA0Q4, enumC49622Gn3);
            }
            enumC49622Gn = EnumC49622Gn.FLEX_START;
            c28u = C28u.FLEX_START;
            C29Y c29y5 = C29X.A02;
            c29xA0Q = AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0);
            C38418IKp c38418IKp2 = (C38418IKp) hu8.A02;
            c41681s6 = ((C479229a) hu8.A01).A06;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6);
            C29X c29xA0Q6 = AbstractC22362AkN.A0Q(null, 24.0d, 0);
            List list3 = c28551Dcf.A01;
            AnonymousClass473 anonymousClass473 = c38418IKp2.A01.A06;
            C24750yX.A0G(anonymousClass473, 4);
            IMW imw2 = new IMW();
            imw2.A03 = list2;
            imw2.A00 = c29xA0Q6;
            imw2.A02 = list3;
            imw2.A01 = anonymousClass473;
            c2h4 = c2h4A0V4;
            imw = imw2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4.A00(imw);
        return C2H5.A0L(c41681s6, c2h4, c29xA0Q, c28u, enumC49622Gn);
    }

    public static Object A02(HU8 hu8) throws CloneNotSupportedException {
        C479229a c479229a = (C479229a) hu8.A01;
        C36662HbB c36662HbBA00 = AbstractC36674HbN.A00(AbstractC480329m.A00(c479229a));
        IQW iqw = (IQW) hu8.A02;
        int i = iqw.A00;
        if (i > 0) {
            c36662HbBA00.A0O = i;
        }
        int i2 = iqw.A01;
        if (i2 > 0) {
            c36662HbBA00.A0R = i2;
        }
        c36662HbBA00.A0c = iqw.A03;
        Integer num = iqw.A07;
        if (num != null) {
            c36662HbBA00.A0C = num.intValue();
        }
        AbstractC40098J0m abstractC40098J0m = iqw.A05;
        if (abstractC40098J0m instanceof C39409IoZ) {
            C39409IoZ c39409IoZ = (C39409IoZ) abstractC40098J0m;
            c36662HbBA00.A0L = AbstractC165617oR.A02(c479229a, c39409IoZ.A00);
            c36662HbBA00.A0M = AbstractC165617oR.A02(c479229a, c39409IoZ.A01);
        }
        JAQ jaq = (JAQ) hu8.A00;
        c36662HbBA00.A06 = 0.0f;
        c36662HbBA00.A0B = jaq.A02;
        c36662HbBA00.A0Y = null;
        c36662HbBA00.A0Z = jaq.A03;
        int iA02 = AbstractC165617oR.A02(c479229a, Float.floatToRawIntBits(jaq.A00) | 9221683186994511872L);
        c36662HbBA00.A0W = iA02;
        C4J2 c4j2 = jaq.A04;
        boolean z = c4j2 instanceof C49932Hw;
        if (z) {
            if (Float.valueOf(((C49932Hw) c4j2).A00) != null) {
                c36662HbBA00.A04 = AbstractC22358AkJ.A01(c479229a, 9221683186994511872L | Float.floatToRawIntBits(r1));
            }
        } else if (!(c4j2 instanceof C36996Hgl)) {
            throw C18N.A16();
        }
        TextUtils.TruncateAt truncateAt = iqw.A02;
        if (truncateAt != null) {
            c36662HbBA00.A0a = truncateAt;
        }
        if (!z) {
            if (!(c4j2 instanceof C36996Hgl)) {
                throw C18N.A16();
            }
            float f = ((C36996Hgl) c4j2).A00;
            if (Float.valueOf(f) != null) {
                c36662HbBA00.A05 = f;
            }
        }
        c36662HbBA00.A03 = jaq.A01 / (iA02 / AbstractC480329m.A01(c479229a).A02.getDisplayMetrics().scaledDensity);
        c36662HbBA00.A0e = iqw.A04;
        CharSequence charSequence = iqw.A06;
        if (charSequence != null) {
            c36662HbBA00.A0f = charSequence;
        }
        return c36662HbBA00;
    }

    public static Object A03(HU8 hu8) {
        List<C194929Hh> list = (List) ((C9IU) hu8.A01).A00;
        C9ME c9me = (C9ME) hu8.A02;
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        for (C194929Hh c194929Hh : list) {
            long j = c194929Hh.A00;
            Long lValueOf = Long.valueOf(j);
            String str = c194929Hh.A09;
            String str2 = c194929Hh.A06;
            C44101wk c44101wk = c9me.A01;
            C113955Wf c113955Wf = c9me.A04;
            Object obj = c194929Hh.A04;
            C1GB c1gbA00 = obj == null ? null : C2YR.A00(c44101wk, (C2YN) ((C166177pb) c9me.A06).A04.getValue(), obj, c113955Wf);
            InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) c194929Hh.A02;
            AnonymousClass834 anonymousClass834A00 = (interfaceC1519178w == null || interfaceC1519178w == C6FS.A1W) ? null : AnonymousClass833.A00(new C21259AEo(interfaceC1519178w, c113955Wf, c9me, j));
            Integer num = (Integer) c194929Hh.A01;
            String str3 = c194929Hh.A08;
            List<C186418px> list2 = (List) c194929Hh.A03;
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(list2);
            for (C186418px c186418px : list2) {
                String str4 = c186418px.A02;
                InterfaceC1519178w interfaceC1519178w2 = (InterfaceC1519178w) c186418px.A00;
                arrayListA1S2.add((interfaceC1519178w2 == null || interfaceC1519178w2 == C6FS.A1W) ? null : AnonymousClass833.A01(new C21259AEo(interfaceC1519178w2, c113955Wf, c9me, j), str4));
            }
            arrayListA1S.add(new C9HW(c1gbA00, anonymousClass834A00, num, lValueOf, str, str2, str3, c194929Hh.A05, arrayListA1S2));
        }
        return arrayListA1S;
    }

    public static Object A04(HU8 hu8) {
        Map map;
        C43081up c43081upA01 = AbstractC42831uN.A01();
        C190398xt c190398xt = (C190398xt) hu8.A02;
        InterfaceC22180Ah9 interfaceC22180Ah9 = c190398xt.A02;
        if (interfaceC22180Ah9 != null && (map = c190398xt.A08) != null && !map.isEmpty()) {
            Set setKeySet = map.keySet();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                InterfaceC17500kW interfaceC17500kWB3X = interfaceC22180Ah9.B3X(ECI.A07(it));
                if (interfaceC17500kWB3X != null) {
                    arrayListA0t.add(interfaceC17500kWB3X);
                }
            }
            C0B1.A03(c43081upA01, new C43251Kbd((C2JG) hu8.A01, (C2JG) hu8.A00, c190398xt, (InterfaceC17500kW[]) AbstractC12100Xa.A0m(arrayListA0t).toArray(new InterfaceC17500kW[0])));
        }
        return AbstractC22352AkD.A0K(new C187728sQ(c43081upA01, 20));
    }

    public static Object A05(HU8 hu8) {
        C21395ALb c21395ALb = (C21395ALb) hu8.A02;
        C9IU c9iu = (C9IU) hu8.A01;
        C166277pl c166277pl = c21395ALb.A00;
        C24750yX.A0G(c9iu, 0);
        InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) ((C194929Hh) AbstractC12100Xa.A0U((List) c9iu.A00)).A02;
        if ((interfaceC1519178w instanceof C130906Du) && C24750yX.areEqual(((C130906Du) interfaceC1519178w).A06, AbstractC165597oP.A00(112))) {
            C22470AmA c22470AmA = (C22470AmA) AbstractC272018e.A05(83174);
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(c166277pl.A00);
            C22470AmA.A08(c166277pl.A01, c22470AmA, "impression", AbstractC165597oP.A00(215), 0L);
        }
        return C0Es.A00;
    }

    public static Object A06(HU8 hu8, int i) {
        switch (i) {
            case 44:
                D8V.A02((D8V) hu8.A02, (D5Z) hu8.A01, (Function0) hu8.A00);
                break;
            case 45:
                D8V.A01((D8V) hu8.A02, (D5Z) hu8.A01, (Function0) hu8.A00);
                break;
            case 46:
                return A01(hu8);
            case 47:
                if (((IRA) hu8.A02).A03 == C0RG.A01 && AbstractC165627oS.A1Y((C2JG) hu8.A00)) {
                    ((C120855mo) hu8.A01).A01(0, 0);
                }
                return null;
            default:
                AbstractC165607oQ.A1O(((C120955my) hu8.A01).A00);
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0395  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A07() {
        Activity activity;
        EnumC39779Ium enumC39779Ium;
        EnumC39779Ium enumC39779Ium2;
        int i;
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        String string;
        Map mapA0x;
        C2H4 c2h4 = (C2H4) this.A00;
        C41681s6 c41681s6 = c2h4.A00;
        Object objA0M = c41681s6.A0M(C41870Jqq.class);
        if (objA0M == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C41870Jqq c41870Jqq = (C41870Jqq) objA0M;
        c41870Jqq.A02("login_button_clicked", "", C05A.A0E());
        C38481INa c38481INa = (C38481INa) this.A02;
        String string2 = c38481INa.A01.A01().toString();
        String string3 = c38481INa.A00.A01().toString();
        int length = string2.length();
        if (length != 0 && string3.length() != 0) {
            c38481INa.A04.invoke();
            AbstractC41131Jcg.A01(AbstractC480329m.A00(c2h4));
            Object objA0M2 = c41681s6.A0M(C41968Jsf.class);
            if (objA0M2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C41968Jsf c41968Jsf = (C41968Jsf) objA0M2;
            Context contextA00 = AbstractC480329m.A00(c2h4);
            C2JG c2jg = (C2JG) this.A01;
            int iA08 = AbstractC165627oS.A08(c2jg);
            boolean z = c38481INa.A06;
            HUP hupA00 = HUP.A00(c2jg, c38481INa, 28);
            C22687Apn c22687Apn = new C22687Apn(41, c2h4, c38481INa, c41870Jqq, c2jg);
            c41968Jsf.A03.invoke();
            Activity activityA00 = C41968Jsf.A00(contextA00);
            C273418w c273418w = AbstractC48598NBo.A00;
            C46786MPs c46786MPs = ((CredentialManagerSaveHelper) C28231Dh.A01(activityA00, 132396)).A01;
            c46786MPs.A01 = string2;
            c46786MPs.A00 = string3;
            C41968Jsf.A02("password", "NATIVE_LOGIN_FORM", iA08);
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("credential_type", "password");
            C0M4 c0m4 = AbstractC48598NBo.A00.A00;
            c0m4.get();
            String strA02 = ((NFL) AbstractC272018e.A07(activityA00, 131544)).A02(string3);
            C24750yX.A0K(strA02, AnonymousClass000.A00(76));
            mapA0w.put("password", strA02);
            mapA0w.put("contact_point", string2);
            mapA0w.put("try_num", String.valueOf(iA08));
            mapA0w.put("device_id", AbstractC33121bL.A09());
            mapA0w.put("family_device_id", AbstractC33121bL.A0B(activityA00));
            c0m4.get();
            mapA0w.put("waterfall_id", C41599JkF.A00());
            mapA0w.put("machine_id", AbstractC33121bL.A0A());
            mapA0w.put("server_login_source", "login");
            mapA0w.put("event_flow", "login_manual");
            mapA0w.put("event_step", "home_page");
            mapA0w.put("from_native_screen", AnonymousClass001.A0K());
            mapA0w.put("is_from_logged_in_switcher", Boolean.valueOf(z));
            LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b("username", string2));
            if (c41968Jsf.A00.isDone()) {
                try {
                    String str2 = (String) c41968Jsf.A00.get();
                    SettableFuture settableFutureA0f = C18N.A0f();
                    c41968Jsf.A00 = settableFutureA0f;
                    AbstractC33121bL.A0I(activityA00, settableFutureA0f);
                    C24750yX.A0F(str2);
                    if (AbstractC18130li.A0Q(str2)) {
                        mapA0x = C18O.A0x("errorMessage", "Login request fired before challenge nonce fetch has finished");
                    } else {
                        linkedHashMapA07.put("challenge_nonce", str2);
                        C24750yX.A0G(str2, 2);
                        c0m4.get();
                        HashMap map = new HashMap(linkedHashMapA07);
                        map.put("challenge_nonce", str2);
                        mapA0x = ((NF7) C271918d.A00(132355).get()).A01(C24750yX.A03(new JSONObject(map)));
                    }
                } catch (Exception e) {
                    SettableFuture settableFutureA0f2 = C18N.A0f();
                    c41968Jsf.A00 = settableFutureA0f2;
                    AbstractC33121bL.A0I(activityA00, settableFutureA0f2);
                    mapA0x = C18O.A0x("errorMessage", AbstractC10760Rg.A1C("Missing challenge nonce. Fetch failed due to ", e));
                }
            }
            mapA0w.put("attestation_result", mapA0x);
            LD7 ld7A00 = AbstractC48598NBo.A00(activityA00);
            C24750yX.A0C(ld7A00);
            C46941MXf c46941MXfA00 = AbstractC47438Mi8.A00("com.bloks.www.bloks.caa.login.async.send_login_request");
            c46941MXfA00.A03 = C3K5.A01(mapA0w);
            c46941MXfA00.A00 = new C42740KJn(c41968Jsf, hupA00, c22687Apn, 4);
            c46941MXfA00.A00(activityA00, ld7A00);
            return;
        }
        boolean zA1O = AnonymousClass001.A1O(length);
        C03R c03rA17 = C18N.A17("login_source", "Login");
        String str3 = (zA1O ? C0RG.A00 : C0RG.A01).intValue() != 0 ? "auth" : "id";
        String strA00 = AbstractC56223RyW.A00(144);
        LinkedHashMap linkedHashMapA05 = C05A.A05(C05A.A07(AbstractC93754aD.A1b("login_credential_type", zA1O ? "Username" : "Password")), AbstractC93754aD.A0y(strA00, str3, c03rA17));
        LinkedHashMap linkedHashMapA00 = C41870Jqq.A00();
        linkedHashMapA00.put("fblite_client_id", "");
        AbstractC33121bL.A0L("login_failed", "login_manual", "login_failure", "", C05A.A05(linkedHashMapA00, linkedHashMapA05));
        C43369KeH c43369KeH = new C43369KeH(string2, c38481INa, 3);
        boolean zA1O2 = AnonymousClass001.A1O(length);
        boolean zA1O3 = AnonymousClass001.A1O(string3.length());
        Context contextA002 = AbstractC480329m.A00(c2h4);
        if (!(contextA002 instanceof Activity) || (activity = (Activity) contextA002) == null || activity.getCurrentFocus() == null || !(((enumC39779Ium = c38481INa.A02) == (enumC39779Ium2 = EnumC39779Ium.A04) && zA1O2) || (enumC39779Ium == EnumC39779Ium.A03 && zA1O3))) {
            c43369KeH.invoke();
            return;
        }
        Context contextA003 = AbstractC480329m.A00(c2h4);
        boolean z2 = c38481INa.A02 == enumC39779Ium2;
        Object objA0M3 = c41681s6.A0M(C41870Jqq.class);
        if (objA0M3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C41870Jqq c41870Jqq2 = (C41870Jqq) objA0M3;
        Object objA0M4 = c41681s6.A0M(C41968Jsf.class);
        if (objA0M4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c41870Jqq2.A02("login_error_dialog_shown", AbstractC10760Rg.A0a("Empty ", z2 ? "Username" : "Password", '.'), AbstractC93754aD.A0y(strA00, (z2 ? C0RG.A00 : C0RG.A01).intValue() != 0 ? "auth" : "id", C18N.A17("login_source", "Login")));
        if (z2) {
            Comparator comparator = C8E0.A02;
            i = AbstractC12100Xa.A15(AbstractC16250gj.A1E(AnonymousClass000.A00(20), AnonymousClass000.A00(64)), contextA003.getPackageName()) ? 2132022103 : 2132022102;
            str = "login_no_username_error_dialog_ok_clicked";
        } else {
            i = 2132022099;
            str = "login_no_password_error_dialog_ok_clicked";
        }
        String strA0t = C18N.A0t(contextA003, 2132024876);
        DBV dbv = new DBV(str, c41870Jqq2, 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0t2 = C18N.A0t(contextA003, 2132024877);
        DialogInterfaceOnClickListenerC42084JvD dialogInterfaceOnClickListenerC42084JvD = new DialogInterfaceOnClickListenerC42084JvD(1, contextA003, c41870Jqq2, objA0M4, z2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String string4 = contextA003.getString(i);
        InterfaceC44222Kt4 interfaceC44222Kt4A03 = AbstractC41986JtH.A03(c2h4);
        EnumC36988Hgc enumC36988HgcA03 = AbstractC41928Jrt.A03(interfaceC44222Kt4A03);
        ColorData colorDataAGp = S27.A00(enumC36988HgcA03).AGp(S2E.A2G);
        if (colorDataAGp != null) {
            i2 = colorDataAGp.A01;
            i3 = colorDataAGp.A00;
        } else {
            i2 = -1;
            i3 = -1;
        }
        ColorData colorDataAGp2 = S27.A00(enumC36988HgcA03).AGp(S2E.A0O);
        if (colorDataAGp2 != null) {
            i4 = colorDataAGp2.A01;
            i5 = colorDataAGp2.A00;
        } else {
            i4 = i2;
            i5 = i3;
        }
        boolean zBWM = interfaceC44222Kt4A03.BWM();
        Context contextA004 = AbstractC480329m.A00(c2h4);
        int i6 = R.style.Theme.Material.Light.Dialog.Alert;
        if (zBWM) {
            i6 = R.style.Theme.Material.Dialog.Alert;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(contextA004, i6);
        builder.setCancelable(true);
        if (string4 != null && (string = string4.toString()) != null) {
            Context context = builder.getContext();
            C24750yX.A0C(context);
            int iApplyDimension = (int) TypedValue.applyDimension(1, 24.0f, C18O.A08(context));
            int iApplyDimension2 = (int) TypedValue.applyDimension(1, 18.0f, C18O.A08(context));
            TextView textView = new TextView(context, null, R.attr.textAppearanceMedium);
            textView.setText(string);
            textView.setTypeface(AbstractC41133Jci.A00("sans-serif-medium", 0));
            textView.setTextColor(zBWM ? -1 : -14277082);
            textView.setPadding(iApplyDimension, iApplyDimension2, iApplyDimension, 0);
            C0AH.A0I(textView, true);
            builder.setCustomTitle(textView);
        }
        String string5 = "".toString();
        if (string5 != null) {
            builder.setMessage(string5);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.setPositiveButton(strA0t, dbv);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.setNegativeButton(strA0t2, dialogInterfaceOnClickListenerC42084JvD);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.show();
        Button button = alertDialogCreate.getButton(-1);
        if (button != null) {
            if (i4 == -1 || i5 == -1) {
                "default".equals("cancel");
                "default".equals("destructive");
                i4 = i2;
                if (zBWM) {
                    i4 = i3;
                }
                button.setTextColor(i4);
            } else {
                if (zBWM) {
                    i4 = i5;
                }
                if (i4 == -1) {
                }
                button.setTextColor(i4);
            }
        }
        Button button2 = alertDialogCreate.getButton(-2);
        if (button2 != null) {
            "default".equals("cancel");
            "default".equals("destructive");
            if (zBWM) {
                i2 = i3;
            }
            button2.setTextColor(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03fb  */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object, java.util.concurrent.atomic.AtomicReference] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws NumberFormatException {
        C479229a c479229a;
        C41681s6 c41681s6;
        E94 e94;
        Object obj;
        C22394Aku c22394Aku;
        HV7 hv7;
        int i;
        C22545AnP c22545AnP;
        C188218tu c188218tu;
        Object objA1R;
        String str;
        C42701u9 c42701u9A02;
        Function1 c36872Heh;
        InterfaceC881248q interfaceC881248q;
        Function0 function0;
        Function1 function1;
        Object objWithMarker;
        int i2 = this.f2119$t;
        switch (i2) {
            case 0:
                C94M c94m = (C94M) this.A02;
                long j = C94M.A0F;
                InterfaceC22058Aeu interfaceC22058Aeu = c94m.A02;
                Context context = ((C479229a) this.A01).A06.A0C;
                C24750yX.A0C(context);
                return interfaceC22058Aeu.AWd(context, c94m.A04, c94m.A0A);
            case 1:
                Function0 function02 = (Function0) this.A02;
                function02.invoke();
                JWL jwl = (JWL) AbstractC22353AkE.A0t(this.A00);
                Function1 function12 = (Function1) this.A01;
                boolean zA0V = C24750yX.A0V(function12, function02);
                TimeInterpolator timeInterpolator = AbstractC41949JsJ.A04;
                ValueAnimator valueAnimatorA01 = AbstractC41949JsJ.A01(new AccelerateDecelerateInterpolator(), function12, 0.0f, 1.0f, 300L);
                jwl.A00();
                jwl.A01 = zA0V;
                jwl.A00 = valueAnimatorA01;
                valueAnimatorA01.addListener(new C42044JuV(function02, jwl, 2));
                C0ID.A00(valueAnimatorA01);
                return C0Es.A00;
            case 2:
                return new HW5((Handler) this.A01, (C45441zC) this.A00);
            case 3:
                return new HW6((Handler) this.A00, (C45441zC) this.A01);
            case 4:
                C46F c46f = ((C188308uH) this.A02).A09;
                if (c46f == null) {
                    return AbstractC165627oS.A0S(34);
                }
                C43081up c43081upA01 = AbstractC42831uN.A01();
                Map map = (Map) this.A00;
                Set setKeySet = map.keySet();
                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(setKeySet, 10));
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(C2X9.A00((C2X9) c46f, ((Number) it.next()).longValue()));
                }
                C0B1.A03(c43081upA01, new C36483HVa(0, this.A01, map, AbstractC12100Xa.A0m(arrayList).toArray(new InterfaceC17500kW[0])));
                return new C2JO(new C187728sQ(c43081upA01, 18));
            case 5:
                return A04(this);
            case 6:
                Context context2 = ((C479229a) this.A01).A06.A0C;
                AbstractC165637oT.A12(context2);
                C25004Bov c25004Bov = (C25004Bov) this.A02;
                Object obj2 = this.A00;
                ContentResolver contentResolver = context2.getContentResolver();
                C24750yX.A0C(contentResolver);
                AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A00), new C22471AmB(obj2, contentResolver, c25004Bov, null, 43), AbstractC43061un.A00(c25004Bov.A00, AbstractC43031uk.A01()), 2);
                return null;
            case 7:
                c479229a = (C479229a) this.A01;
                c41681s6 = c479229a.A06;
                C188218tu c188218tu2 = (C188218tu) this.A02;
                e94 = c188218tu2.A0C;
                obj = this.A00;
                c22394Aku = new C22394Aku(42, obj, c188218tu2, c479229a);
                hv7 = c188218tu2.A03;
                if (hv7 != null) {
                    i = 43;
                    c188218tu = c188218tu2;
                    C22394Aku c22394Aku2 = new C22394Aku(i, obj, c188218tu, c479229a);
                    C24750yX.A0G(e94, 0);
                    c22545AnP = new C36476HUs(hv7.A00, hv7.A01, e94, c22394Aku2);
                    C24750yX.A0G(e94, 1);
                    if (c22545AnP == null) {
                        c22545AnP = new C22545AnP(e94, c22394Aku);
                    }
                    return new C22546AnQ(c41681s6, c22545AnP);
                }
                c22545AnP = null;
                C24750yX.A0G(e94, 1);
                if (c22545AnP == null) {
                }
                return new C22546AnQ(c41681s6, c22545AnP);
            case 8:
            case 9:
                C2JG c2jg = (C2JG) this.A00;
                if (AbstractC165627oS.A1Y(c2jg)) {
                    c2jg.A02();
                }
                return C0Es.A00;
            case 10:
                ((AH4) AbstractC22352AkD.A0n(this.A01)).A00 = null;
                ((A7d) AbstractC22352AkD.A0n(this.A00)).A00 = null;
                ((KIC) AbstractC22352AkD.A0n(this.A02)).A00 = null;
                return C0Es.A00;
            case 11:
                return AbstractC22352AkD.A0K(new HU8((C2JG) this.A01, (C2JG) this.A00, (C2JG) this.A02, 10));
            case 12:
                c479229a = (C479229a) this.A01;
                c41681s6 = c479229a.A06;
                C196529Nv c196529Nv = (C196529Nv) this.A02;
                e94 = c196529Nv.A0D;
                obj = this.A00;
                c22394Aku = new C22394Aku(44, obj, c196529Nv, c479229a);
                hv7 = c196529Nv.A03;
                if (hv7 != null) {
                    i = 45;
                    c188218tu = c196529Nv;
                    C22394Aku c22394Aku22 = new C22394Aku(i, obj, c188218tu, c479229a);
                    C24750yX.A0G(e94, 0);
                    c22545AnP = new C36476HUs(hv7.A00, hv7.A01, e94, c22394Aku22);
                    C24750yX.A0G(e94, 1);
                    if (c22545AnP == null) {
                    }
                    return new C22546AnQ(c41681s6, c22545AnP);
                }
                c22545AnP = null;
                C24750yX.A0G(e94, 1);
                if (c22545AnP == null) {
                }
                return new C22546AnQ(c41681s6, c22545AnP);
            case 13:
                C186418px c186418px = (C186418px) this.A01;
                return AnonymousClass833.A01(new C21258AEn(1, this.A00, c186418px, this.A02), c186418px.A02);
            case 14:
                List<C186418px> list = (List) this.A01;
                Object obj3 = this.A02;
                Object obj4 = this.A00;
                objA1R = AnonymousClass177.A1R(list);
                for (C186418px c186418px2 : list) {
                    objA1R.add(AnonymousClass833.A01(new C21258AEn(2, c186418px2, obj4, obj3), c186418px2.A02));
                }
                return objA1R;
            case 15:
                return A03(this);
            case 16:
                return A05(this);
            case 17:
                C272118f.A01(115538);
                FbUserSession fbUserSessionA02 = C1BN.A02();
                Context context3 = (Context) this.A00;
                EnumC39745IuE enumC39745IuE = (EnumC39745IuE) this.A01;
                TLN tln = (TLN) this.A02;
                return TIK.A00(context3, fbUserSessionA02, enumC39745IuE, tln.A07, tln.A08);
            case 18:
                if (C18N.A1X((InterfaceC90164Io) this.A00, 36322997986283196L)) {
                    ((C188288uF) this.A02).A02.A0B((AbstractC1521779z) this.A01);
                }
                return C0Es.A00;
            case 19:
                C188288uF c188288uF = (C188288uF) this.A02;
                HUT hut = new HUT((C2JG) this.A01, c188288uF);
                InterfaceC90164Io interfaceC90164Io = (InterfaceC90164Io) this.A00;
                if (((MobileConfigUnsafeContext) interfaceC90164Io).Ac4(36322997986283196L)) {
                    c188288uF.A02.Cm7(hut);
                }
                return new C2JO(new HU8(18, interfaceC90164Io, hut, c188288uF));
            case 20:
                return C9NT.A05((InterfaceC17960lN) AbstractC165617oR.A0o(this.A00), (C479229a) this.A01, (C9NT) this.A02);
            case 21:
                WebView webView = (WebView) this.A01;
                if (webView != null) {
                    webView.removeJavascriptInterface("GenericXmaYoutubePlayerWebviewJSBridge");
                    C41668JlR c41668JlR = ((C25257BtD) this.A02).A03;
                    C41668JlR.A00(c41668JlR);
                    SecureWebView secureWebView = c41668JlR.A00;
                    if (secureWebView != null) {
                        secureWebView.loadUrl(AbstractC44809L6o.A00(9));
                    }
                    c41668JlR.A00 = null;
                }
                return C0Es.A00;
            case 22:
                objA1R = new AtomicReference();
                C118825ig c118825ig = (C118825ig) this.A00;
                HYP hypA04 = HYL.A04(c118825ig);
                C24750yX.A0C(hypA04);
                objA1R.set(hypA04.A05(c118825ig, new C36641Haq((C2JG) this.A01, objA1R), C05A.A0E()));
                InterfaceC44157Ks1 interfaceC44157Ks1 = ((HYK) this.A02).A03;
                if (interfaceC44157Ks1 != null) {
                    return A00(c118825ig, objA1R, interfaceC44157Ks1);
                }
                return objA1R;
            case 23:
                JYC jyc = (JYC) this.A02;
                if (jyc.A03.A04.getValue() == EnumC39778Iul.A02 && jyc.A01()) {
                    AbstractC22363AkO.A1Z(jyc, (C4D0) this.A01, 31);
                    return C0Es.A00;
                }
                c42701u9A02 = AbstractC42681u7.A02(null, null, new C36563HYq(jyc, null, 32), (C4D0) this.A01, 3);
                c36872Heh = new C36872Heh(this.A00, 36);
                c42701u9A02.BUu(c36872Heh);
                return C0Es.A00;
            case 24:
                JYC jyc2 = (JYC) this.A02;
                if (AbstractC165627oS.A1Z(EnumC39778Iul.A03, jyc2.A03.A0D)) {
                    c42701u9A02 = AbstractC42681u7.A02(null, null, new C36563HYq(jyc2, null, 34), (C4D0) this.A01, 3);
                    c36872Heh = C36646Hav.A00(jyc2, this.A00, 10);
                    c42701u9A02.BUu(c36872Heh);
                }
                return C0Es.A00;
            case 25:
                JYC jyc3 = (JYC) this.A02;
                int iOrdinal = ((EnumC39778Iul) jyc3.A03.A04.getValue()).ordinal();
                if (iOrdinal != 1) {
                    AbstractC22363AkO.A1Z(jyc3, (C4D0) this.A01, iOrdinal != 2 ? 36 : 35);
                } else {
                    AbstractC22352AkD.A1R(this.A00);
                }
                return C0Es.A00;
            case 26:
                if (AbstractC165627oS.A1Z(EnumC39778Iul.A02, ((JYC) this.A02).A03.A0D)) {
                    AbstractC22363AkO.A1Z(this.A01, (C4D0) this.A00, 37);
                }
                return AnonymousClass001.A0K();
            case 27:
                ((DialogC37351HoZ) this.A00).A05((EnumC56738STv) this.A01, (Function0) this.A02);
                return C0Es.A00;
            case 28:
                return ((InterfaceC44386Kvp) this.A02).CsN(AbstractC22353AkE.A0A(this.A01), (InterfaceC44222Kt4) this.A00);
            case 29:
                return A02(this);
            case 30:
            case 32:
                return ((InterfaceC44386Kvp) this.A00).CsN(AbstractC22353AkE.A0A(this.A02), (InterfaceC44222Kt4) this.A01);
            case 31:
                return AnonymousClass016.A01(new HU8(30, this.A00, this.A01, this.A02));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return AnonymousClass016.A01(new HU8(32, this.A00, this.A01, this.A02));
            case 34:
                AbstractC22352AkD.A1T(this.A02);
                ((C2JG) this.A00).A02();
                ((C2JG) this.A01).A02();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                A07();
                return C0Es.A00;
            case 36:
                C41968Jsf.A01((Context) this.A01, (C41968Jsf) this.A02, (List) this.A00);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                AbstractC22352AkD.A1R(this.A01);
                interfaceC881248q = (InterfaceC881248q) this.A02;
                AbstractC41129Jce.A01(interfaceC881248q, (C41870Jqq) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                function0 = ((IMK) this.A02).A02;
                function0.invoke();
                interfaceC881248q = (C2H4) this.A01;
                AbstractC41129Jce.A01(interfaceC881248q, (C41870Jqq) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                function0 = ((INM) this.A02).A02;
                function0.invoke();
                interfaceC881248q = (C2H4) this.A01;
                AbstractC41129Jce.A01(interfaceC881248q, (C41870Jqq) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                function1 = (Function1) this.A00;
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = ((RGt) this.A02).A00;
                C142236l4 c142236l4 = (C142236l4) this.A01;
                objWithMarker = lightweightQuickPerformanceLogger.withMarker(c142236l4.A08.A00, c142236l4.A06);
                function1.invoke(objWithMarker);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C38490INj c38490INj = (C38490INj) this.A02;
                Function1 function13 = c38490INj.A05;
                Integer numValueOf = Integer.valueOf(c38490INj.A00);
                function13.invoke(numValueOf);
                C39456IpK c39456IpK = (C39456IpK) this.A00;
                if (c39456IpK != null && (str = c39456IpK.A07) != null) {
                    Long.parseLong(str);
                }
                C1075453g c1075453g = (C1075453g) this.A01;
                AbstractC42311tU.A00();
                AbstractC22352AkD.A1P(c1075453g.A00);
                c1075453g.A01(numValueOf);
                return AbstractC165627oS.A0S(42);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                CharSequence charSequenceA0A = AbstractC18130li.A0A(((C36894Hf4) this.A01).A01());
                ((C2JG) this.A00).A05(C43983Koa.A00(charSequenceA0A, 42));
                function1 = ((C38501INu) this.A02).A08;
                objWithMarker = charSequenceA0A.toString();
                function1.invoke(objWithMarker);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C479229a c479229a2 = (C479229a) this.A01;
                Function0 function03 = (Function0) this.A00;
                EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0o;
                String strA08 = AbstractC480029j.A08(c479229a2, 2132018484);
                EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2u;
                EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3M;
                EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A1P;
                EnumC40029Iyt enumC40029Iyt2 = EnumC40029Iyt.A1Q;
                Integer num = C0RG.A00;
                EnumC40024Iyo enumC40024Iyo = EnumC40024Iyo.A0S;
                EnumC40030Iyu enumC40030Iyu = EnumC40030Iyu.A1i;
                return new C39689ItH(enumC40032Iyw, enumC40033Iyx2, enumC40033Iyx, enumC40024Iyo, EnumC40025Iyp.A0i, enumC40029Iyt2, enumC40029Iyt, enumC40030Iyu, enumC40030Iyu, num, C0RG.A01, strA08, function03, true);
            default:
                return A06(this, i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HU8(C2JG c2jg, C2JG c2jg2, C2JG c2jg3, int i) {
        super(0);
        this.f2119$t = i;
        switch (i) {
            case 10:
            case 11:
                this.A01 = c2jg;
                this.A00 = c2jg2;
                this.A02 = c2jg3;
                break;
            default:
                this.A02 = c2jg;
                this.A00 = c2jg2;
                this.A01 = c2jg3;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HU8(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f2119$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }
}
