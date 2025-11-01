package p000X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.graphics.Point;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8HT */
/* loaded from: classes5.dex */
public final class C8HT implements LifecycleObserver {
    public Activity A00;
    public Point A01;
    public boolean A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final AbstractC201719hh A07;
    public final AbstractC200819fu A08;
    public final Set A09;

    public C8HT(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A01 = new Point();
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 66476);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 67469);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A09 = new CopyOnWriteArraySet();
        this.A08 = new C191358zY(this);
        this.A07 = new AnonymousClass921(this, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C8HT c8ht) {
        boolean z;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ComponentCallbacks2 componentCallbacks2 = c8ht.A00;
        Lifecycle.State currentState = null;
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            currentState = lifecycle.getCurrentState();
        }
        if (currentState != Lifecycle.State.STARTED) {
            z = currentState == Lifecycle.State.RESUMED;
        }
        boolean z2 = z && (((C8Q7) c8ht.A05.A00.get()).A00 || ((C8QA) c8ht.A04.A00.get()).A08);
        if (z2 != c8ht.A02) {
            A01(c8ht, z2);
        }
    }

    public static void A01(C8HT c8ht, boolean z) {
        if (z != c8ht.A02) {
            c8ht.A02 = z;
            Iterator it = c8ht.A09.iterator();
            while (it.hasNext()) {
                ((AbstractC201249gl) it.next()).A00();
            }
            AbstractC165617oR.A0M(c8ht.A06).A04(EnumC175668Hv.A0D);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStarted() {
        A00(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStopped() {
        A00(this);
    }
}
