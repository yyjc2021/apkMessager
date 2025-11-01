package p000X;

import java.util.Set;

/* renamed from: X.MWv */
/* loaded from: classes9.dex */
public final class C46931MWv {
    public CYC A00;
    public Set A01;

    public C46107LqW A00(String str) {
        C24750yX.A0G(str, 0);
        C46107LqW c46107LqWA00 = this.A00.A00(str);
        boolean z = c46107LqWA00.A02;
        if (!z) {
            return AbstractC44811L6q.A0H(c46107LqWA00, C0Es.A00, z);
        }
        Set set = this.A01;
        AnonymousClass395 anonymousClass395 = ((BRY) c46107LqWA00.A00).A01;
        C24750yX.A0K(anonymousClass395, "null cannot be cast to non-null type com.facebook.odinusecases.languageidentifier.OdinLIDLanguageCode");
        return set.contains(anonymousClass395) ? AbstractC44811L6q.A0I(C0Es.A00, null) : AbstractC44810L6p.A0P(C0Es.A00, AbstractC10760Rg.A0k("Language ", anonymousClass395.code, AnonymousClass000.A00(84)), false);
    }
}
