package p000X;

import android.util.SparseArray;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v0 X.SUX, still in use, count: 1, list:
  (r9v0 X.SUX) from 0x0043: INVOKE (r0v7 android.util.SparseArray), (1 int), (r9v0 X.SUX) VIRTUAL call: android.util.SparseArray.put(int, java.lang.Object):void A[MD:(int, E):void (c)]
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
public final class SUX {
    DEFAULT(0),
    /* JADX INFO: Fake field, exist only in values array */
    UNMETERED_ONLY(1),
    /* JADX INFO: Fake field, exist only in values array */
    UNMETERED_OR_DAILY(2),
    /* JADX INFO: Fake field, exist only in values array */
    FAST_IF_RADIO_AWAKE(3),
    /* JADX INFO: Fake field, exist only in values array */
    NEVER(4),
    /* JADX INFO: Fake field, exist only in values array */
    UNRECOGNIZED(-1);

    public static final SparseArray A00;
    public final int value;

    static {
        SUX sux = DEFAULT;
        SparseArray sparseArray = new SparseArray();
        A00 = sparseArray;
        sparseArray.put(0, sux);
        sparseArray.put(1, sux);
        sparseArray.put(2, sux);
        sparseArray.put(3, sux);
        sparseArray.put(4, sux);
        sparseArray.put(-1, sux);
    }

    public SUX(int i) {
        this.value = i;
    }

    public static SUX valueOf(String str) {
        return (SUX) Enum.valueOf(SUX.class, str);
    }

    public static SUX[] values() {
        return (SUX[]) A01.clone();
    }
}
