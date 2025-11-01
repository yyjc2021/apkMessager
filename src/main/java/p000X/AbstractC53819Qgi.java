package p000X;

import com.facebook.inspiration.model.InspirationEffect;
import com.facebook.inspiration.model.InspirationEffectWithSource;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.Qgi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53819Qgi {
    public static final InspirationEffectWithSource A00 = A00();

    public static final InspirationEffectWithSource A00() {
        C53750QaH c53750QaH = new C53750QaH();
        c53750QaH.A02("alpha_top");
        QXb qXb = new QXb();
        qXb.A0H = "1752514608329267";
        qXb.A0J = "MANUAL";
        qXb.A0O = ConstantsKt.CAMERA_ID_FRONT;
        return new InspirationEffectWithSource(c53750QaH.A00(new InspirationEffect(qXb)));
    }

    public static final boolean A01(InspirationEffectWithSource inspirationEffectWithSource) {
        if (inspirationEffectWithSource == null) {
            return true;
        }
        InspirationEffect inspirationEffectA01 = inspirationEffectWithSource.A01();
        C24750yX.A0C(inspirationEffectA01);
        return AbstractC53798QbU.A01(inspirationEffectA01);
    }
}
