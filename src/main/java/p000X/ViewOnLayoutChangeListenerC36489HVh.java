package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.HVh */
/* loaded from: classes8.dex */
public final class ViewOnLayoutChangeListenerC36489HVh implements View.OnLayoutChangeListener {

    /* renamed from: $t */
    public final int f2134$t;
    public final Object A00;

    @NeverInline
    public ViewOnLayoutChangeListenerC36489HVh(Object obj, int i) {
        this.f2134$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00ab  */
    @Override // android.view.View.OnLayoutChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        C8J7 c8j7;
        int height;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String str;
        C40995JaQ c40995JaQ;
        Window window;
        View decorView;
        Activity activityA1J;
        switch (this.f2134$t) {
            case 0:
                Fragment fragment = (Fragment) this.A00;
                C29T c29t = C136426aV.A0a;
                AnonymousClass039.A00(fragment.getContext(), C44J.class);
                return;
            case 1:
                MediaViewFragment mediaViewFragment = (MediaViewFragment) this.A00;
                View view2 = mediaViewFragment.A08;
                if (view2 != null) {
                    view2.removeOnLayoutChangeListener(this);
                    Dialog dialog = mediaViewFragment.mDialog;
                    if (dialog == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null || !mediaViewFragment.isAdded() || (activityA1J = mediaViewFragment.A1J()) == null || activityA1J.isInMultiWindowMode()) {
                        JMP jmp = new JMP(mediaViewFragment);
                        c40995JaQ = mediaViewFragment.A0I;
                        if (c40995JaQ != null) {
                            str = "mediaViewPagerController";
                        } else {
                            C41971Jsi c41971Jsi = mediaViewFragment.A0T;
                            if (c41971Jsi == null) {
                                str = "mediaViewOverlayController";
                            } else {
                                MediaViewerTheme mediaViewerTheme = mediaViewFragment.A0W;
                                if (mediaViewerTheme == null) {
                                    str = "mediaViewerTheme";
                                } else {
                                    View view3 = mediaViewFragment.A09;
                                    View view4 = mediaViewFragment.A08;
                                    if (view4 != null) {
                                        int i9 = mediaViewFragment.A03;
                                        int i10 = mediaViewFragment.A05;
                                        int i11 = mediaViewFragment.A04;
                                        boolean z = mediaViewFragment.A0p;
                                        J7l j7l = new J7l();
                                        j7l.A0B = jmp;
                                        j7l.A0A = c40995JaQ;
                                        j7l.A0C = c41971Jsi;
                                        j7l.A09 = view3;
                                        j7l.A08 = view4;
                                        j7l.A03 = i9;
                                        j7l.A02 = i10;
                                        j7l.A01 = i11;
                                        j7l.A0D = z;
                                        MediaViewFragment mediaViewFragment2 = jmp.A00;
                                        Resources resourcesA05 = AbstractC93744aC.A05(mediaViewFragment2);
                                        C24750yX.A0C(resourcesA05);
                                        j7l.A04 = AbstractC36436HSr.A0A(resourcesA05);
                                        Resources resourcesA052 = AbstractC93744aC.A05(mediaViewFragment2);
                                        C24750yX.A0C(resourcesA052);
                                        j7l.A00 = AbstractC40421JDq.A00(resourcesA052, z);
                                        Resources resourcesA053 = AbstractC93744aC.A05(mediaViewFragment2);
                                        C24750yX.A0C(resourcesA053);
                                        j7l.A07 = resourcesA053.getDimensionPixelSize(C01882._name_removed__res_0x7f190043);
                                        j7l.A06 = mediaViewerTheme.A01;
                                        j7l.A05 = mediaViewerTheme.A00;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        mediaViewFragment.A0U = j7l;
                                        if (mediaViewFragment.A0w) {
                                            MediaViewFragment.A0J(mediaViewFragment);
                                            return;
                                        }
                                        return;
                                    }
                                    str = "mediaViewerContainer";
                                }
                            }
                        }
                    } else {
                        int[] iArr = new int[2];
                        decorView.getLocationOnScreen(new int[2]);
                        View view5 = mediaViewFragment.A08;
                        str = "mediaViewerContainer";
                        if (view5 != null) {
                            view5.getLocationOnScreen(iArr);
                            mediaViewFragment.A03 = (int) Math.abs(r1[1] - iArr[1]);
                            int width = decorView.getWidth();
                            View view6 = mediaViewFragment.A08;
                            if (view6 != null) {
                                mediaViewFragment.A05 = width - view6.getWidth();
                                int height2 = decorView.getHeight() - mediaViewFragment.A03;
                                View view7 = mediaViewFragment.A08;
                                if (view7 != null) {
                                    mediaViewFragment.A04 = height2 - view7.getHeight();
                                    JMP jmp2 = new JMP(mediaViewFragment);
                                    c40995JaQ = mediaViewFragment.A0I;
                                    if (c40995JaQ != null) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    str = "mediaViewerContainer";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 2:
                C24750yX.A0G(view, 0);
                c8j7 = (C8J7) C273418w.A0D(((ActiveCallControls) this.A00).A0m);
                height = view.getHeight();
                break;
            case 3:
                c8j7 = (C8J7) C273418w.A0D(((ActiveCallControls) this.A00).A0m);
                int height3 = view.getHeight();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                height = height3 + ((!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) ? 0 : marginLayoutParams.topMargin);
                break;
            case 4:
                ActiveCallControls activeCallControls = (ActiveCallControls) this.A00;
                ((C8J7) activeCallControls.A0m.A00.get()).A00 = activeCallControls.findViewById(R.id._name_removed__res_0x7f0b004f).getHeight();
                return;
            default:
                int i12 = i4 - i2;
                int i13 = i8 - i6;
                if (i3 - i == i7 - i5 && i12 == i13) {
                    return;
                }
                view.setBackground((Drawable) ((AGS) this.A00).Aat().invoke(Integer.valueOf(view.getWidth())));
                return;
        }
        c8j7.A07(height);
    }
}
