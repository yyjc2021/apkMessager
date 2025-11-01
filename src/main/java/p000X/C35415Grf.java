package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.Grf */
/* loaded from: classes7.dex */
public final class C35415Grf implements HPP {
    public final /* synthetic */ C30599EVn A00;

    public C35415Grf(C30599EVn c30599EVn) {
        this.A00 = c30599EVn;
    }

    @Override // p000X.HPP
    public void CeD(C30230EEb c30230EEb) {
        String strA1Y = c30230EEb.A1Y();
        EnumEntries enumEntries = FN5.A01;
        FN5 fn5A00 = AbstractC30235EEh.A00(strA1Y);
        if (fn5A00 == FN5.A0H) {
            this.A00.A0D = c30230EEb;
        } else if (fn5A00 == FN5.A0I) {
            this.A00.A0C = c30230EEb;
        }
        C0M4 c0m4 = this.A00.A0J;
        c30230EEb.A0C = C30236EEi.A00((C30236EEi) c0m4.get(), fn5A00.loggingName).A01;
        ((C30236EEi) c0m4.get()).A01(fn5A00.loggingName, true);
    }

    @Override // p000X.HPP
    public void CeF(C30230EEb c30230EEb) {
        String strA1Y = c30230EEb.A1Y();
        EnumEntries enumEntries = FN5.A01;
        FN5 fn5A00 = AbstractC30235EEh.A00(strA1Y);
        if (fn5A00 == FN5.A0I) {
            this.A00.A0C = null;
        } else if (fn5A00 == FN5.A0H) {
            this.A00.A0D = null;
        }
        ((C30236EEi) this.A00.A0J.get()).A01(fn5A00.loggingName, false);
        c30230EEb.A0C = null;
    }
}
