package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.photos.editing.emojilayer.EmojiLayer;
import com.facebook.p116ui.emoji.model.Emoji;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JVM {
    public final /* synthetic */ C42041JuR A00;

    public JVM(C42041JuR c42041JuR) {
        this.A00 = c42041JuR;
    }

    public void A00(Emoji emoji, String str) {
        Integer num;
        C42041JuR c42041JuR = this.A00;
        JVU jvu = c42041JuR.A0S;
        if (jvu == null) {
            num = C0RG.A0N;
        } else {
            C42349K4c c42349K4c = jvu.A00;
            CallerContext callerContext = C42349K4c.A1j;
            num = KDC.A00(c42349K4c) ? C0RG.A01 : C0RG.A00;
        }
        CompositionInfo compositionInfo = new CompositionInfo(c42041JuR.A0W(), num, emoji.A00(), null, null, null, null, str, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1);
        EmojiLayer emojiLayer = new EmojiLayer();
        emojiLayer.A00 = emoji;
        emojiLayer.A03(true);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        emojiLayer.A07 = compositionInfo;
        c42041JuR.A0n.A05(emojiLayer);
    }
}
