package p000X;

import com.facebook.messaging.translation.nux.bottomsheetnux.TranslationNuxFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.DRs */
/* loaded from: classes6.dex */
public final class C28246DRs implements E8O {
    public final /* synthetic */ TranslationNuxFragment A00;

    public C28246DRs(TranslationNuxFragment translationNuxFragment) {
        this.A00 = translationNuxFragment;
    }

    @Override // p000X.E8O
    public C1GB AJi(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C18O.A1K(c41681s6, 0, migColorScheme);
        TranslationNuxFragment translationNuxFragment = this.A00;
        AbstractC165607oQ.A1O(c41681s6);
        CHG chg = MigBottomSheetDialogFragment.A00;
        Object objA05 = AbstractC272018e.A05(69321);
        return new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A03, new DSZ(translationNuxFragment, objA05, 7), null, null, null, 0, false, false, false, false);
    }
}
