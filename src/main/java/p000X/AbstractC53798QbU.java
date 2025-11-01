package p000X;

import com.facebook.inspiration.model.InspirationEffect;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;

/* renamed from: X.QbU, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53798QbU {
    public static final QXb A00(String str) {
        QXb qXb = new QXb();
        qXb.A0H = str;
        qXb.A0J = "MANUAL";
        qXb.A0O = ConstantsKt.CAMERA_ID_FRONT;
        return qXb;
    }

    public static final boolean A01(InspirationEffect inspirationEffect) {
        C24750yX.A0G(inspirationEffect, 0);
        return "1752514608329267".equals(inspirationEffect.A0H);
    }

    public static final boolean A02(ImmutableList immutableList) {
        return immutableList.size() == 1 && A01((InspirationEffect) AbstractC93744aC.A0g(immutableList, 0));
    }
}
