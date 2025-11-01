package p000X;

import androidx.lifecycle.MutableLiveData;

/* renamed from: X.1kD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37791kD extends MutableLiveData {
    public boolean A00;
    public final C06E A01 = new C06E();

    @Override // androidx.lifecycle.LiveData
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public synchronized void setValue(CWS cws) {
        C24750yX.A0G(cws, 0);
        if (this.A00) {
            super.setValue(cws);
        } else {
            C06E c06e = this.A01;
            if (c06e.size() >= 3) {
                c06e.removeFirst();
            }
            c06e.addLast(cws);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public synchronized void onActive() {
        this.A00 = true;
        while (true) {
            C06E c06e = this.A01;
            if (!c06e.isEmpty()) {
                setValue((CWS) c06e.removeFirst());
            }
        }
    }

    @Override // androidx.lifecycle.LiveData
    public synchronized void onInactive() {
        this.A00 = false;
    }

    @Override // androidx.lifecycle.LiveData
    public /* bridge */ /* synthetic */ void postValue(Object obj) {
        synchronized (this) {
            C24750yX.A0G(obj, 0);
            if (this.A00) {
                super.postValue(obj);
            } else {
                C06E c06e = this.A01;
                if (c06e.size() >= 3) {
                    c06e.removeFirst();
                }
                c06e.addLast(obj);
            }
        }
    }
}
