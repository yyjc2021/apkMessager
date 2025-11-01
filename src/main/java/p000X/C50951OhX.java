package p000X;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.io.File;
import java.util.HashMap;

/* renamed from: X.OhX */
/* loaded from: classes10.dex */
public final class C50951OhX {
    public InterfaceC55561RkU A00;
    public final HashMap A03 = AnonymousClass001.A0w();
    public final SparseArray A01 = AbstractC36435HSq.A0f();
    public final SparseBooleanArray A04 = new SparseBooleanArray();
    public final SparseBooleanArray A02 = new SparseBooleanArray();

    public C50951OhX(File file) {
        this.A00 = new C50952OhY(AnonymousClass001.A0F(file, "cached_content_index.exi"));
    }

    public C51020Oie A00(String str) {
        int iKeyAt;
        HashMap map = this.A03;
        C51020Oie c51020Oie = (C51020Oie) map.get(str);
        if (c51020Oie != null) {
            return c51020Oie;
        }
        SparseArray sparseArray = this.A01;
        int size = sparseArray.size();
        int i = 0;
        if (size == 0) {
            iKeyAt = 0;
        } else {
            iKeyAt = sparseArray.keyAt(size - 1) + 1;
            if (iKeyAt < 0) {
                while (i < size && i == sparseArray.keyAt(i)) {
                    i++;
                }
                iKeyAt = i;
            }
        }
        C51020Oie c51020Oie2 = new C51020Oie(C51018Oic.A02, str, iKeyAt);
        map.put(str, c51020Oie2);
        sparseArray.put(iKeyAt, str);
        this.A02.put(iKeyAt, true);
        ((C50952OhY) this.A00).A01 = true;
        return c51020Oie2;
    }

    public void A01() {
        InterfaceC55561RkU interfaceC55561RkU = this.A00;
        HashMap map = this.A03;
        C50952OhY c50952OhY = (C50952OhY) interfaceC55561RkU;
        if (c50952OhY.A01) {
            c50952OhY.A00(map);
        }
        SparseBooleanArray sparseBooleanArray = this.A04;
        int size = sparseBooleanArray.size();
        for (int i = 0; i < size; i++) {
            this.A01.remove(sparseBooleanArray.keyAt(i));
        }
        sparseBooleanArray.clear();
        this.A02.clear();
    }

    public void A02(String str) {
        HashMap map = this.A03;
        C51020Oie c51020Oie = (C51020Oie) map.get(str);
        if (c51020Oie != null && c51020Oie.A04.isEmpty() && c51020Oie.A03.isEmpty()) {
            map.remove(str);
            int i = c51020Oie.A01;
            SparseBooleanArray sparseBooleanArray = this.A02;
            boolean z = sparseBooleanArray.get(i);
            ((C50952OhY) this.A00).A01 = true;
            SparseArray sparseArray = this.A01;
            if (z) {
                sparseArray.remove(i);
                sparseBooleanArray.delete(i);
            } else {
                sparseArray.put(i, null);
                this.A04.put(i, true);
            }
        }
    }
}
