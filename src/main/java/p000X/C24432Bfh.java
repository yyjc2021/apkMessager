package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bfh */
/* loaded from: classes6.dex */
public final class C24432Bfh extends C1H4 {
    public C29V A00;
    public MigColorScheme A01;
    public String A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29488DtR.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29487DtQ.A00);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, new C22443Alj(this, 37));
        String str = this.A02;
        C2JI.A00(c479229a, new C22687Apn(8, c1075453gA002, this, c1075453gA00, c2jgA00), new Object[]{str});
        C29Y c29y = C29X.A02;
        C29X c29xA0O = AbstractC22359AkK.A0O((C45441zC) c2jgA00.A00(), AbstractC22362AkN.A0T(null, AbstractC165607oQ.A0t(C0RG.A00, C28u.CENTER, 1), 1), C0RG.A03);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A05, 0, AbstractC165627oS.A0H());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A01;
        C29T c29t = C29T.A0A;
        C29V c29v = this.A00;
        C29W c29w = C29W.A02;
        c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA00, c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        if (this.A03) {
            c2h4A0V.A00(new C78973ll(migColorScheme.B7L(), 8.0f, 14.0f));
        }
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0O);
    }
}
