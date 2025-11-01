package p000X;

import androidx.lifecycle.LiveData;

/* renamed from: X.4EQ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4EQ extends LiveData {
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
