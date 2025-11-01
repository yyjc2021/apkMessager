package p000X;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.localmediashare.LocalMediaShareImplementation;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class ASI implements Runnable {
    public static final String __redex_internal_original_name = "LocalMediaShareImplementation$showPeerSharedMediaNotification$1";
    public final /* synthetic */ LocalMediaShareImplementation A00;
    public final /* synthetic */ C185458np A01;

    @NeverInline
    public ASI(LocalMediaShareImplementation localMediaShareImplementation, C185458np c185458np) {
        this.A01 = c185458np;
        this.A00 = localMediaShareImplementation;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        C185458np c185458np = this.A01;
        int i = c185458np.A00;
        int i2 = i == 1 ? 2132024791 : 2132024790;
        LocalMediaShareImplementation localMediaShareImplementation = this.A00;
        String string = localMediaShareImplementation.A01.getResources().getString(i2, AnonymousClass001.A1a(c185458np.A01, i));
        C24750yX.A0C(string);
        SpannableStringBuilder spannableStringBuilderA0G = AbstractC165647oU.A0G(string, 1);
        C8KB c8kb = ((AbstractC199529br) localMediaShareImplementation).A00;
        if (c8kb != null) {
            C8KB.A02(c8kb, C9Z8.A0a, spannableStringBuilderA0G, c185458np.A02);
        }
    }
}
