package p000X;

import com.facebook.orca.R$drawable.C01925;
import com.facebook.presence.api.model.Note;

/* renamed from: X.BbA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24151BbA extends C1H4 {
    public Note A00;
    public boolean A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, AbstractC22355AkG.A0o());
        C45441zC c45441zCA012 = AbstractC120625mK.A01(c479229a, null);
        C2JI.A00(c479229a, new C22687Apn(13, AbstractC120625mK.A01(c479229a, null), this, c45441zCA01, c45441zCA012), AbstractC93744aC.A1a(this.A01));
        Note note = this.A00;
        String str = note != null ? note.A0K : null;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0Y, 0, Double.doubleToRawLongBits(60.0d));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num = C0RG.A0j;
        C29X c29xA0O = AbstractC22359AkK.A0O(c45441zCA01, null, num);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C24070BZr c24070BZrA05 = C22537AnH.A05(c2h4A0V2.A00);
        c24070BZrA05.A2O(C01925.f3753xfa00a5e6);
        c24070BZrA05.A0p(60.0f);
        c24070BZrA05.A0a(60.0f);
        c24070BZrA05.A2P(new C23878BPf(c45441zCA012, 4));
        c24070BZrA05.A2A("music_note_rotating_album");
        c24070BZrA05.A0D();
        AbstractC22358AkJ.A1B(c24070BZrA05.A00, c41681s62, c2h4A0V2, c2h4A0V, c29xA0O);
        C29X c29xA0O2 = AbstractC22359AkK.A0O(c45441zCA01, AbstractC22362AkN.A0H(null, -43.0d, 0), num);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V3);
        c53eA0L.A2P(str != null ? C0C4.A04(str) : null);
        AbstractC22358AkJ.A19(c53eA0L, AbstractC165627oS.A0P(), C53V.A05);
        AbstractC22354AkF.A1F(c53eA0L, "NotesRotatingDiskAnimationComponent");
        c53eA0L.A0p(26.0f);
        c53eA0L.A0a(26.0f);
        AbstractC22356AkH.A1B(c53eA0L, c2h4A0V3);
        AbstractC22355AkG.A1J(c41681s62, c2h4A0V3, c2h4A0V, c29xA0O2);
        return C2H5.A0f(c41681s6, c2h4A0V, c29xA00);
    }
}
