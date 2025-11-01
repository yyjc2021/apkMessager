package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.service.model.EditPasswordParams;

/* loaded from: classes9.dex */
public final class N2P {
    public C47747MnW A00;
    public String A01 = "";
    public String A02 = "";
    public String A03 = "";
    public boolean A04;
    public boolean A05;

    public void A00() {
        LT7 lt7;
        LL8 ll8;
        if (this.A00 == null || !A01() || (ll8 = (lt7 = this.A00.A00).A02) == null || ll8.A1T() || lt7.A08) {
            return;
        }
        String str = this.A01;
        String str2 = this.A02;
        String str3 = this.A04 ? this.A03 : str2;
        EditPasswordParams editPasswordParams = new EditPasswordParams();
        editPasswordParams.A00 = str;
        editPasswordParams.A01 = str2;
        editPasswordParams.A02 = str3;
        Bundle bundleA07 = ECG.A07();
        bundleA07.putParcelable(C18M.A00(1244), editPasswordParams);
        if (lt7.A02 != null) {
            lt7.A08 = true;
            AnonymousClass066.A00(lt7.A01);
            LL8 ll82 = lt7.A02;
            FbUserSession fbUserSession = lt7.A01;
            AnonymousClass066.A00(fbUserSession);
            ll82.A1Q(bundleA07, fbUserSession, null, C18M.A00(178), true);
        }
    }

    public boolean A01() {
        return this.A04 ? (TextUtils.isEmpty(this.A01) || TextUtils.isEmpty(this.A02) || TextUtils.isEmpty(this.A03)) ? false : true : !TextUtils.isEmpty(this.A02);
    }
}
