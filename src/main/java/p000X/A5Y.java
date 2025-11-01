package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import java.util.List;

/* loaded from: classes5.dex */
public final class A5Y {
    public static int A00(AnonymousClass088 anonymousClass088, C62112rg c62112rg, C181488gO c181488gO, Object obj, Object obj2) {
        c62112rg.A5q(anonymousClass088, TraceFieldType.AdhocEventName);
        c62112rg.A7f("message_id", String.valueOf(obj));
        String str = null;
        if (c181488gO.A01() && c181488gO.A03.A09 == null) {
            VideoAttachmentData videoAttachmentData = c181488gO.A02;
            if (videoAttachmentData != null) {
                str = videoAttachmentData.A0K;
            } else if (c181488gO.A03()) {
                List list = c181488gO.A0R;
                C24750yX.A0B(list);
                ImageAttachmentData imageAttachmentData = (ImageAttachmentData) AbstractC12100Xa.A0V(list);
                if (imageAttachmentData != null) {
                    str = imageAttachmentData.A0C;
                }
            }
        }
        c62112rg.A7f("attachment_id", String.valueOf(str));
        c62112rg.A0E("is_forward");
        c62112rg.A7f("thread_id", String.valueOf(obj2));
        return A02(c181488gO);
    }

    public static final int A01(C181488gO c181488gO) {
        if (!c181488gO.A01()) {
            return 8;
        }
        if (c181488gO.A02 != null) {
            return 19;
        }
        if (c181488gO.A03()) {
            return 9;
        }
        return c181488gO.A03.A09 != null ? 6 : 8;
    }

    public static final int A02(C181488gO c181488gO) {
        ThreadKey threadKey = c181488gO.A03.A0V;
        if (threadKey == null) {
            return Integer.MIN_VALUE;
        }
        if (threadKey.A17()) {
            return 40;
        }
        return (threadKey.A1I() || !threadKey.A1J()) ? 54 : 35;
    }

    public final void A03(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0I(fbUserSession, c181488gO);
        String str = c181488gO.A0M;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "mwb_cm_inform_treatment_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(C9ZP.VIEW_INFO_CLICK, TraceFieldType.AdhocEventName);
            c62112rgA0A.A7f("message_id", String.valueOf(str));
            int iA02 = A02(c181488gO);
            if (iA02 != Integer.MIN_VALUE) {
                C62112rg.A07(c62112rgA0A, "thread_subtype", iA02);
            } else {
                c62112rgA0A.A7f("thread_subtype", null);
            }
            c62112rgA0A.A0E("is_forward");
            c62112rgA0A.Beo();
        }
    }

    public final void A04(FbUserSession fbUserSession, C181488gO c181488gO, String str, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "mwb_cm_inform_treatment_event");
        int iA01 = A01(c181488gO);
        String str2 = c181488gO.A0M;
        ThreadKey threadKey = c181488gO.A03.A0V;
        Long lA12 = threadKey != null ? AbstractC165607oQ.A12(threadKey) : null;
        if (c62112rgA0A.isSampled()) {
            int iA00 = A00(C9ZP.IMPRESSION, c62112rgA0A, c181488gO, str2, lA12);
            if (iA00 != Integer.MIN_VALUE) {
                C62112rg.A07(c62112rgA0A, "thread_subtype", iA00);
            } else {
                c62112rgA0A.A7f("thread_subtype", null);
            }
            C62112rg.A07(c62112rgA0A, "message_type", iA01);
            C9BU c9bu = new C9BU();
            c9bu.A07("name", String.valueOf(str));
            c9bu.A07("type", String.valueOf(A0D.A00(Integer.valueOf(i), str)));
            c62112rgA0A.A7h(c9bu, "inform_treatment");
            c62112rgA0A.Beo();
        }
    }
}
