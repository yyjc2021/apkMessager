package p000X;

import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.protocol.InstagramSSOUserInfo;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSOInstagram;

/* renamed from: X.NqW, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49555NqW implements OYd {
    public final /* synthetic */ C46184Lsu A00;

    public C49555NqW(C46184Lsu c46184Lsu) {
        this.A00 = c46184Lsu;
    }

    @Override // p000X.OYd
    public void BnK() {
    }

    @Override // p000X.OYd
    public void BnL() {
    }

    @Override // p000X.OYd
    public void BnM() {
    }

    @Override // p000X.OYd
    public void ByG() {
        C46184Lsu c46184Lsu = this.A00;
        NOy nOy = c46184Lsu.A01;
        if (nOy != null) {
            InstagramSSOUserInfo instagramSSOUserInfo = ((AccountLoginSegueSSOInstagram) ((AbstractC44967LEr) c46184Lsu).A02).A01;
            nOy.A06(new PasswordCredentials(((InstagramUserInfo) instagramSSOUserInfo).A00.A00, C0RG.A1O, instagramSSOUserInfo.A00.A02), "action_auth_with_ig_sso", 2132017811);
        }
    }

    @Override // p000X.OYd
    public void CDI() {
        this.A00.A1b(EnumC46585MGs.A07);
    }

    @Override // p000X.OYd
    public void CUn() {
        this.A00.A1b(EnumC46585MGs.A07);
    }
}
