package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class CAh extends AbstractC63362tn {
    public static final Set A07 = C18N.A13("temp_message_attachment_list_interventions_for_media_ids");
    public ThreadKey A00;
    public ArrayList A01;
    public Function1 A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C0K4 A06;

    public CAh(FbUserSession fbUserSession) {
        super(A07);
        this.A03 = fbUserSession;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 16585);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 66937);
        this.A06 = AnonymousClass016.A01(new C29680DwZ(this, 19));
    }

    private final void A00() {
        try {
            C9T0 c9t0 = (C9T0) C273418w.A0D(this.A05);
            ThreadKey threadKey = this.A00;
            String str = "threadKey";
            if (threadKey != null) {
                int iA00 = C5SD.A00(threadKey);
                ThreadKey threadKey2 = this.A00;
                if (threadKey2 != null) {
                    long jA0x = threadKey2.A0x();
                    ArrayList arrayList = this.A01;
                    if (arrayList != null) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String strAyR = ((MediaMessageItem) it.next()).AyR();
                            if (strAyR != null) {
                                arrayListA0t.add(strAyR);
                            }
                        }
                        List listA0i = AbstractC12100Xa.A0i(arrayListA0t);
                        C22388Ako c22388AkoA00 = C22388Ako.A00(this, 83);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c9t0.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA00);
                        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new Th4(iA00, 7, jA0x, c9t0, listA0i, mailboxFutureImplA06), false);
                        return;
                    }
                    str = "mediaMessageItems";
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        } catch (Exception e) {
            C18960nH.A0H("InterventionsDataSource", "Failed to handle stored procedure change", e);
        }
    }

    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        A00();
    }

    public final void A02() {
        this.A02 = null;
        if (C18P.A1Z(this.A06)) {
            AbstractC45281yp.A01(this, AbstractC22356AkH.A0Z(this.A04));
        }
    }

    public final void A03(Function1 function1) {
        if (C18P.A1Z(this.A06)) {
            this.A02 = function1;
            A00();
            AbstractC45281yp.A00(this, AbstractC22356AkH.A0Z(this.A04));
        }
    }
}
