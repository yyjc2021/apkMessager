package p000X;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import java.util.List;

/* loaded from: classes8.dex */
public final class HUE extends C0U5 {
    public final /* synthetic */ VoiceVisualizer A00;

    public HUE(VoiceVisualizer voiceVisualizer) {
        this.A00 = voiceVisualizer;
    }

    @Override // p000X.C0U5
    public boolean A0W(View view, int i, Bundle bundle) {
        VoiceVisualizer voiceVisualizer;
        float fMax;
        C24750yX.A0G(view, 0);
        if (i == ((AccessibilityNodeInfo.AccessibilityAction) C0QJ.A0Z.A03).getId()) {
            voiceVisualizer = this.A00;
            List list = VoiceVisualizer.A0J;
            fMax = Math.min(1.0f, voiceVisualizer.A00 + 0.05f);
        } else {
            if (i != ((AccessibilityNodeInfo.AccessibilityAction) C0QJ.A0X.A03).getId()) {
                return super.A0W(view, i, bundle);
            }
            voiceVisualizer = this.A00;
            List list2 = VoiceVisualizer.A0J;
            fMax = Math.max(0.0f, voiceVisualizer.A00 - 0.05f);
        }
        voiceVisualizer.A00 = fMax;
        voiceVisualizer.postInvalidate();
        voiceVisualizer.announceForAccessibility(voiceVisualizer.getContext().getString(2132018788, AnonymousClass001.A1Z((int) (voiceVisualizer.A00 * 100.0f))));
        return true;
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        boolean zA0V = C24750yX.A0V(view, accessibilityNodeInfoCompat);
        super.A0Z(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.A0C("android.widget.SeekBar");
        VoiceVisualizer voiceVisualizer = this.A00;
        accessibilityNodeInfoCompat.A0E(voiceVisualizer.getContext().getString(2132018784));
        List list = VoiceVisualizer.A0J;
        accessibilityNodeInfoCompat.A0G(AbstractC10760Rg.A09('%', (int) (voiceVisualizer.A00 * 100.0f)));
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
        accessibilityNodeInfo.setScrollable(zA0V);
        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(zA0V ? 1 : 0, 0.0f, 1.0f, voiceVisualizer.A00));
        accessibilityNodeInfoCompat.A0A(C0QJ.A0Z);
        accessibilityNodeInfoCompat.A0A(C0QJ.A0X);
    }
}
