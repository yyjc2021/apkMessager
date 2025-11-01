package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.5LH */
/* loaded from: classes4.dex */
public final class C5LH {
    public C22C A00;
    public InterfaceC76223ei A01;
    public C5LI A02;

    public final C22I A00(EnumC118325hV enumC118325hV, Integer num, String str) {
        C24750yX.A0G(num, 2);
        C22I c22i = new C22I();
        C5LI c5li = this.A02;
        Integer numValueOf = Integer.valueOf(enumC118325hV.f384id);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c5li, 2);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new Ns4(c5li, mailboxFutureImplA04, numValueOf, str, 2));
        mailboxFutureImplA04.addResultCallback(new C22406Al6(c22i, 2));
        return c22i;
    }

    public final C22I A01(EnumC118325hV enumC118325hV, String str, String str2) {
        C24750yX.A0G(str, 0);
        C22I c22i = new C22I();
        C5LI c5li = this.A02;
        Integer numValueOf = Integer.valueOf(enumC118325hV.f384id);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c5li, 2);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new DTB(mailboxFutureImplA04, c5li, numValueOf, str, str2, 1));
        mailboxFutureImplA04.addResultCallback(new C22406Al6(c22i, 3));
        return c22i;
    }

    public final C22I A02(EnumC118325hV enumC118325hV, String str, String str2) {
        C22I c22i = new C22I();
        C5LI c5li = this.A02;
        Integer numValueOf = Integer.valueOf(enumC118325hV.f384id);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c5li);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new DTB(mailboxFutureImplA04, c5li, numValueOf, str, str2, 0));
        mailboxFutureImplA04.addResultCallback(new C22406Al6(c22i, 4));
        return c22i;
    }

    public final C22I A03(EnumC118325hV enumC118325hV, String str, String str2, String str3, long j) {
        int iA04 = AbstractC93754aD.A04(enumC118325hV, str, 0);
        C22I c22i = new C22I();
        C5LI c5li = this.A02;
        Integer numValueOf = Integer.valueOf(enumC118325hV.f384id);
        Long lValueOf = Long.valueOf(j);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c5li, iA04);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59059ThY(mailboxFutureImplA04, c5li, numValueOf, lValueOf, str, str2, str3));
        mailboxFutureImplA04.addResultCallback(new C22406Al6(c22i, 6));
        return c22i;
    }
}
