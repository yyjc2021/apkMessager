package p000X;

import android.net.Uri;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.4EW */
/* loaded from: classes3.dex */
public final class C4EW extends C4MI {
    public static final C28051Cd A04;
    public long A00;
    public final boolean A01;
    public final FbSharedPreferences A02;
    public final String A03;

    static {
        C4JC c4jcA06 = AbstractC28041Cc.A04.A06("notif_disp/");
        C24750yX.A0C(c4jcA06);
        A04 = (C28051Cd) c4jcA06;
    }

    public C4EW(FbSharedPreferences fbSharedPreferences, String str, boolean z) {
        C24750yX.A0G(fbSharedPreferences, 2);
        this.A03 = str;
        this.A02 = fbSharedPreferences;
        this.A01 = z;
    }

    public static final void A00(C4EW c4ew, String str, long j) {
        String strEncode = Uri.encode(c4ew.A03);
        C48c c48cEdit = c4ew.A02.edit();
        C4JC c4jcA06 = A04.A06(strEncode).A06(str);
        C24750yX.A0C(c4jcA06);
        c48cEdit.CkB((C28051Cd) c4jcA06, j);
        c48cEdit.commit();
    }

    @Override // p000X.C4MI
    public void A03() {
        super.A03 = true;
        C4MI.A01(this, this.A00, 32L);
    }
}
