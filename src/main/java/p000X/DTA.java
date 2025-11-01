package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.odinusecases.metaai.psi.m4a.M4APSIAppJob;
import java.util.List;

/* loaded from: classes6.dex */
public final class DTA implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C4GJ A02;
    public final /* synthetic */ M4APSIAppJob A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ boolean A05;

    public DTA(C273418w c273418w, C4GJ c4gj, M4APSIAppJob m4APSIAppJob, List list, int i, boolean z) {
        this.A02 = c4gj;
        this.A00 = i;
        this.A03 = m4APSIAppJob;
        this.A05 = z;
        this.A04 = list;
        this.A01 = c273418w;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        CUI cui = (CUI) obj;
        Number number = cui.A01;
        List list = cui.A03;
        if (number == null || list == null || list.isEmpty()) {
            return;
        }
        C4GJ c4gj = this.A02;
        MailboxFutureImpl mailboxFutureImplA01 = new C101754p6(c4gj).A01();
        int i = this.A00;
        M4APSIAppJob m4APSIAppJob = this.A03;
        boolean z = this.A05;
        mailboxFutureImplA01.addResultCallback(new DTM(this.A01, c4gj, m4APSIAppJob, number, list, this.A04, i, z));
    }
}
