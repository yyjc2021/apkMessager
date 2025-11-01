package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.OEp */
/* loaded from: classes9.dex */
public final class RunnableC50155OEp implements Runnable {
    public static final String __redex_internal_original_name = "JewelCounters$OnJewelCountChangeListener$onSharedPreferenceChanged$1$1";
    public final /* synthetic */ EnumC96134em A00;
    public final /* synthetic */ AbstractC44826L7i A01;
    public final /* synthetic */ FbSharedPreferences A02;
    public final /* synthetic */ C28051Cd A03;

    public RunnableC50155OEp(EnumC96134em enumC96134em, AbstractC44826L7i abstractC44826L7i, FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        this.A01 = abstractC44826L7i;
        this.A00 = enumC96134em;
        this.A02 = fbSharedPreferences;
        this.A03 = c28051Cd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC44826L7i abstractC44826L7i = this.A01;
        EnumC96134em enumC96134em = this.A00;
        FbSharedPreferences fbSharedPreferences = this.A02;
        fbSharedPreferences.Atr(enumC96134em.A01(), 0);
        abstractC44826L7i.A00(enumC96134em, fbSharedPreferences.Atr(this.A03, 0));
    }
}
