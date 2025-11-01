package p000X;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.Queue;

/* renamed from: X.Sla, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57336Sla {
    public int A00;
    public int A01;
    public View.OnTouchListener A02;
    public View A03;
    public View A04;
    public ViewTreeObserver.OnGlobalLayoutListener A05;
    public PopupWindow A06;
    public C0NH A07;
    public C58374TCa A08;
    public Integer A09;
    public Runnable A0A;

    public void A00() {
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        C58374TCa c58374TCa = this.A08;
        c58374TCa.A02.post(new RunnableC59675TvB(this, c58374TCa));
        Queue queue = c58374TCa.A00;
        queue.remove(this);
        c58374TCa.A01 = false;
        C57336Sla c57336Sla = (C57336Sla) queue.poll();
        if (c57336Sla != null) {
            c58374TCa.A02.post(new RunnableC59703Tvp(fbUserSessionA06, c57336Sla, c58374TCa));
        }
    }

    public void A01() {
        int i;
        int i2;
        int i3;
        Activity activity = (Activity) AnonymousClass039.A00(this.A04.getContext(), Activity.class);
        if (activity == null || activity.isFinishing()) {
            return;
        }
        Integer num = this.A09;
        int i4 = num == C0RG.A0C ? 112 : 81;
        View viewFindViewById = this.A03;
        if (viewFindViewById == null && (viewFindViewById = activity.findViewById(R.id.content)) == null) {
            viewFindViewById = activity.getWindow().getDecorView();
        }
        PopupWindow popupWindow = this.A06;
        if (popupWindow != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                i = -2;
            } else if (iIntValue != 2) {
                return;
            } else {
                i = -1;
            }
            popupWindow.update(i, -2);
            return;
        }
        this.A04.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        View view = this.A04;
        Integer num2 = this.A09;
        switch (num2.intValue()) {
            case 1:
            case 2:
                i2 = -1;
                break;
            default:
                i2 = -2;
                break;
        }
        PopupWindow popupWindow2 = new PopupWindow(view, i2, -2);
        this.A06 = popupWindow2;
        popupWindow2.setAnimationStyle(this.A00);
        this.A04.setOnTouchListener(this.A02);
        Resources resources = this.A04.getResources();
        switch (num2.intValue()) {
            case 1:
                i3 = C01882._name_removed__res_0x7f190019;
                break;
            case 2:
                i3 = C01882._name_removed__res_0x7f19000b;
                break;
            default:
                i3 = 2132344848;
                break;
        }
        viewFindViewById.post(new RunnableC59720TwG(viewFindViewById, this, i4, resources.getDimensionPixelOffset(i3)));
        this.A04.getViewTreeObserver().addOnGlobalLayoutListener(this.A05);
        A02();
    }

    public void A02() {
        View view = this.A04;
        Runnable runnable = this.A0A;
        view.removeCallbacks(runnable);
        this.A04.postDelayed(runnable, this.A01);
    }

    public void A03() {
        C57336Sla c57336Sla;
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        C58374TCa c58374TCa = this.A08;
        c58374TCa.A00.offer(this);
        if (c58374TCa.A01 || (c57336Sla = (C57336Sla) c58374TCa.A00.poll()) == null) {
            return;
        }
        c58374TCa.A02.post(new RunnableC59703Tvp(fbUserSessionA06, c57336Sla, c58374TCa));
    }
}
