package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Platform;

/* renamed from: X.1fb */
/* loaded from: classes2.dex */
public final class C35231fb {
    public final C0M4 A00 = new C271818c(131281);

    public static long A00(Message message, C35231fb c35231fb) {
        C4GG it = C4IA.A01(message).iterator();
        long jA01 = 0;
        while (it.hasNext()) {
            jA01 += ((L9O) c35231fb.A00.get()).A01(((MediaResource) it.next()).A0G);
        }
        return jA01;
    }

    public static C3Im A01(Message message) {
        C3Im c3Im = new C3Im();
        C4GG it = C4IA.A01(message).iterator();
        while (it.hasNext()) {
            MediaResource mediaResource = (MediaResource) it.next();
            C5VO c5vo = mediaResource.A0R;
            if (c5vo == C5VO.A04) {
                c3Im.A00++;
            } else if (c5vo == C5VO.A0G) {
                c3Im.A03++;
            } else if (c5vo == C5VO.A0I) {
                c3Im.A06++;
            }
            c3Im.A08.Cjv(c5vo, mediaResource.A0P);
            String str = mediaResource.A0y;
            if (str == null) {
                str = XplatRemoteAsset.UNKNOWN;
            }
            c3Im.A09.add(str);
        }
        SentShareAttachment sentShareAttachment = message.A0S;
        if (sentShareAttachment != null) {
            FLS fls = sentShareAttachment.A01;
            if (fls == FLS.A05) {
                c3Im.A04++;
            } else if (fls == FLS.A04) {
                c3Im.A02++;
            }
            c3Im.A04 += message.A19.toArray().length;
        }
        String str2 = message.A1w;
        if (!Platform.stringIsNullOrEmpty(str2)) {
            if (!C5x9.A04(str2)) {
                c3Im.A05++;
                return c3Im;
            }
            c3Im.A01++;
        }
        return c3Im;
    }
}
