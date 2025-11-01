package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.dialtone.switcher.DialtoneManualSwitcher;
import com.facebook.messaging.media.editing.photo.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerPhotoViewer;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.base.Preconditions;

/* renamed from: X.K0z */
/* loaded from: classes8.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC42268K0z implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: $t */
    public final int f2328$t;
    public final Object A00;
    public final Object A01;

    public ViewTreeObserverOnGlobalLayoutListenerC42268K0z(Object obj, Object obj2, int i) {
        this.f2328$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        switch (this.f2328$t) {
            case 0:
                C37380HpD c37380HpD = (C37380HpD) this.A00;
                ViewTreeObserver viewTreeObserver = c37380HpD.getViewTreeObserver();
                JRD jrd = (JRD) this.A01;
                viewTreeObserver.removeOnGlobalLayoutListener(jrd.A01);
                c37380HpD.A02(jrd, c37380HpD.getHeight());
                return;
            case 1:
                DialtoneManualSwitcher dialtoneManualSwitcher = (DialtoneManualSwitcher) this.A00;
                AbstractC36436HSr.A1B(dialtoneManualSwitcher.A0E, this);
                DisplayMetrics displayMetricsA0X = AbstractC36437HSs.A0X(dialtoneManualSwitcher);
                int i = displayMetricsA0X.widthPixels;
                int i2 = (int) displayMetricsA0X.density;
                dialtoneManualSwitcher.A00 = Math.max(dialtoneManualSwitcher.A0E.getWidth(), dialtoneManualSwitcher.A00);
                int iA01 = DialtoneManualSwitcher.A01(dialtoneManualSwitcher.A0J);
                int iA012 = DialtoneManualSwitcher.A01(dialtoneManualSwitcher.A04);
                int iA013 = DialtoneManualSwitcher.A01(dialtoneManualSwitcher.A05);
                int iA014 = DialtoneManualSwitcher.A01(dialtoneManualSwitcher.A03);
                int iA015 = DialtoneManualSwitcher.A01(dialtoneManualSwitcher.A07);
                int iA016 = DialtoneManualSwitcher.A01(dialtoneManualSwitcher.A08);
                boolean zA1T = C18O.A1T((dialtoneManualSwitcher.A0E.getTextSize() > AbstractC36436HSr.A0B(dialtoneManualSwitcher.A0E, dialtoneManualSwitcher.A0E.getHeight() - dialtoneManualSwitcher.A0E.getPaddingTop()) ? 1 : (dialtoneManualSwitcher.A0E.getTextSize() == AbstractC36436HSr.A0B(dialtoneManualSwitcher.A0E, dialtoneManualSwitcher.A0E.getHeight() - dialtoneManualSwitcher.A0E.getPaddingTop()) ? 0 : -1)));
                int width = dialtoneManualSwitcher.A0I.getWidth() + dialtoneManualSwitcher.A00 + iA01 + iA012 + iA013 + iA014 + iA015 + iA016;
                if ((i2 <= 0 || (i - width) / i2 >= 52) && !zA1T) {
                    return;
                }
                C45801zo c45801zo = (C45801zo) dialtoneManualSwitcher.A0P.get();
                boolean zA08 = AbstractC36437HSs.A0d(dialtoneManualSwitcher).A08();
                int i3 = C01892.fb_ic_signal_tower_filled_16;
                if (zA08) {
                    i3 = C01892.fb_ic_trending_arrow_filled_16;
                }
                Context context = dialtoneManualSwitcher.getContext();
                EnumC41571rt enumC41571rt = dialtoneManualSwitcher.A09;
                C41611rx c41611rx = C41601rw.A02;
                if (enumC41571rt == null) {
                    throw AnonymousClass001.A0O();
                }
                Drawable drawableA01 = c45801zo.A01(i3, c41611rx.A03(context, enumC41571rt));
                dialtoneManualSwitcher.A0E.setCompoundDrawablesWithIntrinsicBounds(drawableA01, (Drawable) null, (Drawable) null, (Drawable) null);
                dialtoneManualSwitcher.A0E.setText("");
                dialtoneManualSwitcher.A0E.setCompoundDrawablePadding(0);
                dialtoneManualSwitcher.A0E.setVisibility(0);
                if (width > i && iA01 > 0 && drawableA01 != null) {
                    dialtoneManualSwitcher.A0J.setWidth(iA01 - (drawableA01.getIntrinsicWidth() * i2));
                }
                if (dialtoneManualSwitcher.A0K) {
                    return;
                }
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "carrier_page_entry_point_button_collapse");
                if (c62112rgA0A.isSampled()) {
                    C0M4 c0m4 = dialtoneManualSwitcher.A0D;
                    Preconditions.checkNotNull(c0m4);
                    c62112rgA0A.A5N("is_in_free_mode", Boolean.valueOf(AbstractC36438HSt.A1Z(c0m4)));
                    c62112rgA0A.Beo();
                }
                dialtoneManualSwitcher.A0K = true;
                return;
            default:
                View view = (View) this.A00;
                AbstractC36436HSr.A1B(view, this);
                MultimediaEditorVirtualVideoPlayerPhotoViewer multimediaEditorVirtualVideoPlayerPhotoViewer = (MultimediaEditorVirtualVideoPlayerPhotoViewer) this.A01;
                C41890JrB c41890JrB = multimediaEditorVirtualVideoPlayerPhotoViewer.A01;
                int width2 = view.getWidth();
                int height = view.getHeight();
                if (c41890JrB.A09 != width2 || c41890JrB.A08 != height) {
                    c41890JrB.A09 = width2;
                    c41890JrB.A08 = height;
                    C41890JrB.A00(c41890JrB);
                }
                if (multimediaEditorVirtualVideoPlayerPhotoViewer.A00 != null) {
                    MultimediaEditorVirtualVideoPlayerPhotoViewer.A01(multimediaEditorVirtualVideoPlayerPhotoViewer);
                    return;
                }
                return;
        }
    }
}
