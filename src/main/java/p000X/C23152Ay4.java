package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;

/* renamed from: X.Ay4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23152Ay4 extends ViewModel {
    public Application A00;
    public C2ON A01;
    public AnonymousClass473 A02;
    public C41803Jns A03;
    public CKS A04;
    public Boolean A05;
    public WeakReference A06;
    public C0WC A07;
    public C0WF A08;
    public C0WF A09;
    public C0WF A0A;
    public boolean A0B;

    @NeverInline
    public static final void A00(C23152Ay4 c23152Ay4) {
        C0WC c0wc = c23152Ay4.A07;
        c23152Ay4.A04 = (CKS) c0wc.getValue();
        AbstractC22356AkH.A1U(c0wc, CKS.A02);
    }

    public static final void A01(C23152Ay4 c23152Ay4) {
        if (c23152Ay4.A0B) {
            A02(c23152Ay4);
        } else {
            AbstractC42681u7.A02(null, null, new C43329KdW(c23152Ay4, null, 45), ViewModelKt.getViewModelScope(c23152Ay4), 3);
        }
    }

    public static final void A02(C23152Ay4 c23152Ay4) {
        C24750yX.A0G(c23152Ay4.A02, 0);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C272118f.A01(67782);
        if (!C18N.A1X(C1CO.A0B(fbUserSessionA02, 0), 2342166973567030309L) && !C18N.A1X(C1CO.A03(), 2378184960153624574L)) {
            A00(c23152Ay4);
            return;
        }
        InterfaceC09350Kg interfaceC09350KgA0z = AbstractC22355AkG.A0z(c23152Ay4.A07, CKS.A0A);
        AbstractC42681u7.A02(null, null, new C43329KdW(c23152Ay4, interfaceC09350KgA0z, 46), ViewModelKt.getViewModelScope(c23152Ay4), 3);
    }
}
