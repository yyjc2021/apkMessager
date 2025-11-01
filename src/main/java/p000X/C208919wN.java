package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.video.player.RichVideoPlayer;

/* renamed from: X.9wN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208919wN {
    public Message A00;
    public C197949Vq A01;

    public void A00() {
        String str;
        InterfaceC22217Ahu interfaceC22217Ahu;
        C197949Vq c197949Vq = this.A01;
        if (c197949Vq != null) {
            C6J9 c6j9 = c197949Vq.A09;
            if (c6j9 != null) {
                RichVideoPlayer richVideoPlayer = c197949Vq.A08;
                if (richVideoPlayer.A08 == null) {
                    richVideoPlayer.A0P(c6j9);
                }
            }
            c197949Vq.A02.setVisibility(8);
            c197949Vq.A08.setVisibility(0);
            Message message = c197949Vq.A06;
            if (message != null && (str = message.A1q) != null && (interfaceC22217Ahu = c197949Vq.A07) != null) {
                interfaceC22217Ahu.Ce6(str);
            }
            c197949Vq.A08.ChJ(EnumC105054wK.A09);
        }
    }
}
