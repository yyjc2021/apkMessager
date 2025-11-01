package p000X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.Fdr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32877Fdr {
    public LiveData A00;
    public FbUserSession A01;
    public AtomicBoolean A02;

    public final void A00(LifecycleOwner lifecycleOwner, Observer observer) {
        LiveData liveData = this.A00;
        if (liveData.hasActiveObservers()) {
            C18960nH.A0F("SingleEventAdapter", "Multiple observers registered but only one will be notified of changes.");
        }
        ECG.A1C(lifecycleOwner, liveData, new C29706Dwz(35, observer, this), 13);
    }
}
