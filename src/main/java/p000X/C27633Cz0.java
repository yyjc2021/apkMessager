package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cz0 */
/* loaded from: classes6.dex */
public final class C27633Cz0 {
    public final Fragment A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final Function2 A03;

    public C27633Cz0(Fragment fragment, Function2 function2) {
        this.A00 = fragment;
        this.A03 = function2;
        Integer num = C0RG.A0C;
        this.A01 = C29683Dwc.A00(num, this, 45);
        C29210Dov c29210Dov = C29210Dov.A00;
        C0K4 c0k4A00 = C29683Dwc.A00(num, C29683Dwc.A01(fragment, 46), 47);
        this.A02 = AbstractC22352AkD.A0C(C29683Dwc.A01(c0k4A00, 48), c29210Dov, C29676DwV.A00(c0k4A00, null, 13), AbstractC93734aB.A1G(C23119AxV.class));
    }

    public final C24579Bi4 A00(CL4 cl4, MigColorScheme migColorScheme, boolean z) {
        C24750yX.A0G(migColorScheme, 2);
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A01);
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this, 64);
        C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(this, 24);
        C24750yX.A0G(fbUserSessionA0C, 1);
        C24579Bi4 c24579Bi4 = new C24579Bi4();
        c24579Bi4.A00 = fbUserSessionA0C;
        c24579Bi4.A02 = migColorScheme;
        c24579Bi4.A05 = z;
        c24579Bi4.A01 = cl4;
        c24579Bi4.A03 = c22615AoZA0w;
        c24579Bi4.A04 = c22433AlXA0v;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24579Bi4;
    }

    public final void A01() {
        Fragment fragment = this.A00;
        C22436Ala.A03(this, AbstractC22355AkG.A0D(fragment), 10);
        ViewModel viewModelA0J = AbstractC22353AkE.A0J(this.A02);
        Context contextRequireContext = fragment.requireContext();
        Object value = this.A01.getValue();
        AbstractC42681u7.A02(null, null, new C22938AuA(viewModelA0J, contextRequireContext, value, (InterfaceC09350Kg) null, 17), AbstractC22353AkE.A15(viewModelA0J, value, 1), 3);
    }

    public final void A02() {
        Function2 function2 = this.A03;
        C0K4 c0k4 = this.A02;
        function2.invoke(((C23119AxV) c0k4.getValue()).A03.getValue(), ((C23119AxV) c0k4.getValue()).A04.getValue());
    }
}
