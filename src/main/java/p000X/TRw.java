package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TRw {
    public static final TRw A00 = new TRw();

    public static final SkO A00(Context context) {
        String string = context.getString(2132030874);
        SkO skO = new SkO();
        skO.A01 = string;
        skO.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return skO;
    }

    public final SkO A01(Context context) {
        String string = context.getString(2132030977);
        SkO skOA00 = A00(context);
        SkO skO = new SkO();
        skO.A01 = string;
        skO.A00 = skOA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return skO;
    }
}
