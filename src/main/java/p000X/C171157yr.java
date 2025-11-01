package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C171157yr extends C7M2 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A0B;
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public ThreadKey A04;
    public InterfaceC22035AeX A05;
    public InterfaceC162937jd A06;
    public InterfaceC162937jd A07;
    public AnonymousClass289 A08;
    public InterfaceC880948m A09;
    public boolean A0A;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A0B = new AnonymousClass289(InterfaceC161587hM.class, "ODNCBannerDataSource");
    }

    @Override // p000X.AnonymousClass794
    public void A0A() {
        synchronized (this) {
            if (!this.A0A) {
                this.A0A = true;
                A5v a5v = (A5v) C273418w.A0D(this.A02);
                long jA0x = this.A04.A0x();
                synchronized (a5v) {
                    Long lA01 = A5v.A01(a5v);
                    if (lA01 == null || jA0x != lA01.longValue()) {
                        a5v.A03 = null;
                        a5v.A07 = true;
                        a5v.A06 = false;
                        C0WC c0wc = a5v.A04;
                        Long lValueOf = Long.valueOf(jA0x);
                        String strValueOf = String.valueOf(jA0x);
                        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(a5v.A01);
                        C28051Cd c28051CdA00 = A5v.A00(a5v, strValueOf, true);
                        Integer num = C0RG.A00;
                        c0wc.D60(new C195009Hp(AbstractC203409kj.A00(fbSharedPreferencesA0B.Atr(c28051CdA00, A2d.A00(num))), AbstractC203409kj.A00(C273418w.A0B(a5v.A01).Atr(A5v.A00(a5v, strValueOf, false), A2d.A00(num))), lValueOf, 8));
                    }
                }
                this.A09 = AbstractC42681u7.A02(null, null, new C22689App(this, null, 6), AbstractC93754aD.A10(), 3);
            }
        }
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        synchronized (this) {
            if (this.A0A) {
                this.A0A = false;
                InterfaceC880948m interfaceC880948m = this.A09;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
            }
        }
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A08;
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
    }
}
