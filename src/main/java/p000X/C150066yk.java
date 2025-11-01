package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import java.io.IOException;

/* renamed from: X.6yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150066yk implements InterfaceC30102E8o {
    public final Context A00;
    public final FbUserSession A01;
    public final C150006ye A05;
    public final C273418w A04 = C273518x.A00(68224);
    public final C273418w A02 = C273518x.A00(49287);
    public final C273418w A03 = C273518x.A00(66715);

    public C150066yk(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A05 = (C150006ye) AbstractC272018e.A07(context, 67170);
    }

    @Override // p000X.InterfaceC30102E8o
    public Message A4r(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) throws IOException {
        C24750yX.A0I(interfaceC164647mX, threadKey);
        if (interfaceC164647mX instanceof C6BT) {
            C6BT c6bt = (C6BT) interfaceC164647mX;
            String strA00 = c6bt.A0A;
            if (strA00 == null) {
                strA00 = C51X.A00(this.A04);
            }
            C5VS c5vsA00 = C5VS.A00();
            c5vsA00.A03(c6bt.A01);
            c5vsA00.A07(C5VO.A04);
            c5vsA00.A0Z = new MediaResourceSendSource(C5VY.A0A, C5VZ.A02);
            c5vsA00.A06(C5VT.A0S);
            c5vsA00.A08 = c6bt.A00;
            c5vsA00.A0x = "audio/mpeg";
            c5vsA00.A0z = strA00;
            c5vsA00.A0K = threadKey;
            c5vsA00.A0a = c6bt.A02;
            C5VN c5vn = (C5VN) C273418w.A0D(this.A02);
            FbUserSession fbUserSession = this.A01;
            c5vn.A0C(fbUserSession, c5vsA00);
            MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
            C273418w.A0G(this.A03);
            if (C183888l0.A00(mediaResourceA0p)) {
                ((C131646Hq) AbstractC272018e.A05(66050)).A00(fbUserSession, threadKey).DCr(mediaResourceA0p);
                return this.A05.A00(fbUserSession, threadKey, mediaResourceA0p, AbstractC156447Ve.A00(interfaceC164647mX), strA00);
            }
            C18960nH.A0G("AudioMessageToSyncAdapter", "Audio clip does not have supported scheme.");
        }
        return null;
    }
}
