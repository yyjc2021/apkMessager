package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Iterator;

/* renamed from: X.2fv */
/* loaded from: classes2.dex */
public final class C56532fv {
    public final FbUserSession A00;
    public final C36611i3 A01;

    public C56532fv(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        this.A01 = (C36611i3) C1C7.A04(fbUserSession, 16671);
    }

    public synchronized C56542fw A00(EnumC28211Dd enumC28211Dd, EnumC28011By enumC28011By) {
        C56542fw c56542fw;
        try {
            if (enumC28211Dd != EnumC28211Dd.A03 && enumC28211Dd != EnumC28211Dd.A05 && enumC28211Dd != EnumC28211Dd.A02) {
                Iterator it = C36611i3.A02(this.A00, this.A01, enumC28011By, EnumC28201Db.A02).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        c56542fw = new C56542fw(enumC28211Dd);
                        break;
                    }
                    if (!((InterfaceC90534Kk) it.next()).Bbt(enumC28011By)) {
                        c56542fw = new C56542fw(EnumC28211Dd.A04);
                        break;
                    }
                }
            } else {
                c56542fw = new C56542fw(enumC28211Dd);
            }
        } finally {
        }
        return c56542fw;
    }

    public synchronized C56542fw A01(EnumC28211Dd enumC28211Dd, ThreadKey threadKey) {
        return threadKey != null ? (enumC28211Dd == EnumC28211Dd.A03 || enumC28211Dd == EnumC28211Dd.A05 || enumC28211Dd == EnumC28211Dd.A02 || C36611i3.A00(this.A01, threadKey).Bbv(threadKey, 20)) ? new C56542fw(enumC28211Dd) : new C56542fw(EnumC28211Dd.A04) : new C56542fw(enumC28211Dd);
    }
}
