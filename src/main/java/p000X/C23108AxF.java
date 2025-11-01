package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.AxF */
/* loaded from: classes6.dex */
public final class C23108AxF extends AndroidViewModel {
    public Application A00;
    public FbUserSession A01;
    public CS9 A02;
    public InterfaceC880948m A03;
    public InterfaceC880948m A04;
    public C0WC A05;
    public C0WC A06;
    public C0WC A07;
    public C0WC A08;
    public C0WC A09;
    public C0WF A0A;

    public static BTS A00(C0K4 c0k4) {
        return (BTS) ((C23108AxF) c0k4.getValue()).A09.getValue();
    }

    public static Object A01(C0K4 c0k4) {
        return ((C23108AxF) c0k4.getValue()).A08.getValue();
    }

    public static final void A02(C23108AxF c23108AxF) {
        BSX bsx;
        String str;
        BTS bts = (BTS) c23108AxF.A09.getValue();
        if (bts == null || (bsx = (BSX) bts.A01) == null || (str = bsx.A07) == null) {
            return;
        }
        InterfaceC880948m interfaceC880948m = c23108AxF.A03;
        if (interfaceC880948m != null && interfaceC880948m.BV1()) {
            InterfaceC880948m interfaceC880948m2 = c23108AxF.A03;
            if (interfaceC880948m2 != null) {
                interfaceC880948m2.ADv(null);
            }
            c23108AxF.A03 = null;
        }
        C4D0 viewModelScope = ViewModelKt.getViewModelScope(c23108AxF);
        Integer num = C0RG.A00;
        c23108AxF.A03 = AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C22550AnU(c23108AxF, str, null, 12), viewModelScope, 2);
        InterfaceC880948m interfaceC880948m3 = c23108AxF.A04;
        if (interfaceC880948m3 != null && interfaceC880948m3.BV1()) {
            InterfaceC880948m interfaceC880948m4 = c23108AxF.A04;
            if (interfaceC880948m4 != null) {
                interfaceC880948m4.ADv(null);
            }
            c23108AxF.A04 = null;
        }
        c23108AxF.A04 = AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C22550AnU(c23108AxF, str, null, 13), ViewModelKt.getViewModelScope(c23108AxF), 2);
    }
}
