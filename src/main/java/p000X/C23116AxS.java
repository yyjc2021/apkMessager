package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.AxS */
/* loaded from: classes6.dex */
public final class C23116AxS extends MutableLiveData {
    public int A00;
    public long A01;
    public Context A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public BTQ A07;
    public InterfaceC76223ei A08;
    public Integer A09;
    public Long A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0053 A[PHI: r21
      0x0053: PHI (r21v2 int) = (r21v0 int), (r21v3 int) binds: [B:28:0x0051, B:26:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C23116AxS c23116AxS) {
        int i;
        Long lA12;
        String str = c23116AxS.A0J ? null : c23116AxS.A0B;
        long j = c23116AxS.A01;
        AbstractC12100Xa.A0b(", ", "", "", (Iterable) c23116AxS.A07.A02, null, -1);
        C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A06(c23116AxS.A03, 65699);
        boolean zContains = ((List) c23116AxS.A07.A00).contains(CL8.A03);
        boolean z = c23116AxS.A0H;
        boolean z2 = c23116AxS.A0I;
        boolean z3 = c23116AxS.A0E;
        int i2 = c23116AxS.A00;
        BTQ btq = c23116AxS.A07;
        List list = (List) btq.A02;
        ThreadKey threadKey = (ThreadKey) btq.A01;
        if (threadKey != null) {
            i = 5;
            if (c23116AxS.A09 != C0RG.A0j) {
                i = 0;
                lA12 = threadKey != null ? AbstractC165607oQ.A12(threadKey) : null;
            }
        }
        Long l = c23116AxS.A0A;
        PrivacyContext privacyContextA0c = AbstractC22361AkM.A0c(c23116AxS.A06);
        C22388Ako c22388AkoA00 = C22388Ako.A00(c23116AxS, 59);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA00);
        if (interfaceExecutorC879147rARm.CtE(new C59098TiB(c52742Wq, mailboxFutureImplA06, privacyContextA0c, lA12, l, str, list, i2, i, j, zContains, z, z2, z3))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    public void A01() {
        if (this.A09 != C0RG.A0C) {
            ((C52742Wq) AbstractC29061Hl.A06(this.A03, 65699)).A0H(C22388Ako.A00(this, 57), AbstractC22361AkM.A0c(this.A06), this.A01, this.A00);
        }
    }

    public void A02() {
        long j = this.A01;
        if (Long.valueOf(j).equals(0)) {
            C273418w.A06(this.A04).DBI("MemberListResource", "communityId is not initialized");
        } else if (!this.A0G && this.A0F) {
            List list = (List) this.A07.A00;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AnonymousClass001.A1J(arrayListA1R, ((CL8) it.next()).valueForMailbox);
            }
            AbstractC12100Xa.A0b(", ", "", "", arrayListA1R, null, -1);
            AbstractC12100Xa.A0b(", ", "", "", (Iterable) this.A07.A02, null, -1);
            C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A06(this.A03, 65699);
            boolean z = this.A0D;
            String str = this.A0C;
            String str2 = this.A0B;
            int i = this.A00;
            BTQ btq = this.A07;
            ThreadKey threadKey = (ThreadKey) btq.A01;
            Long lA0j = threadKey != null ? AbstractC165617oR.A0j(threadKey) : null;
            List list2 = (List) btq.A02;
            Long l = this.A0A;
            PrivacyContext privacyContextA0c = AbstractC22361AkM.A0c(this.A06);
            C22388Ako c22388AkoA00 = C22388Ako.A00(this, 58);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388AkoA00);
            if (interfaceExecutorC879147rA0P.CtE(new C59097TiA(c52742Wq, mailboxFutureImplA06, privacyContextA0c, false, lA0j, l, str, str2, null, arrayListA1R, list2, i, j, z))) {
                return;
            }
            mailboxFutureImplA06.cancel(false);
            return;
        }
        A00(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(BTQ btq, Integer num, Long l, int i, boolean z) {
        C24750yX.A0G(btq, 0);
        this.A0C = "";
        this.A0G = false;
        this.A0F = true;
        this.A0B = "";
        this.A00 = i;
        this.A0J = z;
        this.A09 = num;
        this.A07 = btq;
        this.A0A = l;
        List list = (List) btq.A00;
        int size = list.size();
        this.A0D = false;
        this.A0H = false;
        this.A0I = false;
        this.A0E = false;
        boolean z2 = true;
        if (list.contains(CL8.A03)) {
            if (list.size() != 1) {
                throw AnonymousClass001.A0P("ALL_MEMBERS fetch type cannot exist with other roles types.");
            }
            return;
        }
        if (size != 1) {
            z2 = false;
        } else if (list.contains(CL8.A04)) {
            this.A0E = true;
            return;
        } else if (!list.contains(CL8.A02)) {
        }
        this.A0D = z2;
        this.A0H = list.contains(CL8.A02);
        this.A0I = list.contains(CL8.A05);
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        AbstractC45281yp.A00(this.A08, (C4GJ) AbstractC29061Hl.A06(this.A03, 16585));
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        AbstractC45281yp.A01(this.A08, (C4GJ) AbstractC29061Hl.A06(this.A03, 16585));
    }
}
