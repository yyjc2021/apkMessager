package p000X;

import java.util.Map;

/* renamed from: X.RXh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55020RXh implements Map.Entry, C0SI {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Object[] A01;
    public final /* synthetic */ String[] A02;

    public C55020RXh(Object[] objArr, String[] strArr, int i) {
        this.A02 = strArr;
        this.A00 = i;
        this.A01 = objArr;
    }

    @Override // java.util.Map.Entry
    public /* bridge */ /* synthetic */ Object getKey() {
        return this.A02[this.A00];
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.A01[this.A00];
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw AnonymousClass002.A0B();
    }
}
