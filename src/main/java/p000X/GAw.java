package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GAw {
    public LithoView A00;
    public InterfaceC82763se A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public final C273418w A04 = AbstractC165607oQ.A0N();

    public final void A00(List list, boolean z) throws Resources.NotFoundException {
        LithoView lithoView = this.A00;
        String str = "headerView";
        if (lithoView != null) {
            FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(lithoView.getContext());
            LithoView lithoView2 = this.A00;
            if (lithoView2 != null) {
                C41681s6 c41681s6 = lithoView2.A0A;
                Ex8 ex8 = new Ex8();
                C31871Euo c31871Euo = new C31871Euo(ex8, c41681s6, 0, 0);
                c31871Euo.A03 = new String[]{"colorScheme", "editTextHandler", "fbUserSession", "isLoading", "onUpListener", "title", "users"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(7);
                c31871Euo.A02 = bitSetA1D;
                c31871Euo.A01 = ex8;
                c31871Euo.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ex8.A00 = fbUserSessionA0G;
                bitSetA1D.set(2);
                c31871Euo.A2E(true);
                MigColorScheme migColorScheme = this.A02;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    c31871Euo.A01.A02 = migColorScheme;
                    c31871Euo.A02.set(0);
                    String string = AbstractC93744aC.A06(this.A04).getString(2132031800);
                    Ex8 ex82 = c31871Euo.A01;
                    ex82.A04 = string;
                    BitSet bitSet = c31871Euo.A02;
                    bitSet.set(5);
                    ex82.A06 = z;
                    bitSet.set(3);
                    ex82.A05 = list;
                    bitSet.set(6);
                    InterfaceC36401HRb interfaceC36401HRb = this.A03;
                    if (interfaceC36401HRb == null) {
                        str = "migOnUpListener";
                    } else {
                        ex82.A03 = interfaceC36401HRb;
                        bitSet.set(4);
                        InterfaceC82763se interfaceC82763se = this.A01;
                        if (interfaceC82763se == null) {
                            str = "editTextHandler";
                        } else {
                            ex82.A01 = interfaceC82763se;
                            bitSet.set(1);
                            AbstractC88894Cm.A05(bitSet, c31871Euo.A03, 7);
                            c31871Euo.A0D();
                            Ex8 ex83 = c31871Euo.A01;
                            C24750yX.A0C(ex83);
                            LithoView lithoView3 = this.A00;
                            if (lithoView3 != null) {
                                lithoView3.A11(ex83);
                                return;
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
