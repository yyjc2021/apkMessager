package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.42i */
/* loaded from: classes3.dex */
public final class C868642i {
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A00 = C273318u.A00(100654);

    @NeverInline
    public static final FbSharedPreferences A00(C868642i c868642i) {
        return (FbSharedPreferences) c868642i.A01.A00.get();
    }

    @NeverInline
    public static C29051Hk A01(C868642i c868642i) {
        return (C29051Hk) ((C57782iL) c868642i.A00.A00.get()).A00.A00.get();
    }

    public final String A02() {
        return A00(this).BGH(A01(this).A04(C57782iL.A0Y, "montage_featured_art_order_token"));
    }

    public final void A03(int i) {
        C48c c48cEdit = A00(this).edit();
        c48cEdit.Ck8(A01(this).A04(C57782iL.A0Y, "montage_featured_art_content_hash"), i);
        c48cEdit.commit();
    }

    public final void A04(String str) {
        C48c c48cEdit = A00(this).edit();
        c48cEdit.CkF(A01(this).A04(C57782iL.A0Y, "montage_featured_art_order_token"), str);
        c48cEdit.commit();
    }
}
