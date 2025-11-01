package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.LLi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45040LLi extends MutableLiveData {
    public long A00;
    public LiveData A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C46117Lql A06;
    public InterfaceC76223ei A07;
    public Long A08;
    public String A09;

    public static final void A00(C46117Lql c46117Lql, C45040LLi c45040LLi) {
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c45040LLi.A04);
        String str = c45040LLi.A09;
        Long l = c45040LLi.A08;
        Object obj = c46117Lql.A00;
        L7P l7p = new L7P(c46117Lql, c45040LLi, 21);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, l7p);
        if (interfaceExecutorC879147rARm.CtE(new GxG(obj, l, mailboxFeatureA0Z, mailboxFutureImplA06, str, 9))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    public static final void A01(C45040LLi c45040LLi) {
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c45040LLi.A04);
        String str = c45040LLi.A09;
        Long l = c45040LLi.A08;
        L8H l8h = new L8H(c45040LLi, 27);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, l8h);
        if (interfaceExecutorC879147rARm.CtE(new Ns8(mailboxFeatureA0Z, l, mailboxFutureImplA06, str, 9))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    public boolean A02(boolean z) {
        C46117Lql c46117Lql = this.A06;
        boolean z2 = c46117Lql.A03;
        boolean z3 = c46117Lql.A02;
        String str = c46117Lql.A01;
        if (z2 || !z3) {
            return false;
        }
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A04);
        long j = this.A00;
        String str2 = this.A09;
        Long l = this.A08;
        C49635Nrv c49635Nrv = new C49635Nrv(4, this, z);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c49635Nrv);
        if (!interfaceExecutorC879147rA0P.CtE(new C59071Thk(mailboxFeatureA0Z, mailboxFutureImplA04, mailboxFutureImplA06, l, str2, str, 1, j))) {
            mailboxFutureImplA04.cancel(false);
            mailboxFutureImplA06.cancel(false);
        }
        return true;
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        ((C23K) C273418w.A0D(this.A05)).A00(this.A07);
        if (A02(false)) {
            return;
        }
        A01(this);
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        ((C23K) C273418w.A0D(this.A05)).A01(this.A07);
    }
}
