package p000X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.HashMap;

/* renamed from: X.944, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass944 implements Observer {

    /* renamed from: $t */
    public final int f638$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public AnonymousClass944(int i, Object obj, Object obj2, Object obj3) {
        this.f638$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onChanged(Object obj) throws Resources.NotFoundException {
        boolean z;
        int i = this.f638$t;
        ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
        C24750yX.A0G(threadSummaryDataModel, 0);
        if (i == 0) {
            ThreadSummary threadSummary = threadSummaryDataModel.A00;
            if (threadSummary != null) {
                C145056pq c145056pq = (C145056pq) this.A02;
                LiveData liveData = c145056pq.A00;
                if (liveData != null) {
                    liveData.removeObserver(this);
                }
                ((C185018n1) C273418w.A0D(c145056pq.A04)).A00((Context) this.A00, (FbUserSession) this.A01, threadSummary, c145056pq.A06);
                c145056pq.A03 = true;
                return;
            }
            return;
        }
        ThreadSummary threadSummary2 = threadSummaryDataModel.A00;
        if (threadSummary2 != null) {
            ComponentCallbacks2 componentCallbacks2 = (Activity) this.A00;
            LiveData liveData2 = (LiveData) this.A01;
            Object obj2 = this.A02;
            HashMap mapA0w = AnonymousClass001.A0w();
            boolean zA0a = ThreadKey.A0a(threadSummary2.A0i);
            mapA0w.put("thread_is_community_chat", String.valueOf(zA0a));
            if (zA0a) {
                z = threadSummary2.A1K.contains(EnumC22728AqY.A03);
            }
            mapA0w.put("messenger_thread_is_admod_chat", String.valueOf(z));
            mapA0w.put("thread_is_public_chat", String.valueOf(C2TH.A04(threadSummary2)));
            InterstitialTrigger interstitialTrigger = new InterstitialTrigger(new InterstitialTrigger(24, (String) null), new InterstitialTriggerContext(mapA0w));
            C43081up c43081upA00 = AbstractC43061un.A00((LifecycleOwner) componentCallbacks2, AbstractC43031uk.A01());
            AbstractC42681u7.A02(null, null, new C22715AqH(obj2, componentCallbacks2, C272118f.A01(82886), threadSummary2, interstitialTrigger, c43081upA00, (InterfaceC09350Kg) null, 12), c43081upA00, 3);
            liveData2.removeObserver(this);
        }
    }
}
