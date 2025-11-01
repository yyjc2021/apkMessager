package p000X;

import com.google.common.base.Objects;
import com.google.common.collect.HashBiMap;

/* renamed from: X.PNa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51919PNa extends AbstractC882449f {
    public int A00;
    public HashBiMap A01;
    public Object A02;

    private void A00() {
        int i = this.A00;
        if (i != -1) {
            HashBiMap hashBiMap = this.A01;
            if (i <= hashBiMap.A02 && Objects.equal(this.A02, hashBiMap.A0C[i])) {
                return;
            }
        }
        HashBiMap hashBiMap2 = this.A01;
        Object obj = this.A02;
        this.A00 = hashBiMap2.A0D(obj, C1AH.A02(obj));
    }

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public Object getKey() {
        return this.A02;
    }

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public Object getValue() {
        A00();
        int i = this.A00;
        if (i == -1) {
            return null;
        }
        return this.A01.A0B[i];
    }

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public Object setValue(Object key) {
        A00();
        int i = this.A00;
        HashBiMap hashBiMap = this.A01;
        if (i == -1) {
            hashBiMap.A0E(this.A02, key);
            return null;
        }
        Object obj = hashBiMap.A0B[i];
        if (Objects.equal(obj, key)) {
            return key;
        }
        HashBiMap.A0A(hashBiMap, key, this.A00);
        return obj;
    }
}
