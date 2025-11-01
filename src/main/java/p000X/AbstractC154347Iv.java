package p000X;

import android.content.Context;
import android.media.AudioManager;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Iv */
/* loaded from: classes4.dex */
public abstract class AbstractC154347Iv extends AbstractC878046y {
    public static final C126555xb A00(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C126555xb c126555xb = new C126555xb();
        c126555xb.A02 = c1AeA0D;
        Context context = (Context) AbstractC93744aC.A0f(c1AeA0D, 66026);
        c126555xb.A00 = context;
        c126555xb.A01 = (AudioManager) AbstractC93744aC.A0c(context, 1, 131211);
        c126555xb.A03 = (C78773lK) C272118f.A01(81983);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c126555xb;
    }
}
