package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9AF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9AF extends AndroidViewModel {
    public C0X0 A00;
    public InterfaceC187048r6 A01;
    public InterfaceC22305AjS A02;
    public C181488gO A03;
    public InterfaceC187018r0 A04;

    public final MigColorScheme A00() {
        MigColorScheme migColorSchemeB0P;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        if (interfaceC187048r6 != null && (migColorSchemeB0P = interfaceC187048r6.B0P()) != null) {
            return migColorSchemeB0P;
        }
        Application application = this.application;
        C24750yX.A0K(application, AbstractC22351AkC.A00(13));
        return AbstractC93754aD.A0Z(application.getApplicationContext(), 66203);
    }
}
