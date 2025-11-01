package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.8ku */
/* loaded from: classes5.dex */
public abstract class AbstractC183828ku {
    /* JADX WARN: Multi-variable type inference failed */
    public static final C1GB A00(FbUserSession fbUserSession, C45761zk c45761zk, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, C169397vs c169397vs) {
        Message message = c181488gO.A03;
        MessageRepliedTo messageRepliedTo = message.A0G;
        if (messageRepliedTo == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableList = messageRepliedTo.A07;
        if (immutableList == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        VideoData videoData = ((Attachment) immutableList.get(0)).A08;
        if (videoData == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (videoData.A0C == null) {
            return A02(fbUserSession, c45761zk, c41681s6, interfaceC187048r6, c181488gO, c169397vs);
        }
        if (c181488gO.A0m) {
            C9Q3 c9q3A06 = C186908qo.A06(fbUserSession, c41681s6, new AE2(fbUserSession, c41681s6, null, interfaceC187048r6, videoData, null, null, c181488gO), c181488gO);
            C24750yX.A0C(c9q3A06);
            return c9q3A06;
        }
        boolean z = message.A2I;
        C29Y c29y = C29X.A02;
        C29X c29xA0T = AbstractC165637oT.A0T(C61682qx.A00(null, C0RG.A0j, 0, Double.doubleToRawLongBits(154.0d)), C0RG.A1G, new AWA(c41681s6, (C183728kj) c41681s6.A02));
        C196319Na c196319Na = new C196319Na();
        c196319Na.A01 = fbUserSession;
        c196319Na.A05 = c181488gO;
        c196319Na.A04 = videoData;
        c196319Na.A03 = interfaceC187048r6;
        c196319Na.A00 = 0.6f;
        c196319Na.A06 = z;
        c196319Na.A02 = c29xA0T;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c196319Na;
    }

    public static final C1GB A01(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, C8Z1 c8z1, C181488gO c181488gO) {
        C1GB c1gbA06 = c181488gO.A0m ? C186908qo.A06(fbUserSession, c41681s6, new AE2(fbUserSession, c41681s6, null, interfaceC187048r6, null, c8z1, null, c181488gO), c181488gO) : C183728kj.A08(fbUserSession, c41681s6, interfaceC187048r6, c8z1, null, c181488gO);
        if (C18N.A1X(C1CO.A08(), 36312513969722628L)) {
            return c1gbA06;
        }
        boolean z = c181488gO.A0a;
        C29Y c29y = C29X.A02;
        C24750yX.A0G(c29y, 5);
        C9LM c9lm = new C9LM();
        c9lm.A00 = c1gbA06;
        c9lm.A02 = interfaceC187048r6;
        c9lm.A03 = z;
        c9lm.A04 = false;
        c9lm.A01 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9lm;
    }

    public static final C178468aE A02(FbUserSession fbUserSession, C45761zk c45761zk, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, C169397vs c169397vs) {
        C178458aD c178458aDA09 = C183728kj.A09(c181488gO, false);
        String strA0t = C18N.A0t(c41681s6.A0C, 2132025863);
        C178478aF c178478aFA05 = C178468aE.A05(c41681s6);
        c178478aFA05.A2P(fbUserSession);
        c178478aFA05.A2Q(C183728kj.A0A(fbUserSession, EnumC34131dQ.A5R, c45761zk, c41681s6, interfaceC187048r6, c178458aDA09, strA0t));
        c178478aFA05.A2S(c178458aDA09);
        c178478aFA05.A2R(interfaceC187048r6);
        C178468aE c178468aE = c178478aFA05.A01;
        c178468aE.A08 = true;
        c178478aFA05.A1a(C183728kj.A05(c41681s6));
        c178468aE.A06 = c169397vs;
        return c178478aFA05.A2N();
    }
}
