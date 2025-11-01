package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes6.dex */
public final class D55 {
    public InterfaceC76223ei A00;
    public InterfaceC76223ei A01;
    public final FbUserSession A05;
    public final C273418w A07;
    public final C273418w A08;
    public final Context A0A;
    public final C273418w A06 = AbstractC22354AkF.A0F();
    public final MutableLiveData A03 = AbstractC22352AkD.A0A();
    public final C273418w A09 = AbstractC22354AkF.A0J();
    public final MutableLiveData A02 = AbstractC22352AkD.A0B(C17700kr.A00);
    public final MutableLiveData A04 = AbstractC22352AkD.A0A();

    public D55(FbUserSession fbUserSession, Context context) {
        this.A05 = fbUserSession;
        this.A0A = context;
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 65699);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 16585);
    }

    public static final void A00(Pj8 pj8, D55 d55, Long l, Long l2, String str, String str2, String str3, List list, List list2, List list3, boolean z, boolean z2) {
        AbstractC93754aD.A1L(str, list);
        AbstractC165637oT.A1O(pj8, list3);
        int i = z ? 2 : 1;
        C22388Ako c22388AkoA00 = C22388Ako.A00(d55, 37);
        C0M4 c0m4 = ((Cxj) AbstractC93744aC.A0a(83049)).A00.A00;
        C18N.A0W(c0m4).markerStart(231282666);
        C18N.A0W(c0m4).markerAnnotate(231282666, ECE.A00(166), "standalone_community");
        C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(d55.A07);
        String str4 = pj8.mValue;
        Integer numValueOf = Integer.valueOf(i);
        Boolean boolValueOf = Boolean.valueOf(z2);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA00);
        if (interfaceExecutorC879147rARm.CtE(new C59095Ti8(c52742Wq, mailboxFutureImplA06, boolValueOf, numValueOf, l, l2, str, str2, str3, str4, list, list2, list3))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    @NeverInline
    public final void A01(long j) {
        this.A00 = new C28264DSk(this, j);
        C4GJ c4gjA0Z = AbstractC22356AkH.A0Z(this.A08);
        InterfaceC76223ei interfaceC76223ei = this.A00;
        C24750yX.A0K(interfaceC76223ei, "null cannot be cast to non-null type com.facebook.msys.mca.Mailbox.StoredProcedureChangedListener");
        AbstractC45281yp.A00(interfaceC76223ei, c4gjA0Z);
    }

    public final void A02(long j) {
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A07);
        PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(this.A09).A00("369054765319706");
        C28270DSq c28270DSq = new C28270DSq(this, j, 0);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c28270DSq);
        if (interfaceExecutorC879147rA0P.CtE(new C35646Gwv(11, j, privacyContextA00, mailboxFeatureA0Z, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
