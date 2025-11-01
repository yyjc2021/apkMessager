package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Axg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23129Axg extends ViewModel {
    public LifecycleOwner A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public ThreadKey A08;
    public C26165CVg A09;
    public C70z A0A;
    public C6SQ A0B;
    public String A0C;
    public C0WC A0D;
    public C0WC A0E;

    public final void A00(Context context, EAW eaw, String str, boolean z) {
        Object value;
        BTB btb;
        String strB7x;
        int i;
        C24750yX.A0G(eaw, 1);
        if (z) {
            ((AnonymousClass804) C273418w.A0D(this.A03)).A05(context, this.A01, this.A08, this.A0A, eaw.B7y(), this.A0B.A00.toString(), 69);
        }
        C0WC c0wc = this.A0E;
        do {
            value = c0wc.getValue();
            btb = (BTB) value;
            if (z) {
                strB7x = eaw.B7x(context);
            } else {
                C273418w.A0G(this.A04);
                if (!C18N.A1X(C1CO.A0B(this.A01, 0), 36322976514985595L)) {
                    i = A01() ? 2132020934 : 2132035580;
                    strB7x = eaw.B7x(context);
                }
                strB7x = context.getString(i);
            }
            C24750yX.A0F(strB7x);
        } while (!c0wc.AH4(value, BTB.A00(btb, null, eaw, null, strB7x, null, 30)));
        this.A0D.D60(C25699C4w.A00);
        EAW c28174DOy = (eaw != COD.A04 || str == null) ? eaw : new C28174DOy(str);
        C167637sr c167637sr = (C167637sr) C273418w.A0D(this.A02);
        LifecycleOwner lifecycleOwner = this.A00;
        String str2 = this.A0C;
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A08;
        AbstractC165617oR.A19(this.A04, fbUserSession, 0);
        c167637sr.A01(context, lifecycleOwner, fbUserSession, threadKey, this.A0A, c28174DOy, AbstractC22359AkK.A0v(C1CO.A08(), 36604451487751347L), str2, C22595AoE.A00(this, 11), new C44048Kpk(7, eaw, this), true);
    }

    public final boolean A01() {
        C167597sn c167597sn = (C167597sn) C273418w.A0D(this.A07);
        String str = this.A0C;
        return c167597sn.A03(this.A01, this.A08, this.A0A, str);
    }

    public final boolean A02(Integer num, int i) {
        C0X0 c0x0BjJ;
        AbstractC26043CPm abstractC26043CPm = (AbstractC26043CPm) this.A0D.getValue();
        if (!(abstractC26043CPm instanceof C25697C4u)) {
            return false;
        }
        String str = ((C25697C4u) abstractC26043CPm).A00;
        C26165CVg c26165CVg = this.A09;
        ThreadKey threadKey = this.A08;
        C70z c70z = this.A0A;
        C18O.A1M(threadKey, 2, c70z);
        if (threadKey.A15() || str == null || (c0x0BjJ = c26165CVg.A06.BjJ()) == null) {
            return false;
        }
        ((C26175CWb) C273418w.A0D(c26165CVg.A01)).A00(c0x0BjJ, threadKey, c70z, num, str, i);
        return true;
    }
}
