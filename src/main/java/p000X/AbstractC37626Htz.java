package p000X;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.Htz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37626Htz extends C0X5 {
    public DataSetObservable A00;
    public C0X5 A01;

    @Override // p000X.C0X5
    public Parcelable A05() {
        return this.A01.A05();
    }

    @Override // p000X.C0X5
    public void A07(DataSetObserver dataSetObserver) {
        C24750yX.A0G(dataSetObserver, 0);
        this.A00.registerObserver(dataSetObserver);
    }

    @Override // p000X.C0X5
    public void A08(DataSetObserver dataSetObserver) {
        C24750yX.A0G(dataSetObserver, 0);
        this.A00.unregisterObserver(dataSetObserver);
    }

    @Override // p000X.C0X5
    public void A09(Parcelable parcelable, ClassLoader classLoader) {
        this.A01.A09(parcelable, classLoader);
    }

    @Override // p000X.C0X5
    public void A0A(ViewGroup viewGroup) {
        this.A01.A0A(viewGroup);
    }

    @Override // p000X.C0X5
    public void A0B(ViewGroup viewGroup) {
        this.A01.A0B(viewGroup);
    }

    @Override // p000X.C0X5
    public int A0D() {
        return this.A01.A0D();
    }

    @Override // p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        Object objA0F = this.A01.A0F(viewGroup, i);
        C24750yX.A0C(objA0F);
        return objA0F;
    }

    @Override // p000X.C0X5
    public void A0G(ViewGroup viewGroup, Object obj, int i) {
        AbstractC93754aD.A1K(viewGroup, obj);
        this.A01.A0G(viewGroup, obj, i);
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        AbstractC93754aD.A1K(viewGroup, obj);
        this.A01.A0H(viewGroup, obj, i);
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        C24750yX.A0I(view, obj);
        return this.A01.A0I(view, obj);
    }
}
