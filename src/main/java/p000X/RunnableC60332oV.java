package p000X;

import com.facebook.tigon.tigonobserver.TigonObservable;
import com.facebook.tigon.tigonobserver.TigonObserverData;
import com.facebook.tigon.tigonobserver.interfaces.TigonBodyObservation;
import java.util.Iterator;

/* renamed from: X.2oV */
/* loaded from: classes2.dex */
public final class RunnableC60332oV implements Runnable {
    public static final String __redex_internal_original_name = "TigonObservable$TigonObservableRunnable";
    public int A00;
    public TigonObserverData A01;
    public TigonBodyObservation A02;
    public final String A03 = RunnableC60332oV.class.getSimpleName();
    public final /* synthetic */ TigonObservable A04;

    public RunnableC60332oV(TigonObservable tigonObservable) {
        this.A04 = tigonObservable;
    }

    @Override // java.lang.Runnable
    public void run() {
        TigonObservable tigonObservable;
        TigonObserverData tigonObserverData;
        TigonObservable tigonObservable2;
        switch (this.A00) {
            case 0:
                TigonObserverData tigonObserverData2 = this.A01;
                if (tigonObserverData2 == null) {
                    AnonymousClass066.A00(tigonObserverData2);
                    throw C0RU.createAndThrow();
                }
                tigonObservable = this.A04;
                String str = TigonObservable.TAG;
                synchronized (tigonObservable) {
                    Iterator it = tigonObservable.mObservers.iterator();
                    while (it.hasNext()) {
                        InterfaceC76483fP interfaceC76483fP = (InterfaceC76483fP) it.next();
                        if (tigonObserverData2.submittedRequest() == null) {
                            C18960nH.A0O("TigonObservable", "SubmittedRequest was null before callOnAdded for id %d", Long.valueOf(tigonObserverData2.requestId()));
                        }
                        interfaceC76483fP.BoN(tigonObserverData2);
                    }
                }
                tigonObservable.mObjectPool.A02(this);
                return;
            case 1:
                tigonObserverData = this.A01;
                if (tigonObserverData != null) {
                    tigonObservable = this.A04;
                    String str2 = TigonObservable.TAG;
                    tigonObservable2 = tigonObservable;
                    synchronized (tigonObservable2) {
                        Iterator it2 = tigonObservable.mObservers.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC76483fP) it2.next()).CWD(tigonObserverData);
                        }
                        tigonObservable.mObjectPool.A02(this);
                        return;
                    }
                }
                AnonymousClass066.A00(tigonObserverData);
                throw C0RU.createAndThrow();
            case 2:
                tigonObserverData = this.A01;
                if (tigonObserverData != null) {
                    tigonObservable = this.A04;
                    String str3 = TigonObservable.TAG;
                    tigonObservable2 = tigonObservable;
                    synchronized (tigonObservable2) {
                        Iterator it3 = tigonObservable.mObservers.iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC76483fP) it3.next()).CQ3(tigonObserverData);
                        }
                        tigonObservable.mObjectPool.A02(this);
                        return;
                    }
                }
                AnonymousClass066.A00(tigonObserverData);
                throw C0RU.createAndThrow();
            case 3:
                tigonObserverData = this.A01;
                if (tigonObserverData != null) {
                    tigonObservable = this.A04;
                    String str4 = TigonObservable.TAG;
                    tigonObservable2 = tigonObservable;
                    synchronized (tigonObservable2) {
                        Iterator it4 = tigonObservable.mObservers.iterator();
                        while (it4.hasNext()) {
                            ((InterfaceC76483fP) it4.next()).C2J(tigonObserverData);
                        }
                        tigonObservable.mObjectPool.A02(this);
                        return;
                    }
                }
                AnonymousClass066.A00(tigonObserverData);
                throw C0RU.createAndThrow();
            case 4:
                tigonObserverData = this.A01;
                if (tigonObserverData != null) {
                    tigonObservable = this.A04;
                    String str5 = TigonObservable.TAG;
                    tigonObservable2 = tigonObservable;
                    synchronized (tigonObservable2) {
                        Iterator it5 = tigonObservable.mObservers.iterator();
                        while (it5.hasNext()) {
                            ((InterfaceC76483fP) it5.next()).C3J(tigonObserverData);
                        }
                        tigonObservable.mObjectPool.A02(this);
                        return;
                    }
                }
                AnonymousClass066.A00(tigonObserverData);
                throw C0RU.createAndThrow();
            case 5:
                AnonymousClass066.A00(this.A01);
                tigonObservable = this.A04;
                TigonObserverData tigonObserverData3 = this.A01;
                String str6 = TigonObservable.TAG;
                tigonObservable2 = tigonObservable;
                synchronized (tigonObservable2) {
                    Iterator it6 = tigonObservable.mObservers.iterator();
                    while (it6.hasNext()) {
                        ((InterfaceC76483fP) it6.next()).Ces(tigonObserverData3);
                    }
                    tigonObservable.mObjectPool.A02(this);
                    return;
                }
            case 6:
                AnonymousClass066.A00(this.A02);
                tigonObservable = this.A04;
                TigonBodyObservation tigonBodyObservation = this.A02;
                String str7 = TigonObservable.TAG;
                tigonObservable2 = tigonObservable;
                synchronized (tigonObservable2) {
                    Iterator it7 = tigonObservable.mDebugObservers.iterator();
                    while (it7.hasNext()) {
                        ((InterfaceC76253eq) it7.next()).CcX(tigonBodyObservation);
                    }
                    tigonObservable.mObjectPool.A02(this);
                    return;
                }
            case 7:
                AnonymousClass066.A00(this.A02);
                tigonObservable = this.A04;
                TigonBodyObservation tigonBodyObservation2 = this.A02;
                String str8 = TigonObservable.TAG;
                tigonObservable2 = tigonObservable;
                synchronized (tigonObservable2) {
                    Iterator it8 = tigonObservable.mDebugObservers.iterator();
                    while (it8.hasNext()) {
                        ((InterfaceC76253eq) it8.next()).C1U(tigonBodyObservation2);
                    }
                    tigonObservable.mObjectPool.A02(this);
                    return;
                }
            default:
                throw AnonymousClass001.A0J("Unknown ObserverStep");
        }
    }
}
