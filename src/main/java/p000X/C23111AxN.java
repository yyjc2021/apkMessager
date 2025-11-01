package p000X;

import androidx.lifecycle.MediatorLiveData;

/* renamed from: X.AxN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23111AxN extends MediatorLiveData {
    @Override // androidx.lifecycle.LiveData
    public Object getValue() {
        Object value = super.getValue();
        if (value != null) {
            return value;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // androidx.lifecycle.LiveData
    public void postValue(Object obj) {
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        super.postValue(obj);
    }

    @Override // androidx.lifecycle.LiveData
    public void setValue(Object obj) {
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        super.setValue(obj);
    }
}
