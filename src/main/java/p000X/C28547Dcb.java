package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Dcb */
/* loaded from: classes6.dex */
public final class C28547Dcb implements InterfaceC44563Kyj {
    public final /* synthetic */ C23375B5w A00;

    public C28547Dcb(C23375B5w c23375B5w) {
        this.A00 = c23375B5w;
    }

    @Override // p000X.InterfaceC44563Kyj
    public boolean AGF() {
        C23375B5w c23375B5w = this.A00;
        C2ON c2onA01 = C23375B5w.A01(c23375B5w);
        C2ON c2on = C2ON.A0d;
        C4CP c4cp = c23375B5w.A02;
        if (c2onA01 == c2on) {
            if (c4cp == null) {
                return true;
            }
            c4cp.AGS(EnumC680738j.MENU_TAB);
            return true;
        }
        if (c4cp == null) {
            return true;
        }
        c4cp.CfX(C0RG.A00);
        return true;
    }

    @Override // p000X.InterfaceC44563Kyj
    public void BPh(C40355JAy c40355JAy, boolean z) throws NumberFormatException {
        String str;
        J9J j9j = c40355JAy.A01;
        if (j9j == null || (str = j9j.A00) == null) {
            return;
        }
        long j = Long.parseLong(str);
        C23375B5w c23375B5w = this.A00;
        FbUserSession fbUserSession = c23375B5w.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ThreadKey threadKeyA0K = ThreadKey.A0K(j, AbstractC22355AkG.A06(fbUserSession));
        C22367AkT c22367AkT = c23375B5w.A04;
        if (c22367AkT != null) {
            c22367AkT.A0K(c23375B5w.requireContext(), C2ON.A03, threadKeyA0K, null, null, z);
        }
    }

    @Override // p000X.InterfaceC44563Kyj
    public void BPj() {
        C23375B5w c23375B5w = this.A00;
        C22367AkT c22367AkT = c23375B5w.A04;
        if (c22367AkT != null) {
            c22367AkT.A0H(c23375B5w.requireContext(), C23375B5w.A01(c23375B5w));
        }
    }

    @Override // p000X.InterfaceC44563Kyj
    public void BPk() {
        C23375B5w c23375B5w = this.A00;
        C22367AkT c22367AkT = c23375B5w.A04;
        if (c22367AkT != null) {
            Context contextRequireContext = c23375B5w.requireContext();
            InterfaceC875145m interfaceC875145m = c23375B5w.A01;
            if (interfaceC875145m == null) {
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            }
            c22367AkT.A0J(contextRequireContext, C23375B5w.A01(c23375B5w), interfaceC875145m);
        }
    }
}
