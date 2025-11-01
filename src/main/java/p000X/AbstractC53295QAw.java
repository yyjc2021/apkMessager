package p000X;

/* renamed from: X.QAw */
/* loaded from: classes10.dex */
public abstract /* synthetic */ class AbstractC53295QAw {
    public static /* synthetic */ long A00(long j, long j2) {
        long j3 = j + j2;
        boolean zA1S = AbstractC93754aD.A1S(((j2 ^ j) > 0L ? 1 : ((j2 ^ j) == 0L ? 0 : -1)));
        if ((j ^ j3) >= 0 || zA1S) {
            return j3;
        }
        throw new ArithmeticException();
    }
}
