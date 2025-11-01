package com.facebook.messaging.media.plugins.threadview.orcavideomessageattachment;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC63432tz;
import p000X.AnonymousClass177;
import p000X.C03R;
import p000X.C0X0;
import p000X.C178388a4;
import p000X.C178518aJ;
import p000X.C179578cH;
import p000X.C181488gO;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26u;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C41681s6;
import p000X.C82883ss;
import p000X.C82893st;
import p000X.C83343tv;
import p000X.C8W1;
import p000X.C8W4;
import p000X.C8W5;
import p000X.C95C;
import p000X.C95E;
import p000X.InterfaceC22325Ajm;

/* loaded from: classes5.dex */
public abstract class OrcaVideoMessageAttachment {
    /* JADX WARN: Removed duplicated region for block: B:80:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC63432tz A00(C0X0 c0x0, FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6, InterfaceC22325Ajm interfaceC22325Ajm, C178388a4 c178388a4, C8W1 c8w1, C178518aJ c178518aJ, C181488gO c181488gO) {
        boolean z;
        Object obj;
        C1GB c1gb2 = c1gb;
        Message message = c181488gO.A03;
        VideoAttachmentData videoAttachmentDataA0C = ((C83343tv) C273418w.A0D(c178518aJ.A01)).A0C(message);
        if (videoAttachmentDataA0C == null) {
            C82883ss c82883ss = (C82883ss) C272118f.A01(32873);
            C272118f.A01(32874);
            C03R c03rA17 = C18N.A17("message type", C82883ss.A00(c82883ss, message));
            C03R c03rA172 = C18N.A17("shares", message.A19.isEmpty() ? LigerHttpResponseHandler.DEFAULT_REASON : "non-empty");
            C03R c03rA173 = C18N.A17("hasInlineXmaVideoAttachment", Boolean.valueOf(C82893st.A00(message)));
            ImmutableList immutableList = message.A10;
            C24750yX.A0C(immutableList);
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                Attachment attachment = (Attachment) it.next();
                VideoData videoData = attachment.A08;
                Object obj2 = StrictModeDI.empty;
                if (videoData != null) {
                    obj2 = "non-null";
                }
                C03R c03rA174 = C18N.A17("videoData", obj2);
                EphemeralMediaData ephemeralMediaData = attachment.A06;
                C03R c03rA175 = C18N.A17("ephemeralMediaData", ephemeralMediaData == null ? StrictModeDI.empty : "non-null");
                if (ephemeralMediaData == null || (obj = ephemeralMediaData.A02) == null) {
                    obj = "N/A";
                }
                arrayListA1R.add(AbstractC165637oT.A0z("ephemeralMediaDataType", obj, c03rA174, c03rA175));
            }
            C18960nH.A0P("OrcaVideoMessageAttachment", "Attempting to create ThreadViewVideoComponent with null VideoAttachmentData - %s", AbstractC165637oT.A10("attachments", arrayListA1R, c03rA17, c03rA172, c03rA173));
        }
        C95E c95e = new C95E(c41681s6, new C95C());
        C95C c95c = c95e.A01;
        c95c.A01 = fbUserSession;
        BitSet bitSet = c95e.A02;
        bitSet.set(0);
        c95c.A03 = message;
        bitSet.set(3);
        c95c.A07 = c178388a4.A04(c181488gO);
        bitSet.set(4);
        c95c.A02 = videoAttachmentDataA0C;
        bitSet.set(5);
        c95c.A06 = c181488gO;
        c95c.A04 = interfaceC22325Ajm;
        bitSet.set(2);
        c95c.A00 = c0x0;
        bitSet.set(1);
        if (c8w1 != null) {
            c95c.A05 = c8w1;
            AbstractC165627oS.A1F(c95e, bitSet, c95e.A03, 6);
        } else {
            AbstractC165627oS.A1F(c95e, bitSet, c95e.A03, 6);
            if (c1gb != null) {
                boolean z2 = c1gb2 instanceof C8W4;
                if (!(c1gb2 instanceof C179578cH)) {
                    z = c1gb2 instanceof C8W5;
                }
                C26u c26uA00 = C26D.A00(c41681s6);
                C1GB c1gb3 = null;
                if (z2) {
                    c1gb3 = c1gb2;
                }
                c26uA00.A2P(c1gb3);
                c26uA00.A2P(c95c);
                if (!z) {
                    c1gb2 = null;
                }
                return AbstractC165607oQ.A0X(c26uA00, c1gb2);
            }
        }
        return c95c;
    }
}
