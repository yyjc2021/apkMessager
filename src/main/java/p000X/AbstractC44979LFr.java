package p000X;

/* renamed from: X.LFr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44979LFr {
    public static final LFq A00(String str) {
        for (LFq lFq : LFq.A00) {
            if (C24750yX.areEqual(lFq.toString(), str)) {
                return lFq;
            }
        }
        C28901Gt.A01(C1HA.A03, LG4.A0d, AbstractC10760Rg.A0Z("Error finding DragToDismiss enum value for: ", str), null);
        return LFq.A03;
    }
}
