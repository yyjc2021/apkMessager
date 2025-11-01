package p000X;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.localmediashare.LocalMediaShareImplementation;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class ASJ implements Runnable {
    public static final String __redex_internal_original_name = "LocalMediaShareImplementation$showPeerTookScreeShotNotification$1";
    public final /* synthetic */ LocalMediaShareImplementation A00;
    public final /* synthetic */ C200029d4 A01;

    @NeverInline
    public ASJ(LocalMediaShareImplementation localMediaShareImplementation, C200029d4 c200029d4) {
        this.A00 = localMediaShareImplementation;
        this.A01 = c200029d4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocalMediaShareImplementation localMediaShareImplementation = this.A00;
        Resources resources = localMediaShareImplementation.A01.getResources();
        C200029d4 c200029d4 = this.A01;
        String strA0l = AbstractC93744aC.A0l(resources, c200029d4.A00, 2132024789);
        C24750yX.A0C(strA0l);
        SpannableStringBuilder spannableStringBuilderA0G = AbstractC165647oU.A0G(strA0l, 1);
        C8KB c8kb = ((AbstractC199529br) localMediaShareImplementation).A00;
        if (c8kb != null) {
            C8KB.A02(c8kb, C9Z8.A0a, spannableStringBuilderA0G, c200029d4.A01);
        }
    }
}
