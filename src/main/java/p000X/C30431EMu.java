package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.EMu */
/* loaded from: classes7.dex */
public final class C30431EMu extends MutableLiveData {
    public Context A00;
    public MutableLiveData A01;
    public Observer A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C30435EMy A0H;
    public EnumC28201Db A0I;
    public ThreadKey A0J;
    public C114295Yt A0K;
    public InterfaceC76223ei A0L;
    public AtomicBoolean A0M;
    public AtomicReference A0N;
    public C0K4 A0O;
    public boolean A0P;
    public boolean A0Q;

    public static final void A00(C30431EMu c30431EMu, boolean z) {
        C02M.A05("ChannelListResource.fetchChannelListAndLiveUpdate", -2040397354);
        if (z) {
            try {
                C22G c22gA0G = AbstractC22357AkI.A0G(c30431EMu.A0B);
                List list = (List) c30431EMu.A0N.get();
                if (list == null) {
                    list = C17700kr.A00;
                }
                c22gA0G.A00(c30431EMu, new S1V(list));
            } catch (Throwable th) {
                C02M.A00(1471748074);
                throw th;
            }
        }
        EnumC28201Db enumC28201Db = c30431EMu.A0I;
        Integer numValueOf = enumC28201Db != null ? Integer.valueOf(enumC28201Db.value) : null;
        C114295Yt c114295Yt = c30431EMu.A0K;
        String str = EnumC28011By.A0E.dbName;
        C24750yX.A0C(str);
        Long lA0j = AbstractC165617oR.A0j(c30431EMu.A0J);
        boolean z2 = c30431EMu.A0Q;
        boolean z3 = c30431EMu.A0P;
        C30435EMy c30435EMy = c30431EMu.A0H;
        C24750yX.A0G(c30435EMy, 28);
        C1TG c1tg = (C1TG) C273418w.A0D(c114295Yt.A00);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1tg, 1);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new EKE(mailboxFutureImplA04, c1tg, lA0j, numValueOf, str, null, null, Integer.MAX_VALUE, true, false, false, z2, false, true, false, false, false, false, false, false, z3, false, false), false);
        mailboxFutureImplA04.addResultCallback(new ED3(new C186618qK(c30435EMy, 8), 7));
        C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(c30431EMu.A0C);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c52742Wq, 0);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
        C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, EDK.A01(c52742Wq, mailboxFutureImplA042, 3), false);
        C02M.A00(791196728);
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        ((C30434EMx) C18N.A0q(this.A0O)).A01.ATV();
        if (!C18N.A1X(C22937Au9.A01((C22937Au9) C273418w.A0D(this.A05)), 36314786018501444L)) {
            ((C52742Wq) C273418w.A0D(this.A0C)).A0G(null, AbstractC22361AkM.A0c(this.A0E), this.A0J.A0w());
        }
        AbstractC45281yp.A00(this.A0L, AbstractC22356AkH.A0Z(this.A0F));
        MutableLiveData mutableLiveData = this.A01;
        if (mutableLiveData != null) {
            mutableLiveData.observeForever(this.A02);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        C24750yX.A0C(this.A0O.getValue());
        AbstractC45281yp.A01(this.A0L, AbstractC22356AkH.A0Z(this.A0F));
        MutableLiveData mutableLiveData = this.A01;
        if (mutableLiveData != null) {
            mutableLiveData.removeObserver(this.A02);
        }
    }
}
