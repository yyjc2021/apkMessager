package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BkI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24717BkI extends C1H4 {
    public C2ON A00;
    public FbUserSession A01;
    public E6B A02;
    public EB1 A03;
    public C23924BRb A04;
    public MigColorScheme A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, C29185DoW.A00, AbstractC22355AkG.A1b(c479229a));
        MigColorScheme migColorScheme = this.A05;
        Boolean boolValueOf = Boolean.valueOf(this.A07);
        E6B e6b = this.A02;
        C2ON c2on = this.A00;
        BQB bqb = (BQB) C2J4.A00(c479229a, C29684Dwd.A01(this, 23), new Object[]{migColorScheme, boolValueOf, e6b, c2on});
        C23924BRb c23924BRb = this.A04;
        Uri uriA04 = null;
        if (c23924BRb != null) {
            String str = c23924BRb.A0J;
            if (str == null || (uriA04 = C0C4.A04(str)) == null) {
                uriA04 = c23924BRb.A05;
            }
            ThreadKey threadKey = c23924BRb.A0B;
            if (threadKey == null || !threadKey.A14()) {
                uriA04 = c23924BRb.A05;
            }
        }
        return D9V.A00(c2on, this.A01, c45761zk, c479229a, (BRI) C2J4.A00(c479229a, C29692Dwl.A00(this, uriA04, 27), new Object[]{Boolean.valueOf(this.A06), c23924BRb}), this.A03, bqb, migColorScheme);
    }
}
