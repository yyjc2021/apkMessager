package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.7qp */
/* loaded from: classes5.dex */
public final class C166787qp implements InterfaceC44631Kzp {
    public final List A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final FbUserSession A06;
    public final boolean A07;

    public C166787qp(FbUserSession fbUserSession, List list, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        this.A06 = fbUserSession;
        this.A00 = list;
        this.A07 = z;
        this.A03 = C187108rC.A07(this, 39);
        this.A05 = C187108rC.A07(this, 41);
        Integer num = C0RG.A00;
        this.A04 = C187108rC.A06(num, this, 40);
        this.A01 = C187108rC.A06(num, this, 37);
        this.A02 = C187108rC.A06(num, this, 38);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0083  */
    @Override // p000X.InterfaceC44631Kzp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        boolean zA09 = C6EI.A09(interfaceC164647mX);
        C166747ql c166747ql = (C166747ql) this.A04.getValue();
        if (c166747ql != null && c166747ql.BZX(interfaceC21908AcS)) {
            return true;
        }
        C166597qW c166597qW = (C166597qW) this.A03.getValue();
        if (c166597qW != null && c166597qW.BZX(interfaceC21908AcS)) {
            return true;
        }
        C166757qm c166757qm = (C166757qm) this.A01.getValue();
        if (c166757qm != null && c166757qm.BZX(interfaceC21908AcS)) {
            return true;
        }
        C21205ACj c21205ACj = (C21205ACj) this.A02.getValue();
        if (c21205ACj != null && c21205ACj.BZX(interfaceC21908AcS)) {
            return true;
        }
        if (zA09) {
            if (C6EI.A03(interfaceC164647mX) != null) {
                C0K4 c0k4 = this.A05;
                if (c0k4.getValue() != null) {
                    C166727qj c166727qj = (C166727qj) c0k4.getValue();
                    if (c166727qj != null && c166727qj.BZX(interfaceC21908AcS)) {
                        return true;
                    }
                }
            }
            if (!this.A07) {
                return false;
            }
            if (!new C167337sJ(this.A06).BZY(interfaceC21908AcS, i)) {
            }
        } else if (!new C167337sJ(this.A06).BZY(interfaceC21908AcS, i)) {
            List list = this.A00;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC30162EAw) it.next()).BZX(interfaceC21908AcS)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
