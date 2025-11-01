package p000X;

import com.facebook.onecamera.configurations.AppSpecific;
import com.facebook.onecamera.configurations.SimpleCamera;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes10.dex */
public final class R7I implements InterfaceC55936Rsn {
    @Override // p000X.InterfaceC55936Rsn
    public void Bdu(InterfaceC56103Rvt interfaceC56103Rvt, QND qnd) {
        if (!AppSpecific.class.equals(AppSpecific.class) && !SimpleCamera.class.equals(AppSpecific.class)) {
            throw C18O.A0T("No qualified list for key %s", new Object[]{AppSpecific.class});
        }
    }

    @Override // p000X.InterfaceC55936Rsn
    public void Bdv(InterfaceC56103Rvt interfaceC56103Rvt, QNE qne) {
        if (!AppSpecific.class.equals(AppSpecific.class) && !SimpleCamera.class.equals(AppSpecific.class)) {
            throw C18O.A0T("No qualified list for key %s", new Object[]{AppSpecific.class});
        }
    }

    @Override // p000X.InterfaceC55936Rsn
    public void Bdw(InterfaceC56103Rvt interfaceC56103Rvt, QNF qnf) {
        if (!AppSpecific.class.equals(AppSpecific.class) && !SimpleCamera.class.equals(AppSpecific.class)) {
            throw C18O.A0T("No qualified list for key %s", new Object[]{AppSpecific.class});
        }
    }

    @Override // p000X.InterfaceC55936Rsn
    public void Bdx(InterfaceC56103Rvt interfaceC56103Rvt, QNG qng) {
        if (!AppSpecific.class.equals(AppSpecific.class) && !SimpleCamera.class.equals(AppSpecific.class)) {
            throw C18O.A0T("No qualified list for key %s", new Object[]{AppSpecific.class});
        }
    }

    @Override // p000X.InterfaceC55936Rsn
    public void Bdy(InterfaceC56103Rvt interfaceC56103Rvt, C52870Puq c52870Puq) {
        int[] iArr;
        InterfaceC55689Rmq c174388Cf;
        if (AppSpecific.class.equals(AppSpecific.class)) {
            iArr = new int[]{2, 1, 0};
        } else {
            if (!SimpleCamera.class.equals(AppSpecific.class)) {
                throw C18O.A0T("No qualified list for key %s", new Object[]{AppSpecific.class});
            }
            iArr = new int[0];
        }
        for (int i : iArr) {
            if (i == 0) {
                C24750yX.A0G(interfaceC56103Rvt, 0);
                AtomicLong atomicLong = C174388Cf.A03;
                interfaceC56103Rvt.getContext();
                c174388Cf = new C174388Cf(interfaceC56103Rvt, new C54421R5d());
            } else if (i == 1) {
                C24750yX.A0G(interfaceC56103Rvt, 0);
                c174388Cf = new C8CZ(interfaceC56103Rvt);
            } else {
                if (i != 2) {
                    throw C18O.A0T(C18M.A00(299), AnonymousClass001.A1Z(i));
                }
                C24750yX.A0G(interfaceC56103Rvt, 0);
                c174388Cf = new P35(interfaceC56103Rvt);
            }
            c52870Puq.A01(c174388Cf);
        }
    }
}
