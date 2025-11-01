package p000X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

/* renamed from: X.1AA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1AA extends MutableLiveData {
    @Override // androidx.lifecycle.LiveData
    public void observe(LifecycleOwner lifecycleOwner, Observer observer) {
        C24750yX.A0I(lifecycleOwner, observer);
        super.observe(lifecycleOwner, observer);
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(Observer observer) {
        C24750yX.A0G(observer, 0);
        super.removeObserver(observer);
    }
}
