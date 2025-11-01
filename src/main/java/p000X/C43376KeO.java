package p000X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.primitive.textinput.TextInputView;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.fbpay.w3c.CardDetails;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KeO */
/* loaded from: classes8.dex */
public final class C43376KeO extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2547$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43376KeO(Object obj, Object obj2, String str, int i) {
        super(0);
        this.f2547$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x013e  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C49302Fg c49302FgA03;
        ContactEntryModel contactEntryModel;
        int i;
        C23109AxG c23109AxGA04;
        boolean z;
        Object value;
        E6D e6d;
        InterfaceC21908AcS interfaceC21908AcS;
        String str;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        String str2;
        boolean z6;
        boolean z7;
        C0NX c0nx;
        int i3;
        String str3;
        Throwable th;
        String str4;
        C27556CxS c27556CxSA00;
        Object value2;
        Function1 function1;
        C42826KMx c42826KMx;
        C21473AOb c21473AOb;
        Context contextA08;
        AnonymousClass473 anonymousClass473;
        String str5;
        Integer num;
        Integer num2;
        switch (this.f2547$t) {
            case 0:
                C5KK.A00(new C5KJ((C101914pP) this.A00, C0RG.A01, this.A02, C24750yX.A07(this.A01), null));
                return C0Es.A00;
            case 1:
                String str6 = this.A02;
                String str7 = ((ViewerContext) ((C03G) this.A00).element).mUserId;
                C24750yX.A0C(str7);
                String str8 = ((ViewerContext) ((C03G) this.A01).element).mUserId;
                C24750yX.A0C(str8);
                return new FbUserSessionImpl(str6, str7, str8);
            case 2:
                if (NQ7.A06(NQ7.A01(null, this.A02, null, null, null, null))) {
                    AnonymousClass001.A09().post(new KU7((C479229a) this.A01, (C57162hE) this.A00));
                }
                return AbstractC165627oS.A0S(0);
            case 3:
                if (NQ7.A09(NQ7.A01(null, null, null, this.A02, null, null))) {
                    AnonymousClass001.A09().post(new KU8((C479229a) this.A01, (C57162hE) this.A00));
                }
                return AbstractC165627oS.A0S(1);
            case 4:
                C479229a c479229a = (C479229a) this.A00;
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61682qx.A00(null, C0RG.A04, 1, AbstractC165617oR.A05());
                C38553IPu c38553IPu = (C38553IPu) this.A01;
                String str9 = this.A02;
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C28u c28u = C28u.FLEX_START;
                EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                NG9 ng9 = c38553IPu.A01;
                CardDetails cardDetails = c38553IPu.A02;
                c2h4A0V2.A00(new C38517IOk(ng9, cardDetails, Boolean.valueOf(c38553IPu.A06)));
                if (C24750yX.areEqual(str9, AbstractC47047MbR.A00(C0RG.A01))) {
                    C24750yX.A0G(ng9, 1);
                    C38400IJx c38400IJx = new C38400IJx();
                    c38400IJx.A00 = ng9;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c49302FgA03 = c38400IJx;
                } else {
                    C41681s6 c41681s63 = c2h4A0V2.A00;
                    JV7 jv7 = ng9.A0G;
                    long jA06 = AbstractC165617oR.A06();
                    c49302FgA03 = AbstractC41926Jrr.A03(ng9, c41681s63, Integer.valueOf(JV7.A00(jv7, EnumC41571rt.A1x)), null, 0.0f, C01892.fb_ic_privacy_filled_24, jA06, jA06);
                }
                c2h4A0V2.A00(c49302FgA03);
                c2h4A0V.A00(C2H5.A0m(c41681s62, c2h4A0V2, null, c28u, enumC49622Gn));
                if (!NPe.A07(ng9, cardDetails) && (contactEntryModel = c38553IPu.A00) != null) {
                    C38398IJv c38398IJv = new C38398IJv();
                    c38398IJv.A00 = ng9;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V.A00(c38398IJv);
                    boolean z8 = c38553IPu.A04;
                    Function0 function0 = c38553IPu.A03;
                    boolean z9 = c38553IPu.A05;
                    C24750yX.A0G(function0, 4);
                    C38456IMb c38456IMb = new C38456IMb();
                    c38456IMb.A01 = ng9;
                    c38456IMb.A00 = contactEntryModel;
                    c38456IMb.A03 = z8;
                    c38456IMb.A02 = function0;
                    c38456IMb.A04 = z9;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V.A00(c38456IMb);
                }
                return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
            case 5:
                AnonymousClass001.A09().post(new KWO((C479229a) this.A01, (C57162hE) this.A00, this.A02));
                return null;
            case 6:
                AnonymousClass001.A09().post(new KWP((C479229a) this.A01, (C57162hE) this.A00, this.A02));
                return null;
            case 7:
                AnonymousClass001.A09().post(new KWQ((C479229a) this.A01, (C57162hE) this.A00, this.A02));
                return null;
            case 8:
                Context context = (Context) this.A00;
                C23341B4m c23341B4m = (C23341B4m) this.A01;
                FbUserSession fbUserSessionA02 = C23341B4m.A02(c23341B4m);
                String str10 = this.A02;
                AbstractC27677Czm.A00(context, fbUserSessionA02, str10);
                FbUserSession fbUserSessionA022 = C23341B4m.A02(c23341B4m);
                C23341B4m.A01(c23341B4m);
                AbstractC27677Czm.A01(fbUserSessionA022, context);
                if (C23341B4m.A01(c23341B4m) == C2ON.A0B) {
                    c23109AxGA04 = C23341B4m.A04(c23341B4m);
                    z = false;
                } else {
                    FragmentActivity activity = c23341B4m.getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                    }
                    c23109AxGA04 = C23341B4m.A04(c23341B4m);
                    z = true;
                }
                C24750yX.A0G(str10, 0);
                if (!z) {
                    C0WC c0wc = c23109AxGA04.A0D;
                    ArrayList arrayListA0g = AbstractC12100Xa.A0g(((C23938BRp) c0wc.getValue()).A06);
                    int size = arrayListA0g.size();
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            if (C24750yX.areEqual(((BRU) arrayListA0g.get(i5)).A0B, str10)) {
                                arrayListA0g.remove(i5);
                                i4 = i5;
                            } else {
                                i5++;
                            }
                        }
                    }
                    BRU bru = i4 < arrayListA0g.size() ? (BRU) arrayListA0g.get(i4) : null;
                    do {
                        value = c0wc.getValue();
                        C23938BRp c23938BRp = (C23938BRp) value;
                        e6d = c23938BRp.A01;
                        interfaceC21908AcS = c23938BRp.A03;
                        str = c23938BRp.A05;
                        z2 = c23938BRp.A0C;
                        z3 = c23938BRp.A09;
                        i2 = c23938BRp.A00;
                        z4 = c23938BRp.A0A;
                        z5 = c23938BRp.A08;
                        str2 = c23938BRp.A04;
                        z6 = c23938BRp.A0B;
                        z7 = c23938BRp.A07;
                        C24750yX.A0G(e6d, 0);
                    } while (!c0wc.AH4(value, new C23938BRp(e6d, bru, interfaceC21908AcS, str, str2, arrayListA0g, i2, z2, z3, z4, z5, z6, z7)));
                }
                AbstractC42681u7.A02(null, null, new C22550AnU(c23109AxGA04, str10, null, 11), ViewModelKt.getViewModelScope(c23109AxGA04), 3);
                return C0Es.A00;
            case 9:
                String str11 = this.A02;
                if (str11 == null || (i = ((C24752Bkr) this.A01).A00) <= 0) {
                    return str11;
                }
                C479229a c479229a2 = (C479229a) this.A00;
                return AbstractC22356AkH.A0t(c479229a2, str11, C0RB.A00(AbstractC22358AkJ.A0E(c479229a2.A06), Integer.valueOf(i), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), false, true, false), 2132034737);
            case 10:
                if (C24750yX.areEqual(this.A02, ECE.A00(216))) {
                    String str12 = C1CL.A02((FbUserSession) this.A00).mUserId;
                    C24750yX.A0C(str12);
                    long j = Long.parseLong(str12);
                    C33711FuL c33711FuL = (C33711FuL) AbstractC272018e.A05(99606);
                    String str13 = ((BusinessInboxPlacedOrder) this.A01).A03;
                    C24750yX.A0C(str13);
                    long j2 = Long.parseLong(str13);
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c33711FuL.A00), "messenger_order_history_inbox_order_click");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A6X("consumer_id", Long.valueOf(j));
                        c62112rgA0A.A6X(AbstractC93724aA.A00(433), Long.valueOf(j2));
                        c62112rgA0A.Beo();
                    }
                }
                return C0Es.A00;
            case 11:
                DAS.A02((FbUserSession) this.A00, (DAS) this.A01, null, null, this.A02, true);
                return C0Es.A00;
            case 12:
                return AbstractC22356AkH.A11(new C22550AnU(this.A01, this.A02, null, 40), (C4D0) this.A00);
            case 13:
                Object objA01 = C272118f.A01(67919);
                C28436DaV c28436DaV = (C28436DaV) this.A01;
                Context context2 = c28436DaV.A01;
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(c28436DaV.A02);
                String str14 = this.A02;
                Object obj = this.A00;
                ThreadKey threadKey = c28436DaV.A05;
                C273418w c273418wA01 = C273318u.A01(context2, 82658);
                C0X0 c0x0BjJ = c28436DaV.A07.BjJ();
                if (c0x0BjJ != null) {
                    ((C143036mS) C273418w.A0D(c273418wA01)).A0S(c0x0BjJ, C2ON.A07, c28436DaV.A03, threadKey, new C29130Dnd(context2, lifecycleScope, c0x0BjJ, objA01, c28436DaV, threadKey, obj, str14, 1), false);
                }
                return C0Es.A00;
            case 14:
                C0BN c0bn = (C0BN) this.A00;
                InterfaceC76563fY interfaceC76563fY = ((C58042ip) this.A01).A0C;
                c0bn.element = interfaceC76563fY != null ? interfaceC76563fY.verifyAuthToken(this.A02) : false;
                return C0Es.A00;
            case 15:
                c0nx = ((C70403Kv) this.A01).A00;
                i3 = 794504198;
                str3 = "image_rotation_from_exif_error";
                InterfaceC09250Jq interfaceC09250JqACl = c0nx.ACl(str3, i3);
                th = (Throwable) this.A00;
                if (th != null) {
                    interfaceC09250JqACl.CxF(th);
                }
                str4 = this.A02;
                if (str4 != null) {
                    interfaceC09250JqACl.A8c("input_path", str4);
                }
                interfaceC09250JqACl.report();
                return C0Es.A00;
            case 16:
                c0nx = ((C70403Kv) this.A01).A00;
                i3 = 794504198;
                str3 = "input_file_path_error";
                InterfaceC09250Jq interfaceC09250JqACl2 = c0nx.ACl(str3, i3);
                th = (Throwable) this.A00;
                if (th != null) {
                }
                str4 = this.A02;
                if (str4 != null) {
                }
                interfaceC09250JqACl2.report();
                return C0Es.A00;
            case 17:
                C25237Bso c25237Bso = (C25237Bso) this.A01;
                C2H4 c2h4 = (C2H4) this.A00;
                String strA00 = Cg0.A00(this.A02);
                C273418w c273418wA00 = C27791Ba.A00(AbstractC22353AkE.A09(c2h4), 82987);
                if (c25237Bso.A0d && strA00 != null && (c27556CxSA00 = ((CWQ) C273418w.A0D(c273418wA00)).A00(AbstractC22351AkC.A00(535))) != null) {
                    c27556CxSA00.A01(new C195009Hp(c25237Bso.A09, AnonymousClass001.A0K(), strA00));
                }
                return C0Es.A00;
            case 18:
                InspirationViewModel inspirationViewModel = (InspirationViewModel) this.A01;
                InspirationViewModel.A02(inspirationViewModel, (EnumC39783Iuq) this.A00, this.A02, false);
                C0WC c0wc2 = inspirationViewModel.A0C;
                do {
                    value2 = c0wc2.getValue();
                } while (!C41759Jn4.A01((C41759Jn4) value2, value2, c0wc2, false));
                inspirationViewModel.A06.A00 = null;
                return C0Es.A00;
            case 19:
                if (!((C0BN) this.A00).element) {
                    C36894Hf4 c36894Hf4 = ((IQS) this.A01).A01;
                    c36894Hf4.A02();
                    String str15 = this.A02;
                    if (str15 != null) {
                        c36894Hf4.A06(str15);
                        int length = c36894Hf4.A01().length();
                        C2IO.A02(null);
                        TextInputView textInputView = c36894Hf4.A02;
                        if (textInputView == null) {
                            return null;
                        }
                        textInputView.setSelection(length, length);
                        return null;
                    }
                }
                return null;
            case 20:
                Function1 function12 = ((IPX) this.A01).A02;
                String str16 = this.A02;
                if (str16 == null) {
                    str16 = "";
                }
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) this.A00;
                String str17 = imagineGeneratedMedia != null ? imagineGeneratedMedia.A0C : null;
                C42826KMx c42826KMx2 = new C42826KMx();
                c42826KMx2.A00 = str16;
                c42826KMx2.A01 = str17;
                c42826KMx = c42826KMx2;
                function1 = function12;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(c42826KMx);
                return C0Es.A00;
            case 21:
                Function1 function13 = ((IPX) this.A01).A02;
                String str18 = this.A02;
                if (str18 == null) {
                    str18 = "";
                }
                ImagineGeneratedMedia imagineGeneratedMedia2 = (ImagineGeneratedMedia) this.A00;
                String str19 = imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A0C : null;
                C42825KMw c42825KMw = new C42825KMw();
                c42825KMw.A00 = str18;
                c42825KMw.A01 = str19;
                c42826KMx = c42825KMw;
                function1 = function13;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(c42826KMx);
                return C0Es.A00;
            case 22:
                c21473AOb = InterfaceC22272Ais.A00;
                contextA08 = (Context) this.A00;
                anonymousClass473 = ((IP9) this.A01).A00;
                str5 = this.A02;
                num = C0RG.A01;
                num2 = C0RG.A0N;
                c21473AOb.A00(contextA08, anonymousClass473, num, num2, str5);
                return C0Es.A00;
            case 23:
                c21473AOb = InterfaceC22272Ais.A00;
                contextA08 = (Context) this.A00;
                anonymousClass473 = null;
                str5 = this.A02;
                num = C0RG.A01;
                num2 = C0RG.A0N;
                c21473AOb.A00(contextA08, anonymousClass473, num, num2, str5);
                return C0Es.A00;
            case 24:
                c21473AOb = InterfaceC22272Ais.A00;
                contextA08 = AbstractC22356AkH.A08((InterfaceC881248q) this.A00);
                anonymousClass473 = ((C38450ILv) this.A01).A00;
                str5 = this.A02;
                num = C0RG.A01;
                num2 = C0RG.A0u;
                c21473AOb.A00(contextA08, anonymousClass473, num, num2, str5);
                return C0Es.A00;
            case 25:
                while (true) {
                    KP3 kp3 = (KP3) this.A01;
                    C06E c06e = kp3.A03;
                    if (!c06e.isEmpty() && !C24750yX.areEqual(((C40323J9s) c06e.A0R()).A02, this.A02)) {
                        Function1 function14 = (Function1) this.A00;
                        KKK kkk = kp3.A00;
                        if (function14 == null) {
                            function14 = C43954Ko2.A00;
                        }
                        kkk.A05(function14);
                        c06e.A0U();
                        AbstractC165617oR.A1Z(kp3.A06, false);
                    }
                }
                return C0Es.A00;
            case 26:
                String str20 = this.A02;
                if (!str20.equals("IMPLEMENTATION")) {
                    throw C18O.A0T("No implementation bound to key: %s", new Object[]{str20});
                }
                ((ViewGroup) this.A01).removeAllViews();
                return C0Es.A00;
            case 27:
                c21473AOb = InterfaceC22272Ais.A00;
                contextA08 = (Context) this.A00;
                anonymousClass473 = ((IM6) this.A01).A00;
                str5 = this.A02;
                num = C0RG.A01;
                num2 = C0RG.A0u;
                c21473AOb.A00(contextA08, anonymousClass473, num, num2, str5);
                return C0Es.A00;
            default:
                c21473AOb = InterfaceC22272Ais.A00;
                contextA08 = (Context) this.A00;
                anonymousClass473 = ((C38528IOv) this.A01).A00;
                str5 = this.A02;
                num = C0RG.A01;
                num2 = C0RG.A0u;
                c21473AOb.A00(contextA08, anonymousClass473, num, num2, str5);
                return C0Es.A00;
        }
    }
}
