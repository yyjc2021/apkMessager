package p000X;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.8v8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188818v8 implements Observer {

    /* renamed from: $t */
    public final int f572$t;
    public final Object A00;
    public final Object A01;

    public C188818v8(Object obj, Object obj2, int i) {
        this.f572$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        String strA15;
        ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
        if (this.f572$t == 0) {
            C24750yX.A0G(threadSummaryDataModel, 0);
            ThreadSummary threadSummary = threadSummaryDataModel.A00;
            if (threadSummary != null) {
                C81v c81v = (C81v) this.A01;
                C273418w.A0G((C273418w) this.A00);
                C2B3.A00(c81v.A00, c81v.A02, C2B8.A0M).A08(threadSummary, false);
                return;
            }
            return;
        }
        C24750yX.A0G(threadSummaryDataModel, 0);
        ThreadSummary threadSummary2 = threadSummaryDataModel.A00;
        if (threadSummary2 != null) {
            LiveData liveData = (LiveData) this.A00;
            C7r7 c7r7 = (C7r7) this.A01;
            liveData.removeObserver(this);
            if (threadSummary2.A2M) {
                ThreadKey threadKey = threadSummary2.A0i;
                C24750yX.A0C(threadKey);
                if (AbstractC166547qR.A00(threadKey)) {
                    C64I c64i = (C64I) C272118f.A01(68484);
                    C28061Ce c28061Ce = C64I.A03;
                    ThreadKey threadKey2 = c7r7.A05;
                    String strA03 = C24750yX.A03(threadKey2);
                    C28061Ce c28061CeA06 = C64I.A04.A06("/");
                    String strEncode = Uri.encode(strA03);
                    C24750yX.A0C(strEncode);
                    C28061Ce c28061CeA062 = c28061CeA06.A06(strEncode);
                    c64i.A01(c28061CeA062, c64i.A00(c28061CeA062) + 1);
                    Long l = threadSummary2.A1Z;
                    if (l == null || (strA15 = l.toString()) == null) {
                        strA15 = AbstractC93734aB.A15(threadKey2);
                    }
                    ((C139736gO) C273418w.A0D(c7r7.A02)).A0E(threadKey2, strA15);
                    C37781kC c37781kC = (C37781kC) C273418w.A0D(c7r7.A01);
                    long j = threadKey2.A01;
                    AFD afd = AFD.A00;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c37781kC, 0);
                    C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rA0P);
                    int iA00 = AbstractC62092re.A00(afd, c1070751e, "runTamInternalThreadBannerEnsureSecretConversationDeprecationBannerForThread");
                    C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rA0P, new C59119TiW(c1070751e, c37781kC, iA00, 13, j), false), iA00);
                }
            }
        }
    }
}
