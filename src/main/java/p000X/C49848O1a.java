package p000X;

import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* renamed from: X.O1a, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49848O1a implements OXA {

    /* renamed from: $t */
    public final int f2976$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public C49848O1a(C0L8 c0l8, MediatorLiveData mediatorLiveData, MPX mpx, NNO nno, Object obj, String str, int i) {
        this.f2976$t = i;
        this.A00 = nno;
        this.A05 = str;
        if (i != 0) {
            this.A02 = c0l8;
            this.A03 = obj;
            this.A04 = mediatorLiveData;
            this.A01 = mpx;
        } else {
            this.A01 = c0l8;
            this.A03 = obj;
            this.A04 = mediatorLiveData;
            this.A02 = mpx;
        }
    }

    @Override // p000X.OXA
    public void BqU(Throwable th) {
        ((LiveData) this.A04).postValue(NPO.A03(null, th));
    }

    @Override // p000X.OXA
    public void BqV(MT7 mt7) {
        C0L8 c0l8;
        Object obj;
        MediatorLiveData mediatorLiveData;
        Object obj2;
        int i = this.f2976$t;
        NNO nno = (NNO) this.A00;
        String str = this.A05;
        if (i != 0) {
            c0l8 = (C0L8) this.A02;
            obj = this.A03;
            mediatorLiveData = (MediatorLiveData) this.A04;
            obj2 = this.A01;
        } else {
            c0l8 = (C0L8) this.A01;
            obj = this.A03;
            mediatorLiveData = (MediatorLiveData) this.A04;
            obj2 = this.A02;
        }
        MPX mpx = (MPX) obj2;
        NCU ncu = nno.A03;
        N0O n0oA0A = C95914eP.A0A();
        NM4 nm4 = C95914eP.A0A().A01;
        Set setA0o = mt7 != null ? AbstractC44815L6u.A0o(mt7.A01) : Collections.emptySet();
        Bundle bundle = mpx.A00;
        String string = bundle != null ? bundle.getString("PAYMENT_ACCOUNT_ID") : null;
        String string2 = bundle != null ? bundle.getString("PAYMENT_OTC_SESSION_ID") : null;
        String string3 = bundle != null ? bundle.getString("PAYMENT_OTC_TYPE") : null;
        Map mapA02 = NHS.A02(bundle);
        AbstractC93764aE.A13(nm4, str, obj);
        C24750yX.A0G(mapA02, 7);
        M7S m7sA01 = NHU.A01(c0l8, C95914eP.A03(), n0oA0A, ncu, AbstractC47415Mhk.A00(NHT.A00(new C49866O1s(nm4), setA0o == null ? C18170lm.A00 : setA0o), obj, str, string, string2, string3, null, mapA02, setA0o));
        NKp.A03(m7sA01);
        mediatorLiveData.addSource(((NKp) m7sA01).A03, LBf.A00(mediatorLiveData, 46));
    }
}
