package p000X;

import com.google.common.base.Objects;
import com.google.common.collect.HashBiMap;

/* renamed from: X.PNb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51920PNb extends AbstractC882449f {
    public int A00;
    public final Object A01;
    public final /* synthetic */ HashBiMap A02;

    public C51920PNb(final HashBiMap this$0, int index) {
        this.A02 = this$0;
        this.A01 = this$0.A0B[index];
        this.A00 = index;
    }

    private void A00() {
        int i = this.A00;
        if (i != -1) {
            HashBiMap hashBiMap = this.A02;
            if (i <= hashBiMap.A02 && Objects.equal(hashBiMap.A0B[i], this.A01)) {
                return;
            }
        }
        HashBiMap hashBiMap2 = this.A02;
        Object obj = this.A01;
        this.A00 = hashBiMap2.A0C(obj, C1AH.A02(obj));
    }

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public Object getKey() {
        return this.A01;
    }

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public Object getValue() {
        A00();
        int i = this.A00;
        if (i == -1) {
            return null;
        }
        return this.A02.A0C[i];
    }

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public Object setValue(Object value) {
        A00();
        int i = this.A00;
        HashBiMap hashBiMap = this.A02;
        if (i == -1) {
            hashBiMap.put(this.A01, value);
            return null;
        }
        Object obj = hashBiMap.A0C[i];
        if (Objects.equal(obj, value)) {
            return value;
        }
        HashBiMap.A0B(hashBiMap, value, this.A00, false);
        return obj;
    }
}
