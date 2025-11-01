package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes9.dex */
public final class Ny7 implements C4GU, InterfaceC75403cz {

    /* renamed from: $t */
    public final int f2951$t;
    public final Object A00;
    public final Object A01;

    public Ny7(Object obj, Object obj2, int i) {
        this.f2951$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        if (this.f2951$t == 0) {
            DeviceConditionHelper deviceConditionHelper = (DeviceConditionHelper) this.A00;
            deviceConditionHelper.A03 = C18N.A1W(C18N.A0Q(deviceConditionHelper.A06), AbstractC117045ei.A00);
        } else {
            C117305fL c117305fL = (C117305fL) this.A01;
            FbUserSession fbUserSession = (FbUserSession) this.A00;
            c117305fL.A02(fbUserSession);
            c117305fL.A07.post(new OBY(fbUserSession, c117305fL));
        }
    }
}
