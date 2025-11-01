package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.8iB */
/* loaded from: classes5.dex */
public final class C182418iB {
    public static volatile C201659hZ A07;
    public ThreadKey A00;
    public Set A04;
    public C201659hZ A01 = null;
    public boolean A05 = false;
    public boolean A06 = false;
    public User A02 = null;
    public UserKey A03 = null;

    public C182418iB(ThreadKey threadKey, Set set) {
        this.A00 = threadKey;
        this.A04 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C201659hZ A00() {
        C201659hZ c201659hZ = new C201659hZ();
        c201659hZ.A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c201659hZ;
    }

    @NeverInline
    public C201659hZ A01() {
        if (this.A04.contains("capabilities")) {
            return this.A01;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = A00();
                }
            }
        }
        return A07;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C182418iB) {
                C182418iB c182418iB = (C182418iB) obj;
                if (!C24750yX.areEqual(A01(), c182418iB.A01()) || this.A05 != c182418iB.A05 || this.A06 != c182418iB.A06 || !C24750yX.areEqual(this.A00, c182418iB.A00) || !C24750yX.areEqual(this.A02, c182418iB.A02) || !C24750yX.areEqual(this.A03, c182418iB.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A02(C2N6.A02(C2N6.A03(A01()), this.A05), this.A06))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadPresenceInfo{capabilities=");
        sbA0k.append(A01());
        sbA0k.append(", isCoPresent=");
        sbA0k.append(this.A05);
        sbA0k.append(", isTyping=");
        sbA0k.append(this.A06);
        sbA0k.append(", threadKey=");
        sbA0k.append(this.A00);
        sbA0k.append(", user=");
        sbA0k.append(this.A02);
        sbA0k.append(", userKey=");
        return AbstractC165637oT.A0v(this.A03, sbA0k);
    }
}
