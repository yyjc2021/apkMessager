package p000X;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.0X5, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0X5 {
    public DataSetObserver A00;
    public final DataSetObservable A01 = new DataSetObservable();

    public void A06() {
        synchronized (this) {
            DataSetObserver dataSetObserver = this.A00;
            if (dataSetObserver != null) {
                dataSetObserver.onChanged();
            }
        }
        this.A01.notifyChanged();
    }

    public abstract int A0D();

    public abstract Object A0F(ViewGroup viewGroup, int i);

    public abstract void A0H(ViewGroup viewGroup, Object obj, int i);

    public abstract boolean A0I(View view, Object obj);

    public Parcelable A05() {
        return null;
    }

    public void A07(DataSetObserver dataSetObserver) {
        this.A01.registerObserver(dataSetObserver);
    }

    public void A08(DataSetObserver dataSetObserver) {
        this.A01.unregisterObserver(dataSetObserver);
    }

    public void A0G(ViewGroup viewGroup, Object obj, int i) {
    }

    public float A04(int i) {
        return 1.0f;
    }

    public void A09(Parcelable parcelable, ClassLoader classLoader) {
    }

    public void A0A(ViewGroup viewGroup) {
    }

    public void A0B(ViewGroup viewGroup) {
    }

    public CharSequence A0C(int i) {
        return null;
    }

    public int A0E(Object obj) {
        return -1;
    }
}
