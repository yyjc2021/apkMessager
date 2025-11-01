package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.Arrays;

/* renamed from: X.9hR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201589hR {
    public FbUserSession A00;
    public InterfaceC164647mX A01;
    public Photo A02;
    public InterfaceC21908AcS A03;
    public JX1 A04;
    public String A05;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201589hR)) {
                C201589hR c201589hR = (C201589hR) obj;
                if (C24750yX.areEqual(this.A05, c201589hR.A05)) {
                    FbUserSession fbUserSession = this.A00;
                    FbUserSession fbUserSession2 = c201589hR.A00;
                    if (fbUserSession == null) {
                        if (fbUserSession2 != null) {
                            return false;
                        }
                    }
                    Photo photo = this.A02;
                    Photo photo2 = c201589hR.A02;
                    if (photo != null) {
                        if (!photo.equals(photo2)) {
                            return false;
                        }
                    } else if (photo2 != null) {
                        return false;
                    }
                    InterfaceC164647mX interfaceC164647mX = this.A01;
                    InterfaceC164647mX interfaceC164647mX2 = c201589hR.A01;
                    if (interfaceC164647mX != null) {
                        if (!interfaceC164647mX.equals(interfaceC164647mX2)) {
                            return false;
                        }
                    } else if (interfaceC164647mX2 != null) {
                        return false;
                    }
                    JX1 jx1 = this.A04;
                    JX1 jx12 = c201589hR.A04;
                    if (jx1 != null) {
                        if (!jx1.equals(jx12)) {
                            return false;
                        }
                    } else if (jx12 != null) {
                        return false;
                    }
                    InterfaceC21908AcS interfaceC21908AcS = this.A03;
                    InterfaceC21908AcS interfaceC21908AcS2 = c201589hR.A03;
                    if (interfaceC21908AcS != null) {
                        if (!interfaceC21908AcS.equals(interfaceC21908AcS2)) {
                            return false;
                        }
                    } else if (interfaceC21908AcS2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A05, this.A00, this.A02, this.A01, this.A04, null, this.A03, getClass()});
    }
}
