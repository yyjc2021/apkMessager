package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.8WA */
/* loaded from: classes5.dex */
public final class C8WA implements E9N, C4H3, CallerContextable {
    public static final String __redex_internal_original_name = "MsysThreadSummaryRepositoryImpl";
    public final C273418w A00 = C273318u.A00(235);
    public final C273418w A01 = C273518x.A00(67391);
    public final ConcurrentHashMap A02 = new ConcurrentHashMap();

    public C8WA() {
        ((C29561Jx) C272118f.A01(67657)).A00.add(this);
    }

    @Override // p000X.C4H3
    public void AG0() {
        this.A02.clear();
    }

    @Override // p000X.E9N
    public LiveData AU7(ThreadKey threadKey) {
        LiveData liveData;
        C24750yX.A0G(threadKey, 0);
        ConcurrentHashMap concurrentHashMap = this.A02;
        Reference reference = (Reference) concurrentHashMap.get(threadKey);
        if (reference != null && (liveData = (LiveData) reference.get()) != null) {
            return liveData;
        }
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        concurrentHashMap.put(threadKey, new SoftReference(mediatorLiveData));
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        AbstractC272018e.A0F((C4MP) this.A00.A00.get());
        try {
            C8WB c8wb = new C8WB(fbUserSessionA06, threadKey);
            AbstractC272018e.A0D();
            mediatorLiveData.addSource(c8wb, new EN9(2, mediatorLiveData, threadKey, c8wb, this));
            return mediatorLiveData;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.E9N
    public LiveData AU8(FbUserSession fbUserSession, ThreadKey threadKey) {
        LiveData liveData;
        boolean zA0V = C24750yX.A0V(threadKey, fbUserSession);
        ConcurrentHashMap concurrentHashMap = this.A02;
        Reference reference = (Reference) concurrentHashMap.get(threadKey);
        if (reference != null && (liveData = (LiveData) reference.get()) != null) {
            return liveData;
        }
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        concurrentHashMap.put(threadKey, new SoftReference(mediatorLiveData));
        AbstractC272018e.A0F((C4MP) C273418w.A0D(this.A00));
        try {
            C8WB c8wb = new C8WB(fbUserSession, threadKey);
            AbstractC272018e.A0D();
            mediatorLiveData.addSource(c8wb, new EN9(zA0V ? 1 : 0, mediatorLiveData, threadKey, c8wb, this));
            return mediatorLiveData;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
