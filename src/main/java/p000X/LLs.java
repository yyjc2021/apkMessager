package p000X;

import android.content.Context;
import android.os.Bundle;
import android.security.keystore.UserNotAuthenticatedException;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.facebookpay.logging.FBPayLoggerData;
import com.fbpay.auth.models.PttPayload;
import java.security.GeneralSecurityException;
import java.security.Signature;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LLs extends ViewModel {
    public final C78243kI A00;
    public final LiveData A01;
    public final NND A05;
    public final N2K A06;
    public final NM4 A07;
    public final NCU A08;
    public final Context A09;
    public final MutableLiveData A04 = new MutableLiveData();
    public final MediatorLiveData A03 = new MediatorLiveData();
    public final MediatorLiveData A02 = new MediatorLiveData();

    public LLs(Context context, NND nnd, N2K n2k, N0O n0o, NCU ncu) {
        int i;
        this.A09 = context;
        this.A06 = n2k;
        this.A05 = nnd;
        this.A08 = ncu;
        this.A00 = C78243kI.A03(context);
        NM4 nm4 = n0o.A01;
        this.A07 = nm4;
        if (!TextUtils.isEmpty("BIO")) {
            i = 3;
        } else {
            if (!TextUtils.isEmpty(null)) {
                C06D.A02(null);
                throw C0RU.createAndThrow();
            }
            if (!TextUtils.isEmpty(null)) {
                C06D.A02(null);
                throw C0RU.createAndThrow();
            }
            i = 2;
        }
        C48866NcN c48866NcN = new C48866NcN(nm4, i);
        M7G m7g = nm4.A02;
        NKp.A03(m7g);
        this.A01 = C50238OHy.A00(Transformations.map(m7g.A03, new C50239OHz(c48866NcN, nm4, 10)), this, 5);
    }

    public static Signature A00(LLs lLs, C48643NDz c48643NDz) throws GeneralSecurityException {
        String message;
        try {
            return NM4.A01(lLs.A07, c48643NDz.A03);
        } catch (GeneralSecurityException e) {
            if ((e instanceof UserNotAuthenticatedException) || ((message = e.getMessage()) != null && AbstractC18130li.A0V(message, "Key user not authenticated", false))) {
                return null;
            }
            throw e;
        }
    }

    public void A01(Bundle bundle, C48643NDz c48643NDz, String str, String str2) {
        MediatorLiveData mediatorLiveData = this.A03;
        mediatorLiveData.postValue(NPO.A01(null));
        int iA04 = this.A00.A04(15);
        if (iA04 != 0) {
            OKA oka = new OKA();
            oka.code = iA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mediatorLiveData.postValue(NPO.A03(null, oka));
            return;
        }
        try {
            C48643NDz c48643NDzA05 = this.A07.A05("BIO", Collections.emptyList());
            FBPayLoggerData fBPayLoggerDataA00 = NHS.A00(bundle);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("AUTH_METHOD_TYPE", "BIO");
            bundleA0G.putString("PAYMENT_TYPE", str2);
            bundleA0G.putParcelable("logger_data", fBPayLoggerDataA00);
            MPX mpx = new MPX();
            mpx.A00 = bundleA0G;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC48731NOc.A03(str, bundleA0G);
            AbstractC48731NOc.A04("SETUP_PIN_TO_CREATE_BIO_HUB".equals(str) ? "CREATE_BIO" : "VERIFY_BIO", bundleA0G);
            PttPayload pttPayloadByBio = PttPayload.byBio(C95914eP.A02().A00(), this.A09.getPackageName(), c48643NDzA05.A08, Collections.emptyList());
            N2K n2k = this.A06;
            C48643NDz[] c48643NDzArr = {c48643NDz, c48643NDzA05};
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Collections.addAll(hashSetA0x, c48643NDzArr);
            C49867O1t c49867O1t = new C49867O1t(this, mpx);
            String string = bundleA0G.getString("PAYMENT_ACCOUNT_ID");
            Map mapA02 = NHS.A02(bundleA0G);
            C24750yX.A0G(mapA02, 5);
            C47993Mrj c47993MrjA00 = NHT.A00(c49867O1t, hashSetA0x);
            C24750yX.A0G(pttPayloadByBio, 1);
            C46905MVr c46905MVrA00 = AbstractC47415Mhk.A00(c47993MrjA00, pttPayloadByBio, "CREATE_AUTH_TICKET_BASED_FACTOR", string, null, null, null, mapA02, hashSetA0x);
            NCU ncu = n2k.A03;
            C48859NcG c48859NcG = new C48859NcG(n2k, c46905MVrA00, str2, 0);
            N0O n0o = n2k.A02;
            NOo nOo = n2k.A01;
            C18Q.A0J(0, ncu, n0o, c46905MVrA00, nOo);
            M7T m7t = new M7T(c48859NcG, nOo, n0o, ncu, c46905MVrA00);
            NKp.A03(m7t);
            C45036LLe c45036LLe = ((NKp) m7t).A03;
            N2K.A00(c45036LLe, n0o);
            mediatorLiveData.addSource(c45036LLe, LBf.A00(this, 22));
            C95914eP.A09().A04.Beu("create_biometric", NHS.A02(bundleA0G));
        } catch (Exception e) {
            C18960nH.A0H("DefaultAuthTicketManager", "create AT Safe", e);
            OKA oka2 = new OKA("Unable create auth ticket");
            oka2.code = 103;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mediatorLiveData.postValue(NPO.A03(null, oka2));
        }
    }

    public void A02(Bundle bundle, String str, String str2) {
        this.A02.postValue(NPO.A01(null));
        MPX mpxA00 = N6W.A00(NHS.A00(bundle), str);
        Bundle bundle2 = mpxA00.A00;
        AbstractC48731NOc.A03("VERIFY_PIN_TO_DISABLE_PIN_HUB", bundle2);
        AbstractC44812L6r.A1I(bundle2, "REVOKE_AUTH_TICKET");
        if (bundle != null) {
            bundle2.putParcelable("logger_data", bundle.getParcelable("logger_data"));
        }
        ND8.A00(this.A04, C48371N0o.A00(new O1Z(mpxA00, this, str2, str, 0), mpxA00, this.A08.A00.A03));
    }
}
