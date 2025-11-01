package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.6uN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147526uN {
    public int A00;
    public Bundle A01;
    public Fragment A02;
    public Class A03;

    public final C147536uP A00() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (this.A02 != null) {
            return new C147536uP(fbUserSessionA06, this);
        }
        C24750yX.A0G(fbUserSessionA06, 1);
        if (this.A03 == null) {
            throw AnonymousClass001.A0O();
        }
        Bundle bundle = this.A01;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        if (bundle == null) {
            C24750yX.A0F(bundle);
        }
        C24750yX.A0G(bundle, 2);
        throw AnonymousClass001.A0L("Cannot create ActivityStrategy with null Builder.launcherActivity");
    }

    public final void A01(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        this.A01 = new Bundle(bundle);
    }

    public final void A02(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        this.A02 = fragment;
    }
}
