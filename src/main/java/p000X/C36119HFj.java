package p000X;

import java.util.Comparator;

/* renamed from: X.HFj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36119HFj implements Comparator {
    public HR2 A00;

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        C30246EEu c30246EEu2 = (C30246EEu) obj2;
        boolean zA0Q = C24750yX.A0Q(0, c30246EEu, c30246EEu2);
        HR2 hr2 = this.A00;
        Number number = (Number) c30246EEu.A08(hr2);
        Number number2 = (Number) c30246EEu2.A08(hr2);
        if (number == null) {
            if (number2 == null) {
                return 0;
            }
            return zA0Q ? 1 : 0;
        }
        if (number2 == null) {
            return -1;
        }
        return Float.compare(number.floatValue(), number2.floatValue());
    }
}
