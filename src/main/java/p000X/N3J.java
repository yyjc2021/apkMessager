package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class N3J {
    public long A00;
    public MutableLiveData A01;
    public C22G A02;
    public C46256Lv8 A03;
    public C273418w A04;
    public C273418w A05;
    public InterfaceC76223ei A06;

    public static final void A00(MutableLiveData mutableLiveData, N3J n3j, long j) {
        C46256Lv8 c46256Lv8 = n3j.A03;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46256Lv8.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new LBQ(3, j, c46256Lv8, mailboxFutureImplA04), false);
        mailboxFutureImplA04.Cwv(C273418w.A0E(n3j.A04)).D4A(new C28276DSw(18, j, mutableLiveData, n3j));
    }

    public final MutableLiveData A01(long j) {
        synchronized (this) {
            if (j == this.A00) {
                return this.A01;
            }
            this.A00 = j;
            MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(ImmutableList.m410of());
            this.A01 = mutableLiveDataA0B;
            A00(mutableLiveDataA0B, this, j);
            return mutableLiveDataA0B;
        }
    }

    public final synchronized void A02() {
        if (this.A06 != null) {
            A03();
        }
        LCY lcy = new LCY(this, 0);
        this.A06 = lcy;
        AbstractC45281yp.A00(lcy, AbstractC22356AkH.A0Z(this.A05));
    }

    public final synchronized void A03() {
        InterfaceC76223ei interfaceC76223ei = this.A06;
        if (interfaceC76223ei != null) {
            AbstractC45281yp.A01(interfaceC76223ei, AbstractC22356AkH.A0Z(this.A05));
            this.A06 = null;
        }
    }
}
