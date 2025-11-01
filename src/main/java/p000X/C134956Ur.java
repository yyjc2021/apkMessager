package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.6Ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134956Ur implements InterfaceC21992Adp {
    public final C273418w A00 = C273518x.A00(67268);
    public final FbUserSession A01;
    public final InterfaceC162627j2 A02;

    public C134956Ur(FbUserSession fbUserSession, InterfaceC162627j2 interfaceC162627j2) {
        this.A01 = fbUserSession;
        this.A02 = interfaceC162627j2;
    }

    @Override // p000X.InterfaceC21992Adp
    public void CTV(View view, Message message, ThreadSummary threadSummary) {
        ParticipantInfo participantInfo = message.A0L;
        if (participantInfo == null) {
            throw AnonymousClass001.A0O();
        }
        UserKey userKey = participantInfo.A0G;
        User userA00 = ((C48332Ba) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 65744)).A00(userKey);
        if (userA00 == null || !userA00.A1s) {
            C273418w.A0G(this.A00);
            if (C8XI.A00(message) == null) {
                Boolean bool = message.A1F;
                if (bool == null || !bool.booleanValue() || C2TH.A07(threadSummary)) {
                    InterfaceC162627j2 interfaceC162627j2 = this.A02;
                    C24750yX.A0F(userKey);
                    interfaceC162627j2.CrZ(view, userKey);
                }
            }
        }
    }
}
