package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.messengerprefs.advancedcrypto.activesessions.ActiveSessionsDetailMenuFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CHJ extends AbstractC40277J7w {

    /* renamed from: $t */
    public final int f1140$t;
    public final Object A00;
    public final Object A01;

    public CHJ(Object obj, Object obj2, int i) {
        this.f1140$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC40277J7w
    public void A01(View view, float f) {
        if (this.f1140$t != 0) {
            C24750yX.A0G(view, 0);
            AbstractC186008pI.A00(view);
            return;
        }
        C24750yX.A0G(view, 0);
        if (view instanceof ViewGroup) {
            View childAt = ((ViewGroup) view).getChildAt(0);
            C24750yX.A0C(childAt);
            if (childAt instanceof LithoView) {
                LithoView lithoView = (LithoView) childAt;
                C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
                C25323Bul c25323Bul = new C25323Bul();
                BY7 by7 = new BY7(c25323Bul, c41681s6A0O, 0, 0);
                by7.A03 = new String[]{"colorScheme", "content", "fbUserSession"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                by7.A02 = bitSetA1D;
                by7.A01 = c25323Bul;
                by7.A00 = c41681s6A0O;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25323Bul.A00 = (FbUserSession) this.A00;
                bitSetA1D.set(2);
                ActiveSessionsDetailMenuFragment activeSessionsDetailMenuFragment = (ActiveSessionsDetailMenuFragment) this.A01;
                C25159BrQ c25159BrQA1e = activeSessionsDetailMenuFragment.A1e();
                by7.A01.A01 = c25159BrQA1e.makeShallowCopy();
                by7.A02.set(1);
                MigColorScheme migColorSchemeA1U = activeSessionsDetailMenuFragment.A1U();
                C25323Bul c25323Bul2 = by7.A01;
                c25323Bul2.A03 = migColorSchemeA1U;
                BitSet bitSet = by7.A02;
                bitSet.set(0);
                c25323Bul2.A02 = new C28245DRr(activeSessionsDetailMenuFragment);
                c25323Bul2.A04 = true;
                AbstractC88894Cm.A03(bitSet, by7.A03);
                by7.A0D();
                lithoView.A10(by7.A01);
            }
        }
    }

    @Override // p000X.AbstractC40277J7w
    public void A02(View view, int i) {
        int i2;
        C206589qy c206589qy;
        switch (this.f1140$t) {
            case 0:
                return;
            case 1:
                i2 = 0;
                C24750yX.A0G(view, 0);
                if (i != 4) {
                    if (i == 5) {
                        DHY dhy = (DHY) this.A01;
                        CallerContext callerContext = DHY.A0e;
                        C26991Cmt c26991Cmt = dhy.A0K;
                        if (c26991Cmt != null) {
                            c26991Cmt.A00.A10();
                            return;
                        }
                        return;
                    }
                    return;
                }
                break;
            default:
                i2 = 0;
                C24750yX.A0G(view, 0);
                if (i != 4) {
                    if (i != 5 || (c206589qy = ((A2C) this.A01).A0B) == null) {
                        return;
                    }
                    c206589qy.A00.A1S();
                    return;
                }
                break;
        }
        view.requestFocus();
        ((InputMethodManager) this.A00).hideSoftInputFromWindow(view.getWindowToken(), i2);
    }
}
