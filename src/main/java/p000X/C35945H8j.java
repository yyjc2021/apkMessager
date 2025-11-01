package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.prefetch.XMACacheData;
import com.facebook.messaging.model.messages.Message;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.H8j, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35945H8j implements C4LW {

    /* renamed from: $t */
    public final int f2045$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;

    public C35945H8j(FbUserSession fbUserSession, C139336fj c139336fj, Message message, Integer num, String str, int i, int i2, int i3) {
        this.f2045$t = i3;
        this.A05 = c139336fj;
        this.A06 = str;
        if (i3 != 0) {
            this.A03 = message;
            this.A02 = fbUserSession;
            this.A04 = num;
        } else {
            this.A02 = fbUserSession;
            this.A04 = num;
            this.A03 = message;
        }
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        ScheduledExecutorService scheduledExecutorService;
        int i;
        Runnable hfi;
        if (this.f2045$t != 0) {
            int i2 = this.A00;
            if (i2 >= 3) {
                return;
            }
            C139336fj c139336fj = (C139336fj) this.A05;
            scheduledExecutorService = c139336fj.A07;
            FbUserSession fbUserSession = (FbUserSession) this.A02;
            Integer num = (Integer) this.A04;
            Message message = (Message) this.A03;
            String str = this.A06;
            i = this.A01;
            hfi = new HFJ(fbUserSession, c139336fj, message, num, str, i2, i);
        } else {
            int i3 = this.A00;
            if (i3 >= 3) {
                return;
            }
            C139336fj c139336fj2 = (C139336fj) this.A05;
            scheduledExecutorService = c139336fj2.A07;
            FbUserSession fbUserSession2 = (FbUserSession) this.A02;
            Integer num2 = (Integer) this.A04;
            Message message2 = (Message) this.A03;
            String str2 = this.A06;
            i = this.A01;
            hfi = new HFI(fbUserSession2, c139336fj2, message2, num2, str2, i3, i);
        }
        scheduledExecutorService.schedule(hfi, i, TimeUnit.MILLISECONDS);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4A0N;
        HT4 ht4A0O;
        Executor executorA0E;
        Runnable hf8;
        HT4 ht4A0N2;
        String strA0t;
        String strA0t2;
        HT4 ht4 = (HT4) obj;
        if (this.f2045$t != 0) {
            if (ht4 == null || (ht4A0N2 = AbstractC22353AkE.A0N(ht4, C31565Eoq.class, 575750873)) == null) {
                return;
            }
            HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0N2, C31563Eoo.class, -1631803891, -1130404652, 343095001);
            HT4 ht4A0O3 = AbstractC22353AkE.A0O(ht4A0N2, C31564Eop.class, 20177218, 82650203, 132318293);
            if (ht4A0O2 != null) {
                strA0t = ht4A0O2.A0t(1128191036);
                strA0t2 = ht4A0O2.A0t(-1265724956);
            } else {
                if (ht4A0O3 == null) {
                    return;
                }
                strA0t = ht4A0O3.A0t(1128191036);
                strA0t2 = ht4A0O3.A0t(752641086);
            }
            if (strA0t == null || AbstractC18130li.A0Q(strA0t)) {
                return;
            }
            XMACacheData xMACacheData = new XMACacheData(strA0t, strA0t2);
            C139336fj c139336fj = (C139336fj) this.A05;
            String str = this.A06;
            c139336fj.A06(xMACacheData, str);
            executorA0E = C273418w.A0E(c139336fj.A04);
            hf8 = new HF9((FbUserSession) this.A02, c139336fj, xMACacheData, (Message) this.A03, (Integer) this.A04, str);
        } else {
            if (ht4 == null || (ht4A0N = AbstractC22353AkE.A0N(ht4, C31567Eos.class, -1607304450)) == null || (ht4A0O = AbstractC22353AkE.A0O(ht4A0N, C31566Eor.class, 20177218, 82650203, 506014096)) == null) {
                return;
            }
            String strA0t3 = ht4A0O.A0t(1128191036);
            String strA0t4 = ht4A0O.A0t(-1265724956);
            if ((strA0t3 == null || AbstractC18130li.A0Q(strA0t3)) && (strA0t4 == null || AbstractC18130li.A0Q(strA0t4))) {
                return;
            }
            XMACacheData xMACacheData2 = new XMACacheData(strA0t3, strA0t4);
            C139336fj c139336fj2 = (C139336fj) this.A05;
            String str2 = this.A06;
            c139336fj2.A06(xMACacheData2, str2);
            executorA0E = C273418w.A0E(c139336fj2.A04);
            hf8 = new HF8((FbUserSession) this.A02, c139336fj2, xMACacheData2, (Message) this.A03, (Integer) this.A04, str2);
        }
        executorA0E.execute(hf8);
    }
}
