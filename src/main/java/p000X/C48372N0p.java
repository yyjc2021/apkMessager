package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;

/* renamed from: X.N0p, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48372N0p {
    public Context A00;
    public LifecycleOwner A01;
    public MutableLiveData A02;
    public Observer A03;
    public C48213Mw2 A04;
    public C99424kh A05;
    public C48357Mzv A06;

    public static final boolean A00(C48372N0p c48372N0p) {
        C48236Mx1 c48236Mx1 = NDW.A04;
        if (NDW.A06 == null) {
            return false;
        }
        C48357Mzv c48357MzvA00 = c48236Mx1.A00();
        c48372N0p.A06 = c48357MzvA00;
        if (c48357MzvA00 == null) {
            C24750yX.A0O("w3cAppRepo");
            throw C0RU.createAndThrow();
        }
        c48357MzvA00.A00 = c48372N0p.A04;
        c48357MzvA00.A01 = c48372N0p.A05;
        return true;
    }

    public final MutableLiveData A01() {
        if (this.A06 == null && !A00(this)) {
            MutableLiveData mutableLiveData = this.A02;
            mutableLiveData.setValue(NPO.A03(C17700kr.A00, ECF.A1I("Failed to initialize W3C Repo")));
            return mutableLiveData;
        }
        C48357Mzv c48357Mzv = this.A06;
        if (c48357Mzv != null) {
            C45033LLb c45033LLb = new C45033LLb(((N0Y) c48357Mzv.A02.get()).A01(c48357Mzv.A00, c48357Mzv.A01));
            C50388OPy c50388OPy = C50388OPy.A00;
            LiveData map = Transformations.map(c45033LLb, c50388OPy);
            Observer observer = this.A03;
            map.removeObserver(observer);
            C48357Mzv c48357Mzv2 = this.A06;
            if (c48357Mzv2 != null) {
                Transformations.map(new C45033LLb(((N0Y) c48357Mzv2.A02.get()).A01(c48357Mzv2.A00, c48357Mzv2.A01)), c50388OPy).observe(this.A01, observer);
                return this.A02;
            }
        }
        C24750yX.A0O("w3cAppRepo");
        throw C0RU.createAndThrow();
    }
}
