package p000X;

import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;

/* loaded from: classes7.dex */
public final class GRU {
    public final C273418w A00 = C273318u.A00(99186);
    public final M4OmnipickerParam A01;
    public final M4OmnipickerParam A02;

    public GRU() {
        GLM glm = new GLM();
        glm.A03(FLD.A03);
        glm.A0Y = true;
        this.A01 = new M4OmnipickerParam(glm);
        GLM glmA01 = A01(FLD.A0F);
        glmA01.A0L = true;
        this.A02 = new M4OmnipickerParam(glmA01);
    }

    public static GLM A00(int i) {
        GLM glmA02 = A02(FLD.A0G);
        glmA02.A02(2132029499);
        glmA02.A01(2132029496);
        glmA02.A0L = true;
        if (i != 0) {
            glmA02.A0O = true;
        }
        return glmA02;
    }

    public static GLM A01(FLD fld) {
        GLM glmA02 = A02(fld);
        glmA02.A02(2132029499);
        glmA02.A01(2132029496);
        return glmA02;
    }

    public static final GLM A02(FLD fld) {
        GLM glm = new GLM();
        glm.A03(fld);
        glm.A0S = true;
        glm.A0Y = true;
        return glm;
    }

    public M4OmnipickerParam A03() {
        GLM glmA01 = A01(FLD.A0F);
        glmA01.A0L = true;
        glmA01.A0T = true;
        return new M4OmnipickerParam(glmA01);
    }
}
