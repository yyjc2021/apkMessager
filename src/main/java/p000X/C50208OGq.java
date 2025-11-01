package p000X;

import java.util.Observable;
import java.util.Observer;

/* renamed from: X.OGq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50208OGq implements Observer {
    public OVF A00;

    public boolean equals(Object obj) {
        return (obj instanceof C50208OGq) && this.A00.equals(((C50208OGq) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        this.A00.CcJ(obj);
    }
}
