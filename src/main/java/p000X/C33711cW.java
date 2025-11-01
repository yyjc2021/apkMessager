package p000X;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.GoogleApiAvailability;

/* renamed from: X.1cW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33711cW {
    public L7F A00;
    public final SparseIntArray A01;

    public C33711cW(L7F l7f) {
        this.A01 = new SparseIntArray();
        if (l7f != null) {
            this.A00 = l7f;
        } else {
            C1ZW.A02(l7f);
            throw C0RU.createAndThrow();
        }
    }

    public final int A00(Context context, InterfaceC880048b interfaceC880048b) {
        C1ZW.A02(context);
        C1ZW.A02(interfaceC880048b);
        int iB0S = interfaceC880048b.B0S();
        SparseIntArray sparseIntArray = this.A01;
        int iA05 = sparseIntArray.get(iB0S, -1);
        if (iA05 == -1) {
            int i = 0;
            while (true) {
                if (i >= sparseIntArray.size()) {
                    iA05 = this.A00.A05(context, iB0S);
                    break;
                }
                int iKeyAt = sparseIntArray.keyAt(i);
                if (iKeyAt > iB0S && sparseIntArray.get(iKeyAt) == 0) {
                    iA05 = 0;
                    break;
                }
                i++;
            }
            sparseIntArray.put(iB0S, iA05);
        }
        return iA05;
    }

    public C33711cW() {
        this(GoogleApiAvailability.A00);
    }
}
