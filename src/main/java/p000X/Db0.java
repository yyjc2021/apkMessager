package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* loaded from: classes6.dex */
public final class Db0 implements E90 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ B6D A03;
    public final /* synthetic */ MigColorScheme A04;
    public final /* synthetic */ C168337u4 A05;

    public Db0(FbUserSession fbUserSession, C41681s6 c41681s6, ThreadKey threadKey, B6D b6d, MigColorScheme migColorScheme, C168337u4 c168337u4) {
        this.A03 = b6d;
        this.A01 = c41681s6;
        this.A02 = threadKey;
        this.A00 = fbUserSession;
        this.A04 = migColorScheme;
        this.A05 = c168337u4;
    }

    @Override // p000X.E90
    public void CXl(BTS bts) {
        B6D b6d = this.A03;
        if (b6d.mView != null) {
            C41681s6 c41681s6 = this.A01;
            ThreadKey threadKey = this.A02;
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme = this.A04;
            List list = (List) bts.A00;
            Integer num = (Integer) bts.A01;
            C168337u4 c168337u4 = this.A05;
            B6D.A01(fbUserSession, c41681s6, threadKey, b6d, migColorScheme, c168337u4, num, list);
            AbstractC42681u7.A02(null, null, new C22715AqH(b6d, migColorScheme, fbUserSession, c41681s6, threadKey, c168337u4, (InterfaceC09350Kg) null, 11), AbstractC22356AkH.A13(b6d.getViewLifecycleOwner()), 3);
        }
    }
}
