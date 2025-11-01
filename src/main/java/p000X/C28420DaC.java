package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DaC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28420DaC implements InterfaceC30531Og {
    public Context A00;
    public DialogInterfaceC37358Hog A01;
    public LifecycleOwner A02;
    public ViewModelStoreOwner A03;
    public FbUserSession A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public ThreadKey A09;
    public C0K4 A0A;

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        int iHashCode = str.hashCode();
        if (iHashCode != -2099842703) {
            if (iHashCode != -609719278) {
                if (iHashCode == -564819010 && str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnViewCreated")) {
                    C29037Dlz.A01(this, LifecycleOwnerKt.getLifecycleScope(this.A02), 2);
                    return;
                }
            } else if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
                ThreadKey threadKey = this.A09;
                if (!threadKey.A13() || AbstractC22357AkI.A0P(this.A05).A1T(C18O.A0g(threadKey))) {
                    return;
                }
                C34781ei c34781eiA0P = AbstractC22357AkI.A0P(this.A05);
                FbUserSession fbUserSession = this.A04;
                if (C18N.A1X(C34781ei.A03(c34781eiA0P, fbUserSession), 72340890082285688L)) {
                    if (!AbstractC22357AkI.A0P(this.A05).A1G(fbUserSession) || C18N.A1X(AbstractC22353AkE.A0i(AbstractC22357AkI.A0P(this.A05)), 72340890082351225L)) {
                        C23103AxA c23103AxA = (C23103AxA) this.A0A.getValue();
                        AbstractC42681u7.A02(null, null, new C29037Dlz(c23103AxA, null, 3), ViewModelKt.getViewModelScope(c23103AxA), 3);
                        C23103AxA.A00(c23103AxA);
                        return;
                    }
                    return;
                }
                return;
            }
        } else if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
            C23103AxA c23103AxA2 = (C23103AxA) this.A0A.getValue();
            AbstractC22356AkH.A1U(c23103AxA2.A06, EnumC25884CIe.A02);
            c23103AxA2.A09 = false;
            c23103AxA2.A08 = false;
            C118805ie c118805ie = c23103AxA2.A03.A00;
            if (c118805ie != null) {
                c118805ie.A00();
                return;
            }
            return;
        }
        throw C18P.A0c(str);
    }
}
