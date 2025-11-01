package p000X;

import android.R;
import android.text.SpannableString;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.9LS */
/* loaded from: classes5.dex */
public final class C9LS extends C1H4 {
    public int A00;
    public List A01;
    public Function0 A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A03;
        Boolean boolValueOf = Boolean.valueOf(z);
        Object objA00 = C2J4.A00(c479229a, new C29675DwU(this, 0), new Object[]{boolValueOf, Boolean.valueOf(this.A04)});
        SpannableString spannableString = (SpannableString) C2J4.A00(c479229a, new C187348rc(2, c479229a, objA00, this), AnonymousClass001.A1a(objA00, this.A00));
        C2S1.A01(c479229a, C21826Ab1.A00, new Object[]{boolValueOf});
        C41681s6 c41681s6 = c479229a.A06;
        int iCsH = AbstractC204029mN.A00(c41681s6).CsH(C0RG.A0N);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num = C0RG.A1G;
        C29Y c29y = C29X.A02;
        c2h4A0V.A00(new C9NZ(C61692qy.A01(C61692qy.A01(C61692qy.A01(C61682qx.A00(null, C0RG.A08, 0, C8t6.A02(C0RG.A0Y)), C0RG.A01, "android.widget.Button", 0), C0RG.A00, AbstractC480029j.A06(c2h4A0V, R.attr.selectableItemBackground), 2), num, new C22611AoV(this, 21), 2), C29W.A08, spannableString, num, C0RG.A0c, Integer.MAX_VALUE, true));
        if (z) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            EnumC51922Rv enumC51922Rv = EnumC51922Rv.LOCAL;
            C29X c29xA0X = AbstractC165627oS.A0X(c41681s62, null, enumC51922Rv, "trans_key_collapsible_top");
            C9K6 c9k6 = new C9K6();
            c9k6.A00 = iCsH;
            c9k6.A01 = c29xA0X;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c9k6);
            Iterator it = this.A01.iterator();
            while (it.hasNext()) {
                c2h4A0V.A00((C1GB) it.next());
            }
            C29X c29xA0X2 = AbstractC165627oS.A0X(c41681s62, null, enumC51922Rv, "trans_key_collapsible_bottom");
            C9K6 c9k62 = new C9K6();
            c9k62.A00 = iCsH;
            c9k62.A01 = c29xA0X2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c9k62);
        }
        return C2H5.A01(c41681s6, c2h4A0V);
    }
}
