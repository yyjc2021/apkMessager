package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.MailboxRequestDataEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.RequestFetch;
import com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.ThreadSourceDataProcessingEnd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5Ne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C112135Ne {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final ThreadKey A05;
    public final FbUserSession A06;
    public final InterfaceC36410HRk A07;

    public C112135Ne(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A06 = fbUserSession;
        this.A05 = threadKey;
        C273418w c273418wA00 = C273318u.A00(69014);
        this.A03 = c273418wA00;
        this.A01 = C273518x.A00(66918);
        this.A04 = C273318u.A00(66060);
        c273418wA00.A00.get();
        this.A07 = new C112155Ng(threadKey);
        this.A02 = C273518x.A00(66919);
        this.A00 = C273518x.A00(32951);
    }

    public static final List A00(InterfaceC165077nI interfaceC165077nI) {
        Integer numValueOf;
        C09710Mg c09710Mg = new C09710Mg(interfaceC165077nI.getCount() - 1, 0, -1);
        ArrayList arrayList = new ArrayList();
        Iterator it = c09710Mg.iterator();
        while (it.hasNext()) {
            String strB31 = interfaceC165077nI.B31(((AbstractC09700Me) it).A00());
            if (strB31 != null && strB31.length() != 0 && (numValueOf = Integer.valueOf(strB31.hashCode())) != null) {
                arrayList.add(numValueOf);
            }
        }
        return arrayList;
    }

    public static final void A01(C112135Ne c112135Ne, String str, int i, int i2) {
        ((MessagingPerformanceLogger) c112135Ne.A01.A00.get()).A0S(i, str);
        ((C112185Nj) c112135Ne.A04.A00.get()).A01(i2, i, str);
        synchronized (c112135Ne.A02.A00.get()) {
        }
    }

    public void A02(int i, int i2) {
        ((C112185Nj) this.A04.A00.get()).A01(i2, i, "tv_data_processing_end");
        C25W.A01(null, new ThreadSourceDataProcessingEnd(i));
        ((C4H1) this.A00.A00.get()).A01(this.A05, "MsysMailboxThreadSourceLogger onThreadViewDataProcessingEnd");
    }

    public void A03(InterfaceC165077nI interfaceC165077nI) {
        if (interfaceC165077nI != null) {
            Iterator it = A00(interfaceC165077nI).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                InterfaceC36410HRk interfaceC36410HRk = this.A07;
                AbstractC113835Vp.A00(interfaceC36410HRk, "SET_AND_NOTIFY_RECEIVED_RESULT", iIntValue);
                interfaceC36410HRk.A8U(iIntValue, "num_of_new_message", String.valueOf(interfaceC165077nI.getCount()));
            }
        }
    }

    public void A04(InterfaceC165077nI interfaceC165077nI, int i, int i2, int i3) {
        A01(this, "mailbox_request_data_end", i, i2);
        C25W.A01(null, new MailboxRequestDataEnd(i, interfaceC165077nI != null ? interfaceC165077nI.getCount() : 0, i3));
        if (interfaceC165077nI != null) {
            Iterator it = A00(interfaceC165077nI).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                InterfaceC36410HRk interfaceC36410HRk = this.A07;
                AbstractC113835Vp.A00(interfaceC36410HRk, "RECEIVE_FROM_DATASOURCE", iIntValue);
                interfaceC36410HRk.A8U(iIntValue, "num_of_new_message", String.valueOf(interfaceC165077nI.getCount()));
            }
        }
        C4H1 c4h1 = (C4H1) this.A00.A00.get();
        ThreadKey threadKey = this.A05;
        StringBuilder sb = new StringBuilder();
        sb.append("MsysMailboxThreadSourceLogger onNewResult num_messages_from_source = ");
        sb.append(interfaceC165077nI != null ? Integer.valueOf(interfaceC165077nI.getCount()) : null);
        c4h1.A01(threadKey, sb.toString());
    }

    public void A05(Integer num, String str, int i) {
        String str2;
        C24750yX.A0G(num, 2);
        switch (num.intValue()) {
            case 0:
                str2 = "CACHE";
                break;
            case 1:
                str2 = "DATABASE";
                break;
            case 2:
                str2 = "SKIPPED";
                break;
            default:
                str2 = "FAIL";
                break;
        }
        C25W.A01(null, new RequestFetch(i, str, str2));
        ((C4H1) this.A00.A00.get()).A01(this.A05, AbstractC10760Rg.A0Z("MsysMailboxThreadSourceLogger onRequestFetch source = ", str2));
    }
}
