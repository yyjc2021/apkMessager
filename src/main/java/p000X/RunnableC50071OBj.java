package p000X;

import com.facebook.orca.R;

/* renamed from: X.OBj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50071OBj implements Runnable {
    public static final String __redex_internal_original_name = "EndedCallSurveyFragment$setupStarsRowClickEvent$1";
    public final /* synthetic */ LT2 A00;
    public final /* synthetic */ AnonymousClass994 A01;

    public RunnableC50071OBj(LT2 lt2, AnonymousClass994 anonymousClass994) {
        this.A01 = anonymousClass994;
        this.A00 = lt2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0X0 c0x0 = this.A01.mFragmentManager;
        if (c0x0 != null) {
            C0A7 c0a7A0F = ECF.A0F(c0x0);
            c0a7A0F.A0E(R.anim._name_removed__res_0x7f01007b, 0);
            c0a7A0F.A0P(this.A00, R.id._name_removed__res_0x7f0b0377);
            c0a7A0F.A07();
        }
    }
}
