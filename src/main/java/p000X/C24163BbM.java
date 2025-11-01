package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BbM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24163BbM extends C1H4 {
    public MigColorScheme A00;
    public String A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA01 = AbstractC51872Rq.A01(AbstractC51872Rq.A04, new String[0]);
        AbstractC22352AkD.A1L(c51932RwA01);
        c51932RwA01.A01(0.0f);
        C2S1.A00(c479229a, c51932RwA01);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, AbstractC22359AkK.A06());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0X = AbstractC165627oS.A0X(c2h4A0V.A00, AbstractC22362AkN.A0b(AbstractC22362AkN.A0g(C61672qw.A00(C61692qy.A01(null, C0RG.A00, C28u.FLEX_START, 1), C0RG.A0C, 1.0f, 1), C0RG.A0u, true), EnumC49692Gu.A06, C0RG.A0j, 0), EnumC51922Rv.LOCAL, "user_transcription_transition_key");
        C29T c29t = C29T.A0D;
        C29W c29w = C29W.A07;
        String str = this.A01;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A02;
        return AbstractC165617oR.A0J(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.START, AbstractC43861wL.A03, null, c29xA0X, c29w, enumC49722Gy, C29V.A0B, null, c29t, this.A00, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s6, c2h4A0V, c29xA00);
    }
}
