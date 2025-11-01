package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public final class ABM implements InterfaceC55676Rmd {
    public long A00;
    public Uri A01;
    public FbUserSession A02;
    public C133736Py A03;
    public C54003QlR A04;

    @Override // p000X.InterfaceC55676Rmd
    public void CKa(Integer num) {
        C24750yX.A0G(num, 0);
        C54003QlR c54003QlR = this.A04;
        if (c54003QlR == null || num == C0RG.A0C) {
            return;
        }
        long jA04 = c54003QlR.A04();
        long jA03 = c54003QlR.A03() <= 0 ? this.A00 : c54003QlR.A03();
        if (jA04 > 0) {
            jA04 = TimeUnit.MILLISECONDS.toSeconds(jA04);
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(jA03);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            this.A03.BgY(this.A01, null, jA04, seconds);
            return;
        }
        if (iIntValue == 6) {
            this.A03.BgU(this.A01, null, jA04, seconds);
        } else if (iIntValue == 8) {
            this.A03.BgS(this.A01, null, jA04, seconds);
        } else if (iIntValue == 5) {
            this.A03.BgT(this.A01, null, jA04, seconds);
        }
    }
}
