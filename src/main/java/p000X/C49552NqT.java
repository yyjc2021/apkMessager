package p000X;

import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSOFacebook;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSOInstagram;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSplash;
import redex.C$StoreFenceHelper;

/* renamed from: X.NqT */
/* loaded from: classes9.dex */
public final class C49552NqT implements OY4, InterfaceC50834Of4 {

    /* renamed from: $t */
    public final int f2896$t;
    public final Object A00;

    public C49552NqT(Object obj, int i) {
        this.f2896$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC50834Of4
    public boolean BnI() {
        AbstractC44967LEr abstractC44967LEr;
        boolean z;
        int i = this.f2896$t;
        Object obj = this.A00;
        switch (i) {
            case 0:
                abstractC44967LEr = (AbstractC44967LEr) obj;
                z = true;
                ((AccountLoginSegueSSOFacebook) abstractC44967LEr.A02).A08 = true;
                break;
            case 1:
                abstractC44967LEr = (AbstractC44967LEr) obj;
                z = true;
                ((AccountLoginSegueSSOInstagram) abstractC44967LEr.A02).A06 = true;
                break;
            case 2:
                ((AbstractC44967LEr) obj).A1b(EnumC46585MGs.A0O);
                return true;
            default:
                InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) obj;
                if (!interfaceC89104Dm.BV1()) {
                    return true;
                }
                interfaceC89104Dm.resumeWith(C46197Lt7.A00);
                return true;
        }
        abstractC44967LEr.A1b(EnumC46585MGs.A0O);
        return z;
    }

    @Override // p000X.OY4
    public void BuJ(String str, String str2, String str3) {
        AbstractC44967LEr abstractC44967LEr;
        switch (this.f2896$t) {
            case 0:
                abstractC44967LEr = (AbstractC44967LEr) this.A00;
                ((AccountLoginSegueSSOFacebook) abstractC44967LEr.A02).A08 = true;
                break;
            case 1:
                abstractC44967LEr = (AbstractC44967LEr) this.A00;
                ((AccountLoginSegueSSOInstagram) abstractC44967LEr.A02).A06 = true;
                break;
            case 2:
                abstractC44967LEr = (AbstractC44967LEr) this.A00;
                break;
            default:
                InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
                if (interfaceC89104Dm.BV1()) {
                    interfaceC89104Dm.resumeWith(C46199Lt9.A00);
                    return;
                }
                return;
        }
        abstractC44967LEr.A1b(EnumC46585MGs.A0O);
    }

    @Override // p000X.OY4
    public boolean CDH(String str) {
        if (3 - this.f2896$t != 0) {
            return false;
        }
        InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
        if (!interfaceC89104Dm.BV1()) {
            return true;
        }
        interfaceC89104Dm.resumeWith(C46200LtA.A00);
        return true;
    }

    @Override // p000X.OY4
    public boolean CJH(LoginErrorData loginErrorData, String str) {
        if (3 - this.f2896$t != 0) {
            return false;
        }
        InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
        if (!interfaceC89104Dm.BV1()) {
            return true;
        }
        interfaceC89104Dm.resumeWith(C46201LtB.A00);
        return true;
    }

    @Override // p000X.OY4
    public boolean Cbs(LoginErrorData loginErrorData, String str, String str2, boolean z) {
        AbstractC44967LEr abstractC44967LEr;
        switch (this.f2896$t) {
            case 0:
                AbstractC44967LEr abstractC44967LEr2 = (AbstractC44967LEr) this.A00;
                AccountLoginSegueSSOFacebook accountLoginSegueSSOFacebook = (AccountLoginSegueSSOFacebook) abstractC44967LEr2.A02;
                accountLoginSegueSSOFacebook.A08 = true;
                accountLoginSegueSSOFacebook.A01 = loginErrorData;
                accountLoginSegueSSOFacebook.A04 = str2;
                accountLoginSegueSSOFacebook.A05 = str;
                accountLoginSegueSSOFacebook.A07 = z;
                abstractC44967LEr2.A1b(EnumC46585MGs.A0T);
                return true;
            case 1:
                abstractC44967LEr = (AbstractC44967LEr) this.A00;
                AccountLoginSegueSSOInstagram accountLoginSegueSSOInstagram = (AccountLoginSegueSSOInstagram) abstractC44967LEr.A02;
                accountLoginSegueSSOInstagram.A00 = loginErrorData;
                accountLoginSegueSSOInstagram.A03 = str2;
                accountLoginSegueSSOInstagram.A04 = str;
                accountLoginSegueSSOInstagram.A05 = z;
                break;
            case 2:
                abstractC44967LEr = (AbstractC44967LEr) this.A00;
                AccountLoginSegueSplash accountLoginSegueSplash = (AccountLoginSegueSplash) abstractC44967LEr.A02;
                accountLoginSegueSplash.A01 = loginErrorData;
                accountLoginSegueSplash.A08 = str2;
                accountLoginSegueSplash.A09 = str;
                accountLoginSegueSplash.A0C = z;
                break;
            default:
                InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
                if (!interfaceC89104Dm.BV1()) {
                    return true;
                }
                C46196Lt6 c46196Lt6 = new C46196Lt6();
                c46196Lt6.A00 = loginErrorData;
                c46196Lt6.A02 = str;
                c46196Lt6.A01 = str2;
                c46196Lt6.A03 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC89104Dm.resumeWith(c46196Lt6);
                return true;
        }
        abstractC44967LEr.A1b(EnumC46585MGs.A0T);
        return true;
    }
}
