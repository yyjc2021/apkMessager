package p000X;

/* loaded from: classes9.dex */
public final class NtY implements OU5 {
    public C46948MXp A00;

    @Override // p000X.OU5
    public C46107LqW CiD(C5GU c5gu, String str) {
        float[] fArr;
        C46107LqW c46107LqWA00 = this.A00.A00(c5gu, str);
        boolean z = c46107LqWA00.A02;
        double dExp = 0.0d;
        if (z && (fArr = (float[]) c46107LqWA00.A00) != null) {
            float fExp = 0.0f;
            for (float f : fArr) {
                fExp += (float) Math.exp(f);
            }
            dExp = ((float) Math.exp(fArr[1])) / fExp;
        }
        return AbstractC44811L6q.A0H(c46107LqWA00, Double.valueOf(dExp), z);
    }
}
