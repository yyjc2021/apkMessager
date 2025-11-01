package p000X;

import android.database.Observable;

/* renamed from: X.1Ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C28411Ep extends Observable {
    public void A00() {
        synchronized (((Observable) this).mObservers) {
            int size = ((Observable) this).mObservers.size();
            for (int i = 0; i < size; i++) {
                ((C45B) ((Observable) this).mObservers.get(i)).onBackground();
            }
        }
    }

    public void A01() {
        synchronized (((Observable) this).mObservers) {
            int size = ((Observable) this).mObservers.size();
            for (int i = 0; i < size; i++) {
                ((C45B) ((Observable) this).mObservers.get(i)).onForeground();
            }
        }
    }

    public void A02() {
        synchronized (((Observable) this).mObservers) {
            int size = ((Observable) this).mObservers.size();
            for (int i = 0; i < size; i++) {
                ((C45B) ((Observable) this).mObservers.get(i)).DK9();
            }
        }
    }

    public void A03() {
        synchronized (((Observable) this).mObservers) {
            int size = ((Observable) this).mObservers.size();
            for (int i = 0; i < size; i++) {
                ((C45B) ((Observable) this).mObservers.get(i)).DK7();
            }
        }
    }

    public void A04(C1PK c1pk) {
        synchronized (((Observable) this).mObservers) {
            int size = ((Observable) this).mObservers.size();
            for (int i = 0; i < size; i++) {
                ((C45B) ((Observable) this).mObservers.get(i)).DK8(c1pk);
            }
        }
    }
}
