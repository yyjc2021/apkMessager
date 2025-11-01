package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.memberlist.model.ParticipantsListSource;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.AxR */
/* loaded from: classes6.dex */
public final class C23115AxR extends MutableLiveData {
    public Context A00;
    public FbUserSession A01;
    public C22G A02;
    public ThreadKey A03;
    public ParticipantsListSource A04;
    public C26976Cme A05;
    public InterfaceC76223ei A06;
    public String A07;
    public boolean A08;
    public boolean A09;

    public static final void A00(FbUserSession fbUserSession, C23115AxR c23115AxR) {
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A04(c23115AxR.A00, fbUserSession, 68617);
        long jA0w = c23115AxR.A03.A0w();
        int i = c23115AxR.A04.value;
        C22388Ako c22388AkoA00 = C22388Ako.A00(c23115AxR, 110);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA00);
        if (interfaceExecutorC879147rARm.CtE(new DT1(i, 5, jA0w, mailboxFeature, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        ((C23K) AbstractC29061Hl.A04(this.A00, this.A01, 66145)).A00(this.A06);
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        ((C23K) AbstractC29061Hl.A04(this.A00, this.A01, 66145)).A01(this.A06);
    }
}
