package p000X;

import java.util.Observable;

/* loaded from: classes9.dex */
public final class OLD extends Observable {
    @Override // java.util.Observable
    public void notifyObservers(Object obj) {
        super.setChanged();
        super.notifyObservers(obj);
    }
}
