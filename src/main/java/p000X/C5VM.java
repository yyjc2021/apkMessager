package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;

/* renamed from: X.5VM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5VM {
    public static C5VM A02;
    public String A00 = "NOT_SHOWN";
    public final Set A01;

    public C5VM() {
        Set setA0A = AbstractC272018e.A0A(340);
        C24750yX.A0C(setA0A);
        this.A01 = setA0A;
        synchronized (C5VM.class) {
            if (A02 == null) {
                A02 = this;
            }
        }
    }

    public final synchronized void A00(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        if (!str.equals(this.A00)) {
            this.A00 = str;
            for (InterfaceC164207ll interfaceC164207ll : this.A01) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1156473671) {
                    if (iHashCode != 371810871) {
                        if (iHashCode == 1035078757 && str.equals("NOT_SHOWN")) {
                            interfaceC164207ll.C0m();
                        }
                    } else if (str.equals("COLLAPSED")) {
                        interfaceC164207ll.BwC();
                    }
                } else if (str.equals("EXPANDED")) {
                    interfaceC164207ll.C46();
                }
            }
        }
    }
}
