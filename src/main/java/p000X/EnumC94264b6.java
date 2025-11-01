package p000X;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v0 X.4b6, still in use, count: 1, list:
  (r7v0 X.4b6) from 0x0040: FILLED_NEW_ARRAY (r2v0 X.4b6), (r3v0 X.4b6), (r4v0 X.4b6), (r5v0 X.4b6), (r6v0 X.4b6), (r7v0 X.4b6) A[WRAPPED] elemType: X.4b6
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
/* renamed from: X.4b6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC94264b6 {
    ZERO,
    ONE,
    TWO,
    FEW,
    MANY,
    /* JADX INFO: Fake field, exist only in values array */
    OTHER;

    public static final EnumC94264b6[] A00;

    static {
        EnumC94264b6 enumC94264b6 = ZERO;
        EnumC94264b6 enumC94264b62 = ONE;
        EnumC94264b6 enumC94264b63 = TWO;
        EnumC94264b6 enumC94264b64 = FEW;
        EnumC94264b6 enumC94264b65 = MANY;
        A00 = new EnumC94264b6[]{enumC94264b6, enumC94264b62, enumC94264b63, enumC94264b64, enumC94264b65, enumC94264b6};
    }

    public EnumC94264b6() {
    }

    public static EnumC94264b6 valueOf(String str) {
        return (EnumC94264b6) Enum.valueOf(EnumC94264b6.class, str);
    }

    public static EnumC94264b6[] values() {
        return (EnumC94264b6[]) A01.clone();
    }
}
