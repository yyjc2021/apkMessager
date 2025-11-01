package p000X;

import android.util.SparseArray;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r25v0 X.SUY, still in use, count: 1, list:
  (r25v0 X.SUY) from 0x0112: INVOKE (r12v3 android.util.SparseArray), (1 int), (r25v0 X.SUY) VIRTUAL call: android.util.SparseArray.put(int, java.lang.Object):void A[MD:(int, E):void (c)]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes11.dex */
public final class SUY {
    UNKNOWN_MOBILE_SUBTYPE(0),
    /* JADX INFO: Fake field, exist only in values array */
    GPRS(1),
    /* JADX INFO: Fake field, exist only in values array */
    EDGE(2),
    /* JADX INFO: Fake field, exist only in values array */
    UMTS(3),
    /* JADX INFO: Fake field, exist only in values array */
    CDMA(4),
    /* JADX INFO: Fake field, exist only in values array */
    EVDO_0(5),
    /* JADX INFO: Fake field, exist only in values array */
    EVDO_A(6),
    /* JADX INFO: Fake field, exist only in values array */
    RTT(7),
    /* JADX INFO: Fake field, exist only in values array */
    HSDPA(8),
    /* JADX INFO: Fake field, exist only in values array */
    HSUPA(9),
    /* JADX INFO: Fake field, exist only in values array */
    HSPA(10),
    /* JADX INFO: Fake field, exist only in values array */
    IDEN(11),
    /* JADX INFO: Fake field, exist only in values array */
    EVDO_B(12),
    /* JADX INFO: Fake field, exist only in values array */
    LTE(13),
    /* JADX INFO: Fake field, exist only in values array */
    EHRPD(14),
    /* JADX INFO: Fake field, exist only in values array */
    HSPAP(15),
    /* JADX INFO: Fake field, exist only in values array */
    GSM(16),
    /* JADX INFO: Fake field, exist only in values array */
    TD_SCDMA(17),
    /* JADX INFO: Fake field, exist only in values array */
    IWLAN(18),
    /* JADX INFO: Fake field, exist only in values array */
    LTE_CA(19),
    COMBINED(100);

    public static final SparseArray A00;
    public final int value;

    static {
        SUY suy = UNKNOWN_MOBILE_SUBTYPE;
        SparseArray sparseArray = new SparseArray();
        A00 = sparseArray;
        sparseArray.put(0, suy);
        sparseArray.put(1, suy);
        sparseArray.put(2, suy);
        sparseArray.put(3, suy);
        sparseArray.put(4, suy);
        sparseArray.put(5, suy);
        sparseArray.put(6, suy);
        sparseArray.put(7, suy);
        sparseArray.put(8, suy);
        sparseArray.put(9, suy);
        sparseArray.put(10, suy);
        sparseArray.put(11, suy);
        sparseArray.put(12, suy);
        sparseArray.put(13, suy);
        sparseArray.put(14, suy);
        sparseArray.put(15, suy);
        sparseArray.put(16, suy);
        sparseArray.put(17, suy);
        sparseArray.put(18, suy);
        sparseArray.put(19, suy);
    }

    public SUY(int i) {
        this.value = i;
    }

    public static SUY valueOf(String str) {
        return (SUY) Enum.valueOf(SUY.class, str);
    }

    public static SUY[] values() {
        return (SUY[]) A01.clone();
    }
}
