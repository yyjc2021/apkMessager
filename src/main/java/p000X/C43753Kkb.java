package p000X;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.PopupWindow;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.orca.R$color.C01872;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkb */
/* loaded from: classes8.dex */
public final class C43753Kkb extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2569$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43753Kkb(int i, Object obj, Object obj2) {
        super(0);
        this.f2569$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static C43753Kkb A00(Object obj, Object obj2, int i) {
        return new C43753Kkb(i, obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        Window window;
        View decorView;
        Window window2;
        View decorView2;
        Function0 function0A00;
        C479229a c479229a;
        int i2;
        C39513IqG c39513IqG;
        Window window3;
        View decorView3;
        C36894Hf4 c36894Hf4;
        int i3;
        C38423IKu c38423IKu;
        Function2 function2;
        Object obj;
        Function1 function1;
        Object objA0r;
        Object obj2;
        CharSequence charSequenceA01;
        C36894Hf4 c36894Hf42;
        TextWatcher textWatcher;
        ImagineGeneratedMedia imagineGeneratedMedia;
        Function0 function0;
        C37457Hr2 c37457Hr2;
        CharSequence charSequenceA012;
        String strA0r;
        Object obj3;
        Function1 function12;
        KMB kmb;
        Function1 function13;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        Object objInvoke;
        switch (this.f2569$t) {
            case 0:
                Activity activityA00 = AbstractC460220k.A00(AbstractC22353AkE.A0A(this.A01));
                if (activityA00 != null && (window = activityA00.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                    C0B9.A00(decorView, new C36573HZf(this.A00, 3));
                }
                i = 3;
                function0A00 = new C43742KkQ(i);
                return AbstractC22352AkD.A0K(function0A00);
            case 1:
                C38502INv c38502INv = (C38502INv) this.A01;
                function2 = c38502INv.A07;
                if (function2 != null) {
                    obj = c38502INv.A01;
                    obj2 = this.A00;
                    function2.invoke(obj, obj2);
                }
                return C0Es.A00;
            case 2:
                C479229a c479229a2 = (C479229a) this.A00;
                EnumC40032Iyw enumC40032Iyw = ((INN) this.A01).A00;
                C24750yX.A0I(c479229a2, enumC40032Iyw);
                return AbstractC42038JuL.A09(c479229a2, enumC40032Iyw, null, null);
            case 3:
                Function1 function14 = (Function1) this.A00;
                ImagineGeneratedMedia imagineGeneratedMedia2 = (ImagineGeneratedMedia) this.A01;
                String str = imagineGeneratedMedia2.A0C;
                String str2 = imagineGeneratedMedia2.A0D;
                KMB kmb2 = new KMB();
                kmb2.A00 = str;
                kmb2.A01 = str2;
                function13 = function14;
                kmb = kmb2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function13.invoke(kmb);
                return C0Es.A00;
            case 4:
                Function1 function15 = (Function1) this.A00;
                ImagineGeneratedMedia imagineGeneratedMedia3 = (ImagineGeneratedMedia) this.A01;
                C24750yX.A0G(imagineGeneratedMedia3, 1);
                KM2 km2 = new KM2();
                km2.A00 = imagineGeneratedMedia3;
                function13 = function15;
                kmb = km2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function13.invoke(kmb);
                return C0Es.A00;
            case 5:
                Function1 function16 = (Function1) this.A00;
                ImagineGeneratedMedia imagineGeneratedMedia4 = (ImagineGeneratedMedia) this.A01;
                C24750yX.A0G(imagineGeneratedMedia4, 1);
                KM7 km7 = new KM7();
                km7.A00 = imagineGeneratedMedia4;
                function13 = function16;
                kmb = km7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function13.invoke(kmb);
                return C0Es.A00;
            case 6:
                Activity activityA002 = AbstractC460220k.A00(AbstractC22353AkE.A0A(this.A01));
                if (activityA002 != null && (window2 = activityA002.getWindow()) != null && (decorView2 = window2.getDecorView()) != null) {
                    C0B9.A00(decorView2, new C36573HZf(this.A00, 4));
                }
                i = 4;
                function0A00 = new C43742KkQ(i);
                return AbstractC22352AkD.A0K(function0A00);
            case 7:
                KKK kkk = (KKK) this.A00;
                if (kkk != null) {
                    kkk.Cpk((C36944Hfu) this.A01);
                }
                return C0Es.A00;
            case 8:
                C36944Hfu c36944Hfu = new C36944Hfu(this.A01, 1);
                KKK kkk2 = (KKK) this.A00;
                if (kkk2 != null) {
                    kkk2.A7y(c36944Hfu);
                }
                function0A00 = A00(c36944Hfu, kkk2, 7);
                return AbstractC22352AkD.A0K(function0A00);
            case 9:
                IQS iqs = (IQS) this.A01;
                CharSequence charSequenceA013 = iqs.A01.A01();
                C0BN c0bn = (C0BN) this.A00;
                if (c0bn.element) {
                    Function1 function17 = iqs.A08;
                    KMA kma = new KMA();
                    kma.A00 = charSequenceA013;
                    kma.A01 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function17.invoke(kma);
                }
                c0bn.element = true;
                return C0Es.A00;
            case 10:
                IQS iqs2 = (IQS) this.A01;
                AbstractC40253J6q abstractC40253J6q = iqs2.A04;
                AbstractC40109J0y abstractC40109J0y = null;
                if ((abstractC40253J6q instanceof C39513IqG) && (c39513IqG = (C39513IqG) abstractC40253J6q) != null) {
                    abstractC40109J0y = c39513IqG.A02;
                }
                if (iqs2.A0B && iqs2.A05 == C0RG.A01) {
                    c479229a = (C479229a) this.A00;
                    i2 = 2132026597;
                } else {
                    String str3 = iqs2.A06;
                    if (str3 != null && !AbstractC18130li.A0Q(str3)) {
                        return str3;
                    }
                    boolean z = abstractC40253J6q instanceof C39513IqG;
                    if (z && (abstractC40109J0y instanceof C39507IqA)) {
                        c479229a = (C479229a) this.A00;
                        i2 = 2132026484;
                    } else {
                        c479229a = (C479229a) this.A00;
                        i2 = 2132026502;
                        if (z) {
                            i2 = 2132026485;
                        }
                    }
                }
                return AbstractC480029j.A08(c479229a, i2);
            case 11:
            case 12:
                AbstractC22352AkD.A1R(this.A00);
                ((PopupWindow) this.A01).dismiss();
                return C0Es.A00;
            case 13:
                Activity activityA003 = AbstractC460220k.A00(AbstractC22353AkE.A0A(this.A01));
                if (activityA003 != null && (window3 = activityA003.getWindow()) != null && (decorView3 = window3.getDecorView()) != null) {
                    C0B9.A00(decorView3, new C36573HZf(this.A00, 5));
                }
                i = 5;
                function0A00 = new C43742KkQ(i);
                return AbstractC22352AkD.A0K(function0A00);
            case 14:
                C37454Hqy c37454Hqy = ((IQ6) this.A01).A00;
                ImagineGeneratedMedia imagineGeneratedMedia5 = (ImagineGeneratedMedia) this.A00;
                String str4 = imagineGeneratedMedia5.A0C;
                String str5 = imagineGeneratedMedia5.A0D;
                KMB kmb3 = new KMB();
                kmb3.A00 = str4;
                kmb3.A01 = str5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c37454Hqy.A0A(kmb3);
                return C0Es.A00;
            case 15:
                C37454Hqy c37454Hqy2 = ((IQ6) this.A01).A00;
                ImagineGeneratedMedia imagineGeneratedMedia6 = (ImagineGeneratedMedia) this.A00;
                c37454Hqy2.A0A(new KML(imagineGeneratedMedia6.A00, imagineGeneratedMedia6.A01, imagineGeneratedMedia6.A08, imagineGeneratedMedia6.A0F, imagineGeneratedMedia6.A0A, imagineGeneratedMedia6.A0C, imagineGeneratedMedia6.A0D, 0, 1, true));
                return C0Es.A00;
            case 16:
                function1 = (Function1) this.A01;
                objA0r = this.A00;
                function1.invoke(objA0r);
                return C0Es.A00;
            case 17:
            case 18:
                function2 = (Function2) this.A01;
                obj = this.A00;
                obj2 = null;
                function2.invoke(obj, obj2);
                return C0Es.A00;
            case 19:
                Function1 function18 = ((IQH) this.A01).A04;
                ImagineGeneratedMedia imagineGeneratedMedia7 = (ImagineGeneratedMedia) this.A00;
                String str6 = imagineGeneratedMedia7 != null ? imagineGeneratedMedia7.A0C : null;
                KM3 km3 = new KM3();
                km3.A00 = str6;
                function13 = function18;
                kmb = km3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function13.invoke(kmb);
                return C0Es.A00;
            case 20:
                C37449Hqq c37449Hqq = ((C38422IKt) this.A01).A01;
                charSequenceA01 = ((C36894Hf4) this.A00).A01();
                C24750yX.A0G(charSequenceA01, 0);
                function1 = c37449Hqq.A0A;
                objA0r = AbstractC93744aC.A0r(charSequenceA01);
                function1.invoke(objA0r);
                return C0Es.A00;
            case 21:
                c36894Hf42 = (C36894Hf4) this.A00;
                textWatcher = ((C38423IKu) this.A01).A01;
                c36894Hf42.A05(textWatcher);
                return C0Es.A00;
            case 22:
                c36894Hf4 = (C36894Hf4) this.A00;
                C38423IKu c38423IKu2 = (C38423IKu) this.A01;
                c36894Hf4.A04(c38423IKu2.A01);
                i3 = 21;
                c38423IKu = c38423IKu2;
                function0A00 = A00(c38423IKu, c36894Hf4, i3);
                return AbstractC22352AkD.A0K(function0A00);
            case 23:
                C37456Hr1 c37456Hr1 = ((C38423IKu) this.A01).A01;
                CharSequence charSequenceA014 = ((C36894Hf4) this.A00).A01();
                C24750yX.A0G(charSequenceA014, 0);
                Function2 function22 = c37456Hr1.A09;
                String string = charSequenceA014.toString();
                C40318J9n c40318J9n = (C40318J9n) c37456Hr1.A05.A04.getValue();
                ImagineGeneratedMedia imagineGeneratedMedia8 = null;
                if (c40318J9n != null && (imagineGeneratedMedia = c40318J9n.A02) != null && !C37456Hr1.A00(c37456Hr1, charSequenceA014)) {
                    imagineGeneratedMedia8 = imagineGeneratedMedia;
                }
                function22.invoke(string, imagineGeneratedMedia8);
                return C0Es.A00;
            case 24:
                ((PopupWindow) AbstractC22352AkD.A0n(this.A01)).setBackgroundDrawable((Drawable) this.A00);
                i = 6;
                function0A00 = new C43742KkQ(i);
                return AbstractC22352AkD.A0K(function0A00);
            case 25:
                IMO imo = (IMO) this.A01;
                function2 = imo.A03;
                obj = imo.A01;
                obj2 = this.A00;
                function2.invoke(obj, obj2);
                return C0Es.A00;
            case 26:
                List list = (List) this.A00;
                IQT iqt = (IQT) this.A01;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                int i4 = 0;
                for (Object obj4 : list) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    C41754Jmz c41754Jmz = (C41754Jmz) obj4;
                    Integer num = c41754Jmz.A02;
                    IMO imo2 = null;
                    c43990KolA01 = null;
                    c43990KolA01 = null;
                    c43990KolA01 = null;
                    C43990Kol c43990KolA01 = null;
                    imo2 = null;
                    if (num == C0RG.A01 && iqt.A05 != C0RG.A0C) {
                        if (iqt.A0B) {
                            ImagineGeneratedMedia imagineGeneratedMedia9 = c41754Jmz.A01;
                            if (iqt.A0A && imagineGeneratedMedia9 != null && AbstractC22353AkE.A1Z(imagineGeneratedMedia9.A08)) {
                                c43990KolA01 = C43990Kol.A01(iqt, 3);
                            }
                        }
                        E46 e46 = new E46(i4, 3, iqt, list);
                        IMO imo3 = new IMO();
                        imo3.A01 = c41754Jmz;
                        imo3.A00 = i4;
                        imo3.A02 = c43990KolA01;
                        imo3.A03 = e46;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        imo2 = imo3;
                    }
                    boolean zA1W = C18O.A1W(num, C0RG.A0C);
                    C39504Iq7 c39504Iq7 = new C39504Iq7(i4, false);
                    c39504Iq7.A01 = c41754Jmz;
                    c39504Iq7.A00 = imo2;
                    c39504Iq7.A02 = zA1W;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1R.add(c39504Iq7);
                    i4 = i5;
                }
                return arrayListA1R;
            case 27:
                return new E53(3, this.A00, this.A01);
            case 28:
                ((C36894Hf4) this.A00).A06(((C40960JZp) this.A01).A03);
                return null;
            case 29:
                c36894Hf42 = (C36894Hf4) this.A00;
                textWatcher = ((C38424IKv) this.A01).A01;
                c36894Hf42.A05(textWatcher);
                return C0Es.A00;
            case 30:
                c36894Hf4 = (C36894Hf4) this.A00;
                C38424IKv c38424IKv = (C38424IKv) this.A01;
                c36894Hf4.A04(c38424IKv.A01);
                i3 = 29;
                c38423IKu = c38424IKv;
                function0A00 = A00(c38423IKu, c36894Hf4, i3);
                return AbstractC22352AkD.A0K(function0A00);
            case 31:
                C37457Hr2 c37457Hr22 = ((C38424IKv) this.A01).A01;
                ImagineGeneratedMedia imagineGeneratedMedia10 = (ImagineGeneratedMedia) this.A00;
                C24750yX.A0G(imagineGeneratedMedia10, 0);
                if (AbstractC22353AkE.A1Z(imagineGeneratedMedia10.A08)) {
                    function12 = c37457Hr22.A09;
                    obj3 = imagineGeneratedMedia10;
                    function12.invoke(obj3);
                }
                return C0Es.A00;
            case 32:
                C37457Hr2 c37457Hr23 = ((C38424IKv) this.A01).A01;
                Object obj5 = this.A00;
                C24750yX.A0G(obj5, 0);
                c37457Hr23.A02.A05(EnumC40067Izh.CREATE);
                C43331KdY.A00(c37457Hr23, obj5, ViewModelKt.getViewModelScope(c37457Hr23), 31);
                function0 = c37457Hr23.A08;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C37457Hr2 c37457Hr24 = ((C38424IKv) this.A01).A01;
                Object obj6 = this.A00;
                C24750yX.A0G(obj6, 0);
                c37457Hr24.A02.A04(EnumC40067Izh.CREATE);
                C43331KdY.A00(c37457Hr24, obj6, ViewModelKt.getViewModelScope(c37457Hr24), 30);
                function12 = c37457Hr24.A0B;
                obj3 = obj6;
                function12.invoke(obj3);
                return C0Es.A00;
            case 34:
                ((C36894Hf4) this.A00).A03();
                C37457Hr2 c37457Hr25 = ((C38424IKv) this.A01).A01;
                C41854JqZ.A00(c37457Hr25.A03, "result_list_scrolled");
                c37457Hr25.A02.A07(EnumC40060Iza.RESULT, false);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c37457Hr2 = ((C38424IKv) this.A01).A01;
                charSequenceA012 = ((C36894Hf4) this.A00).A01();
                C24750yX.A0G(charSequenceA012, 0);
                strA0r = AbstractC93744aC.A0r(charSequenceA012);
                c37457Hr2.A01(null, strA0r);
                return C0Es.A00;
            case 36:
                c37457Hr2 = ((C38424IKv) this.A01).A01;
                charSequenceA012 = ((C40960JZp) this.A00).A03;
                C24750yX.A0G(charSequenceA012, 0);
                strA0r = AbstractC93744aC.A0r(charSequenceA012);
                c37457Hr2.A01(null, strA0r);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C37447Hqo c37447Hqo = ((C38426IKx) this.A01).A01;
                ImagineGeneratedMedia imagineGeneratedMedia11 = (ImagineGeneratedMedia) this.A00;
                C24750yX.A0G(imagineGeneratedMedia11, 0);
                if (AbstractC22353AkE.A1Z(imagineGeneratedMedia11.A08)) {
                    function12 = c37447Hqo.A0C;
                    obj3 = imagineGeneratedMedia11;
                    function12.invoke(obj3);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C37447Hqo c37447Hqo2 = ((C38426IKx) this.A01).A01;
                Object obj7 = this.A00;
                C24750yX.A0G(obj7, 0);
                c37447Hqo2.A02.A05(EnumC40067Izh.CREATE);
                C43331KdY.A00(c37447Hqo2, obj7, ViewModelKt.getViewModelScope(c37447Hqo2), 33);
                function0 = c37447Hqo2.A0B;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C37447Hqo c37447Hqo3 = ((C38426IKx) this.A01).A01;
                Object obj8 = this.A00;
                C24750yX.A0G(obj8, 0);
                c37447Hqo3.A02.A04(EnumC40067Izh.CREATE);
                C43331KdY.A00(c37447Hqo3, obj8, ViewModelKt.getViewModelScope(c37447Hqo3), 32);
                function12 = c37447Hqo3.A0E;
                obj3 = obj8;
                function12.invoke(obj3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C37447Hqo c37447Hqo4 = ((C38426IKx) this.A01).A01;
                ImagineGeneratedMedia imagineGeneratedMedia12 = (ImagineGeneratedMedia) this.A00;
                C24750yX.A0G(imagineGeneratedMedia12, 0);
                C41854JqZ.A00(c37447Hqo4.A03, "topical_result_more_results_clicked");
                SpotlightItem spotlightItem = c37447Hqo4.A08;
                if (spotlightItem == null) {
                    C24750yX.A0O("spotlightItem");
                    throw C0RU.createAndThrow();
                }
                Iterator it = spotlightItem.A02.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        String strA0r2 = AbstractC93744aC.A0r(((ImagineSuggestion) next).A08);
                        Locale locale = Locale.ROOT;
                        if (AbstractC93734aB.A1B(locale, strA0r2).equals(AbstractC93734aB.A1B(locale, AbstractC93744aC.A0r(imagineGeneratedMedia12.A09)))) {
                            if (next != null) {
                                function12 = c37447Hqo4.A0G;
                                obj3 = next;
                                break;
                            }
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C37447Hqo c37447Hqo5 = ((C38426IKx) this.A01).A01;
                charSequenceA01 = ((C36894Hf4) this.A00).A01();
                C24750yX.A0G(charSequenceA01, 0);
                function1 = c37447Hqo5.A0F;
                objA0r = AbstractC93744aC.A0r(charSequenceA01);
                function1.invoke(objA0r);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (AbstractC165627oS.A1Y((C2JG) this.A00)) {
                    ((C120855mo) this.A01).A01(0, 0);
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C479229a c479229a3 = (C479229a) this.A00;
                long jA04 = AbstractC42038JuL.A04(c479229a3, EnumC40024Iyo.A0B);
                GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
                gradientDrawableA0c.setShape(0);
                gradientDrawableA0c.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                C24750yX.A0G(c479229a3, 0);
                gradientDrawableA0c.setColors(new int[]{c479229a3.BAl().A03(C01872._name_removed__res_0x7f1800cf), c479229a3.BAl().A03(C01872._name_removed__res_0x7f1803a6), c479229a3.BAl().A03(C01872._name_removed__res_0x7f1803a5)});
                float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, AbstractC22358AkJ.A01(c479229a3, jA04), AbstractC22358AkJ.A01(c479229a3, jA04), AbstractC22358AkJ.A01(c479229a3, jA04), AbstractC22358AkJ.A01(c479229a3, jA04)};
                AbstractC22353AkE.A1W(fArr, 0.0f, 0, 1, 2);
                gradientDrawableA0c.setCornerRadii(fArr);
                return gradientDrawableA0c;
            case 44:
                return AbstractC22352AkD.A06(AbstractC42038JuL.A03((C479229a) this.A00, EnumC40033Iyx.A2Y, null));
            case 45:
                c37457Hr2 = (C37457Hr2) this.A01;
                strA0r = ((JZE) this.A00).A01;
                c37457Hr2.A01(null, strA0r);
                return C0Es.A00;
            case 46:
                Object obj9 = this.A00;
                Function0 function02 = (Function0) this.A01;
                C24750yX.A0I(obj9, function02);
                C39638IsS c39638IsS = new C39638IsS();
                AbstractC22362AkN.A19(c39638IsS, "fragment_props", obj9);
                c39638IsS.A00 = function02;
                return c39638IsS;
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            default:
                Function0 function03 = (Function0) this.A00;
                if (function03 != null && (objInvoke = function03.invoke()) != null) {
                    return objInvoke;
                }
                ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
            case 49:
                Function1 function19 = ((IPX) this.A01).A02;
                ImagineGeneratedMedia imagineGeneratedMedia13 = (ImagineGeneratedMedia) this.A00;
                C24750yX.A0G(imagineGeneratedMedia13, 1);
                C42821KMs c42821KMs = new C42821KMs();
                c42821KMs.A00 = imagineGeneratedMedia13;
                function13 = function19;
                kmb = c42821KMs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function13.invoke(kmb);
                return C0Es.A00;
        }
    }
}
