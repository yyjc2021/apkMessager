package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nb8 */
/* loaded from: classes9.dex */
public final class ViewOnAttachStateChangeListenerC48795Nb8 implements View.OnAttachStateChangeListener {
    public Context A00;
    public ViewGroup A01;
    public Fragment A02;
    public C07S A03;
    public C0X0 A04;
    public C273418w A05;
    public C273418w A06;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.Nb8) */
    public static final synchronized void A00(ViewOnAttachStateChangeListenerC48795Nb8 viewOnAttachStateChangeListenerC48795Nb8) {
        ViewGroup viewGroup;
        C0X0 c0x0;
        synchronized (viewOnAttachStateChangeListenerC48795Nb8) {
            if (viewOnAttachStateChangeListenerC48795Nb8.A03 == null && (viewGroup = viewOnAttachStateChangeListenerC48795Nb8.A01) != null) {
                C44886LAe c44886LAe = new C44886LAe(viewGroup.getContext());
                c44886LAe.A00 = viewGroup;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C07S c07s = new C07S(c44886LAe);
                viewOnAttachStateChangeListenerC48795Nb8.A03 = c07s;
                C0X0 c0x02 = c07s.A00.A03;
                viewOnAttachStateChangeListenerC48795Nb8.A04 = c0x02;
                if (c0x02 != null) {
                    c0x02.A04 = (C33601cJ) C273418w.A0D(viewOnAttachStateChangeListenerC48795Nb8.A06);
                }
                C07S c07s2 = viewOnAttachStateChangeListenerC48795Nb8.A03;
                if (c07s2 != null) {
                    c07s2.A01();
                }
                Bundle bundle = new Bundle(1);
                bundle.putBoolean(LSm.__redex_internal_original_name, true);
                LSm lSm = new LSm();
                lSm.setArguments(bundle);
                viewOnAttachStateChangeListenerC48795Nb8.A02 = lSm;
                C07S c07s3 = viewOnAttachStateChangeListenerC48795Nb8.A03;
                if (c07s3 != null) {
                    c07s3.A00.A03.A0j();
                }
                Fragment fragment = viewOnAttachStateChangeListenerC48795Nb8.A02;
                if (fragment != null && (c0x0 = viewOnAttachStateChangeListenerC48795Nb8.A04) != null) {
                    C0A7 c0a7A0F = ECF.A0F(c0x0);
                    c0a7A0F.A0R(fragment, "AuthAppLockFrag");
                    c0a7A0F.A08();
                }
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        A00(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        C07S c07s = this.A03;
        if (c07s == null || this.A01 == null) {
            return;
        }
        c07s.A00.A03.A0m();
        ViewGroup viewGroup = this.A01;
        if (viewGroup == null) {
            C24750yX.A0O("viewGroup");
            throw C0RU.createAndThrow();
        }
        viewGroup.removeOnAttachStateChangeListener(this);
        this.A03 = null;
        this.A04 = null;
        this.A02 = null;
    }
}
