package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BbC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24153BbC extends C1H4 {
    public MigColorScheme A00;
    public Function0 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A00;
        int iBHB = migColorScheme.BHB();
        long jA05 = AbstractC22356AkH.A05();
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A1G, C29976E3r.A01(this, 2), 2);
        long jA0H = AbstractC165627oS.A0H();
        C41681s6 c41681s6 = c479229a.A06;
        C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s6, false);
        AbstractC22361AkM.A1L(c479229a, c6g4A0O, -1, jA05);
        AbstractC22360AkL.A1H(c479229a, c6g4A0O, jA0H);
        c6g4A0O.A2X(iBHB);
        c6g4A0O.A2R();
        c6g4A0O.A2Q();
        AbstractC22361AkM.A1N(c6g4A0O, false);
        C24070BZr c24070BZrA05 = C22537AnH.A05(c41681s6);
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z, C01903.mood_note_awareness_nux);
        c24070BZrA05.A2O(AbstractC22362AkN.A03(c33291beA0Z, migColorScheme, C01903.mood_note_awareness_nux_dark));
        AbstractC22356AkH.A1E(c24070BZrA05);
        C24070BZr.A07(c24070BZrA05, 7);
        c24070BZrA05.A2A("EMOJI_MOOD_NOTE_BUTTON_TEST_KEY");
        return AbstractC22359AkK.A0Q(C24070BZr.A06(c24070BZrA05), c29xA0V, c6g4A0O);
    }
}
