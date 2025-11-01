package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.JHu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40527JHu {
    public static final C42888KPn A00(Context context, C41877Jqx c41877Jqx) {
        C42888KPn c42888KPn;
        C24750yX.A0I(context, c41877Jqx);
        synchronized (AbstractC40566JJh.A01) {
            c42888KPn = AbstractC40566JJh.A00;
            if (c42888KPn == null) {
                J70 j70 = new J70();
                j70.A00 = context;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C41798Jnl c41798JnlA00 = AbstractC40532JHz.A00(context);
                C40989JaJ c40989JaJ = new C40989JaJ();
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                C8RU c8ru = C8RU.A01;
                C40530JHx c40530JHx = new C40530JHx();
                C43971KoO c43971KoO = C43971KoO.A00;
                C42886KPl c42886KPl = new C42886KPl(context);
                C40526JHt c40526JHt = new C40526JHt();
                JR8 jr8 = new JR8();
                JPH jph = new JPH();
                jph.A00 = context;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C42889KPo c42889KPo = new C42889KPo(context, c40526JHt, j70, c41877Jqx, c42886KPl, c40530JHx, jr8, c40989JaJ, c41798JnlA00, jph, c43971KoO, c8ru, c8ru);
                c42888KPn = new C42888KPn();
                c42888KPn.A00 = c42889KPo;
                c42888KPn.A04 = C18N.A10();
                c42888KPn.A03 = C18N.A10();
                c42888KPn.A02 = AnonymousClass001.A0S();
                c42888KPn.A01 = AnonymousClass001.A0S();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC40566JJh.A00 = c42888KPn;
            }
        }
        return c42888KPn;
    }
}
