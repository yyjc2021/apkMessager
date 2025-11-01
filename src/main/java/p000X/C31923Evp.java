package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Evp */
/* loaded from: classes7.dex */
public final class C31923Evp extends C1H4 {
    public FbUserSession A00;
    public EnumC174368Cd A01;
    public BTN A02;
    public C34175GAv A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C32029Exp c32029Exp = new C32029Exp();
        C31851EuQ c31851EuQ = new C31851EuQ(c32029Exp, c41681s6A0N, 0, 0);
        c31851EuQ.A03 = new String[]{"animateTransitions", "cameraFacing", "swapCameraEnabled", "videoButtonChecked", "videoToggleEnabled"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c31851EuQ.A02 = bitSetA1D;
        c31851EuQ.A01 = c32029Exp;
        c31851EuQ.A00 = c41681s6A0N;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z = this.A04;
        c32029Exp.A05 = z;
        bitSetA1D.set(3);
        c32029Exp.A04 = z;
        bitSetA1D.set(2);
        BTN btn = this.A02;
        c32029Exp.A01 = btn;
        c32029Exp.A06 = true;
        bitSetA1D.set(4);
        c32029Exp.A03 = true;
        bitSetA1D.set(0);
        c32029Exp.A02 = this.A03;
        c32029Exp.A00 = this.A01;
        bitSetA1D.set(1);
        boolean z2 = btn.A01;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6A0N);
        int i = C01882._name_removed__res_0x7f190029;
        if (z2) {
            i = C01882._name_removed__res_0x7f1900a5;
        }
        c31851EuQ.A1J((int) resourcesA09.getDimension(i));
        c31851EuQ.A0a(40.0f);
        c31851EuQ.A0M();
        AbstractC88894Cm.A04(c31851EuQ.A02, c31851EuQ.A03);
        c31851EuQ.A0D();
        return c31851EuQ.A01;
    }
}
