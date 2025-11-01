package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AC3 implements InterfaceC75793dd {
    public final /* synthetic */ C182418iB A00;
    public final /* synthetic */ A19 A01;
    public final /* synthetic */ C201659hZ A02;
    public final /* synthetic */ UserKey A03;
    public final /* synthetic */ boolean A04;

    public AC3(C182418iB c182418iB, A19 a19, C201659hZ c201659hZ, UserKey userKey, boolean z) {
        this.A01 = a19;
        this.A00 = c182418iB;
        this.A03 = userKey;
        this.A04 = z;
        this.A02 = c201659hZ;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        C182418iB c182418iB;
        A19 a19 = this.A01;
        if (a19.A00 != null) {
            C182418iB c182418iB2 = this.A00;
            C2N6.A06(c182418iB2);
            boolean z = c182418iB2.A06;
            ThreadKey threadKey = c182418iB2.A00;
            HashSet hashSetA0y = C18N.A0y(c182418iB2.A04);
            UserKey userKey = this.A03;
            boolean z2 = this.A04;
            C201659hZ c201659hZ = this.A02;
            C2N6.A07(c201659hZ, "capabilities");
            HashSet hashSetA0e = AbstractC93764aE.A0e("capabilities", hashSetA0y, hashSetA0y);
            C182418iB c182418iB3 = new C182418iB();
            c182418iB3.A01 = c201659hZ;
            c182418iB3.A05 = z2;
            c182418iB3.A06 = z;
            c182418iB3.A00 = threadKey;
            c182418iB3.A02 = user;
            c182418iB3.A03 = userKey;
            c182418iB3.A04 = Collections.unmodifiableSet(hashSetA0e);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            a19.A00 = c182418iB3;
            String.valueOf(c182418iB3);
            C206949rk c206949rk = a19.A01;
            if (c206949rk == null || (c182418iB = a19.A00) == null || c182418iB.A00 != c206949rk.A00.A02) {
                return;
            }
            c206949rk.A01.A02(c182418iB);
        }
    }
}
