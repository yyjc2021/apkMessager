package p000X;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.browser.lite.chrome.container.defaultchrome.DefaultBrowserLiteChrome;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.Constants;
import com.facebook.inspiration.slider.widget.InspirationScaleBar;
import com.facebook.messaging.rtc.incall.impl.mediasync.seekbarview.MediaSyncSeekBarView;
import com.facebook.messaging.rtc.incall.impl.mediasync.titleview.MediaSyncTitleExternalView;
import com.facebook.orca.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.CheckableImageButton;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Hpz */
/* loaded from: classes8.dex */
public final class C37407Hpz extends C0U5 {

    /* renamed from: $t */
    public final int f2213$t;
    public final Object A00;

    public C37407Hpz(Object obj, int i) {
        this.f2213$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0U5
    public void A0T(View view, AccessibilityEvent accessibilityEvent) {
        if (15 - this.f2213$t != 0) {
            super.A0T(view, accessibilityEvent);
        } else {
            super.A0T(view, accessibilityEvent);
            accessibilityEvent.setChecked(((CheckableImageButton) this.A00).isChecked());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x006c  */
    @Override // p000X.C0U5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0W(View view, int i, Bundle bundle) {
        int progress;
        switch (this.f2213$t) {
            case 0:
                if (i == 1048576) {
                    LEK lek = (LEK) this.A00;
                    if (lek.A0E) {
                        lek.A07(C0RG.A0N);
                        return true;
                    }
                }
                return super.A0W(view, i, bundle);
            case 2:
                C24750yX.A0G(view, 0);
                if (i == 1048576) {
                    DialogC39082Ift dialogC39082Ift = (DialogC39082Ift) this.A00;
                    if (dialogC39082Ift.A0F) {
                        dialogC39082Ift.A0A(C0RG.A0N);
                        return true;
                    }
                }
                return super.A0W(view, i, bundle);
            case 8:
                C37345HoM c37345HoM = (C37345HoM) this.A00;
                if (c37345HoM.isEnabled()) {
                    if (i == ((AccessibilityNodeInfo.AccessibilityAction) C0QJ.A0g.A03).getId()) {
                        if (!c37345HoM.isIndeterminate() && c37345HoM.isEnabled() && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                            progress = (int) bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE");
                            if (C37345HoM.A00(c37345HoM, progress)) {
                                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = c37345HoM.A00;
                                if (onSeekBarChangeListener == null) {
                                    return true;
                                }
                                onSeekBarChangeListener.onProgressChanged(c37345HoM, c37345HoM.getProgress(), true);
                                return true;
                            }
                        }
                    } else {
                        if (i != 4096 && i != 8192) {
                            return super.A0W(view, i, bundle);
                        }
                        if (!c37345HoM.isIndeterminate() && c37345HoM.isEnabled()) {
                            c37345HoM.getMax();
                            int iMax = Math.max(1, Math.round((c37345HoM.getMax() - c37345HoM.getMin()) / 20.0f));
                            if (i == 8192) {
                                iMax = -iMax;
                            }
                            progress = c37345HoM.getProgress() + iMax;
                            if (C37345HoM.A00(c37345HoM, progress)) {
                            }
                        }
                    }
                }
                return false;
            case 10:
                if (i == 1048576) {
                    DialogC36869Hee dialogC36869Hee = (DialogC36869Hee) this.A00;
                    if (dialogC36869Hee.A04) {
                        dialogC36869Hee.cancel();
                        return true;
                    }
                }
                return super.A0W(view, i, bundle);
            case 16:
                if (i != 1048576) {
                    return super.A0W(view, i, bundle);
                }
                ((AbstractC41920Jrl) this.A00).A07(3);
                return true;
            default:
                return super.A0W(view, i, bundle);
        }
    }

    @Override // p000X.C0U5
    public boolean A0Y(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        AnonymousClass899 anonymousClass899;
        switch (this.f2213$t) {
            case 4:
                if (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 65536) {
                    ((C37807Hxp) this.A00).A0C.A00();
                }
                break;
            case 5:
                AbstractC93764aE.A13(viewGroup, view, accessibilityEvent);
                MediaSyncSeekBarView mediaSyncSeekBarView = (MediaSyncSeekBarView) this.A00;
                if (mediaSyncSeekBarView.A04 != null && mediaSyncSeekBarView.A03 != null && ((accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 65536) && (anonymousClass899 = mediaSyncSeekBarView.A03) != null)) {
                    String str = mediaSyncSeekBarView.A04;
                    if (str == null) {
                        str = "";
                    }
                    C6IC c6icA07 = anonymousClass899.A07(C41723JmT.A0E, str);
                    if (c6icA07 != null) {
                        c6icA07.A0A(new C39128Ih0());
                    }
                }
                break;
            case 6:
                AbstractC93764aE.A13(viewGroup, view, accessibilityEvent);
                MediaSyncTitleExternalView mediaSyncTitleExternalView = (MediaSyncTitleExternalView) this.A00;
                CallerContext callerContext = MediaSyncTitleExternalView.A0G;
                if (mediaSyncTitleExternalView.A02 != null && (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 65536)) {
                    C41723JmT c41723JmT = mediaSyncTitleExternalView.A02;
                    C24750yX.A0F(c41723JmT);
                    C6IC c6icA01 = c41723JmT.A01();
                    if (c6icA01 != null) {
                        c6icA01.A0A(new C39128Ih0());
                    }
                }
                break;
        }
        return super.A0Y(viewGroup, view, accessibilityEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0196  */
    @Override // p000X.C0U5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        boolean z;
        CharSequence charSequenceA0t;
        boolean z2;
        int i;
        CharSequence contentDescription;
        String string;
        switch (this.f2213$t) {
            case 0:
                super.A0Z(view, accessibilityNodeInfoCompat);
                z = ((LEK) this.A00).A0E;
                if (z) {
                    z2 = false;
                } else {
                    accessibilityNodeInfoCompat.A08(Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
                    z2 = true;
                }
                accessibilityNodeInfoCompat.A02.setDismissable(z2);
                return;
            case 1:
                super.A0Z(view, accessibilityNodeInfoCompat);
                Context context = ((DefaultBrowserLiteChrome) this.A00).A00;
                C24750yX.A0G(context, 0);
                charSequenceA0t = C18N.A0t(context, R.string._name_removed__res_0x7f14006d);
                accessibilityNodeInfoCompat.A0F(charSequenceA0t);
                return;
            case 2:
                z2 = false;
                boolean zA0Q = C24750yX.A0Q(0, view, accessibilityNodeInfoCompat);
                super.A0Z(view, accessibilityNodeInfoCompat);
                if (((DialogC39082Ift) this.A00).A0F) {
                    accessibilityNodeInfoCompat.A08(Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
                    accessibilityNodeInfoCompat.A02.setDismissable(zA0Q);
                    return;
                }
                accessibilityNodeInfoCompat.A02.setDismissable(z2);
                return;
            case 3:
                C24750yX.A0I(view, accessibilityNodeInfoCompat);
                super.A0Z(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A0C(AbstractC41809Jo2.A01(C0RG.A0E));
                InspirationScaleBar inspirationScaleBar = (InspirationScaleBar) this.A00;
                Function0 function0 = inspirationScaleBar.A01;
                if ((function0 == null || (string = (String) function0.invoke()) == null) && ((contentDescription = inspirationScaleBar.getContentDescription()) == null || (string = contentDescription.toString()) == null)) {
                    string = "";
                }
                if (string.length() > 0) {
                    accessibilityNodeInfoCompat.A0E(string);
                    return;
                }
                return;
            case 4:
            case 5:
            case 6:
            default:
                super.A0Z(view, accessibilityNodeInfoCompat);
                return;
            case 7:
                C24750yX.A0I(view, accessibilityNodeInfoCompat);
                super.A0Z(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A0E(((Dialog) this.A00).getContext().getString(2132021596));
                charSequenceA0t = "Button";
                accessibilityNodeInfoCompat.A0F(charSequenceA0t);
                return;
            case 8:
                super.A0Z(view, accessibilityNodeInfoCompat);
                ProgressBar progressBar = (ProgressBar) this.A00;
                if (progressBar.isEnabled()) {
                    int progress = progressBar.getProgress();
                    if (progress > progressBar.getMin()) {
                        accessibilityNodeInfoCompat.A0A(C0QJ.A0X);
                    }
                    if (progress < progressBar.getMax()) {
                        accessibilityNodeInfoCompat.A0A(C0QJ.A0Z);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.A0Z(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A02.setFocusable(false);
                accessibilityNodeInfoCompat.A0L(false);
                accessibilityNodeInfoCompat.A0B(C0QJ.A0I);
                accessibilityNodeInfoCompat.A0B(C0QJ.A08);
                return;
            case 10:
                super.A0Z(view, accessibilityNodeInfoCompat);
                z = ((DialogC36869Hee) this.A00).A04;
                if (z) {
                }
                accessibilityNodeInfoCompat.A02.setDismissable(z2);
                return;
            case 11:
                super.A0Z(view, accessibilityNodeInfoCompat);
                ViewGroup viewGroup = (ViewGroup) this.A00;
                if (view instanceof MaterialButton) {
                    i = 0;
                    for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                        if (viewGroup.getChildAt(i2) != view) {
                            if ((viewGroup.getChildAt(i2) instanceof MaterialButton) && AbstractC36437HSs.A0I(viewGroup, i2) != 8) {
                                i++;
                            }
                        }
                    }
                    i = -1;
                } else {
                    i = -1;
                }
                accessibilityNodeInfoCompat.A0H(C11760Vo.A00(0, 1, i, 1, false, ((MaterialButton) view).isChecked()));
                return;
            case 12:
                super.A0Z(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A07();
                return;
            case 13:
                super.A0Z(view, accessibilityNodeInfoCompat);
                C39312Imk c39312Imk = (C39312Imk) this.A00;
                accessibilityNodeInfoCompat.A02.setHintText(c39312Imk.getString(c39312Imk.A00.getVisibility() == 0 ? 2132028767 : 2132028765));
                return;
            case 14:
                super.A0Z(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A07();
                return;
            case 15:
                super.A0Z(view, accessibilityNodeInfoCompat);
                CheckableImageButton checkableImageButton = (CheckableImageButton) this.A00;
                accessibilityNodeInfoCompat.A0J(checkableImageButton.A00);
                accessibilityNodeInfoCompat.A0K(checkableImageButton.isChecked());
                return;
            case 16:
                super.A0Z(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A08(Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
                z2 = true;
                accessibilityNodeInfoCompat.A02.setDismissable(z2);
                return;
            case 17:
                super.A0Z(view, accessibilityNodeInfoCompat);
                int iA01 = AnonymousClass001.A01(view.getTag(R.id._name_removed__res_0x7f0b0d62));
                if (iA01 > 0) {
                    throw new NullPointerException("textViewPool");
                }
                accessibilityNodeInfoCompat.A0H(C11760Vo.A00(0, 1, iA01, 1, false, view.isSelected()));
                return;
        }
    }
}
