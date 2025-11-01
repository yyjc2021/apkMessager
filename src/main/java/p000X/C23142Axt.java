package p000X;

import androidx.lifecycle.ViewModel;
import com.facebook.messaging.cuckoo.threadcreation.mvvm.model.InteropAppRepository;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Axt */
/* loaded from: classes6.dex */
public final class C23142Axt extends ViewModel {
    public static final BVF A0A;
    public long A00;
    public C273418w A01;
    public C273418w A02;
    public InteropAppRepository A03;
    public ThreadSummary A04;
    public List A05;
    public C0WC A06;
    public C0WC A07;
    public C0WF A08;
    public C0WF A09;

    static {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 1);
        BVF bvf = new BVF();
        bvf.A00 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0A = bvf;
    }

    public final boolean A00() {
        Object obj;
        UserFlowLogger userFlowLoggerA0O;
        long j;
        String str;
        E6R e6r = (E6R) this.A09.getValue();
        if (e6r instanceof BVF) {
            C0WC c0wc = this.A06;
            c0wc.DG3(C28091DLl.A00);
            c0wc.DG3(C28090DLk.A00);
            userFlowLoggerA0O = AbstractC93744aC.A0O(this.A02);
            j = this.A00;
            str = "3p_app_selector_cancel_click";
        } else {
            if (!(e6r instanceof BVH)) {
                if (!(e6r instanceof BVG)) {
                    return false;
                }
                int size = this.A05.size();
                C0WC c0wc2 = this.A06;
                if (size >= 2) {
                    obj = C28093DLn.A00;
                } else {
                    c0wc2.DG3(C28091DLl.A00);
                    obj = C28090DLk.A00;
                }
                c0wc2.DG3(obj);
                return true;
            }
            this.A06.DG3(C28091DLl.A00);
            BVH bvh = (BVH) e6r;
            boolean z = bvh.A02;
            C0WC c0wc3 = this.A07;
            if (!z) {
                BR7 br7 = bvh.A00;
                int i = br7.A00;
                String str2 = br7.A02;
                String str3 = br7.A01;
                boolean z2 = br7.A03;
                C24750yX.A0H(str2, 1, str3);
                c0wc3.DG3(new BVG(new BR7(str2, str3, i, z2), C18N.A0d(this.A05)));
                return true;
            }
            List list = (List) this.A03.A05.getValue();
            C24750yX.A0G(list, 1);
            BVF bvf = new BVF();
            bvf.A00 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c0wc3.DG3(bvf);
            userFlowLoggerA0O = AbstractC93744aC.A0O(this.A02);
            j = this.A00;
            str = "3p_new_message_back_click";
        }
        userFlowLoggerA0O.flowMarkPoint(j, str);
        return true;
    }
}
