package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.message.multiselect.event.ExitBulkDeleteEvent;

/* loaded from: classes8.dex */
public final class KI1 implements UAM {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C146766t7 A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C137236bs A03;
    public final /* synthetic */ C146906tL A04;

    public KI1(FbUserSession fbUserSession, C146766t7 c146766t7, ThreadKey threadKey, C137236bs c137236bs, C146906tL c146906tL) {
        this.A03 = c137236bs;
        this.A01 = c146766t7;
        this.A00 = fbUserSession;
        this.A02 = threadKey;
        this.A04 = c146906tL;
    }

    @Override // p000X.UAM
    public void BPd() {
        AbstractC167517se.A02(this.A03, ExitBulkDeleteEvent.A00);
    }

    @Override // p000X.UAM
    public void BeZ() {
        AbstractC167517se.A02(this.A03, ExitBulkDeleteEvent.A00);
    }

    @Override // p000X.UAM
    public void Bqq() {
        C146766t7.A00(this.A01, this.A02, "bottom_sheet_dialog_cancel", null, AbstractC93754aD.A0A((Number) this.A04.A00));
    }
}
