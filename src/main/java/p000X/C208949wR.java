package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.9wR */
/* loaded from: classes5.dex */
public final class C208949wR {
    public C273418w A00;
    public C9c6 A01;
    public C0K4 A02;

    public static final C9c6 A00(C9T8 c9t8, Integer num) {
        Object next;
        Iterator it = AbstractC066207a.A09(0, C18N.A04(c9t8)).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (c9t8.mResultSet.getInteger(AnonymousClass001.A01(next), 0) == (1 - num.intValue() != 0 ? 2 : 1)) {
                break;
            }
        }
        Number number = (Number) next;
        if (number == null) {
            return null;
        }
        int iIntValue = number.intValue();
        String string = c9t8.mResultSet.getString(iIntValue, 1);
        C24750yX.A0C(string);
        C24750yX.A0C(c9t8.mResultSet.getString(iIntValue, 2));
        C24750yX.A0C(c9t8.mResultSet.getString(iIntValue, 5));
        C9c6 c9c6 = new C9c6();
        c9c6.A00 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9c6;
    }

    public void A01(InterfaceC22038Aea interfaceC22038Aea) {
        MailboxFeature mailboxFeature = (MailboxFeature) this.A02.getValue();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C187678sK(mailboxFeature, mailboxFutureImplA04, 5), false);
        mailboxFutureImplA04.addResultCallback(new C187678sK(interfaceC22038Aea, this, 9));
    }
}
