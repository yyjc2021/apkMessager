package p000X;

import android.os.Build;
import android.view.View;
import java.util.List;

/* renamed from: X.Hq6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC37413Hq6 extends C0VN implements Runnable, InterfaceC11400Ue, View.OnAttachStateChangeListener {
    public static final String __redex_internal_original_name = "InsetsListener";
    public C41641Jkx A00;
    public C0A1 A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.C0VN
    public C0A1 A01(C0A1 c0a1, List list) {
        C41641Jkx c41641Jkx = this.A00;
        C41641Jkx.A00(c41641Jkx, c0a1);
        return c41641Jkx.A0M ? C0A1.A01 : c0a1;
    }

    @Override // p000X.C0VN
    public void A02(C0VM c0vm, C0VV c0vv) {
        this.A02 = false;
    }

    @Override // p000X.C0VN
    public void A03(C0VV c0vv) {
        this.A02 = false;
        this.A03 = false;
        C0A1 c0a1 = this.A01;
        if (c0vv.A00.A08() > 0 && c0a1 != null) {
            C41641Jkx c41641Jkx = this.A00;
            AbstractC41000JaX.A01(c41641Jkx.A0C, AbstractC36435HSq.A0o(c0a1, 8));
            AbstractC41000JaX.A01(c41641Jkx.A0D, AbstractC36435HSq.A0o(c0a1, 8));
            C41641Jkx.A00(c41641Jkx, c0a1);
        }
        this.A01 = null;
    }

    @Override // p000X.C0VN
    public void A04(C0VV c0vv) {
        this.A02 = true;
        this.A03 = true;
    }

    @Override // p000X.InterfaceC11400Ue
    public C0A1 BpV(View view, C0A1 c0a1) {
        this.A01 = c0a1;
        C41641Jkx c41641Jkx = this.A00;
        AbstractC41000JaX.A01(c41641Jkx.A0D, AbstractC36435HSq.A0o(c0a1, 8));
        if (this.A02) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.A03) {
            AbstractC41000JaX.A01(c41641Jkx.A0C, AbstractC36435HSq.A0o(c0a1, 8));
            C41641Jkx.A00(c41641Jkx, c0a1);
        }
        return c41641Jkx.A0M ? C0A1.A01 : c0a1;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.A02) {
            this.A02 = false;
            this.A03 = false;
            C0A1 c0a1 = this.A01;
            if (c0a1 != null) {
                C41641Jkx c41641Jkx = this.A00;
                AbstractC41000JaX.A01(c41641Jkx.A0C, AbstractC36435HSq.A0o(c0a1, 8));
                C41641Jkx.A00(c41641Jkx, c0a1);
                this.A01 = null;
            }
        }
    }
}
