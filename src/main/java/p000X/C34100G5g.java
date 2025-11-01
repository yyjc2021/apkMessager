package p000X;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.G5g */
/* loaded from: classes7.dex */
public final class C34100G5g {
    public Context A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public LithoView A06;
    public S2B A07;
    public MigColorScheme A08;
    public InterfaceC36401HRb A09;

    /* JADX WARN: Removed duplicated region for block: B:56:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C34100G5g c34100G5g, List list, boolean z) {
        String str;
        String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A06(c34100G5g.A05), 2132031807);
        EFW efw = (EFW) C273418w.A0D(c34100G5g.A04);
        LithoView lithoView = c34100G5g.A06;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            Context contextA0B = AbstractC93734aB.A0B(lithoView);
            MigColorScheme migColorScheme = c34100G5g.A08;
            if (migColorScheme == null) {
                str = "colorScheme";
            } else {
                View.OnClickListener onClickListener = c34100G5g.A01;
                if (onClickListener != null) {
                    AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA0B, onClickListener, migColorScheme, efw);
                    C0DK c0dk = new C0DK(AbstractC93744aC.A06(c34100G5g.A05));
                    c0dk.A02(2132031808);
                    SpannableString spannableStringA0D = AbstractC22359AkK.A0D(c0dk, abstractC30254EFdA0h, "%1$s", AbstractC93744aC.A0k(AbstractC93744aC.A06(c34100G5g.A05), 2132031805));
                    List listA0j = AbstractC12100Xa.A0j(list);
                    S2B s2b = c34100G5g.A07;
                    if (s2b == null) {
                        str = "addUserClickListener";
                    } else {
                        String strA0k2 = AbstractC93744aC.A0k(AbstractC93744aC.A06(c34100G5g.A05), 2132031802);
                        String strA0k3 = AbstractC93744aC.A0k(AbstractC93744aC.A06(c34100G5g.A05), 2132031801);
                        String strA0k4 = AbstractC93744aC.A0k(AbstractC93744aC.A06(c34100G5g.A05), 2132031803);
                        View.OnClickListener onClickListener2 = c34100G5g.A01;
                        if (onClickListener2 != null) {
                            C31738Erd c31738Erd = new C31738Erd();
                            c31738Erd.A08 = z;
                            c31738Erd.A06 = strA0k;
                            c31738Erd.A02 = spannableStringA0D;
                            c31738Erd.A07 = listA0j;
                            c31738Erd.A01 = s2b;
                            c31738Erd.A05 = strA0k2;
                            c31738Erd.A03 = strA0k3;
                            c31738Erd.A04 = strA0k4;
                            c31738Erd.A00 = onClickListener2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            LithoView lithoView2 = c34100G5g.A06;
                            str = "lithoView";
                            if (lithoView2 != null) {
                                C41681s6 c41681s6 = lithoView2.A0A;
                                C31997ExJ c31997ExJ = new C31997ExJ();
                                C31870Eun c31870Eun = new C31870Eun(c31997ExJ, c41681s6, 0, 0);
                                c31870Eun.A03 = new String[]{"colorScheme", "fbUserSession", "migIconResolver", "onUpListener", "viewModel"};
                                BitSet bitSetA1D = AbstractC93734aB.A1D(5);
                                c31870Eun.A02 = bitSetA1D;
                                c31870Eun.A01 = c31997ExJ;
                                c31870Eun.A00 = c41681s6;
                                bitSetA1D.clear();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c31997ExJ.A00 = c34100G5g.A02;
                                bitSetA1D.set(1);
                                c31870Eun.A2E(true);
                                MigColorScheme migColorScheme2 = c34100G5g.A08;
                                if (migColorScheme2 != null) {
                                    C31997ExJ c31997ExJ2 = c31870Eun.A01;
                                    c31997ExJ2.A03 = migColorScheme2;
                                    BitSet bitSet = c31870Eun.A02;
                                    bitSet.set(0);
                                    c31997ExJ2.A02 = c31738Erd;
                                    bitSet.set(4);
                                    InterfaceC36401HRb interfaceC36401HRb = c34100G5g.A09;
                                    if (interfaceC36401HRb == null) {
                                        str = "migOnUpListener";
                                    } else {
                                        c31997ExJ2.A04 = interfaceC36401HRb;
                                        bitSet.set(3);
                                        c31870Eun.A01.A01 = AbstractC165617oR.A0D(c34100G5g.A03);
                                        BitSet bitSet2 = c31870Eun.A02;
                                        bitSet2.set(2);
                                        AbstractC88894Cm.A05(bitSet2, c31870Eun.A03, 5);
                                        c31870Eun.A0D();
                                        C31997ExJ c31997ExJ3 = c31870Eun.A01;
                                        C24750yX.A0C(c31997ExJ3);
                                        LithoView lithoView3 = c34100G5g.A06;
                                        if (lithoView3 != null) {
                                            lithoView3.A11(c31997ExJ3);
                                            return;
                                        }
                                    }
                                }
                            }
                        } else {
                            str = "learnMoreClickListener";
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
