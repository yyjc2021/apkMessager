package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.MarkThreadsParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class F5V extends AbstractC35722Gzq {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public GQd A06;
    public C100914nU A07;
    public C100654n3 A08;
    public C868742j A09;
    public C34589Gc0 A0A;
    public FTF A0B;
    public GQV A0C;

    public static void A00(ThreadKey threadKey, F5V f5v, long j, long j2) {
        C100654n3 c100654n3 = f5v.A08;
        MarkThreadFields markThreadFields = new MarkThreadFields(null, threadKey, -1L, j2, -1L, j, true);
        ThreadSummary threadSummaryA0D = ECJ.A0G(c100654n3.A03).A0D(markThreadFields.A06);
        if (threadSummaryA0D != null && markThreadFields.A04 >= threadSummaryA0D.A0N) {
            C2P5.A0H(threadSummaryA0D);
            ImmutableList.Builder builder = ImmutableList.builder();
            Integer num = C0RG.A00;
            builder.add((Object) markThreadFields);
            c100654n3.A0V(new MarkThreadsParams(builder, num, true));
        }
        C34589Gc0 c34589Gc0 = f5v.A0A;
        c34589Gc0.A08.add(threadKey);
        c34589Gc0.A05.put(threadKey, AnonymousClass001.A0t());
    }

    public Bundle A0g(ImmutableList immutableList, long j, long j2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0M;
        ArrayList<? extends Parcelable> arrayListA0t = AnonymousClass001.A0t();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(it);
            A00(threadKeyA0m, this, j2, j);
            ThreadSummary threadSummaryBJ9 = ECF.A0g(this.A02).A03.BJ9(threadKeyA0m);
            if (threadSummaryBJ9 != null && (threadSummaryA0M = this.A08.A0M(threadSummaryBJ9, C18N.A0g())) != null) {
                arrayListA0t.add(threadSummaryA0M);
            }
        }
        C32656FTu c32656FTu = this.A0B.A00.A00;
        C18N.A19();
        C1YE c1ye = c32656FTu.A01;
        c1ye.A05("messaging.sync.deltamarkreadinterface.DeltaMarkReadInterfaceSpec", "onMarkAsReadInDb");
        c1ye.A00();
        Bundle bundleA0G = C18N.A0G();
        if (!arrayListA0t.isEmpty()) {
            bundleA0G.putParcelableArrayList("isAllUnreadMessageMissedCallXmaThreadSummaries", arrayListA0t);
        }
        return bundleA0G;
    }

    public void A0h(ImmutableList immutableList, long j, long j2) {
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(it);
            ECF.A0g(this.A02).A05(threadKeyA0m, j2, j);
            if (threadKeyA0m != null && threadKeyA0m.A1Q()) {
                C82663sU c82663sUA0U = ECF.A0g(this.A02).A03.A0U(threadKeyA0m);
                Object obj = c82663sUA0U.A00;
                if (obj != null) {
                    C34589Gc0.A00((ThreadKey) obj, this.A0A);
                }
                Object obj2 = c82663sUA0U.A01;
                if (obj2 != null) {
                    C34589Gc0.A00((ThreadKey) obj2, this.A0A);
                }
            }
        }
        C32656FTu c32656FTu = this.A0B.A00.A00;
        C18N.A19();
        C1YE c1ye = c32656FTu.A01;
        c1ye.A05("messaging.sync.deltamarkreadinterface.DeltaMarkReadInterfaceSpec", "onMarkAsReadInCache");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ArrayList parcelableArrayList;
        C32394FEw c32394FEw = (C32394FEw) c34199GCc.A02;
        C35812H3c c35812H3c = (C35812H3c) C32394FEw.A00(c32394FEw, 4);
        Preconditions.checkNotNull(c35812H3c.watermarkTimestamp);
        long jLongValue = c35812H3c.watermarkTimestamp.longValue();
        GQV gqv = this.A0C;
        ImmutableList immutableListA02 = gqv.A02(c35812H3c.threadKeys);
        long j = c34199GCc.A00;
        A0h(immutableListA02, j, jLongValue);
        List list = c35812H3c.folders;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C4GG it2 = GQd.A00(this.A06, EnumC28011By.A00(AbstractC165607oQ.A1A(GQV.A04, it.next())), null).A07.A01.iterator();
                while (it2.hasNext()) {
                    ECF.A0g(this.A02).A05(C18N.A0M(it2).A0i, jLongValue, j);
                }
            }
        }
        if (AbstractC35722Gzq.A0X(this.A03)) {
            AbstractC35722Gzq.A0U(this.A04, (ThreadKey) C18N.A0p(gqv.A02(c35812H3c.threadKeys)), c32394FEw);
        }
        if (bundle == null || (parcelableArrayList = bundle.getParcelableArrayList("isAllUnreadMessageMissedCallXmaThreadSummaries")) == null) {
            return;
        }
        Iterator it3 = parcelableArrayList.iterator();
        while (it3.hasNext()) {
            ECK.A1T(this.A02, C18N.A0M(it3));
        }
    }
}
