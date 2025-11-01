package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Evx */
/* loaded from: classes7.dex */
public final class C31931Evx extends C1H4 {
    public int A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public String A04;
    public boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:43:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        int i;
        String strA08;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        AbstractC272018e.A05(82044);
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC22362AkN.A0Q(AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A06, 0, C18O.A05(EnumC45451zD.A03)), 0, C18O.A05(EnumC45451zD.A04)), r7.A00(), 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c2h4A00.A00);
        c22824AsIA05.A2R(this.A03);
        c22824AsIA05.A2L("");
        boolean z2 = this.A05;
        c22824AsIA05.A2M(z2);
        int i2 = this.A00;
        Drawable drawableA09 = (i2 == 1 || (i2 == 2 && z2)) ? c45761zkA0K.A09(EnumC34131dQ.A0J) : null;
        C22825AsJ c22825AsJ = c22824AsIA05.A01;
        c22825AsJ.A02 = drawableA09;
        String str = this.A04;
        if (str != null) {
            z = str.length() == 0;
        }
        boolean z3 = !z;
        if (i2 != 0) {
            if (i2 == 1) {
                if (z3) {
                    if (str == null) {
                        str = "";
                    }
                    strA08 = AbstractC480029j.A09(c2h4A00, str, 2132024814);
                }
                i = 2132024812;
            } else if (i2 != 2) {
                i = 2132024812;
            } else {
                if (!z2) {
                    i = 2132024822;
                }
                if (z3) {
                }
                i = 2132024812;
            }
            c22824AsIA05.A2T(strA08);
            c22824AsIA05.A2A("lobby_primary_action_button");
            c22825AsJ.A03 = this.A01;
            return AbstractC165607oQ.A0Y(c22824AsIA05.A2N(), c41681s6, c2h4A00, c29xA0Q);
        }
        i = 2132024823;
        strA08 = AbstractC480029j.A08(c2h4A00, i);
        c22824AsIA05.A2T(strA08);
        c22824AsIA05.A2A("lobby_primary_action_button");
        c22825AsJ.A03 = this.A01;
        return AbstractC165607oQ.A0Y(c22824AsIA05.A2N(), c41681s6, c2h4A00, c29xA0Q);
    }
}
