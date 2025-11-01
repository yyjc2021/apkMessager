package com.facebook.messaging.xma.template.plugins.core.media.blurredvideo;

import android.graphics.RectF;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.xma.template.plugins.core.media.video.GenericXmaSinglePlayableMedia;
import com.facebook.video.engine.api.VideoDataSource;
import com.google.common.collect.ImmutableList;
import p000X.AE1;
import p000X.AbstractC165607oQ;
import p000X.AbstractC272018e;
import p000X.C0C4;
import p000X.C118265hN;
import p000X.C119085j7;
import p000X.C138736ef;
import p000X.C181488gO;
import p000X.C186908qo;
import p000X.C24750yX;
import p000X.C41681s6;
import p000X.C45V;
import p000X.C58462jc;
import p000X.C8Z6;
import p000X.C9HB;
import p000X.C9Q3;
import p000X.ITB;
import p000X.InterfaceC22305AjS;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class GenericXmaBlurredSinglePlayable extends GenericXmaSinglePlayableMedia {
    public FbUserSession A00;
    public InterfaceC22305AjS A01;
    public C181488gO A02;

    public final C9Q3 A01(C41681s6 c41681s6) {
        C138736ef c138736efAyI;
        C119085j7 c119085j7A0w;
        String strA15;
        InterfaceC22305AjS interfaceC22305AjS = this.A01;
        if ((interfaceC22305AjS instanceof C118265hN) && (c138736efAyI = ((C118265hN) interfaceC22305AjS).AyI()) != null) {
            AbstractC272018e.A05(164122);
            String strA0t = c138736efAyI.A0t(752641086);
            if (strA0t != null && (c119085j7A0w = c138736efAyI.A0w()) != null && (strA15 = AbstractC165607oQ.A15(c119085j7A0w)) != null) {
                int iA04 = AbstractC165607oQ.A04(c119085j7A0w);
                int iA05 = AbstractC165607oQ.A05(c119085j7A0w);
                if (c138736efAyI.A0m() != null) {
                    c138736efAyI.A0L(-1421463617, C58462jc.class, -1912895114);
                    int intValue = c138736efAyI.getIntValue(115581542);
                    C9HB c9hb = new C9HB();
                    c9hb.A05 = strA0t;
                    c9hb.A04 = strA15;
                    c9hb.A01 = iA04;
                    c9hb.A03 = iA05;
                    c9hb.A00 = iA05 / iA04;
                    c9hb.A02 = intValue;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ITB itbA00 = A00(c41681s6, interfaceC22305AjS);
                    AbstractC272018e.A05(164121);
                    FbUserSession fbUserSession = this.A00;
                    C24750yX.A0G(fbUserSession, 1);
                    AE1 ae1 = new AE1();
                    ae1.A00 = fbUserSession;
                    ae1.A02 = c41681s6;
                    ae1.A03 = c9hb;
                    ae1.A01 = itbA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C181488gO c181488gO = this.A02;
                    int i = c9hb.A02;
                    int i2 = c9hb.A03;
                    int i3 = c9hb.A01;
                    RectF rectF = VideoDataSource.A0D;
                    C45V c45v = new C45V();
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(c9hb.A05);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    c45v.A03 = uriA04;
                    VideoAttachmentData videoAttachmentData = new VideoAttachmentData(null, null, null, null, null, null, null, null, null, null, null, null, null, ImmutableList.m411of((Object) new VideoDataSource(c45v)), 0, 0, i, -1, 0, 0, i3, 0, 0, 0, i2, false, false, false);
                    C8Z6 c8z6 = new C8Z6(c181488gO);
                    c8z6.A02 = videoAttachmentData;
                    return C186908qo.A06(fbUserSession, c41681s6, ae1, new C181488gO(c8z6));
                }
            }
        }
        return null;
    }
}
