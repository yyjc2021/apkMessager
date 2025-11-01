package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Observer;
import com.facebook.messaging.communitymessaging.model.MemberActionsState;
import com.facebook.messaging.communitymessaging.plugins.adminactions.admodremovemessagecta.AdmodRemoveMessageCtaImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebookpay.logging.FBPayLoggerData;
import com.fbpay.auth.models.PttPayload;
import java.util.HashSet;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nch */
/* loaded from: classes9.dex */
public final class C48885Nch implements Observer {

    /* renamed from: $t */
    public final int f2859$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C48885Nch(Object obj, Object obj2, String str, int i) {
        this.f2859$t = i;
        this.A00 = obj2;
        this.A02 = str;
        this.A01 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        if (this.f2859$t == 0) {
            MemberActionsState memberActionsState = (MemberActionsState) obj;
            C24750yX.A0G(memberActionsState, 0);
            AbstractC44810L6p.A19(this, this.A00);
            Long l = memberActionsState.A00;
            if (l == null || l.longValue() != 0 || memberActionsState.A02 || memberActionsState.A03) {
                AdmodRemoveMessageCtaImplementation admodRemoveMessageCtaImplementation = (AdmodRemoveMessageCtaImplementation) this.A01;
                String str = this.A02;
                Context context = admodRemoveMessageCtaImplementation.A00;
                ((C2BR) C273318u.A05(context, 66826)).A00(context, admodRemoveMessageCtaImplementation.A02, C18N.A0a(str)).A02(new AnonymousClass969(admodRemoveMessageCtaImplementation, memberActionsState, 1));
                return;
            }
            AdmodRemoveMessageCtaImplementation admodRemoveMessageCtaImplementation2 = (AdmodRemoveMessageCtaImplementation) this.A01;
            AbstractC272018e.A05(68401);
            Context context2 = admodRemoveMessageCtaImplementation2.A00;
            MigColorScheme migColorSchemeB0P = admodRemoveMessageCtaImplementation2.A04.B0P();
            C24750yX.A0C(migColorSchemeB0P);
            C24750yX.A0I(context2, migColorSchemeB0P);
            C23061AwO c23061AwO = new C23061AwO(context2, migColorSchemeB0P);
            c23061AwO.A0P(context2.getResources().getString(2132017896));
            c23061AwO.A0J(context2.getResources().getString(2132017895));
            c23061AwO.A0C(NQq.A00, 2132017894);
            AbstractC22355AkG.A17(c23061AwO);
            return;
        }
        NPO npo = (NPO) obj;
        boolean zA07 = NPO.A07(npo);
        LLs lLs = (LLs) this.A00;
        if (!zA07) {
            lLs.A02.postValue(NPO.A00(npo, C18N.A0g()));
            return;
        }
        String str2 = this.A02;
        Object obj2 = npo.A01;
        C06D.A02(obj2);
        C48643NDz c48643NDz = (C48643NDz) obj2;
        Bundle bundle = (Bundle) this.A01;
        FBPayLoggerData fBPayLoggerDataA00 = NHS.A00(bundle);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("AUTH_METHOD_TYPE", "BIO");
        bundleA0G.putString("PAYMENT_TYPE", str2);
        bundleA0G.putParcelable("logger_data", fBPayLoggerDataA00);
        MPX mpx = new MPX();
        mpx.A00 = bundleA0G;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC48731NOc.A03("VERIFY_BIO_TO_DISABLE_BIO_HUB", bundleA0G);
        if (bundle != null) {
            bundleA0G.putParcelable("logger_data", bundle.getParcelable("logger_data"));
        }
        String str3 = c48643NDz.A07;
        PttPayload pttPayloadDeleteBio = PttPayload.deleteBio(str3);
        C95914eP.A09().A04.Beu("fbpay_remove_biometric", NHS.A02(bundleA0G));
        N2K n2k = lLs.A06;
        HashSet hashSetA0o = AbstractC44815L6u.A0o(c48643NDz);
        C49867O1t c49867O1t = new C49867O1t(lLs, mpx);
        String string = bundleA0G.getString("PAYMENT_ACCOUNT_ID");
        Map mapA02 = NHS.A02(bundleA0G);
        C24750yX.A0G(mapA02, 5);
        C47993Mrj c47993MrjA00 = NHT.A00(c49867O1t, hashSetA0o);
        C24750yX.A0G(pttPayloadDeleteBio, 1);
        C46905MVr c46905MVrA00 = AbstractC47415Mhk.A00(c47993MrjA00, pttPayloadDeleteBio, "REVOKE_AUTH_TICKET", string, null, null, null, mapA02, hashSetA0o);
        C45036LLe c45036LLeA00 = NHU.A00(new C48861NcI(n2k, c46905MVrA00, str2, str3), n2k, n2k.A03, c46905MVrA00);
        lLs.A02.addSource(c45036LLeA00, new C48889Ncl(bundle, c45036LLeA00, lLs, c48643NDz, str2, 1));
    }
}
