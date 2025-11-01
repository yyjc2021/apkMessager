package p000X;

import android.util.SparseArray;
import java.util.AbstractCollection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0Lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC09660Lx {
    public static final Set A00 = new HashSet<String>() { // from class: X.11O
        {
            SparseArray sparseArray = C0C5.A00;
            A00(sparseArray, this, 46);
            A00(sparseArray, this, 47);
            A00(sparseArray, this, 69);
            A00(sparseArray, this, 70);
            A00(sparseArray, this, 95);
            A00(sparseArray, this, 96);
            A00(sparseArray, this, 59);
            A00(sparseArray, this, 97);
            A00(sparseArray, this, 76);
            A00(sparseArray, this, 137);
            A00(sparseArray, this, 79);
            A00(sparseArray, this, 80);
            A00(sparseArray, this, 178);
            A00(sparseArray, this, 241);
            A00(sparseArray, this, 34);
        }

        public static void A00(SparseArray sparseArray, AbstractCollection abstractCollection, int i) {
            abstractCollection.add(sparseArray.get(i));
        }
    };

    void Bes(String str);

    void Bet(String str, String str2);

    void Beu(String str, Map map);

    void D58(C0FG c0fg);
}
