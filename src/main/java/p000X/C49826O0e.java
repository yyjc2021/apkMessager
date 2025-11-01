package p000X;

import android.content.Context;
import com.facebook.prefs.shared.FbSharedPreferences;
import redex.C$StoreFenceHelper;

/* renamed from: X.O0e */
/* loaded from: classes9.dex */
public final class C49826O0e implements InterfaceC30096E8i {
    public final C49827O0f A09;
    public final C273418w A01 = C273518x.A00(68475);
    public final C273418w A02 = C18N.A0L();
    public final C273418w A04 = C273318u.A00(132549);
    public final C273418w A06 = C273318u.A00(132550);
    public final C273418w A00 = C273518x.A00(132538);
    public final C273418w A07 = C273318u.A00(132545);
    public final C273418w A05 = C273318u.A00(132544);
    public final C273418w A03 = C273518x.A00(132522);
    public final C273418w A08 = AbstractC29061Hl.A02(((C19p) C271818c.A00(66011).get()).A02(), 131496);

    public C49826O0e() {
        C1IY c1iy = (C1IY) C273418w.A0D(this.A01);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A02);
        C29071Hm c29071Hm = (C29071Hm) C273418w.A0D(this.A08);
        C47391MhM c47391MhM = (C47391MhM) C273418w.A0D(this.A04);
        C47392MhN c47392MhN = (C47392MhN) C273418w.A0D(this.A06);
        C59240Tkj c59240Tkj = (C59240Tkj) C273418w.A0D(this.A00);
        C49825O0d c49825O0d = (C49825O0d) C273418w.A0D(this.A07);
        C48148Muh c48148Muh = (C48148Muh) C273418w.A0D(this.A05);
        C48114Mtz c48114Mtz = (C48114Mtz) C273418w.A0D(this.A03);
        C49827O0f c49827O0f = new C49827O0f();
        c49827O0f.A06 = c1iy;
        c49827O0f.A00 = fbSharedPreferencesA0B;
        c49827O0f.A01 = c29071Hm;
        c49827O0f.A04 = c47391MhM;
        c49827O0f.A05 = c47392MhN;
        c49827O0f.A02 = c59240Tkj;
        c49827O0f.A03 = c49825O0d;
        c49827O0f.A08 = c48148Muh;
        c49827O0f.A07 = c48114Mtz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c49827O0f;
    }

    @Override // p000X.InterfaceC30096E8i
    public void DDs(Context context, C48265MyI c48265MyI) {
        this.A09.DDs(context, c48265MyI);
    }
}
