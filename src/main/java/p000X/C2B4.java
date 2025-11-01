package p000X;

import android.util.SparseIntArray;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;

/* renamed from: X.2B4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2B4 {
    public final int A00;
    public final int A01;
    public final AnonymousClass456 A02;
    public final C2AW A03;
    public final C2AW A04;
    public final C2AW A05;
    public final C2AW A06;
    public final InterfaceC876946j A07;
    public final InterfaceC876946j A08;
    public final InterfaceC876946j A09;
    public final String A0A;

    public C2B4(AnonymousClass456 anonymousClass456, C2AW c2aw, String str, int i, int i2) {
        if (C2B6.A00().Bc3()) {
            C2B6.A03("PoolConfig()");
        }
        this.A03 = new C2AW(C2B9.A00, 0, -1);
        this.A07 = C2BA.A00();
        if (c2aw == null) {
            int i3 = C3F2.A00;
            int i4 = 131072;
            SparseIntArray sparseIntArray = new SparseIntArray();
            do {
                sparseIntArray.put(i4, i3);
                i4 *= 2;
            } while (i4 <= 4194304);
            c2aw = new C2AW(sparseIntArray, 131072, i3);
        }
        this.A04 = c2aw;
        if (anonymousClass456 == null) {
            synchronized (C3PW.class) {
                C3PW c3pw = C3PW.A00;
                anonymousClass456 = c3pw;
                if (c3pw == null) {
                    C3PW c3pw2 = new C3PW();
                    C3PW.A00 = c3pw2;
                    anonymousClass456 = c3pw2;
                }
            }
        }
        this.A02 = anonymousClass456;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        sparseIntArray2.put(1024, 5);
        sparseIntArray2.put(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH, 5);
        sparseIntArray2.put(4096, 5);
        sparseIntArray2.put(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, 5);
        sparseIntArray2.put(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET, 5);
        sparseIntArray2.put(Constants.LOAD_RESULT_PGO, 5);
        sparseIntArray2.put(65536, 5);
        sparseIntArray2.put(131072, 5);
        sparseIntArray2.put(Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED, 2);
        sparseIntArray2.put(Constants.LOAD_RESULT_WITH_VDEX_ODEX, 2);
        sparseIntArray2.put(Constants.LOAD_RESULT_NEED_REOPTIMIZATION, 2);
        this.A05 = new C2AW(sparseIntArray2, 0, -1);
        this.A08 = C2BA.A00();
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        sparseIntArray3.put(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET, 5);
        this.A06 = new C2AW(sparseIntArray3, 0, -1);
        this.A09 = C2BA.A00();
        this.A0A = str == null ? "legacy" : str;
        this.A01 = i2;
        this.A00 = i <= 0 ? 4194304 : i;
        if (C2B6.A00().Bc3()) {
            C2B6.A02();
        }
    }
}
