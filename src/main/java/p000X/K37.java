package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* loaded from: classes8.dex */
public final class K37 implements InterfaceC12370Yv {
    public int A00;
    public final String[] A01;
    public final /* synthetic */ C37766Hx6 A02;

    public K37(C37766Hx6 c37766Hx6, C118825ig c118825ig, List list, int i) {
        this.A02 = c37766Hx6;
        this.A01 = new String[Math.max(list.size(), 1)];
        this.A00 = i;
        AbstractC36435HSq.A0x(c118825ig).A06(c118825ig, new RunnableC43069KWr(this, c37766Hx6, list));
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ4(int i) {
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ5(int i, float f, int i2) {
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ6(int i) {
        String str;
        if (this.A00 != i) {
            this.A00 = i;
            if (i >= 0) {
                String[] strArr = this.A01;
                if (i >= strArr.length || (str = strArr[i]) == null) {
                    return;
                }
                C37766Hx6 c37766Hx6 = this.A02;
                C1SJ c1sj = (C1SJ) c37766Hx6.A08.get();
                FbUserSession fbUserSession = c37766Hx6.A01;
                AnonymousClass066.A00(fbUserSession);
                c1sj.A0C(fbUserSession, "system_triggered");
                c1sj.A0G(str, null, true);
            }
        }
    }
}
