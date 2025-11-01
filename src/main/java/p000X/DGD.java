package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DGD implements Observer {
    public final /* synthetic */ LiveData A00;
    public final /* synthetic */ C23335B4f A01;
    public final /* synthetic */ boolean A02;

    public DGD(LiveData liveData, C23335B4f c23335B4f, boolean z) {
        this.A01 = c23335B4f;
        this.A02 = z;
        this.A00 = liveData;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        if (!AbstractC22355AkG.A0x(obj).isEmpty()) {
            C23335B4f c23335B4f = this.A01;
            FbUserSession fbUserSession = c23335B4f.A01;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            TMW tmwA00 = TMW.A00(c23335B4f.requireContext(), fbUserSession, null, c23335B4f.A08, true);
            E6N e6nA02 = tmwA00.A02();
            if (e6nA02 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c23335B4f.A05 = e6nA02;
            if (this.A02) {
                C27109Cp0 c27109Cp0A03 = tmwA00.A03();
                if (c27109Cp0A03 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c23335B4f.A06 = c27109Cp0A03;
            }
            C23335B4f.A03(c23335B4f);
        }
        this.A00.removeObserver(this);
    }
}
