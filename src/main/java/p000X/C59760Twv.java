package p000X;

import java.io.Serializable;
import java.util.Comparator;

/* renamed from: X.Twv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59760Twv implements Comparator, Serializable {
    public float average;

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        float f = ((SSa) obj2).A00;
        float f2 = this.average;
        return Float.compare(AbstractC165607oQ.A01(f, f2), AbstractC165607oQ.A01(((SSa) obj).A00, f2));
    }
}
