package p000X;

/* loaded from: classes11.dex */
public abstract class THY {
    public static final AbstractC57330SlU A00(AbstractC57330SlU abstractC57330SlU) {
        AbstractC57330SlU abstractC57330SlUA01 = A01(abstractC57330SlU);
        int iA02 = abstractC57330SlUA01.A02();
        for (int i = 0; i < iA02; i++) {
            abstractC57330SlUA01.A04(i, abstractC57330SlU.A01(i));
        }
        return abstractC57330SlUA01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final AbstractC57330SlU A01(AbstractC57330SlU abstractC57330SlU) {
        S40 s40A00;
        if (abstractC57330SlU instanceof C56380S3z) {
            C56380S3z c56380S3z = new C56380S3z();
            c56380S3z.A00 = 0.0f;
            c56380S3z.A01 = 0.0f;
            c56380S3z.A02 = 0.0f;
            c56380S3z.A03 = 0.0f;
            s40A00 = c56380S3z;
        } else if (abstractC57330SlU instanceof C56379S3y) {
            C56379S3y c56379S3y = new C56379S3y();
            c56379S3y.A00 = 0.0f;
            c56379S3y.A01 = 0.0f;
            c56379S3y.A02 = 0.0f;
            s40A00 = c56379S3y;
        } else if (abstractC57330SlU instanceof C56378S3x) {
            C56378S3x c56378S3x = new C56378S3x();
            c56378S3x.A00 = 0.0f;
            c56378S3x.A01 = 0.0f;
            s40A00 = c56378S3x;
        } else {
            s40A00 = S40.A00(0.0f);
        }
        C24750yX.A0K(s40A00, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return s40A00;
    }
}
