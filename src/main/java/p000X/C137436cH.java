package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6cH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137436cH {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C137426cG A02;
    public final /* synthetic */ C137416cF A03;

    public C137436cH(C0X0 c0x0, FbUserSession fbUserSession, C137426cG c137426cG, C137416cF c137416cF) {
        this.A03 = c137416cF;
        this.A01 = fbUserSession;
        this.A00 = c0x0;
        this.A02 = c137426cG;
    }

    public void A00(QuickReplyItem quickReplyItem, ThreadKey threadKey) {
        C137416cF c137416cF = this.A03;
        ((C30405ELp) C273418w.A0D(c137416cF.A0E)).A01(this.A00, this.A01, new C28080DLa(this.A02), quickReplyItem, c137416cF.A02, threadKey);
    }
}
