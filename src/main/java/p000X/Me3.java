package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public abstract class Me3 {
    public static final void A00(Context context, AbstractC27805D5f abstractC27805D5f, Integer num) {
        String strA00;
        C18P.A1I(num, abstractC27805D5f);
        C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        switch (num.intValue()) {
            case 1:
                strA00 = "messenger_gaming_coplay";
                break;
            case 2:
                strA00 = "messenger_gaming_coplay_nonjoiner";
                break;
            case 3:
                strA00 = AbstractC36434HSp.A00(318);
                break;
            default:
                strA00 = "messenger_gaming_composer";
                break;
        }
        AbstractC47337MgP.A00(context, abstractC27805D5f, null, "fb_dma_gaming", strA00, AbstractC44810L6p.A0j(c30851Pw), null, null);
    }
}
