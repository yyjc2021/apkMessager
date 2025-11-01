package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.memories.nux.MemoriesTemplatesMessagesNuxFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.List;

/* loaded from: classes6.dex */
public final class DH2 implements InterfaceC12370Yv {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ B4S A01;
    public final /* synthetic */ List A02;

    public DH2(Context context, B4S b4s, List list) {
        this.A02 = list;
        this.A01 = b4s;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ4(int i) {
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ5(int i, float f, int i2) {
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ6(int i) {
        boolean z;
        List list = this.A02;
        EnumC198219Yb enumC198219Yb = (EnumC198219Yb) list.get(i);
        if (enumC198219Yb == EnumC198219Yb.A02) {
            CHG chg = MigBottomSheetDialogFragment.A00;
            B4S b4s = this.A01;
            C0X0 c0x0A0C = AbstractC22355AkG.A0C(b4s);
            FbUserSession fbUserSession = b4s.A01;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            if (CG6.A02) {
                z = true;
                CG6.A02 = z;
            } else {
                C0M4 c0m4 = ((C27142CpZ) AbstractC272018e.A05(82882)).A00.A00;
                D8K d8k = (D8K) c0m4.get();
                String str = ((FbUserSessionImpl) fbUserSession).A00;
                C28061Ce c28061Ce = D8K.A06;
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(d8k.A00);
                C28081Cg c28081Cg = C28061Ce.A01;
                C28061Ce c28061Ce2 = D8K.A05;
                if (fbSharedPreferencesA0B.Atr(c28081Cg.A03(c28061Ce2, str), 0) < C18N.A08(C1CO.A08(), 36604000517495841L)) {
                    D8K d8k2 = (D8K) c0m4.get();
                    C18O.A1H(C273418w.A0B(d8k2.A00).edit(), c28081Cg.A03(c28061Ce2, str), C273418w.A0B(d8k2.A00).Atr(c28081Cg.A03(c28061Ce2, str), 0));
                    new MemoriesTemplatesMessagesNuxFragment().A0x(c0x0A0C, "MemoriesTemplatesMessagesNuxFragment");
                    z = true;
                    CG6.A02 = z;
                } else {
                    z = false;
                    CG6.A02 = z;
                }
            }
        }
        B4S.A02(this.A00, enumC198219Yb, this.A01, list);
    }
}
