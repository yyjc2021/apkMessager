package p000X;

import android.content.res.Resources;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BnZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24920BnZ extends C1H4 {
    public final float A00;
    public final Float A01;
    public final String A02;

    public C24920BnZ(String str, Float f) {
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A01 = f;
        this.A00 = 1.0f;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "notes_music_icon_key");
        c51932RwA00.A06(C2IU.A07, C2IU.A08, C2IU.A03);
        AbstractC22358AkJ.A14(new C43511vg(), c479229a, c51932RwA00, 350);
        Float f = this.A01;
        if (f == null) {
            int iA02 = AbstractC165617oR.A02(c479229a, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190043));
            C53E c53eA06 = C53C.A06(c479229a.A06);
            c53eA06.A2C("notes_music_icon_key");
            c53eA06.A1n(enumC51922Rv);
            c53eA06.A2T("MusicNotesMusicIconComponent");
            c53eA06.A0k(this.A00);
            c53eA06.A1J(iA02);
            c53eA06.A19(iA02);
            AbstractC22354AkF.A1E(c53eA06, this.A02);
            AbstractC22358AkJ.A19(c53eA06, AbstractC165627oS.A0P(), C53U.A01(32.0f, 32.0f, 32.0f, 32.0f));
            return AbstractC165617oR.A0E(c53eA06);
        }
        Resources system = Resources.getSystem();
        C24750yX.A0C(system);
        float fA04 = AbstractC81593qX.A04(system, 8.0f);
        C29Y c29y = C29X.A02;
        C29X c29xA0S = AbstractC165637oT.A0S(AbstractC165647oU.A0P(null, C0RG.A00, 0, AbstractC22352AkD.A04(f.floatValue())), C0RG.A0Y, C2GD.ABSOLUTE);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
        c53eA0L.A2C("notes_music_icon_key");
        c53eA0L.A1n(enumC51922Rv);
        c53eA0L.A2T("MusicNotesMusicIconComponent");
        c53eA0L.A0k(this.A00);
        AbstractC22354AkF.A1E(c53eA0L, this.A02);
        AbstractC22358AkJ.A19(c53eA0L, AbstractC165627oS.A0P(), C53U.A00(fA04));
        AbstractC22356AkH.A1B(c53eA0L, c2h4A0V);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0S);
    }
}
