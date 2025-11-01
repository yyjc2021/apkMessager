package p000X;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.text.DynamicLayout;
import android.text.TextPaint;
import android.text.format.DateFormat;
import android.widget.DatePicker;
import android.widget.PopupWindow;
import android.widget.TimePicker;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.shared.feedback.optionsprovider.FeedbackBadOption;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.voicecard.bizagent.service.MetaAiBizAgentNetworkService;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkl */
/* loaded from: classes8.dex */
public final class C43763Kkl extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2579$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43763Kkl(int i, Object obj, Object obj2) {
        super(0);
        this.f2579$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static C43763Kkl A00(Object obj, Object obj2, int i) {
        return new C43763Kkl(i, obj, obj2);
    }

    public static void A01(C479229a c479229a, Object obj, Object obj2, Object[] objArr, int i) {
        C2JI.A00(c479229a, new C43763Kkl(i, obj, obj2), objArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x06ea  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        InterfaceC44634Kzt interfaceC44634Kzt;
        InterfaceC44634Kzt interfaceC44634Kzt2;
        Function0 function0A03;
        Function0 function0;
        InterfaceC162197iL interfaceC162197iLA02;
        boolean z;
        KPT kpt;
        Runnable runnable;
        Handler handler;
        int length;
        String strA0Z;
        int iA00;
        C39464IpT c39464IpT;
        C39464IpT c39464IpT2;
        int iA002;
        Function1 function1;
        Object objA08;
        Function0 function02;
        String strA00;
        String string;
        Object obj;
        EnumC39752IuL enumC39752IuL;
        AlertDialog timePickerDialog;
        double d;
        EnumC40085Izz enumC40085Izz;
        C39463IpS c39463IpS;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        switch (this.f2579$t) {
            case 0:
                function1 = (Function1) this.A00;
                objA08 = this.A01;
                function1.invoke(objA08);
                return C0Es.A00;
            case 1:
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61682qx.A00(null, C0RG.A02, 1, AbstractC165627oS.A0B());
                IMW imw = (IMW) this.A01;
                C29X c29xA002 = c29xA00.A00(imw.A00);
                C41681s6 c41681s6 = ((C479229a) this.A00).A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                List list = imw.A03;
                if (list != null && !list.isEmpty()) {
                    List list2 = imw.A02;
                    AnonymousClass473 anonymousClass473 = imw.A01;
                    C38581IQx c38581IQx = new C38581IQx();
                    c38581IQx.A04 = list;
                    c38581IQx.A02 = null;
                    c38581IQx.A03 = list2;
                    c38581IQx.A01 = null;
                    c38581IQx.A00 = anonymousClass473;
                    c38581IQx.A05 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V.A00(c38581IQx);
                }
                return C2H5.A0f(c41681s6, c2h4A0V, c29xA002);
            case 2:
                C141626jv c141626jvA00 = AbstractC41826JoJ.A00(C38581IQx.A06);
                EnumC40018Iyh enumC40018Iyh = EnumC40018Iyh.A07;
                c141626jvA00.A04(enumC40018Iyh, "search_summary");
                C2H4 c2h4 = (C2H4) this.A00;
                AbstractC41144Jct.A00(c2h4, c141626jvA00);
                c141626jvA00.A03();
                C38581IQx c38581IQx2 = (C38581IQx) this.A01;
                function02 = c38581IQx2.A05;
                if (function02 == null) {
                    Context contextA09 = AbstractC22353AkE.A09(c2h4);
                    AnonymousClass473 anonymousClass4732 = c38581IQx2.A00;
                    if (anonymousClass4732 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    List<JZI> list3 = c38581IQx2.A04;
                    if (list3 == null) {
                        list3 = C17700kr.A00;
                    }
                    C24750yX.A0G(list3, 0);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list3);
                    for (JZI jzi : list3) {
                        String str2 = jzi.A02;
                        String str3 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str4 = jzi.A03;
                        Uri uri = jzi.A00;
                        String string2 = null;
                        if (uri != null && (string = uri.toString()) != null) {
                            str3 = string;
                        }
                        C41767JnC c41767JnC = jzi.A01;
                        if (c41767JnC != null && (strA00 = C41767JnC.A00(c41767JnC)) != null) {
                            try {
                                Uri uriA04 = C0C4.A04(strA00);
                                if (uriA04 != null) {
                                    string2 = uriA04.toString();
                                }
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                        }
                        arrayListA1R.add(new JZK(str2, str3, str4, string2));
                    }
                    C43994Kop c43994Kop = new C43994Kop(0, contextA09, anonymousClass4732);
                    JPD jpd = new JPD();
                    Map mapA10 = jpd.A00;
                    if (mapA10 == null) {
                        mapA10 = C18N.A10();
                        jpd.A00 = mapA10;
                    }
                    mapA10.put(enumC40018Iyh, "search_list");
                    JHZ.A00(contextA09, anonymousClass4732, jpd, arrayListA1R, c43994Kop);
                } else {
                    function02.invoke();
                }
                return C0Es.A00;
            case 3:
                C141626jv c141626jvA002 = AbstractC41826JoJ.A00(C38577IQt.A07);
                AbstractC41143Jcs.A01(c141626jvA002, "see_more");
                C2H4 c2h42 = (C2H4) this.A00;
                AbstractC41144Jct.A00(c2h42, c141626jvA002);
                c141626jvA002.A03();
                C38577IQt c38577IQt = (C38577IQt) this.A01;
                AbstractC189058vW abstractC189058vW = c38577IQt.A01;
                if (abstractC189058vW != null) {
                    abstractC189058vW.A00(0, 59, "rich_response_table_open_cta");
                }
                JV0 jv0 = C39657Isl.A02;
                Context contextA092 = AbstractC22353AkE.A09(c2h42);
                AnonymousClass473 anonymousClass4733 = c38577IQt.A00;
                KOR kor = c38577IQt.A02;
                boolean zA0E = AbstractC42038JuL.A0E(c2h42, EnumC40025Iyp.A0O);
                C18P.A1I(anonymousClass4733, kor);
                JAD jad = new JAD();
                jad.A00 = anonymousClass4733;
                jad.A02 = kor;
                jad.A01 = abstractC189058vW;
                jad.A03 = zA0E;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                jv0.A00(contextA092, jad);
                return C0Es.A00;
            case 4:
                C38547IPo c38547IPo = (C38547IPo) this.A01;
                Runnable runnable2 = (Runnable) AbstractC22354AkF.A0w(this.A00);
                if (runnable2 != null) {
                    c38547IPo.A02.removeCallbacks(runnable2);
                }
                return C0Es.A00;
            case 5:
                IQ9 iq9 = (IQ9) this.A01;
                iq9.A02.invoke(((FeedbackBadOption) this.A00).A01, iq9.A00);
                return C0Es.A00;
            case 6:
                AbstractC22352AkD.A1R(this.A00);
                ((PopupWindow) this.A01).dismiss();
                return C0Es.A00;
            case 7:
                if (((BtU) this.A01).A05) {
                    ((C37237Hl4) this.A00).A02();
                }
                C37237Hl4 c37237Hl4 = (C37237Hl4) this.A00;
                InterfaceC880948m interfaceC880948m = c37237Hl4.A0B;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                c37237Hl4.A0B = null;
                c37237Hl4.A02();
                return C0Es.A00;
            case 8:
                return C0Es.A00;
            case 9:
                IO1 io1 = (IO1) this.A01;
                C29X c29xA0T = io1.A0C ? io1.A03 : AbstractC36439HSu.A0T();
                C479229a c479229a = (C479229a) this.A00;
                Function1 function12 = io1.A08;
                if (C24750yX.areEqual(io1.A04, KPD.A00) && function12 != null) {
                    return function12.invoke(c29xA0T);
                }
                String str5 = io1.A05;
                if (str5 == null || (str = io1.A06) == null) {
                    return AbstractC22352AkD.A0P();
                }
                C41681s6 c41681s62 = c479229a.A06;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                c2h4A0V2.A00(new IQV(null, AbstractC165607oQ.A0d(c29xA0T != C29X.A02 ? c29xA0T : null, new C50192Ix(C0RG.A0Y, C43984Kob.A00(io1, 42))), null, null, str5, str, io1.A09, io1.A01, io1.A0B, io1.A0A));
                return AbstractC165617oR.A0J(io1.A02, c41681s62, c2h4A0V2, c29xA0T);
            case 10:
                boolean z2 = ((C38588IRe) this.A01).A0B;
                C51388OsG c51388OsG = (C51388OsG) AbstractC22354AkF.A0w(this.A00);
                if (z2) {
                    if (c51388OsG == null) {
                        return null;
                    }
                    c51388OsG.A00();
                    return null;
                }
                if (c51388OsG == null) {
                    return null;
                }
                c51388OsG.A01();
                return null;
            case 11:
                C51388OsG c51388OsG2 = (C51388OsG) AbstractC22354AkF.A0w(this.A00);
                if (c51388OsG2 == null) {
                    return null;
                }
                c51388OsG2.A02(((C38588IRe) this.A01).A02);
                return null;
            case 12:
                boolean z3 = ((C38588IRe) this.A01).A0A;
                C51388OsG c51388OsG3 = (C51388OsG) AbstractC22354AkF.A0w(this.A00);
                if (z3) {
                    if (c51388OsG3 == null || (interfaceC44634Kzt2 = c51388OsG3.A00) == null) {
                        return null;
                    }
                    interfaceC44634Kzt2.ChI();
                    return null;
                }
                if (c51388OsG3 == null || (interfaceC44634Kzt = c51388OsG3.A00) == null) {
                    return null;
                }
                interfaceC44634Kzt.pause();
                return null;
            case 13:
                C51388OsG c51388OsG4 = (C51388OsG) AbstractC22354AkF.A0w(this.A00);
                if (c51388OsG4 == null) {
                    return null;
                }
                C38588IRe c38588IRe = (C38588IRe) this.A01;
                c51388OsG4.A03(c38588IRe.A06, c38588IRe.A07, c38588IRe.A08, c38588IRe.A01, c38588IRe.A00, c38588IRe.A0A);
                return null;
            case 14:
                C51388OsG c51388OsG5 = (C51388OsG) AbstractC22354AkF.A0w(this.A00);
                if (c51388OsG5 == null) {
                    return null;
                }
                Function1 function13 = ((C38588IRe) this.A01).A09;
                InterfaceC44634Kzt interfaceC44634Kzt3 = c51388OsG5.A00;
                if (interfaceC44634Kzt3 == null) {
                    return null;
                }
                KPF kpf = (KPF) interfaceC44634Kzt3;
                if (function13 == null) {
                    return null;
                }
                kpf.A01 = function13;
                return null;
            case 15:
                ((C2JG) this.A00).A05(C43984Kob.A00(this.A01, 44));
                return null;
            case 16:
            case 19:
            case 20:
            case 21:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                Function0 function03 = (Function0) this.A00;
                if (function03 == null || (objInvoke = function03.invoke()) == null) {
                    ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                    return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
                }
                return objInvoke;
            case 17:
                C479229a c479229a2 = (C479229a) this.A00;
                return AbstractC42038JuL.A09(c479229a2, ((IM5) this.A01).A00, null, AbstractC42038JuL.A0B(c479229a2, EnumC40033Iyx.A2u, null));
            case 18:
                function0A03 = C43765Kkn.A03(this.A01, 45);
                function0 = ((C42766KKn) this.A00).A00;
                C24750yX.A0G(function0, 2);
                IL7 il7 = new IL7();
                il7.A01 = function0A03;
                il7.A00 = function0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return il7;
            case 22:
                function1 = ((IR1) this.A01).A03;
                objA08 = this.A00;
                function1.invoke(objA08);
                return C0Es.A00;
            case 23:
                obj = this.A00;
                enumC39752IuL = EnumC39752IuL.A03;
                if (obj != enumC39752IuL) {
                    TaskViewModel taskViewModel = ((IR1) this.A01).A02;
                    C40945JZa c40945JZaA00 = TaskViewModel.A00(taskViewModel);
                    C0WC c0wc = taskViewModel.A06;
                    while (!c0wc.AH4(c0wc.getValue(), HT5.A01(C40945JZa.A00(c40945JZaA00.A01, enumC39752IuL, c40945JZaA00.A03, c40945JZaA00.A04, c40945JZaA00.A05, c40945JZaA00.A00), null, null, null, null, AbstractC36436HSr.A0l(c0wc), null, null, 507))) {
                    }
                }
                return C0Es.A00;
            case 24:
                obj = this.A00;
                enumC39752IuL = EnumC39752IuL.A02;
                if (obj != enumC39752IuL) {
                }
                return C0Es.A00;
            case 25:
                ((C36894Hf4) this.A00).A05((C42131JyC) this.A01);
                return C0Es.A00;
            case 26:
                C42131JyC c42131JyC = new C42131JyC(this.A01, 20);
                C36894Hf4 c36894Hf4 = (C36894Hf4) this.A00;
                c36894Hf4.A04(c42131JyC);
                return AbstractC22352AkD.A0K(A00(c36894Hf4, c42131JyC, 25));
            case 27:
                function1 = ((IR1) this.A01).A04;
                objA08 = this.A00;
                function1.invoke(objA08);
                return C0Es.A00;
            case 28:
                INE ine = (INE) this.A01;
                Context contextA093 = AbstractC22353AkE.A09((C2H4) this.A00);
                C40945JZa c40945JZa = ine.A01;
                Integer num = ine.A03;
                TaskViewModel taskViewModel2 = ine.A02;
                if (!taskViewModel2.A04.A0I) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(6, 1);
                    if (c40945JZa != null) {
                        calendar.setTime(c40945JZa.A05);
                    }
                    final E53 e53 = new E53(5, c40945JZa, ine);
                    DatePickerDialog datePickerDialog = num != null ? new DatePickerDialog(contextA093, num.intValue(), new DatePickerDialog.OnDateSetListener() { // from class: X.Juv
                        @Override // android.app.DatePickerDialog.OnDateSetListener
                        public final /* synthetic */ void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                            e53.invoke(datePicker, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
                        }
                    }, calendar.get(1), calendar.get(2), calendar.get(5)) : new DatePickerDialog(contextA093, new DatePickerDialog.OnDateSetListener() { // from class: X.Juv
                        @Override // android.app.DatePickerDialog.OnDateSetListener
                        public final /* synthetic */ void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                            e53.invoke(datePicker, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
                        }
                    }, calendar.get(1), calendar.get(2), calendar.get(5));
                    Calendar calendar2 = Calendar.getInstance();
                    long timeInMillis = calendar2.getTimeInMillis();
                    C24750yX.A0G(taskViewModel2.A01, 0);
                    AbstractC165637oT.A12(FbInjector.A00());
                    calendar2.add(6, C18N.A08(C1CO.A03(), 72623211166303529L));
                    long timeInMillis2 = calendar2.getTimeInMillis();
                    datePickerDialog.getDatePicker().setMinDate(timeInMillis);
                    C24750yX.A0G(taskViewModel2.A01, 0);
                    AbstractC93764aE.A0h();
                    if (C18N.A1X(C1CO.A03(), 72341736189533780L)) {
                        datePickerDialog.getDatePicker().setMaxDate(timeInMillis2);
                    }
                    datePickerDialog.getDatePicker().setDescendantFocusability(393216);
                    timePickerDialog = datePickerDialog;
                    timePickerDialog.show();
                }
                return C0Es.A00;
            case 29:
                INE ine2 = (INE) this.A01;
                Context contextA094 = AbstractC22353AkE.A09((C2H4) this.A00);
                C40945JZa c40945JZa2 = ine2.A01;
                Integer num2 = ine2.A03;
                if (!ine2.A02.A04.A0I) {
                    Calendar calendar3 = Calendar.getInstance();
                    calendar3.set(11, 9);
                    calendar3.set(12, 0);
                    calendar3.set(13, 0);
                    if (c40945JZa2 != null) {
                        calendar3.setTime(c40945JZa2.A05);
                    }
                    final HT6 ht6 = new HT6(ine2, 44);
                    timePickerDialog = num2 != null ? new TimePickerDialog(contextA094, num2.intValue(), new TimePickerDialog.OnTimeSetListener() { // from class: X.Juy
                        @Override // android.app.TimePickerDialog.OnTimeSetListener
                        public final /* synthetic */ void onTimeSet(TimePicker timePicker, int i, int i2) {
                            ht6.invoke(timePicker, Integer.valueOf(i), Integer.valueOf(i2));
                        }
                    }, calendar3.get(11), calendar3.get(12), DateFormat.is24HourFormat(contextA094)) : new TimePickerDialog(contextA094, new TimePickerDialog.OnTimeSetListener() { // from class: X.Juy
                        @Override // android.app.TimePickerDialog.OnTimeSetListener
                        public final /* synthetic */ void onTimeSet(TimePicker timePicker, int i, int i2) {
                            ht6.invoke(timePicker, Integer.valueOf(i), Integer.valueOf(i2));
                        }
                    }, calendar3.get(11), calendar3.get(12), DateFormat.is24HourFormat(contextA094));
                    timePickerDialog.show();
                }
                return C0Es.A00;
            case 30:
                IMY imy = (IMY) this.A01;
                if (!imy.A02.A04.A0I) {
                    List listA1H = AbstractC16250gj.A1H(EnumC39894Iwd.A05, EnumC39894Iwd.A02, EnumC39894Iwd.A06);
                    C40945JZa c40945JZa3 = imy.A01;
                    int iIndexOf = c40945JZa3 != null ? listA1H.indexOf(c40945JZa3.A01) : 0;
                    Integer num3 = imy.A03;
                    C2H4 c2h43 = (C2H4) this.A00;
                    AlertDialog.Builder builder = num3 != null ? new AlertDialog.Builder(c2h43.A00.A0C, num3.intValue()) : new AlertDialog.Builder(c2h43.A00.A0C);
                    builder.setTitle(AbstractC480029j.A08(c2h43, 2132026763));
                    ArrayList arrayListA1R2 = AnonymousClass177.A1R(listA1H);
                    Iterator it = listA1H.iterator();
                    while (it.hasNext()) {
                        arrayListA1R2.add(AbstractC480029j.A08(c2h43, ((EnumC39894Iwd) it.next()).displayNameRes));
                    }
                    builder.setSingleChoiceItems((CharSequence[]) arrayListA1R2.toArray(new String[0]), iIndexOf, new DialogInterfaceOnClickListenerC42081JvA(imy, listA1H, 8));
                    builder.show();
                }
                return C0Es.A00;
            case 31:
                C479229a c479229a3 = (C479229a) this.A00;
                IQN iqn = (IQN) this.A01;
                return AbstractC42038JuL.A09(c479229a3, iqn.A00, iqn.A01, iqn.A02);
            case 32:
                C79W c79wA00 = AbstractC99564kv.A00((Context) this.A00, (AnonymousClass473) this.A01, C0RG.A00);
                MetaAiBizAgentNetworkService metaAiBizAgentNetworkService = new MetaAiBizAgentNetworkService();
                metaAiBizAgentNetworkService.A00 = c79wA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C26092CRl c26092CRl = new C26092CRl();
                c26092CRl.A00 = metaAiBizAgentNetworkService;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26092CRl;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return AbstractC42038JuL.A0A((C479229a) this.A00, EnumC40032Iyw.A1G, ((IQK) this.A01).A08 ? EnumC40033Iyx.A2O : EnumC40033Iyx.A1U);
            case 34:
                InterfaceC44195Ksd interfaceC44195Ksd = ((IQK) this.A01).A03;
                Object objInvoke = null;
                if ((interfaceC44195Ksd instanceof EnumC40085Izz) && (enumC40085Izz = (EnumC40085Izz) interfaceC44195Ksd) != null) {
                    return AbstractC42038JuL.A0A((C479229a) this.A00, enumC40085Izz.iconName, enumC40085Izz.color);
                }
                return objInvoke;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                IQK iqk = (IQK) this.A01;
                InterfaceC44195Ksd interfaceC44195Ksd2 = iqk.A03;
                String str6 = (!(interfaceC44195Ksd2 instanceof KPT) || (kpt = (KPT) interfaceC44195Ksd2) == null) ? null : kpt.A00;
                String str7 = iqk.A06;
                if (str7 == null) {
                    if (str6 == null) {
                        interfaceC162197iLA02 = C5LL.A02;
                    }
                    Drawable drawable = (Drawable) this.A00;
                    if (str7 == null) {
                        z = str7.length() == 0;
                    }
                    C18P.A1I(interfaceC162197iLA02, drawable);
                    C40327J9w c40327J9w = new C40327J9w();
                    c40327J9w.A01 = interfaceC162197iLA02;
                    c40327J9w.A00 = drawable;
                    c40327J9w.A02 = z;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c40327J9w;
                }
                str6 = str7;
                if (str6.length() != 0) {
                    interfaceC162197iLA02 = C5LL.A02(str6, null);
                }
                Drawable drawable2 = (Drawable) this.A00;
                if (str7 == null) {
                }
                C18P.A1I(interfaceC162197iLA02, drawable2);
                C40327J9w c40327J9w2 = new C40327J9w();
                c40327J9w2.A01 = interfaceC162197iLA02;
                c40327J9w2.A00 = drawable2;
                c40327J9w2.A02 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40327J9w2;
            case 36:
                function1 = ((C24313Bdm) this.A01).A01;
                objA08 = this.A00;
                function1.invoke(objA08);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                function1 = ((C24313Bdm) this.A01).A02;
                objA08 = this.A00;
                function1.invoke(objA08);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                int i = ((int) (r2.getDisplayMetrics().widthPixels / AbstractC165607oQ.A09(((C479229a) this.A00).A06).getDisplayMetrics().density)) - 32;
                return C18O.A0y(Integer.valueOf((i - 12) / 2), i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C479229a c479229a4 = (C479229a) this.A00;
                GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
                gradientDrawableA0c.setShape(0);
                gradientDrawableA0c.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                gradientDrawableA0c.setColors(new int[]{AbstractC42038JuL.A03(c479229a4, EnumC40033Iyx.A0L, null), AbstractC42038JuL.A03(c479229a4, EnumC40033Iyx.A0K, null), AbstractC42038JuL.A03(c479229a4, EnumC40033Iyx.A0J, null), AbstractC42038JuL.A03(c479229a4, EnumC40033Iyx.A3m, null)});
                float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, AbstractC22358AkJ.A01(c479229a4, jA06), AbstractC22358AkJ.A01(c479229a4, jA06), AbstractC22358AkJ.A01(c479229a4, jA06), AbstractC22358AkJ.A01(c479229a4, jA06)};
                AbstractC22353AkE.A1W(fArr, 0.0f, 0, 1, 2);
                long jA06 = AbstractC165617oR.A06();
                gradientDrawableA0c.setCornerRadii(fArr);
                return gradientDrawableA0c;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return Integer.valueOf(InterfaceC44637Kzw.A00((InterfaceC44222Kt4) this.A00, (InterfaceC44637Kzw) this.A01, EnumC40033Iyx.A0g));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                function0A03 = C43745KkT.A00(this.A01, 33);
                function0 = ((C28544DcY) this.A00).A00;
                C24750yX.A0G(function0, 2);
                IL7 il72 = new IL7();
                il72.A01 = function0A03;
                il72.A00 = function0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return il72;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                C43081up c43081upA02 = AbstractC42831uN.A02(AbstractC42631u1.A00);
                C2JG c2jg = (C2JG) this.A00;
                return AbstractC22352AkD.A0K(new C43360Ke8(c2jg, AbstractC42681u7.A02(null, null, new C36564HYr(c2jg, this.A01, (InterfaceC09350Kg) null, 34), c43081upA02, 3)));
            case 44:
                E70 e70 = ((C22606AoP) this.A01).A0A;
                if (e70 == null) {
                    d = 0.0d;
                } else if (e70 instanceof C28552Dcg) {
                    float fA09 = AbstractC36439HSu.A09((C479229a) this.A00) * 0.9f;
                    if (fA09 > 350.0f) {
                        fA09 = 350.0f;
                    }
                    d = fA09;
                } else {
                    d = e70 instanceof KLS ? 245.0d : 100.0d;
                }
                return AbstractC36437HSs.A0n(d);
            case 45:
                ((IRK) this.A01).A03.A07.A00.getSharedPreferences(AbstractC22351AkC.A00(359), 0).edit().putInt(AbstractC22351AkC.A00(778), ((C22606AoP) this.A00).A00 + 1).commit();
                return C0Es.A00;
            case 46:
                C479229a c479229a5 = (C479229a) this.A00;
                GradientDrawable gradientDrawableA0Q = AbstractC36438HSt.A0Q();
                AbstractC42038JuL.A0C(gradientDrawableA0Q, c479229a5, EnumC40033Iyx.A3M);
                gradientDrawableA0Q.setCornerRadius(AbstractC165637oT.A05(c479229a5, 50.0d));
                return gradientDrawableA0Q;
            case 47:
                IMZ imz = (IMZ) this.A01;
                if (imz.A03 || imz.A00.A02) {
                    function02 = imz.A01;
                    function02.invoke();
                    return C0Es.A00;
                }
                function1 = imz.A02;
                objA08 = AbstractC480029j.A08((C2H4) this.A00, 2132031161);
                function1.invoke(objA08);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractC40954JZj abstractC40954JZj = (AbstractC40954JZj) this.A00;
                String strA0Z2 = ((INX) this.A01).A04;
                if (abstractC40954JZj instanceof C39463IpS) {
                    C39463IpS c39463IpS2 = (C39463IpS) abstractC40954JZj;
                    if (strA0Z2 == null || strA0Z2.length() == 0) {
                        runnable = c39463IpS2.A03;
                        c39464IpT = c39463IpS2;
                        if (runnable != null) {
                            handler = c39463IpS2.A00;
                            c39464IpT2 = c39463IpS2;
                            handler.removeCallbacks(runnable);
                            c39464IpT = c39464IpT2;
                        }
                        c39464IpT.A02();
                    } else if (!C24750yX.areEqual(c39463IpS2.A05, strA0Z2)) {
                        String str8 = c39463IpS2.A05;
                        boolean zA1W = AbstractC93744aC.A1W(str8);
                        if (strA0Z2.startsWith(str8)) {
                            String strA18 = AbstractC93734aB.A18(strA0Z2, c39463IpS2.A05.length());
                            String strA0Z3 = AbstractC10760Rg.A0Z(c39463IpS2.A06, strA18);
                            C24750yX.A0G(strA0Z3, zA1W ? 1 : 0);
                            c39463IpS2.A06 = strA0Z3;
                            strA0Z2 = AbstractC10760Rg.A0Z(c39463IpS2.A05, strA18);
                        } else {
                            c39463IpS2.A02();
                            c39463IpS2.A06 = strA0Z2;
                        }
                        C24750yX.A0G(strA0Z2, zA1W ? 1 : 0);
                        c39463IpS2.A05 = strA0Z2;
                        String str9 = c39463IpS2.A06;
                        JAZ jaz = c39463IpS2.A01;
                        DynamicLayout dynamicLayoutA00 = AbstractC40482JGb.A00(jaz.A05, str9, jaz.A00, jaz.A01, jaz.A03);
                        int lineCount = dynamicLayoutA00.getLineCount();
                        for (int i2 = 0; i2 < lineCount; i2++) {
                            if (i2 % jaz.A02 == 0 && (iA002 = c39463IpS2.A00(dynamicLayoutA00.getLineStart(i2) + ((AbstractC40954JZj) c39463IpS2).A01)) != -1) {
                                List list4 = c39463IpS2.A07;
                                Integer numValueOf = Integer.valueOf(iA002);
                                if (!list4.contains(numValueOf)) {
                                    list4.add(numValueOf);
                                }
                            }
                        }
                        if (c39463IpS2.A04 == null) {
                            c39463IpS2.A03();
                        }
                    }
                } else {
                    C39464IpT c39464IpT3 = (C39464IpT) abstractC40954JZj;
                    if (strA0Z2 == null || (length = strA0Z2.length()) == 0) {
                        runnable = c39464IpT3.A03;
                        c39464IpT = c39464IpT3;
                        if (runnable != null) {
                            handler = c39464IpT3.A00;
                            c39464IpT2 = c39464IpT3;
                            handler.removeCallbacks(runnable);
                            c39464IpT = c39464IpT2;
                        }
                        c39464IpT.A02();
                    } else if (!C24750yX.areEqual(c39464IpT3.A05, strA0Z2)) {
                        String str10 = c39464IpT3.A05;
                        int iMin = 0;
                        while (true) {
                            int length2 = str10.length();
                            if (iMin >= length) {
                                iMin = Math.min(length, length2);
                            } else if (iMin < length2 && strA0Z2.codePointAt(iMin) == str10.codePointAt(iMin)) {
                                iMin++;
                            }
                        }
                        if (iMin != 0) {
                            strA0Z = AbstractC10760Rg.A0Z(c39464IpT3.A06, AbstractC93734aB.A18(strA0Z2, iMin));
                            C24750yX.A0G(strA0Z, 0);
                            c39464IpT3.A06 = strA0Z;
                        } else {
                            c39464IpT3.A02();
                            c39464IpT3.A06 = strA0Z2;
                            strA0Z = strA0Z2;
                        }
                        c39464IpT3.A05 = strA0Z2;
                        JAZ jaz2 = c39464IpT3.A01;
                        DynamicLayout dynamicLayoutA002 = AbstractC40482JGb.A00(jaz2.A05, strA0Z, jaz2.A00, jaz2.A01, jaz2.A03);
                        int lineCount2 = dynamicLayoutA002.getLineCount();
                        for (int i3 = 0; i3 < lineCount2; i3++) {
                            if (i3 >= jaz2.A02 && (iA00 = c39464IpT3.A00(dynamicLayoutA002.getLineStart(i3) + ((AbstractC40954JZj) c39464IpT3).A01)) != -1) {
                                List list5 = c39464IpT3.A07;
                                Integer numValueOf2 = Integer.valueOf(iA00);
                                if (!list5.contains(numValueOf2)) {
                                    list5.add(numValueOf2);
                                    ((AbstractC40954JZj) c39464IpT3).A00++;
                                    ((AbstractC40954JZj) c39464IpT3).A01 = iA00;
                                    c39464IpT3.A06 = AbstractC93734aB.A18(c39464IpT3.A05, iA00);
                                }
                            }
                        }
                        if (c39464IpT3.A04 == null) {
                            c39464IpT3.A03();
                        }
                    }
                }
                return C43742KkQ.A00(11);
            case 49:
                INX inx = (INX) this.A01;
                boolean z4 = inx.A06;
                C479229a c479229a6 = (C479229a) this.A00;
                TextPaint textPaint = new TextPaint();
                textPaint.setTextSize(inx.A00);
                float fA00 = AbstractC40507JHa.A00(c479229a6) * 0.88f;
                float f = 345.0f > fA00 ? fA00 : 345.0f;
                int i4 = inx.A01;
                long j = inx.A02;
                JAZ jaz3 = new JAZ();
                jaz3.A05 = textPaint;
                jaz3.A03 = (int) f;
                jaz3.A00 = 10.0f;
                jaz3.A01 = 1.0f;
                jaz3.A02 = i4;
                jaz3.A04 = j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (z4) {
                    C39464IpT c39464IpT4 = new C39464IpT();
                    c39464IpT4.A01 = jaz3;
                    c39464IpT4.A00 = AnonymousClass001.A09();
                    c39463IpS = c39464IpT4;
                } else {
                    C39463IpS c39463IpS3 = new C39463IpS();
                    c39463IpS3.A01 = jaz3;
                    c39463IpS3.A00 = AnonymousClass001.A09();
                    c39463IpS = c39463IpS3;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c39463IpS;
        }
    }
}
