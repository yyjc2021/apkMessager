package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* renamed from: X.DWm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28367DWm implements EB6, InterfaceC55863RrH {
    public int A00;
    public Integer A01;
    public Integer A02;
    public WeakReference A03;
    public boolean A04;
    public int A05;
    public int A06;
    public int A07;
    public Integer A08;
    public WeakReference A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final ViewTreeObserver.OnGlobalLayoutListener A0D;

    public C28367DWm() {
        Integer num = C0RG.A01;
        this.A08 = num;
        this.A02 = num;
        this.A01 = num;
        this.A0D = new ViewTreeObserverOnGlobalLayoutListenerC27930DFd(this, 0);
    }

    private final void A00(int i) {
        View view;
        WeakReference weakReference = this.A09;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C24750yX.A0K(layoutParams, AbstractC93724aA.A00(0));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = i;
        this.A05 = i;
        view.setLayoutParams(marginLayoutParams);
    }

    private final void A01(boolean z, boolean z2) {
        this.A08 = z ? C0RG.A0C : C0RG.A0N;
        this.A04 = z2;
        if (z2) {
            return;
        }
        Integer num = this.A02;
        Integer num2 = C0RG.A00;
        if (num == num2 || this.A01 == num2) {
            return;
        }
        this.A0C = false;
        this.A0B = false;
    }

    @Override // p000X.EB6
    public void C26(int i) {
        this.A06 = i;
        if (this.A0C) {
            A00(i);
        }
    }

    @Override // p000X.EB6
    public void C5r(boolean z, int i) {
        this.A01 = z ? C0RG.A00 : C0RG.A01;
        int i2 = this.A05;
        int iMax = Math.max(i2 - i, 0);
        if (this.A0B || (iMax = this.A07) > Math.max(0, i2)) {
            A00(iMax);
        }
        this.A0B = false;
    }

    @Override // p000X.EB6
    public void C5s(boolean z, int i) {
        this.A02 = z ? C0RG.A00 : C0RG.A01;
        if (this.A0C) {
            A00(i);
        }
        int i2 = this.A06;
        if (i2 > Math.max(0, this.A05)) {
            A00(i2);
        }
        this.A0C = false;
    }

    @Override // p000X.InterfaceC55863RrH
    public void CB0(int i) {
        this.A07 = i;
        if (this.A04) {
            return;
        }
        Integer num = this.A02;
        Integer num2 = C0RG.A00;
        if (num == num2 || this.A01 == num2) {
            return;
        }
        A00(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    @Override // p000X.InterfaceC55863RrH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CB8(boolean z, int i) {
        boolean z2;
        int i2;
        this.A08 = z ? C0RG.A00 : C0RG.A01;
        if (!this.A04) {
            Integer num = this.A02;
            Integer num2 = C0RG.A00;
            if (num != num2) {
                z2 = this.A01 != num2;
            }
        }
        if (z2) {
            if (!z) {
                i = 0;
            }
            A00(i);
        }
        if (z && (i2 = this.A07) > Math.max(0, this.A05)) {
            A00(i2);
        }
        this.A0A = false;
    }

    @Override // p000X.EB6
    public void CLk(boolean z) {
        this.A01 = z ? C0RG.A0C : C0RG.A0N;
        Integer num = this.A02;
        Integer num2 = C0RG.A00;
        boolean z2 = (!z || C18O.A1W(num, num2) || C18O.A1W(this.A08, num2)) ? false : true;
        this.A0B = z2;
        if (z2) {
            this.A0C = false;
        }
    }

    @Override // p000X.EB6
    public void CLn(boolean z) {
        this.A02 = z ? C0RG.A0C : C0RG.A0N;
        Integer num = this.A01;
        Integer num2 = C0RG.A00;
        boolean z2 = true;
        boolean zA1W = C18O.A1W(num, num2);
        Integer num3 = this.A08;
        boolean zA1W2 = C18O.A1W(num3, num2);
        if ((!z || zA1W || zA1W2) && num3 != C0RG.A01) {
            z2 = false;
        }
        this.A0C = z2;
        if (z2) {
            this.A0B = false;
        }
    }

    @Override // p000X.InterfaceC55863RrH
    public void CLr(boolean z) {
        if (this.A0A) {
            return;
        }
        A01(z, false);
    }

    @Override // p000X.EB6
    public void CLs(boolean z, boolean z2) {
        A01(z, z2);
        this.A0A = true;
    }

    @Override // p000X.EB6
    public void Cxa(View view) {
        if (view != null) {
            this.A03 = AbstractC93734aB.A1C(view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.A0D);
        }
    }

    @Override // p000X.EB6
    public void D4B(View view, boolean z) {
        this.A09 = AbstractC93734aB.A1C(view);
        C6HL.A02(this);
        C6HL.A01(view, z);
    }

    @Override // p000X.EB6
    public boolean D8U() {
        return this.A02 == C0RG.A01;
    }

    @Override // p000X.EB6
    public void destroy() {
        View view;
        ViewTreeObserver viewTreeObserver;
        C6HL.A03(this);
        Integer num = C0RG.A01;
        this.A08 = num;
        this.A02 = num;
        this.A01 = num;
        this.A0C = false;
        this.A0B = false;
        WeakReference weakReference = this.A03;
        if (weakReference != null && (view = (View) weakReference.get()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.A0D);
        }
        this.A09 = null;
        this.A03 = null;
        this.A0A = false;
        this.A00 = 0;
        this.A05 = 0;
        this.A07 = 0;
        this.A06 = 0;
    }
}
