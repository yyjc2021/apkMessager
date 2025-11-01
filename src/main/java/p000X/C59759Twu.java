package p000X;

import java.io.Serializable;
import java.util.Comparator;

/* renamed from: X.Twu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59759Twu implements Comparator, Serializable {
    public float average;

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        SSa sSa = (SSa) obj;
        SSa sSa2 = (SSa) obj2;
        int i = sSa2.A01;
        int i2 = sSa.A01;
        if (i != i2) {
            return i < i2 ? -1 : 1;
        }
        float f = sSa.A00;
        float f2 = this.average;
        return Float.compare(AbstractC165607oQ.A01(f, f2), AbstractC165607oQ.A01(sSa2.A00, f2));
    }
}
