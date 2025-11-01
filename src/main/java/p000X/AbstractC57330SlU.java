package p000X;

/* renamed from: X.SlU */
/* loaded from: classes11.dex */
public abstract class AbstractC57330SlU {
    public float A01(int i) {
        if (this instanceof C56380S3z) {
            C56380S3z c56380S3z = (C56380S3z) this;
            if (i == 0) {
                return c56380S3z.A00;
            }
            if (i == 1) {
                return c56380S3z.A01;
            }
            if (i == 2) {
                return c56380S3z.A02;
            }
            if (i == 3) {
                return c56380S3z.A03;
            }
            return 0.0f;
        }
        if (this instanceof C56379S3y) {
            C56379S3y c56379S3y = (C56379S3y) this;
            if (i == 0) {
                return c56379S3y.A00;
            }
            if (i == 1) {
                return c56379S3y.A01;
            }
            if (i == 2) {
                return c56379S3y.A02;
            }
            return 0.0f;
        }
        if (!(this instanceof C56378S3x)) {
            S40 s40 = (S40) this;
            if (i == 0) {
                return s40.A00;
            }
            return 0.0f;
        }
        C56378S3x c56378S3x = (C56378S3x) this;
        if (i == 0) {
            return c56378S3x.A00;
        }
        if (i == 1) {
            return c56378S3x.A01;
        }
        return 0.0f;
    }

    public int A02() {
        if (this instanceof C56380S3z) {
            return 4;
        }
        if (this instanceof C56379S3y) {
            return 3;
        }
        return this instanceof C56378S3x ? 2 : 1;
    }

    public void A03() {
        if (this instanceof C56380S3z) {
            C56380S3z c56380S3z = (C56380S3z) this;
            c56380S3z.A00 = 0.0f;
            c56380S3z.A01 = 0.0f;
            c56380S3z.A02 = 0.0f;
            c56380S3z.A03 = 0.0f;
            return;
        }
        if (this instanceof C56379S3y) {
            C56379S3y c56379S3y = (C56379S3y) this;
            c56379S3y.A00 = 0.0f;
            c56379S3y.A01 = 0.0f;
            c56379S3y.A02 = 0.0f;
            return;
        }
        if (!(this instanceof C56378S3x)) {
            ((S40) this).A00 = 0.0f;
            return;
        }
        C56378S3x c56378S3x = (C56378S3x) this;
        c56378S3x.A00 = 0.0f;
        c56378S3x.A01 = 0.0f;
    }

    public void A04(int i, float f) {
        if (this instanceof C56380S3z) {
            C56380S3z c56380S3z = (C56380S3z) this;
            if (i == 0) {
                c56380S3z.A00 = f;
                return;
            }
            if (i == 1) {
                c56380S3z.A01 = f;
                return;
            } else if (i == 2) {
                c56380S3z.A02 = f;
                return;
            } else {
                if (i == 3) {
                    c56380S3z.A03 = f;
                    return;
                }
                return;
            }
        }
        if (this instanceof C56379S3y) {
            C56379S3y c56379S3y = (C56379S3y) this;
            if (i == 0) {
                c56379S3y.A00 = f;
                return;
            } else if (i == 1) {
                c56379S3y.A01 = f;
                return;
            } else {
                if (i == 2) {
                    c56379S3y.A02 = f;
                    return;
                }
                return;
            }
        }
        if (!(this instanceof C56378S3x)) {
            S40 s40 = (S40) this;
            if (i == 0) {
                s40.A00 = f;
                return;
            }
            return;
        }
        C56378S3x c56378S3x = (C56378S3x) this;
        if (i == 0) {
            c56378S3x.A00 = f;
        } else if (i == 1) {
            c56378S3x.A01 = f;
        }
    }
}
