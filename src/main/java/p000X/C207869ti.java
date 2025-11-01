package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.Iterator;

/* renamed from: X.9ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C207869ti {
    public FbUserSession A00;
    public C273418w A01;
    public InterfaceC55676Rmd A02;
    public C54003QlR A03;
    public C209229xB A04;

    public static final void A00(C207869ti c207869ti) {
        C54003QlR c54003QlR = c207869ti.A03;
        if (c54003QlR == null) {
            c207869ti.A04.A00();
            return;
        }
        long jA04 = c54003QlR.A04();
        long jA03 = c54003QlR.A03();
        A62 a62 = c207869ti.A04.A00;
        if (jA04 < 0) {
            MediaResource mediaResource = a62.A04;
            if (mediaResource == null) {
                return;
            }
            C199429ba c199429ba = a62.A01;
            if (c199429ba != null) {
                long j = mediaResource.A08;
                Iterator it = c199429ba.A00.iterator();
                while (it.hasNext()) {
                    ((InterfaceC22247AiR) it.next()).CKi(j, j);
                }
                return;
            }
        } else {
            C199429ba c199429ba2 = a62.A01;
            if (c199429ba2 != null) {
                Iterator it2 = c199429ba2.A00.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC22247AiR) it2.next()).CKi(jA04, jA03);
                }
                return;
            }
        }
        C24750yX.A0O("callback");
        throw C0RU.createAndThrow();
    }
}
