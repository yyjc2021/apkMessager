package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.Patterns;
import androidx.fragment.app.Fragment;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.phoneconfirmation.protocol.RequestConfirmationCodeParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtil;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GD0 {
    public Context A00;
    public LL8 A01;
    public InterfaceC76673fl A02;
    public HQ8 A03;
    public C48395N2m A04;
    public GDQ A05;
    public PhoneNumberUtil A06;

    private void A00() {
        Context context = this.A00;
        C125865w9 c125865w9 = (C125865w9) C28231Dh.A01(context, 49309);
        GD1 gd1 = new GD1(context.getResources());
        gd1.A01(2132029766);
        gd1.A00(2132029765);
        gd1.A00 = ((MigColorScheme) AbstractC272018e.A09(this.A02, 66203)).Ajy();
        GRP.A01(gd1, c125865w9);
        HQ8 hq8 = this.A03;
        if (hq8 != null) {
            hq8.CJn();
        }
    }

    public void A01(Context context, Fragment fragment, FbUserSession fbUserSession, HQ8 hq8, int i) {
        this.A03 = hq8;
        LL8 ll8A01 = LL8.A01(fragment.getChildFragmentManager(), "requestCodeOperation");
        this.A01 = ll8A01;
        ll8A01.A00 = new C30625EYk(this, fbUserSession, 2);
        this.A01.A1S(this.A05.A01(context, i));
    }

    public void A02(FbUserSession fbUserSession, RequestConfirmationCodeParams requestConfirmationCodeParams) {
        try {
            if (AbstractC29281Ij.A0A(requestConfirmationCodeParams.A05)) {
                PhoneNumberUtil phoneNumberUtil = this.A06;
                String str = requestConfirmationCodeParams.A03;
                String str2 = requestConfirmationCodeParams.A04;
                String str3 = phoneNumberUtil.format(phoneNumberUtil.parse(str, str2), PhoneNumberUtil.PhoneNumberFormat.E164);
                if (!C18O.A1V(str3, Patterns.PHONE) || AbstractC29281Ij.A0A(str3)) {
                    A00();
                    return;
                }
                String strReplace = str.replace(' ', '\u00a0');
                String str4 = requestConfirmationCodeParams.A02;
                String str5 = requestConfirmationCodeParams.A07;
                String str6 = requestConfirmationCodeParams.A06;
                InstagramUserInfo instagramUserInfo = requestConfirmationCodeParams.A01;
                int i = requestConfirmationCodeParams.A00;
                boolean z = requestConfirmationCodeParams.A0B;
                boolean z2 = requestConfirmationCodeParams.A08;
                boolean z3 = requestConfirmationCodeParams.A0A;
                boolean z4 = requestConfirmationCodeParams.A09;
                requestConfirmationCodeParams = new RequestConfirmationCodeParams();
                requestConfirmationCodeParams.A04 = str2;
                requestConfirmationCodeParams.A05 = str3;
                requestConfirmationCodeParams.A03 = strReplace;
                requestConfirmationCodeParams.A02 = str4;
                requestConfirmationCodeParams.A07 = str5;
                requestConfirmationCodeParams.A06 = str6;
                requestConfirmationCodeParams.A01 = instagramUserInfo;
                requestConfirmationCodeParams.A00 = i;
                requestConfirmationCodeParams.A0B = z;
                requestConfirmationCodeParams.A08 = z2;
                requestConfirmationCodeParams.A0A = z3;
                requestConfirmationCodeParams.A09 = z4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("requestConfirmationCodeParams", requestConfirmationCodeParams);
            this.A01.A1R(bundleA0G, fbUserSession, C18M.A00(561));
        } catch (NumberParseException unused) {
            A00();
        }
    }
}
