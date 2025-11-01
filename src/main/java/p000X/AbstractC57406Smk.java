package p000X;

/* renamed from: X.Smk */
/* loaded from: classes11.dex */
public abstract class AbstractC57406Smk {
    public static final int A00(long j, long j2) {
        boolean zA1N = AnonymousClass001.A1N(((j & 1) > 0L ? 1 : ((j & 1) == 0L ? 0 : -1)));
        if (zA1N == AnonymousClass001.A1N(((j2 & 1) > 0L ? 1 : ((j2 & 1) == 0L ? 0 : -1)))) {
            float fA01 = AbstractC36439HSu.A01(j);
            float fA012 = AbstractC36439HSu.A01(j2);
            int iSignum = (int) Math.signum(fA01 - fA012);
            if (Math.min(fA01, fA012) < 0.0f || (zA1N = AnonymousClass001.A1N(((j & 2) > 0L ? 1 : ((j & 2) == 0L ? 0 : -1)))) == AnonymousClass001.A1N(((j2 & 2) > 0L ? 1 : ((j2 & 2) == 0L ? 0 : -1)))) {
                return iSignum;
            }
        }
        return zA1N ? -1 : 1;
    }
}
