package p000X;

import android.database.Observable;

/* renamed from: X.1xF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44371xF extends Observable {
    public void A00() {
        int size = ((Observable) this).mObservers.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((AbstractC872343z) ((Observable) this).mObservers.get(size)).A02();
            }
        }
    }

    public void A01(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC872343z) ((Observable) this).mObservers.get(size)).A03(i, i2);
        }
    }

    public void A02(int i, int i2) {
        int size = ((Observable) this).mObservers.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((AbstractC872343z) ((Observable) this).mObservers.get(size)).A05(i, i2);
            }
        }
    }

    public void A03(int i, int i2) {
        int size = ((Observable) this).mObservers.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((AbstractC872343z) ((Observable) this).mObservers.get(size)).A04(i, i2);
            }
        }
    }

    public void A04(int i, int i2, Object obj) {
        int size = ((Observable) this).mObservers.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((AbstractC872343z) ((Observable) this).mObservers.get(size)).A06(i, i2, obj);
            }
        }
    }

    public boolean A05() {
        return !((Observable) this).mObservers.isEmpty();
    }
}
