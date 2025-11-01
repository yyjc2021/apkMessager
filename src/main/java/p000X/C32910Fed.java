package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fed */
/* loaded from: classes7.dex */
public final class C32910Fed {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Removed duplicated region for block: B:93:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List A00(List list, boolean z) {
        long j;
        ThreadKey threadKeyA0A;
        ImmutableList immutableListCopyOf;
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(list, 0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BTS bts = (BTS) it.next();
            C31754Es1 c31754Es1 = (C31754Es1) bts.A01;
            C31767EsJ c31767EsJ = (C31767EsJ) bts.A00;
            C2M8 c2m8 = (C2M8) C273418w.A0D(this.A03);
            int i = c31754Es1.A00;
            int iOrdinal = c2m8.A00(i).ordinal();
            if (iOrdinal == 1) {
                j = c31754Es1.A01;
                threadKeyA0A = ThreadKey.A0A(j);
            } else if (iOrdinal == 13) {
                Long l = c31754Es1.A03;
                if (l != null) {
                    long jLongValue = l.longValue();
                    j = c31754Es1.A01;
                    threadKeyA0A = new ThreadKey(C2M9.A01, j, -1L, -1L, -1L, jLongValue, false);
                }
            } else if (iOrdinal != 2) {
                IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L("Thread private key not found");
                InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(((Cn8) C273418w.A0D(this.A01)).A00)).ACl("missing", 456990505);
                interfaceC09250JqACl.A8c("missing_pk", "ThreadsRoomMapper");
                interfaceC09250JqACl.CxF(illegalArgumentExceptionA0L);
                interfaceC09250JqACl.report();
            } else {
                ECH.A0R(this.A02);
                if (C18N.A1X(C1CO.A05(this.A00), 72343054744954325L)) {
                    j = c31754Es1.A01;
                    threadKeyA0A = ThreadKey.A09(j);
                }
            }
            double d = z ? c31767EsJ.A00 : c31767EsJ.A01;
            C2MQ c2mq = new C2MQ();
            c2mq.A0i = threadKeyA0A;
            c2mq.A1Y = Long.valueOf(j);
            if (j == -12) {
                ECH.A0R(this.A02);
                EnumC28011By enumC28011By = C18N.A1X(C1CO.A05(this.A00), 72343054744954325L) ? EnumC28011By.A0O : EnumC28011By.A0M;
                c2mq.A0c = enumC28011By;
                String str = c31754Es1.A06;
                c2mq.A1s = str;
                c2mq.A00 = (float) d;
                List list2 = c31754Es1.A08;
                if (list2 == null) {
                    immutableListCopyOf = null;
                } else {
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayListA1R.add(C0C4.A04(AnonymousClass001.A0h(it2)));
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA1R);
                }
                c2mq.A1A = immutableListCopyOf;
                ThreadSummary threadSummaryA0q = ECF.A0q(c2mq);
                C23951BSo c23951BSo = new C23951BSo(str, c31754Es1.A04, c31754Es1.A07, c31754Es1.A05, 5);
                int i2 = c31767EsJ.A01 > 0.0d ? 0 : 3;
                long j2 = c31754Es1.A02;
                C24750yX.A0G(str, 5);
                C31777EtC c31777EtC = new C31777EtC();
                c31777EtC.A01 = i2;
                c31777EtC.A00 = d;
                c31777EtC.A02 = i;
                c31777EtC.A03 = j2;
                c31777EtC.A05 = str;
                c31777EtC.A04 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Long l2 = c31754Es1.A03;
                C123125qv c123125qv = new C123125qv();
                c123125qv.A00 = j;
                c123125qv.A04 = l2;
                c123125qv.A02 = threadSummaryA0q;
                c123125qv.A01 = c23951BSo;
                c123125qv.A03 = c31777EtC;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0v.add(c123125qv);
            }
        }
        return arrayListA0v;
    }
}
