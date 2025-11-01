package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Chronometer;

/* loaded from: classes5.dex */
public final class AR1 implements Runnable {
    public static final String __redex_internal_original_name = "AudioWaveformComposerContentView$updateBackgroundColor$1";
    public final /* synthetic */ C8tQ A00;

    public AR1(C8tQ c8tQ) {
        this.A00 = c8tQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x006e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View view;
        Drawable colorDrawable;
        Chronometer chronometer;
        C5NW c5nw;
        Integer num;
        View view2;
        Drawable colorDrawable2;
        C8tQ c8tQ = this.A00;
        if (!c8tQ.A0B) {
            C9YV c9yv = c8tQ.A07;
            C9YV c9yv2 = C9YV.A05;
            Drawable drawable = c8tQ.A00;
            if (c9yv == c9yv2) {
                if (drawable != null) {
                    C147186tn c147186tn = c8tQ.A08;
                    if (c147186tn != null) {
                        AbstractC165617oR.A10(PorterDuff.Mode.SRC_ATOP, drawable, c147186tn.A01);
                        view2 = c8tQ.A01;
                        colorDrawable2 = c8tQ.A00;
                        view2.setBackground(colorDrawable2);
                        chronometer = c8tQ.A02;
                        c5nw = c8tQ.A05;
                        if (c5nw != null) {
                            num = C0RG.A0e;
                            chronometer.setTextColor(c5nw.CsH(num));
                            return;
                        }
                    }
                    C24750yX.A0O("colorSchemeLayout");
                } else {
                    view2 = c8tQ.A01;
                    C147186tn c147186tn2 = c8tQ.A08;
                    if (c147186tn2 != null) {
                        colorDrawable2 = new ColorDrawable(c147186tn2.A01);
                        view2.setBackground(colorDrawable2);
                        chronometer = c8tQ.A02;
                        c5nw = c8tQ.A05;
                        if (c5nw != null) {
                        }
                    }
                    C24750yX.A0O("colorSchemeLayout");
                }
            } else if (drawable != null) {
                C147186tn c147186tn3 = c8tQ.A08;
                if (c147186tn3 != null) {
                    AbstractC165617oR.A10(PorterDuff.Mode.SRC_ATOP, drawable, c147186tn3.A00);
                    view = c8tQ.A01;
                    colorDrawable = c8tQ.A00;
                    view.setBackground(colorDrawable);
                    chronometer = c8tQ.A02;
                    c5nw = c8tQ.A05;
                    if (c5nw != null) {
                        num = C0RG.A0h;
                        chronometer.setTextColor(c5nw.CsH(num));
                        return;
                    }
                }
                C24750yX.A0O("colorSchemeLayout");
            } else {
                view = c8tQ.A01;
                C147186tn c147186tn4 = c8tQ.A08;
                if (c147186tn4 != null) {
                    colorDrawable = new ColorDrawable(c147186tn4.A00);
                    view.setBackground(colorDrawable);
                    chronometer = c8tQ.A02;
                    c5nw = c8tQ.A05;
                    if (c5nw != null) {
                    }
                }
                C24750yX.A0O("colorSchemeLayout");
            }
            throw C0RU.createAndThrow();
        }
        View view3 = c8tQ.A01;
        C5NW c5nw2 = c8tQ.A05;
        if (c5nw2 != null) {
            AbstractC165617oR.A11(view3, c5nw2.CsH(C0RG.A0V));
            return;
        }
        C24750yX.A0O("mdsBoltTheme");
        throw C0RU.createAndThrow();
    }
}
