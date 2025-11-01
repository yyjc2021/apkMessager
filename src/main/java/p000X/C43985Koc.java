package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.orca.R;
import com.fbpay.w3c.CardDetails;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Koc */
/* loaded from: classes8.dex */
public final class C43985Koc extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2603$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43985Koc(Object obj, int i) {
        super(1);
        this.f2603$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C43985Koc c43985Koc) {
        C24750yX.A0G(obj, 0);
        return c43985Koc.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x01d5  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        ContactEntryModel contactEntryModel;
        NG9 ng9;
        Integer num;
        Function1 function1;
        Object objValueOf;
        Function0 function0;
        C27484Cvt c27484Cvt;
        MutableLiveData mutableLiveData;
        int iA01;
        Object objValueOf2;
        switch (this.f2603$t) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 7:
            case 8:
            case 22:
            case 23:
            case 24:
            case 29:
            case 31:
            case 32:
                C27484Cvt c27484Cvt2 = (C27484Cvt) obj;
                ((C2JG) A00(c27484Cvt2, this)).A03(c27484Cvt2.A00());
                return C0Es.A00;
            case 4:
            case 5:
            case 6:
            case 10:
            case 15:
            case 16:
            case 17:
            case 25:
            case 26:
            case 27:
            case 28:
            case 30:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            default:
                ((C2JG) this.A00).A03(obj);
                return C0Es.A00;
            case 9:
                C2H4 c2h4 = (C2H4) obj;
                C45161LUd c45161LUd = (C45161LUd) A00(c2h4, this);
                NG9 ng92 = c45161LUd.A01;
                c2h4.A00(new C38515IOi(ng92, null, new C50367OOd(c45161LUd, 9)));
                Class<?> cls = c2h4.getClass();
                Map map = C08O.A03;
                C24750yX.A0G(cls, 1);
                String strA00 = AbstractC47058Mbc.A00(ng92, AbstractC069208n.A01(cls));
                C29W c29w = C29W.A08;
                AbstractC36440HSv.A11(ng92, c2h4, c29w, strA00, R.string._name_removed__res_0x7f140052);
                if (NMV.A03(ng92)) {
                    AbstractC36440HSv.A11(ng92, c2h4, c29w, null, R.string._name_removed__res_0x7f14003a);
                }
                c2h4.A00(new C24874Bmp(ng92));
                return C0Es.A00;
            case 11:
                iA01 = AnonymousClass001.A01(obj);
                mutableLiveData = ((C46141Lrv) this.A00).A00;
                objValueOf2 = Integer.valueOf(iA01);
                mutableLiveData.setValue(objValueOf2);
                return C0Es.A00;
            case 12:
                Function0 function02 = (Function0) obj;
                ((C45168LUk) A00(function02, this)).A0E = function02;
                return C0Es.A00;
            case 13:
                Function0 function03 = (Function0) obj;
                ((C45168LUk) A00(function03, this)).A0D = function03;
                return C0Es.A00;
            case 14:
                c27484Cvt = (C27484Cvt) obj;
                mutableLiveData = ((C46143Lrx) A00(c27484Cvt, this)).A00;
                objValueOf2 = c27484Cvt.A00();
                mutableLiveData.setValue(objValueOf2);
                return C0Es.A00;
            case 18:
                iA01 = AnonymousClass001.A01(obj);
                mutableLiveData = ((C46143Lrx) this.A00).A07;
                objValueOf2 = Integer.valueOf(iA01);
                mutableLiveData.setValue(objValueOf2);
                return C0Es.A00;
            case 19:
                c27484Cvt = (C27484Cvt) obj;
                mutableLiveData = ((C38487INg) A00(c27484Cvt, this)).A00;
                objValueOf2 = c27484Cvt.A00();
                mutableLiveData.setValue(objValueOf2);
                return C0Es.A00;
            case 20:
            case 21:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 49:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                function0 = ((ILH) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 34:
                contactEntryModel = (ContactEntryModel) obj;
                ng9 = ((C38455IMa) A00(contactEntryModel, this)).A00;
                num = C0RG.A01;
                return new IOR(contactEntryModel, ng9, num);
            case 36:
                IPN ipn = (IPN) this.A00;
                if (ipn.A04) {
                    function0 = ipn.A03;
                    function0.invoke();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                function0 = ((IMA) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                contactEntryModel = (ContactEntryModel) obj;
                C38499INs c38499INs = (C38499INs) A00(contactEntryModel, this);
                ng9 = c38499INs.A01;
                num = c38499INs.A02;
                return new IOR(contactEntryModel, ng9, num);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                function0 = ((C38457IMc) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                function0 = ((C38457IMc) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                function1 = ((C38488INh) this.A00).A07;
                objValueOf = Integer.valueOf(C18P.A03((Number) obj));
                function1.invoke(objValueOf);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                function0 = ((C38516IOj) this.A00).A00;
                function0.invoke();
                return C0Es.A00;
            case 44:
                JLE jle = (JLE) obj;
                C24750yX.A0G(jle, 0);
                if (!jle.A00) {
                    IO3 io3 = (IO3) this.A00;
                    String str = io3.A04;
                    if (!AbstractC18130li.A0Q(str) && !NQ7.A06(NQ7.A01(null, str, io3.A05, io3.A06, null, null))) {
                        function1 = io3.A0A;
                        objValueOf = AnonymousClass001.A0K();
                        function1.invoke(objValueOf);
                    }
                }
                return C0Es.A00;
            case 45:
                JLE jle2 = (JLE) obj;
                C24750yX.A0G(jle2, 0);
                if (!jle2.A00) {
                    IO3 io32 = (IO3) this.A00;
                    String str2 = io32.A05;
                    if (!AbstractC18130li.A0Q(str2) && !NQ7.A0B(NQ7.A01(null, io32.A04, str2, io32.A06, null, null), str2)) {
                        function1 = io32.A0B;
                        objValueOf = AnonymousClass001.A0K();
                        function1.invoke(objValueOf);
                    }
                }
                return C0Es.A00;
            case 46:
                JLE jle3 = (JLE) obj;
                C24750yX.A0G(jle3, 0);
                if (!jle3.A00) {
                    IO3 io33 = (IO3) this.A00;
                    String str3 = io33.A06;
                    if (!AbstractC18130li.A0Q(str3) && !NQ7.A09(NQ7.A01(null, io33.A04, io33.A05, str3, null, null))) {
                        function1 = io33.A0C;
                        objValueOf = AnonymousClass001.A0K();
                        function1.invoke(objValueOf);
                    }
                }
                return C0Es.A00;
            case 47:
                CardDetails cardDetails = (CardDetails) obj;
                ING ing = (ING) A00(cardDetails, this);
                return new C38517IOk(ing.A01, cardDetails, ing.A02);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                JRT jrt = (JRT) obj;
                C24750yX.A0G(jrt, 0);
                if (jrt.A00 == 6) {
                    C38560IQb c38560IQb = (C38560IQb) this.A00;
                    if (c38560IQb.A03) {
                        c38560IQb.A02.invoke();
                        z = true;
                    } else {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
