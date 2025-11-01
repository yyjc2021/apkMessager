package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01903;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bo0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24947Bo0 extends C1H4 {
    public FbUserSession A00;
    public CL0 A01;
    public Function1 A02;
    public boolean A03;

    private final IRE A05(CL0 cl0, boolean z) {
        SY2 sy2;
        int iOrdinal = cl0.ordinal();
        if (iOrdinal == 0) {
            sy2 = SY2.AI8;
        } else if (iOrdinal == 1) {
            sy2 = SY2.ACN;
        } else if (iOrdinal == 2) {
            sy2 = SY2.ACK;
        } else {
            if (iOrdinal != 3) {
                throw C18N.A16();
            }
            sy2 = SY2.ACM;
        }
        return new IRE(sy2, EnumC40079Izt.SIZE_24, CL0.A02 == cl0 ? EnumC40081Izv.OUTLINE : EnumC40081Izv.FILLED, z ? EnumC41571rt.A1L : EnumC41571rt.A1K, null);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        boolean z = this.A03;
        int i2 = C01903.music_picker_sticker_style_swatch_background;
        if (z) {
            i2 = C01903.music_picker_sticker_style_swatch_selected_background;
        }
        Drawable drawableA07 = AbstractC480029j.A07(c479229a, i2);
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165647oU.A0P(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, drawableA07, 2)), num, zA1b ? 1 : 0, AbstractC165627oS.A0D());
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.NO_WRAP;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BZT bztA05 = C25405Bw5.A05(c2h4A0V.A00);
        CL0 cl0 = this.A01;
        bztA05.A2R(A05(cl0, zA1b));
        bztA05.A2S(A05(cl0, true));
        int iOrdinal = cl0.ordinal();
        if (iOrdinal == zA1b) {
            i = 2132028883;
        } else if (iOrdinal == 1) {
            i = 2132028945;
        } else if (iOrdinal == 2) {
            i = 2132028937;
        } else {
            if (iOrdinal != 3) {
                throw C18N.A16();
            }
            i = 2132028940;
        }
        AbstractC22353AkE.A1H(bztA05, c2h4A0V, i);
        bztA05.A00.A02 = z;
        bztA05.A2E(true);
        AbstractC165617oR.A1L(bztA05, new C29959E3a(this, 9));
        c2h4A0V.A00(bztA05.A2N());
        return C2H5.A0g(c41681s6, c2h4A0V, c29xA0P, null, null, c28u, enumC49622Gn, enumC25949CKv, zA1b);
    }
}
