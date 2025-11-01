package p000X;

import android.graphics.Color;
import android.util.SparseArray;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.KJe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42731KJe implements L02, InterfaceC44369KvX, Cloneable {
    public int A00;
    public SparseArray A01;
    public boolean A02;
    public volatile int A03;

    @Override // p000X.L02
    public InterfaceC44369KvX ACq() {
        boolean z = this.A02;
        int i = this.A00;
        int size = this.A01.size();
        C42731KJe c42731KJe = new C42731KJe();
        c42731KJe.A02 = z;
        c42731KJe.A00 = i;
        c42731KJe.A01 = new SparseArray(size);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c42731KJe.A03 = this.A03;
        SparseArray sparseArray = c42731KJe.A01;
        SparseArray sparseArray2 = this.A01;
        int size2 = sparseArray2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            sparseArray.append(sparseArray2.keyAt(i2), sparseArray2.valueAt(i2));
        }
        return c42731KJe;
    }

    @Override // p000X.L02
    public List AeZ(int i) {
        Object obj = this.A01.get(i);
        return obj == null ? Collections.emptyList() : (List) obj;
    }

    @Override // p000X.L02
    public int Aeo() {
        return this.A03;
    }

    @Override // p000X.L02
    public int Af3(InterfaceC44388Kvr interfaceC44388Kvr, int i, int i2, int i3) {
        SparseArray sparseArray = this.A01;
        Object obj = sparseArray.get(i);
        Object obj2 = sparseArray.get(i2);
        if (interfaceC44388Kvr.BWL() && obj2 != null) {
            obj = obj2;
        } else if (obj == null) {
            return i3;
        }
        return Color.parseColor(AnonymousClass001.A0Z(obj, "#", AnonymousClass001.A0k()));
    }

    @Override // p000X.L02
    public InterfaceC44543KyP AnO(int i) {
        throw AnonymousClass001.A0q("Only supported in Bloks as BloksModel.");
    }

    @Override // p000X.L02
    public float Ap7(int i, float f) {
        Object obj = this.A01.get(i);
        return obj != null ? C18N.A00(obj) : f;
    }

    @Override // p000X.L02
    public List Av5() {
        return null;
    }

    @Override // p000X.L02
    public List AwH(int i) {
        Object obj = this.A01.get(i);
        return obj == null ? Collections.emptyList() : (List) obj;
    }

    @Override // p000X.L02
    public L02 B0l(int i) {
        List listAeZ = AeZ(i);
        if (listAeZ.isEmpty()) {
            return null;
        }
        return (L02) C18N.A0p(listAeZ);
    }

    @Override // p000X.L02
    public InterfaceC44570Kyq BEt() {
        return null;
    }

    @Override // p000X.L02
    public String BGC(int i, String str) {
        Object obj = this.A01.get(i);
        return obj != null ? (String) obj : str;
    }

    @Override // p000X.L02
    public int BGX() {
        return this.A00;
    }

    @Override // p000X.L02
    public Object BLy(int i) {
        return this.A01.get(i);
    }

    @Override // p000X.L02
    public boolean DFs(InterfaceC44368KvW interfaceC44368KvW) {
        SparseArray sparseArray = this.A01;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            if (interfaceC44368KvW.DL1(sparseArray.keyAt(i), sparseArray.valueAt(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.L02
    public boolean getBoolean(int i, boolean z) {
        Boolean boolA00 = HXV.A00(this.A01.get(i));
        return boolA00 != null ? boolA00.booleanValue() : z;
    }

    @Override // p000X.L02
    public String getId() {
        Object obj = this.A01.get(33);
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Number) {
            return String.valueOf(AnonymousClass001.A07(obj));
        }
        throw AnonymousClass002.A05(obj, "Bloks id only supports long and String types but got: ", AnonymousClass001.A0k());
    }

    @Override // p000X.L02
    public int getInt(int i, int i2) {
        Object obj = this.A01.get(i);
        return obj != null ? AnonymousClass001.A01(obj) : i2;
    }

    @Override // p000X.L02
    public long getLong(int i, long j) {
        Object obj = this.A01.get(i);
        return obj != null ? AnonymousClass001.A07(obj) : j;
    }

    @Override // p000X.L02
    public String getString(int i) {
        return (String) this.A01.get(i);
    }

    @Override // p000X.InterfaceC44369KvX
    public void put(int i, Object obj) {
        this.A01.append(i, obj);
    }
}
