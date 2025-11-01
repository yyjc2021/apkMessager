package p000X;

import com.facebook.systrace.Systrace;
import java.util.Map;

/* renamed from: X.74U, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C74U implements InterfaceC1518978u {
    public boolean A00;
    public final ThreadLocal A01;

    public C74U(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 1);
        ThreadLocal threadLocal = new ThreadLocal();
        threadLocal.set(interfaceC1518978u);
        this.A01 = threadLocal;
    }

    @Override // p000X.InterfaceC1518978u
    public InterfaceC21900AcK AW9(Class cls) {
        C24750yX.A0G(cls, 0);
        InterfaceC21900AcK interfaceC21900AcKAWb = AWb(cls);
        if (interfaceC21900AcKAWb != null) {
            return interfaceC21900AcKAWb;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC1518978u
    public InterfaceC21900AcK AWb(Class cls) {
        C24750yX.A0G(cls, 0);
        InterfaceC1518978u interfaceC1518978u = (InterfaceC1518978u) this.A01.get();
        if (interfaceC1518978u != null) {
            return interfaceC1518978u.AWb(cls);
        }
        C18960nH.A0O("ChangeTrackingComposerConfigurationStore", "Tried to access ComposerConfigurationStore on thread %d", C18N.A1a(Thread.currentThread().getId()));
        return null;
    }

    @Override // p000X.InterfaceC1518978u
    public InterfaceC1518978u BEV() {
        InterfaceC1518978u interfaceC1518978u = (InterfaceC1518978u) this.A01.get();
        if (interfaceC1518978u != null) {
            return interfaceC1518978u.BEV();
        }
        C18960nH.A0O("ChangeTrackingComposerConfigurationStore", "Tried to access ComposerConfigurationStore on thread %d", C18N.A1a(Thread.currentThread().getId()));
        return null;
    }

    @Override // p000X.InterfaceC1518978u
    public InterfaceC21900AcK Cvj(InterfaceC21900AcK interfaceC21900AcK) {
        C24750yX.A0G(interfaceC21900AcK, 0);
        InterfaceC1518978u interfaceC1518978u = (InterfaceC1518978u) this.A01.get();
        InterfaceC21900AcK interfaceC21900AcKAWb = null;
        if (interfaceC1518978u == null) {
            C18960nH.A0O("ChangeTrackingComposerConfigurationStore", "Tried to access ComposerConfigurationStore on thread %d", C18N.A1a(Thread.currentThread().getId()));
        } else {
            Class<?> cls = interfaceC21900AcK.getClass();
            interfaceC21900AcKAWb = interfaceC1518978u.AWb(cls);
            if (!C24750yX.areEqual(interfaceC21900AcKAWb, interfaceC21900AcK)) {
                if (Systrace.A0F(32L)) {
                    Map map = C08O.A03;
                    C24750yX.A0G(cls, 1);
                    C02M.A05(AbstractC10760Rg.A0Z("set layoutConfig : ", AbstractC069208n.A01(cls)), 1938188806);
                    try {
                        this.A00 = true;
                        C02M.A00(-412266186);
                    } catch (Throwable th) {
                        C02M.A00(716266110);
                        throw th;
                    }
                } else {
                    this.A00 = true;
                }
                return interfaceC1518978u.Cvj(interfaceC21900AcK);
            }
        }
        return interfaceC21900AcKAWb;
    }

    @Override // p000X.InterfaceC1518978u
    public void Cw5(InterfaceC21900AcK... interfaceC21900AcKArr) {
        C24750yX.A0G(interfaceC21900AcKArr, 0);
        for (InterfaceC21900AcK interfaceC21900AcK : interfaceC21900AcKArr) {
            Cvj(interfaceC21900AcK);
        }
    }
}
