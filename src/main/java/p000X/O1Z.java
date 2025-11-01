package p000X;

import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.fbpay.auth.models.PttPayload;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes9.dex */
public final class O1Z implements OXA {

    /* renamed from: $t */
    public final int f2975$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public O1Z(Object obj, Object obj2, String str, String str2, int i) {
        this.f2975$t = i;
        this.A00 = obj2;
        this.A02 = str;
        this.A03 = str2;
        this.A01 = obj;
    }

    @Override // p000X.OXA
    public void BqU(Throwable th) {
        int i = this.f2975$t;
        LLs lLs = (LLs) this.A00;
        (i != 0 ? lLs.A03 : lLs.A02).postValue(NPO.A03(null, th));
    }

    @Override // p000X.OXA
    public void BqV(MT7 mt7) {
        if (this.f2975$t != 0) {
            Bundle bundle = mt7.A00;
            if (bundle == null || !bundle.getBoolean("AUTH_FLOW_UTIL_HAVE_ASKED_FOR_BIO_SETUP", false)) {
                ((LLs) this.A00).A01((Bundle) this.A01, mt7.A01, this.A02, this.A03);
                return;
            }
            LLs lLs = (LLs) this.A00;
            MediatorLiveData mediatorLiveData = lLs.A03;
            LiveData liveData = lLs.A01;
            LBf lBfA00 = LBf.A00(this, 21);
            C18O.A1K(mediatorLiveData, 0, liveData);
            ECG.A1D(liveData, mediatorLiveData, new C22394Aku(49, lBfA00, mediatorLiveData, liveData), 33);
            return;
        }
        InterfaceC50570OZf interfaceC50570OZf = C95914eP.A09().A04;
        Bundle bundle2 = ((MPX) this.A01).A00;
        interfaceC50570OZf.Beu("fbpay_remove_biometric", NHS.A02(bundle2));
        LLs lLs2 = (LLs) this.A00;
        N2K n2k = lLs2.A06;
        String str = this.A03;
        String str2 = this.A02;
        NM4 nm4 = lLs2.A07;
        PttPayload pttPayloadDeleteBio = PttPayload.deleteBio(str2);
        C48643NDz c48643NDz = mt7.A01;
        C06D.A02(c48643NDz);
        HashSet hashSetA0o = AbstractC44815L6u.A0o(c48643NDz);
        String string = bundle2 != null ? bundle2.getString("PAYMENT_ACCOUNT_ID") : null;
        Map mapA02 = NHS.A02(bundle2);
        AbstractC93754aD.A1K(nm4, pttPayloadDeleteBio);
        C24750yX.A0G(mapA02, 5);
        C46905MVr c46905MVrA00 = AbstractC47415Mhk.A00(NHT.A00(new C49866O1s(nm4), hashSetA0o), pttPayloadDeleteBio, "REVOKE_AUTH_TICKET", string, null, null, null, mapA02, hashSetA0o);
        C45036LLe c45036LLeA00 = NHU.A00(new C48861NcI(n2k, c46905MVrA00, str, str2), n2k, n2k.A03, c46905MVrA00);
        lLs2.A02.addSource(c45036LLeA00, new C48897Nct(c45036LLeA00, this, 5));
    }
}
