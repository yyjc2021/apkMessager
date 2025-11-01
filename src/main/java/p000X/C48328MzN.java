package p000X;

import android.os.Bundle;
import java.util.ArrayList;

/* renamed from: X.MzN */
/* loaded from: classes9.dex */
public final class C48328MzN {
    public static C48328MzN A02;
    public final ArrayList A00 = AnonymousClass001.A0u(8);
    public final NOT A01 = NOT.A00();

    public final void A00(Bundle bundle) {
        NOT not = this.A01;
        if (not.A01 != null) {
            ArrayList arrayList = this.A00;
            C18N.A1R(arrayList, System.currentTimeMillis());
            if (arrayList.size() >= 8) {
                long[] jArr = new long[arrayList.size()];
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Object obj = arrayList.get(i);
                    C24750yX.A0C(obj);
                    jArr[i] = AnonymousClass001.A07(obj);
                }
                arrayList.clear();
                NOT.A01(new LUL(bundle, not, jArr), not);
            }
        }
    }
}
