package p000X;

import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.msys.mca.MailboxCallback;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Gxf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35656Gxf implements MailboxCallback {

    /* renamed from: $t */
    public final int f1989$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;
    public final boolean A06;

    public C35656Gxf(Message message, GTG gtg, C51R c51r, C5WZ c5wz, String str, String str2, int i, boolean z) {
        this.f1989$t = i;
        this.A00 = gtg;
        this.A01 = message;
        this.A04 = str;
        this.A06 = z;
        this.A05 = str2;
        this.A02 = c5wz;
        this.A03 = c51r;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public final void onCompletion(Object obj) {
        int i = this.f1989$t;
        GTG gtg = (GTG) this.A00;
        Message message = (Message) this.A01;
        if (i == 0) {
            String str = this.A04;
            boolean z = this.A06;
            String str2 = this.A05;
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) this.A02;
            C51R c51r = (C51R) this.A03;
            List list = ((C32644FTe) obj).A00;
            MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) gtg.A0P.get();
            String str3 = message.A1g;
            messagingPerformanceLogger.A0p(str3, "send_api_end");
            GTG.A0J(gtg, "Something's wrong with sending image message", list != null ? (String) C18N.A0p(list) : null);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    GTG.A0E(message.A0V, gtg, c51r, abstractC187088rA, (String) it.next(), str, "image", str2, z);
                }
                if (str3 != null) {
                    Iterator it2 = ((C118425hg) gtg.A0U.get()).A00.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC22039Aeb) it2.next()).CgG(str3, list);
                    }
                    return;
                }
                return;
            }
            return;
        }
        String str4 = this.A04;
        boolean z2 = this.A06;
        String str5 = this.A05;
        AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) this.A02;
        C51R c51r2 = (C51R) this.A03;
        FW8 fw8 = (FW8) obj;
        String str6 = fw8.A00;
        GTG.A0C(message, gtg, "send_api_end");
        GTG.A0J(gtg, fw8.A01, str6);
        String str7 = message.A1g;
        if (str6 != null) {
            GTG.A0E(message.A0V, gtg, c51r2, abstractC187088rA2, str6, str4, "image", str5, z2);
            if (str7 != null) {
                C118425hg c118425hg = (C118425hg) gtg.A0U.get();
                List listAsList = Arrays.asList(str6);
                C24750yX.A0G(listAsList, 1);
                Iterator it3 = c118425hg.A00.iterator();
                while (it3.hasNext()) {
                    ((InterfaceC22039Aeb) it3.next()).CgG(str7, listAsList);
                }
            }
        }
    }
}
