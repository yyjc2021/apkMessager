package p000X;

import android.net.Uri;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.avatarpowerup.AvatarPowerUpSuggestedRow;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.KDg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42586KDg implements InterfaceC30119E9f {
    public final /* synthetic */ AvatarPowerUpSuggestedRow A00;

    public C42586KDg(AvatarPowerUpSuggestedRow avatarPowerUpSuggestedRow) {
        this.A00 = avatarPowerUpSuggestedRow;
    }

    @Override // p000X.InterfaceC30119E9f
    public void CLV(C200949g7 c200949g7, int i) {
        AvatarPowerUpSuggestedRow avatarPowerUpSuggestedRow = this.A00;
        ThreadKey threadKey = avatarPowerUpSuggestedRow.A0B;
        if (threadKey != null) {
            C41620Jka c41620Jka = (C41620Jka) C273418w.A0D(avatarPowerUpSuggestedRow.A09);
            EnumC113145Sj enumC113145SjA00 = c200949g7.A00();
            C24750yX.A0G(enumC113145SjA00, 0);
            if (AbstractC18130li.A0Q(c41620Jka.A03)) {
                return;
            }
            ((C41913Jrc) C273418w.A0D(c41620Jka.A01)).A05(threadKey, enumC113145SjA00, c41620Jka.A03, i);
        }
    }

    @Override // p000X.InterfaceC30119E9f
    public void CTM(C200949g7 c200949g7, String str) {
        C39274Il3 c39274Il3;
        C24750yX.A0I(str, c200949g7);
        if (!(c200949g7 instanceof C39274Il3) || (c39274Il3 = (C39274Il3) c200949g7) == null) {
            return;
        }
        AvatarPowerUpSuggestedRow avatarPowerUpSuggestedRow = this.A00;
        ThreadKey threadKey = avatarPowerUpSuggestedRow.A0B;
        if (threadKey != null) {
            C41620Jka c41620Jka = (C41620Jka) C273418w.A0D(avatarPowerUpSuggestedRow.A09);
            if (!C41620Jka.A01(c41620Jka)) {
                ((C41913Jrc) C273418w.A0D(c41620Jka.A01)).A02(threadKey);
                ((C41913Jrc) C273418w.A0D(c41620Jka.A01)).A04(threadKey, c39274Il3.A08, c41620Jka.A03);
            }
        }
        C5VS c5vsA00 = C5VS.A00();
        Uri uri = c39274Il3.A03;
        c5vsA00.A03(uri);
        c5vsA00.A0F = uri;
        c5vsA00.A00 = 400;
        c5vsA00.A04 = 400;
        c5vsA00.A07(C5VO.A03);
        c5vsA00.A0x = c39274Il3.A06.value;
        MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
        EnumC113145Sj enumC113145Sj = c39274Il3.A08;
        ThreadKey threadKey2 = avatarPowerUpSuggestedRow.A0B;
        if (threadKey2 != null) {
            Message messageA0G = ((A6P) C273418w.A0D(avatarPowerUpSuggestedRow.A08)).A0G(avatarPowerUpSuggestedRow.A02, threadKey2, mediaResourceA0p, enumC113145Sj, str);
            MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C273418w.A0D(avatarPowerUpSuggestedRow.A07);
            String str2 = messageA0G.A1q;
            if (str2 == null) {
                throw AnonymousClass001.A0O();
            }
            messagingPerformanceLogger.A0d(threadKey2, str2, "image", AbstractC147366u7.A00(C0RG.A02), 0, messageA0G.A02, 0L, false);
            avatarPowerUpSuggestedRow.A0D.A00(messageA0G);
        }
    }
}
