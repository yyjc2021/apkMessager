package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.CtX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27367CtX {
    public long A00;
    public Context A01;
    public LiveData A02;
    public MutableLiveData A03;
    public C273418w A04;
    public C273418w A05;
    public BT0 A06;
    public C25751CBp A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public static final void A00(FbUserSession fbUserSession, BT0 bt0, C27367CtX c27367CtX) {
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 82862);
        long j = c27367CtX.A00;
        String str = bt0.A00;
        C22463Am3 c22463Am3A00 = C22463Am3.A00(fbUserSession, c27367CtX, 65);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22463Am3A00);
        if (interfaceExecutorC879147rARm.CtE(new C59013Tgk(mailboxFeatureA0Z, mailboxFutureImplA06, str, 4, j))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
