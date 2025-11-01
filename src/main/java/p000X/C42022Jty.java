package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerResetButton;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.google.common.base.Preconditions;

/* renamed from: X.Jty */
/* loaded from: classes8.dex */
public final class C42022Jty {
    public static final C865641e A0G = C865641e.A03(40.0d, 6.0d);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public View A04;
    public AbstractC89334Eq A05;
    public RecyclerView A06;
    public FbUserSession A07;
    public C0M4 A08;
    public CircularArtPickerResetButton A09;
    public JN7 A0A;
    public JQD A0B;
    public CircularArtPickerView A0C;
    public Integer A0D;
    public boolean A0E;
    public Runnable A0F;

    private float A00() {
        int iA0L = AbstractC36437HSs.A0L(this);
        Context context = this.A0C.getContext();
        Resources resources = context.getResources();
        Window window = context instanceof Activity ? ((Activity) context).getWindow() : null;
        JN7 jn7 = this.A0A;
        if (jn7 == null || jn7.A00.A01 != 2) {
            float x = this.A04.getX() + (r0.getWidth() / 2);
            return (window != null && A06(window) && iA0L == 1) ? x - (C43411vV.A01(resources, window) / 2) : x;
        }
        float y = this.A04.getY() + (r0.getHeight() / 2);
        return (window != null && A06(window) && iA0L == 0) ? y + (C43411vV.A01(resources, window) / 2) : y;
    }

    public static float A01(View view, C42022Jty c42022Jty) {
        float x;
        float f;
        if (view == null || c42022Jty.A04 == null) {
            return 1.0f;
        }
        float fA05 = AbstractC36435HSq.A05(view);
        float fA04 = AbstractC36435HSq.A04(view);
        float fA00 = c42022Jty.A00();
        if (AbstractC36437HSs.A0L(c42022Jty) == 1) {
            x = view.getY();
            f = fA05 / 2.0f;
        } else {
            x = view.getX();
            f = fA04 / 2.0f;
        }
        return AbstractC18590mV.A00(AbstractC165607oQ.A01(fA00, x + f) / ((fA04 + c42022Jty.A02) + c42022Jty.A01), 0.0f, 1.0f);
    }

    public static float A02(View view, C42022Jty c42022Jty) {
        float x;
        float f;
        if (view == null || c42022Jty.A04 == null) {
            return 1.0f;
        }
        float fA05 = AbstractC36435HSq.A05(view);
        float fA04 = AbstractC36435HSq.A04(view);
        float fA00 = c42022Jty.A00();
        if (AbstractC36437HSs.A0L(c42022Jty) == 1) {
            x = view.getY();
            f = fA05 / 2.0f;
        } else {
            x = view.getX();
            f = fA04 / 2.0f;
        }
        return (C0CS.A01(c42022Jty.A0C.getContext(), AbstractC165607oQ.A01(fA00, x + f)) * (-0.001442f)) + 1.0f;
    }

    public static int A03(View view, C42022Jty c42022Jty) {
        float x;
        int width;
        if (AbstractC36437HSs.A0L(c42022Jty) == 1) {
            x = view.getY();
            width = view.getHeight();
        } else {
            x = view.getX();
            width = view.getWidth();
        }
        float f = x + (width / 2);
        JN7 jn7 = c42022Jty.A0A;
        return (int) ((jn7 == null || jn7.A00.A01 != 2) ? (f - c42022Jty.A00()) + c42022Jty.A0C.getX() : f - c42022Jty.A00());
    }

    public static int A04(C42022Jty c42022Jty) {
        float fA00 = c42022Jty.A00();
        int iA0L = AbstractC36437HSs.A0L(c42022Jty);
        int i = -1;
        float f = Float.MAX_VALUE;
        int i2 = 0;
        while (true) {
            RecyclerView recyclerView = c42022Jty.A06;
            if (i2 >= recyclerView.getChildCount()) {
                return i;
            }
            View childAt = recyclerView.getChildAt(i2);
            CircularArtPickerView circularArtPickerView = c42022Jty.A0C;
            if (!(childAt instanceof C39184Ii9)) {
                float fAbs = Math.abs(iA0L == 1 ? (childAt.getY() + (childAt.getHeight() / 2)) - fA00 : ((childAt.getX() + AbstractC36435HSq.A0M(childAt)) - fA00) + circularArtPickerView.getX());
                if (fAbs < f) {
                    i = i2;
                    f = fAbs;
                }
            }
            i2++;
        }
    }

    public static void A05(View view, C42022Jty c42022Jty) {
        float f;
        if (view != null) {
            int iA0L = AbstractC36437HSs.A0L(c42022Jty);
            int iA03 = A03(view, c42022Jty);
            float fA01 = A01(view, c42022Jty);
            if (fA01 < 0.01f || fA01 > 0.99f) {
                fA01 = Math.round(fA01);
            }
            int i = c42022Jty.A01 - 1;
            if (iA03 > 0) {
                if (fA01 < 1.0f) {
                    fA01 *= 2.0f;
                }
                f = iA03 - (i * fA01);
            } else {
                f = iA03 + (i * fA01);
            }
            int i2 = (int) f;
            if (i2 != 0) {
                RecyclerView recyclerView = c42022Jty.A06;
                if (iA0L == 1) {
                    recyclerView.A13(0, i2);
                } else {
                    recyclerView.A13(i2, 0);
                }
            }
            Runnable runnable = c42022Jty.A0F;
            if (runnable != null) {
                c42022Jty.A06.removeCallbacks(runnable);
            }
            RunnableC43012KUm runnableC43012KUm = new RunnableC43012KUm(view, c42022Jty);
            c42022Jty.A0F = runnableC43012KUm;
            c42022Jty.A06.postDelayed(runnableC43012KUm, 100L);
        }
    }

    public static final boolean A06(Window window) {
        return (window.getDecorView().getSystemUiVisibility() & 4) == 0;
    }

    public void A07(int i, boolean z) {
        RecyclerView recyclerView = this.A06;
        C4K7 c4k7 = recyclerView.A0H;
        Preconditions.checkNotNull(c4k7);
        Preconditions.checkElementIndex(i, c4k7.getItemCount());
        C44C c44cA0l = recyclerView.A0l(i);
        if (c44cA0l != null) {
            A05(c44cA0l.A0I, this);
            recyclerView.setVisibility(0);
            return;
        }
        this.A0D = Integer.valueOf(i);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        Preconditions.checkNotNull(abstractC882949k);
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC882949k;
        if (z) {
            linearLayoutManager.A1f(null, recyclerView, i);
        } else {
            linearLayoutManager.CuE(i, 0);
        }
    }
}
