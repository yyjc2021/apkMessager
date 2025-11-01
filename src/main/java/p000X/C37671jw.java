package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.1jw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37671jw extends MediatorLiveData {
    public ScheduledFuture A00;
    public final C273418w A01 = C273518x.A00(16426);
    public final Runnable A02;

    public C37671jw(LiveData liveData) {
        addSource(liveData, new ECN(new C61792r9(this, 23), 5));
        this.A02 = new Runnable() { // from class: X.1jy
            public static final String __redex_internal_original_name = "InboxPTRIndicatorLiveData$hideRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C37671jw c37671jw = this.A00;
                c37671jw.setValue(C18N.A0g());
                c37671jw.A00 = null;
            }
        };
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public void onInactive() {
        super.onInactive();
        setValue(false);
    }
}
