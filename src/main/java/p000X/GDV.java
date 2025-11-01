package p000X;

import com.facebook.messaging.zombification.model.PhoneReconfirmationInfo;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GDV {
    public final C0NH A00;
    public final C47P A01;
    public final C0M4 A02 = C271918d.A00(98649);
    public final FbSharedPreferences A03;

    public GDV() {
        FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
        C47P c47p = (C47P) C272118f.A01(98421);
        C0NH c0nhA0D = C18O.A0D();
        this.A03 = fbSharedPreferencesA0W;
        this.A01 = c47p;
        this.A00 = c0nhA0D;
    }

    public User A00() {
        User userA11;
        String str;
        synchronized (this) {
            userA11 = null;
            String strBGI = this.A03.BGI(((C29051Hk) C273418w.A0D(((C34317GHx) this.A02.get()).A00)).A04(AbstractC28041Cc.A0B, "phone_reconfirmation/phone_reconfirmation_info"), null);
            if (strBGI != null) {
                try {
                    PhoneReconfirmationInfo phoneReconfirmationInfo = (PhoneReconfirmationInfo) this.A01.A0S(strBGI, PhoneReconfirmationInfo.class);
                    if (phoneReconfirmationInfo != null && (str = phoneReconfirmationInfo.matchingFacebookUserId) != null) {
                        C1CP c1cpA0g = AbstractC22352AkD.A0g();
                        c1cpA0g.A04(str);
                        c1cpA0g.A0v = phoneReconfirmationInfo.matchingFacebookUserDisplayName;
                        c1cpA0g.A0h = phoneReconfirmationInfo.matchingFacebookUserPicSquare;
                        userA11 = ECF.A11(c1cpA0g);
                    }
                } catch (IOException e) {
                    this.A00.softReport("Corrupt PhoneReconfirmationInfo Read", strBGI, e);
                }
            }
        }
        return userA11;
    }

    public synchronized void A01() {
        C1BN.A0G(AbstractC272018e.A05(65552));
        C48c c48cEdit = this.A03.edit();
        c48cEdit.Co4(((C29051Hk) C273418w.A0D(((C34317GHx) this.A02.get()).A00)).A04(AbstractC28041Cc.A0B, "phone_reconfirmation/phone_reconfirmation_info"));
        c48cEdit.commit();
    }

    public void A02(User user, String str, boolean z) {
        if (!z || user == null) {
            A01();
            return;
        }
        String str2 = user.A17;
        String str3 = user.A0a.displayName;
        PicSquare picSquareA04 = user.A04();
        PhoneReconfirmationInfo phoneReconfirmationInfo = new PhoneReconfirmationInfo();
        phoneReconfirmationInfo.isDeactivatedUser = z;
        phoneReconfirmationInfo.viewerUserId = str;
        phoneReconfirmationInfo.matchingFacebookUserId = str2;
        phoneReconfirmationInfo.matchingFacebookUserDisplayName = str3;
        phoneReconfirmationInfo.matchingFacebookUserPicSquare = picSquareA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (this) {
            try {
                C1BN.A0G(AbstractC272018e.A05(65552));
                C48c c48cEdit = this.A03.edit();
                c48cEdit.CkF(((C29051Hk) C273418w.A0D(((C34317GHx) this.A02.get()).A00)).A04(AbstractC28041Cc.A0B, "phone_reconfirmation/phone_reconfirmation_info"), this.A01.A0T(phoneReconfirmationInfo));
                c48cEdit.commit();
            } catch (AbstractC79203mA e) {
                this.A00.softReport("Corrupt PhoneReconfirmationInfo Write", "", e);
            }
        }
    }
}
