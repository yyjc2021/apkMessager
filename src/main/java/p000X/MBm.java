package p000X;

/* loaded from: classes9.dex */
public final class MBm extends MBq {
    public transient MBq A00;

    @Override // p000X.MBq, p000X.AbstractC50297OKs, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.A00.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        MBq mBq = this.A00;
        NHW.A01(i, mBq.size());
        return mBq.get(ECF.A06(this.A00) - i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A00.size();
    }
}
