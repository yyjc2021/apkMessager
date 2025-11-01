package p000X;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
/* loaded from: classes10.dex */
public final class Pa5<FieldDescriptorType> extends C55225Rcp<FieldDescriptorType, Object> {
    public Pa5(int arraySize) {
        super(arraySize);
    }

    @Override // p000X.C55225Rcp
    public void A05() {
        if (!this.A02) {
            if (0 < this.A00.size()) {
                ((Map.Entry) this.A00.get(0)).getKey();
                throw AnonymousClass001.A0R("isRepeated");
            }
            Iterator it = (this.A01.isEmpty() ? T98.A00 : this.A01.entrySet()).iterator();
            if (it.hasNext()) {
                AnonymousClass001.A13(it).getKey();
                throw AnonymousClass001.A0R("isRepeated");
            }
        }
        super.A05();
    }

    @Override // p000X.C55225Rcp, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object key, Object value) {
        return super.put((Comparable) key, value);
    }
}
