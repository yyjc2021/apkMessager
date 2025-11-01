package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.9hN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201549hN {
    public FbUserSession A00;
    public Capabilities A01;
    public InterfaceC164647mX A02;
    public String A03;
    public List A04;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201549hN)) {
                C201549hN c201549hN = (C201549hN) obj;
                if (C24750yX.areEqual(this.A03, c201549hN.A03)) {
                    FbUserSession fbUserSession = this.A00;
                    FbUserSession fbUserSession2 = c201549hN.A00;
                    if (fbUserSession == null) {
                        if (fbUserSession2 != null) {
                            return false;
                        }
                    }
                    InterfaceC164647mX interfaceC164647mX = this.A02;
                    InterfaceC164647mX interfaceC164647mX2 = c201549hN.A02;
                    if (interfaceC164647mX != null) {
                        if (!interfaceC164647mX.equals(interfaceC164647mX2)) {
                            return false;
                        }
                    } else if (interfaceC164647mX2 != null) {
                        return false;
                    }
                    Capabilities capabilities = this.A01;
                    Capabilities capabilities2 = c201549hN.A01;
                    if (capabilities != null) {
                        if (!capabilities.equals(capabilities2)) {
                            return false;
                        }
                    } else if (capabilities2 != null) {
                        return false;
                    }
                    List list = this.A04;
                    List list2 = c201549hN.A04;
                    if (list != null) {
                        if (!list.equals(list2)) {
                            return false;
                        }
                    } else if (list2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03, this.A00, this.A02, this.A01, this.A04, getClass()});
    }
}
