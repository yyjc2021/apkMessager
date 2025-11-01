package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* renamed from: X.6bD */
/* loaded from: classes4.dex */
public final class C136856bD {
    public int A01;
    public int A02;
    public View A04;
    public ViewTreeObserver.OnGlobalLayoutListener A05;
    public PopupWindow A06;
    public RunnableC72733Vz A07;
    public boolean A08;
    public final Context A09;
    public final LayoutInflater A0A;
    public final C1Ae A0B;
    public int A00 = 48;
    public long A03 = 3000;

    public C136856bD(C1Ae c1Ae) {
        this.A0B = c1Ae;
        Context context = (Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026);
        C24750yX.A0G(context, 1);
        LayoutInflater layoutInflater = (LayoutInflater) C28231Dh.A01(context, 131212);
        this.A09 = context;
        this.A0A = layoutInflater;
        this.A01 = C0CS.A00(context, 33.0f);
    }

    public final void A00() {
        View view;
        PopupWindow popupWindow = this.A06;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.A06 = null;
        RunnableC72733Vz runnableC72733Vz = this.A07;
        if (runnableC72733Vz != null) {
            runnableC72733Vz.A00 = null;
        }
        this.A07 = null;
        if (this.A05 == null || (view = this.A04) == null) {
            return;
        }
        view.getViewTreeObserver().removeGlobalOnLayoutListener(this.A05);
        this.A05 = null;
    }
}
