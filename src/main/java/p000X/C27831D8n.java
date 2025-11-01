package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.D8n */
/* loaded from: classes6.dex */
public final class C27831D8n {
    public int A00 = 0;

    public static C25295Btw A00(C124755u4 c124755u4, C41681s6 c41681s6, C89744Gn c89744Gn) {
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(c41681s6.A0C);
        C25295Btw c25295Btw = new C25295Btw();
        BYS bys = new BYS(c25295Btw, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession"};
        bys.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        bys.A02 = bitSetA1D;
        bys.A01 = c25295Btw;
        bys.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25295Btw.A00 = fbUserSessionA0N;
        bitSetA1D.set(0);
        if (c124755u4 != null) {
            c25295Btw.A01 = c124755u4;
        }
        bys.A1l(c89744Gn);
        AbstractC88894Cm.A01(bitSetA1D, strArr);
        bys.A0D();
        return bys.A01;
    }

    public static C25010Bp1 A01(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, C41681s6 c41681s6, MigColorScheme migColorScheme, N3O n3o) {
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(c41681s6.A0C);
        ArrayList arrayList = C25010Bp1.A05;
        C18Q.A0W(fbUserSessionA0N, migColorScheme, n3o);
        C25010Bp1 c25010Bp1 = new C25010Bp1();
        c25010Bp1.A02 = fbUserSessionA0N;
        c25010Bp1.A03 = migColorScheme;
        c25010Bp1.A04 = n3o;
        c25010Bp1.A00 = onClickListener;
        c25010Bp1.A01 = onClickListener2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25010Bp1;
    }

    public C25507Bxj A02(FbUserSession fbUserSession, C124755u4 c124755u4, C124755u4 c124755u42, C41681s6 c41681s6, EB9 eb9, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        if (z6) {
            this.A00++;
        }
        BYT bytA06 = C25507Bxj.A06(c41681s6);
        C25507Bxj c25507Bxj = bytA06.A01;
        c25507Bxj.A01 = fbUserSession;
        BitSet bitSet = bytA06.A02;
        bitSet.set(1);
        c25507Bxj.A04 = eb9;
        bitSet.set(0);
        bytA06.A29(AbstractC10760Rg.A0Z("ArcadeNavBar_", String.valueOf(this.A00)));
        C25507Bxj c25507Bxj2 = bytA06.A01;
        c25507Bxj2.A09 = z;
        BitSet bitSet2 = bytA06.A02;
        bitSet2.set(2);
        c25507Bxj2.A0A = z2;
        bitSet2.set(3);
        c25507Bxj2.A0C = z3;
        bitSet2.set(5);
        c25507Bxj2.A02 = c124755u4;
        c25507Bxj2.A03 = c124755u42;
        c25507Bxj2.A00 = i;
        c25507Bxj2.A0B = z4;
        bitSet2.set(4);
        c25507Bxj2.A08 = z5;
        c25507Bxj2.A07 = z7;
        AbstractC165617oR.A1K(bytA06, bitSet2, bytA06.A03);
        return bytA06.A01;
    }
}
