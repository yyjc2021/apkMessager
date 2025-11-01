package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Ar2 */
/* loaded from: classes6.dex */
public final class C22751Ar2 extends MutableLiveData {
    public C22752Ar3 A00;
    public final C273418w A02 = AbstractC22354AkF.A0F();
    public final C273418w A04 = C273518x.A00(16414);
    public final C273418w A05 = C273518x.A00(82554);
    public final C273418w A01 = C273318u.A00(82925);
    public final C273418w A03 = C273518x.A00(101294);
    public final Function1 A07 = new C22395Akv(this, 19);
    public final AtomicReference A06 = new AtomicReference();

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        DTP dtp = (DTP) C273418w.A0D(this.A01);
        Function1 function1 = this.A07;
        C24750yX.A0G(function1, 0);
        dtp.A00 = function1;
        FbUserSession fbUserSessionA0K = C18P.A0K();
        C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A06(fbUserSessionA0K, 65699);
        C273418w.A0G(this.A05);
        boolean zA1X = C18N.A1X(C1CO.A0B(fbUserSessionA0K, 0), 36320283567734958L);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C22493AmX(1, c52742Wq, new C22752Ar3(c52742Wq, interfaceExecutorC879147rA0P), mailboxFutureImplA04, zA1X));
        mailboxFutureImplA04.addResultCallback(C273418w.A0E(this.A04), C22388Ako.A00(this, 56));
        AbstractC22357AkI.A0G(this.A02).A00(this, new BVK((List) this.A06.get()));
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        C22752Ar3 c22752Ar3 = this.A00;
        if (c22752Ar3 != null) {
            c22752Ar3.DGk();
        }
        this.A00 = null;
    }
}
