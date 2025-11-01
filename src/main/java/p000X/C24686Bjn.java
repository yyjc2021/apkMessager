package p000X;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Bjn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24686Bjn extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public EDS A02;
    public UBW A03;
    public MigColorScheme A04;
    public List A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        String strA14;
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C26969CmX c26969CmX = (C26969CmX) AbstractC272018e.A05(82097);
        C27523Cwf c27523Cwf = (C27523Cwf) AbstractC272018e.A05(82412);
        C31951Xi c31951Xi = (C31951Xi) C272118f.A01(83206);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A04;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        String strA08 = AbstractC480029j.A08(c479229a, 2132017919);
        long jAxM = C31951Xi.A00(c31951Xi).AxM(C31951Xi.A01(c31951Xi).A04, 0L);
        String strA00 = (c31951Xi.A07() || jAxM == 0) ? "" : c27523Cwf.A00(AbstractC480329m.A00(c479229a), jAxM);
        UBW ubw = this.A03;
        C24750yX.A0G(ubw, 0);
        boolean z = this.A06;
        DBB.A06(dbbA00, ubw, strA00, strA08, z);
        int i2 = D9Y.A00;
        int i3 = D9Y.A01;
        LightColorScheme.A00();
        Context contextA00 = AbstractC480329m.A00(c479229a);
        View.OnClickListener onClickListener = this.A00;
        C18O.A1L(migColorScheme, 1, onClickListener);
        C0M4 c0m4 = c26969CmX.A00.A00;
        if (C18N.A1X(C1CO.A09(c0m4), 36324591416727266L)) {
            i = 2132026101;
            StringBuilder sb = new StringBuilder(AbstractC165627oS.A14(contextA00, contextA00.getString(2132026101), 2132017923));
            sb.append('\n');
            sb.append('\n');
            sb.append(AbstractC165627oS.A14(contextA00, contextA00.getString(2132026101), 2132017924));
            strA14 = C24750yX.A03(sb);
        } else {
            int i4 = z ? 2132017921 : 2132017920;
            i = 2132026101;
            strA14 = AbstractC165627oS.A14(contextA00, contextA00.getString(2132026101), i4);
        }
        EFW efwA0p = AbstractC165627oS.A0p();
        String strA0t = C18N.A0t(contextA00, 2132024630);
        SpannableString spannableStringA0D = AbstractC22359AkK.A0D(AbstractC22361AkM.A0D(contextA00, strA14), AbstractC22356AkH.A0c(contextA00, onClickListener, migColorScheme, efwA0p, strA0t), "[[learn-more]]", strA0t);
        C24750yX.A0G(spannableStringA0D, 0);
        AnonymousClass578 anonymousClass578A01 = D9Y.A01(migColorScheme, spannableStringA0D, i3, i2, i3);
        ImmutableList.Builder builder = dbbA00.A03;
        builder.add((Object) anonymousClass578A01);
        LightColorScheme.A00();
        Context contextA002 = AbstractC480329m.A00(c479229a);
        c0m4.get();
        String strA142 = C1CO.A0C(36324591416727266L) ? "" : AbstractC165627oS.A14(contextA002, contextA002.getString(i), 2132017922);
        EFW efwA0p2 = AbstractC165627oS.A0p();
        String strA0t2 = C18N.A0t(contextA002, 2132024630);
        SpannableString spannableStringA0D2 = AbstractC22359AkK.A0D(AbstractC22361AkM.A0D(contextA002, strA142), AbstractC22356AkH.A0c(contextA002, onClickListener, migColorScheme, efwA0p2, strA0t2), "[[learn-more]]", strA0t2);
        C24750yX.A0G(spannableStringA0D2, 0);
        builder.add((Object) D9Y.A01(migColorScheme, spannableStringA0D2, i3, i2, i3));
        return dbbA00.A0A();
    }
}
