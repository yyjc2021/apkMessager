package p000X;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;

/* loaded from: classes10.dex */
public final class RNV implements Runnable {
    public static final String __redex_internal_original_name = "CVCSubscriptionManager$mPoll$1";
    public final /* synthetic */ QOH A00;

    public RNV(QOH qoh) {
        this.A00 = qoh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QOH qoh = this.A00;
        qoh.A04 = null;
        C53403QFu c53403QFu = new C53403QFu();
        Iterator it = qoh.A03.iterator();
        while (it.hasNext()) {
            Object objA0t = AbstractC36438HSt.A0t(it);
            if (objA0t != null) {
                P5A p5a = (P5A) qoh;
                C200529er c200529er = (C200529er) objA0t;
                boolean[] zArr = new boolean[C24750yX.A0Q(0, qoh.A01, c200529er)];
                zArr[0] = false;
                RunnableC21644AUq runnableC21644AUq = new RunnableC21644AUq(c53403QFu, c200529er, p5a, zArr);
                p5a.A01.get();
                Future futureSubmit = C18N.A1X(C1CO.A08(), 36311015025674267L) ? ((AbstractC89874Hd) C273418w.A0D(p5a.A06)).submit(zArr, runnableC21644AUq) : ECH.A18(p5a.A05).submit(runnableC21644AUq, zArr);
                C24750yX.A0F(futureSubmit);
                if (!((boolean[]) futureSubmit.get())[0]) {
                }
            }
            it.remove();
        }
        List<C52700Prs> list = c53403QFu.A00;
        if (AbstractC165607oQ.A1b(list)) {
            try {
                C53665QVv c53665QVv = (C53665QVv) C273418w.A0D(((P5A) qoh).A04);
                StringWriter stringWriter = new StringWriter();
                C4MK c4mkA04 = ((C38441lR) C273418w.A0D(c53665QVv.A00)).A04(stringWriter);
                c4mkA04.A0m();
                c4mkA04.A16("ul");
                c4mkA04.A0l();
                for (C52700Prs c52700Prs : list) {
                    c4mkA04.A0m();
                    String str = c52700Prs.A07;
                    c4mkA04.A16("vi");
                    c4mkA04.A1A(str);
                    String str2 = c52700Prs.A04;
                    c4mkA04.A16("si");
                    c4mkA04.A1A(str2);
                    c4mkA04.A16("so");
                    String str3 = c52700Prs.A05;
                    if (str3 != null) {
                        c4mkA04.A1A(str3);
                    } else {
                        c4mkA04.A0k();
                    }
                    C207769tX c207769tX = c52700Prs.A00;
                    if (c207769tX != null) {
                        c4mkA04.A16("ps");
                        C53665QVv.A00(c207769tX, c4mkA04);
                    }
                    C207769tX c207769tX2 = c52700Prs.A01;
                    if (c207769tX2 != null) {
                        c4mkA04.A16("pps");
                        C53665QVv.A00(c207769tX2, c4mkA04);
                    }
                    if (c52700Prs.A08) {
                        c4mkA04.A16("ls");
                        c4mkA04.A0q(1);
                    }
                    if (c52700Prs.A02 != null) {
                        c4mkA04.A16("ii");
                        c4mkA04.A0q(1);
                    }
                    String str4 = c52700Prs.A03;
                    if (str4 != null) {
                        c4mkA04.A16("lr");
                        c4mkA04.A1A(str4);
                    }
                    String str5 = c52700Prs.A06;
                    if (str5 != null) {
                        c4mkA04.A16("tk");
                        c4mkA04.A1A(str5);
                    }
                    c4mkA04.A0j();
                }
                c4mkA04.A0i();
                c4mkA04.A0j();
                c4mkA04.flush();
                String strA03 = C24750yX.A03(stringWriter);
                P5B p5b = (P5B) qoh;
                Object obj = ((P5A) p5b).A02.get();
                C24750yX.A0C(obj);
                C53506QKr c53506QKr = (C53506QKr) obj;
                QMe qMe = p5b.A01;
                try {
                    StringWriter stringWriter2 = new StringWriter();
                    C4MK c4mkA042 = ((C38441lR) c53506QKr.A03.get()).A04(stringWriter2);
                    int andAdd = c53506QKr.A08.getAndAdd(1);
                    c4mkA042.A0m();
                    c4mkA042.A16("t");
                    c4mkA042.A1A("uni_cvc");
                    c4mkA042.A16(MDo.__redex_internal_original_name);
                    c4mkA042.A1A(strA03);
                    ECK.A1W(c4mkA042, MDp.__redex_internal_original_name, andAdd);
                    c4mkA042.flush();
                    C18N.A14(c53506QKr.A02).execute(new RV1(qMe, c53506QKr, stringWriter2, andAdd));
                } catch (IOException unused) {
                }
            } catch (IOException e) {
                C18960nH.A0H("CVCSubscriptionManager", "Error serializing msg", e);
            }
        }
        if (qoh.A03.isEmpty()) {
            return;
        }
        qoh.A00(qoh.A00);
    }
}
