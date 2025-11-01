package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.inspiration.model.fonts.InspirationFont;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BPG extends AbstractC878046y {
    public static final C53547QNm A00(C45U c45u) {
        InspirationFont inspirationFont = C53547QNm.A03;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C53547QNm c53547QNm = new C53547QNm();
        c53547QNm.A01 = c1AeA0D;
        C273418w c273418wA0L = AbstractC165647oU.A0L(c1AeA0D, 66026);
        c53547QNm.A02 = c273418wA0L;
        Typeface typefaceA00 = C43911wQ.A00((Context) C273418w.A0D(c273418wA0L), null, C0RG.A00, C0RG.A0N);
        if (typefaceA00 == null) {
            throw AnonymousClass001.A0O();
        }
        c53547QNm.A00 = typefaceA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53547QNm;
    }
}
