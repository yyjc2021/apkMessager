package p000X;

import android.net.Uri;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;

/* loaded from: classes6.dex */
public abstract class D0Z {
    public static final SharedMedia A00(HighlightsAttachmentContent highlightsAttachmentContent, ThreadKey threadKey, C5VO c5vo, String str, String str2, long j) {
        String str3;
        C24750yX.A0G(highlightsAttachmentContent, 2);
        C5VS c5vsA00 = C5VS.A00();
        C5VO c5voA01 = A01(highlightsAttachmentContent);
        if (c5voA01 != null) {
            c5vo = c5voA01;
        }
        c5vsA00.A0K = threadKey;
        c5vsA00.A0R = c5vo;
        String str4 = highlightsAttachmentContent.A0E;
        if (str4 != null && str4.length() != 0) {
            try {
                Uri uriA04 = C0C4.A04(str4);
                if (uriA04 != null) {
                    c5vsA00.A0G = uriA04;
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        Uri uriA042 = null;
        if (c5vo == C5VO.A0I && (str3 = highlightsAttachmentContent.A0D) != null) {
            try {
                uriA042 = C0C4.A04(str3);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
        }
        c5vsA00.A0F = uriA042;
        c5vsA00.A06 = j;
        Integer num = highlightsAttachmentContent.A01;
        if (num != null) {
            c5vsA00.A00 = num.intValue();
        }
        Integer num2 = highlightsAttachmentContent.A04;
        if (num2 != null) {
            c5vsA00.A04 = num2.intValue();
        }
        c5vsA00.A0U = new MediaUploadResult(highlightsAttachmentContent.A0B);
        c5vsA00.A08 = highlightsAttachmentContent.A02 != null ? r0.intValue() : 0L;
        return new SharedMedia(AbstractC93734aB.A0p(c5vsA00), str2, AbstractC93734aB.A15(threadKey), str);
    }

    public static final C5VO A01(HighlightsAttachmentContent highlightsAttachmentContent) {
        CLM clmA00;
        CLM clmA002 = AbstractC26421CdC.A00(highlightsAttachmentContent.A03);
        if (clmA002 == null) {
            return null;
        }
        int iOrdinal = clmA002.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 3 && iOrdinal != 2 && iOrdinal != 0) {
                if (iOrdinal != 7 || (clmA00 = AbstractC26421CdC.A00(highlightsAttachmentContent.A00)) == null) {
                    return null;
                }
                int iOrdinal2 = clmA00.ordinal();
                if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 3 && iOrdinal2 != 2 && iOrdinal2 != 0) {
                        return null;
                    }
                }
            }
            return C5VO.A0G;
        }
        return C5VO.A0I;
    }
}
