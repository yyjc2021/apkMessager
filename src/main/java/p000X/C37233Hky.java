package p000X;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* renamed from: X.Hky, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37233Hky extends View {
    public final /* synthetic */ C37246Hlg A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37233Hky(Context context, C37246Hlg c37246Hlg) {
        super(context);
        this.A00 = c37246Hlg;
        setWillNotDraw(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void offsetTopAndBottom(int i) {
        int iA0N;
        C42035JuG c42035JuG;
        View viewA17;
        int iMax = i;
        C37246Hlg c37246Hlg = this.A00;
        int iA1t = c37246Hlg.A05.A1t();
        if (c37246Hlg.A06.A0H != null && iA1t == r0.getItemCount() - 1 && (viewA17 = c37246Hlg.A05.A17(iA1t)) != null) {
            iMax = Math.max(-((c37246Hlg.A06.getTop() + viewA17.getBottom()) - c37246Hlg.getHeight()), i);
        }
        super.offsetTopAndBottom(iMax);
        c37246Hlg.invalidate();
        if (iMax <= 0) {
            iA0N = AbstractC36435HSq.A0N(c37246Hlg.A06, AbstractC36435HSq.A0E(c37246Hlg.A06.getTop(), iMax, 0));
            iMax -= iA0N;
        } else {
            if (c37246Hlg.A05.A1r() != 0) {
                iA0N = 0;
                c37246Hlg.A06.scrollBy(0, -iMax);
                if (iA0N != 0) {
                    c37246Hlg.A06.offsetTopAndBottom(iA0N);
                }
                if (iMax == 0 && iA0N == 0) {
                    if (i < 0) {
                        int iA1s = c37246Hlg.A05.A1s();
                        if (c37246Hlg.A06.A0H != null && iA1s == r0.getItemCount() - 1 && c37246Hlg.A05.A17(iA1s) != null && c37246Hlg.A05.A17(iA1s).getBottom() == c37246Hlg.getBottom()) {
                            c37246Hlg.A06.scrollBy(0, C0CS.A00(getContext(), 1000.0f));
                        }
                    }
                    c42035JuG = c37246Hlg.A0B;
                    if (c42035JuG.A03 != 1) {
                        c42035JuG.A0B();
                    }
                }
                if (!c37246Hlg.A0D && c37246Hlg.A0B.A03 == 2) {
                    C37246Hlg.A00(c37246Hlg);
                }
                if (c37246Hlg.getBottom() <= 0) {
                    int iMax2 = Math.max(0, Math.min((int) ((1.0f - (c37246Hlg.A06.getTop() / c37246Hlg.getBottom())) * 153.0f), 255));
                    if (c37246Hlg.getBackground() != null) {
                        c37246Hlg.getBackground().mutate().setAlpha(iMax2);
                        return;
                    }
                    return;
                }
                return;
            }
            View viewA172 = c37246Hlg.A05.A17(0);
            int iMin = Math.min(iMax, -(viewA172 != null ? viewA172.getTop() : 0));
            iA0N = iMax - iMin;
            iMax = iMin;
        }
        if (iMax != 0) {
            c37246Hlg.A06.scrollBy(0, -iMax);
        }
        if (iA0N != 0) {
        }
        if (iMax == 0) {
            if (i < 0) {
            }
            c42035JuG = c37246Hlg.A0B;
            if (c42035JuG.A03 != 1) {
            }
        }
        if (!c37246Hlg.A0D) {
            C37246Hlg.A00(c37246Hlg);
        }
        if (c37246Hlg.getBottom() <= 0) {
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 32) {
            accessibilityEvent.setContentDescription(null);
            accessibilityEvent.getText().clear();
        }
    }
}
