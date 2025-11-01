package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* renamed from: X.JYm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40932JYm {
    public final Context A00;
    public final Integer A01;

    public C40932JYm(Context context, EnumC39955Ixc enumC39955Ixc) {
        Integer num;
        this.A00 = context;
        int iOrdinal = enumC39955Ixc.ordinal();
        if (iOrdinal == 0) {
            num = C0RG.A0C;
        } else if (iOrdinal == 1) {
            num = C0RG.A01;
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            num = C0RG.A00;
        }
        this.A01 = num;
    }

    public final C41626Jkh A00(Function0 function0) {
        EnumC39807IvE enumC39807IvE = EnumC39807IvE.A02;
        Context context = this.A00;
        String string = context.getString(2132026544);
        String strA0t = C18N.A0t(context, 2132026545);
        String string2 = context.getString(2132026571);
        if (function0 == null) {
            string2 = null;
        }
        return new C41626Jkh(enumC39807IvE, C42764KKl.A00, string, strA0t, string2, this.A01, function0);
    }

    public final C41626Jkh A01(Function0 function0) {
        EnumC39807IvE enumC39807IvE = EnumC39807IvE.A02;
        Context context = this.A00;
        return new C41626Jkh(enumC39807IvE, C42764KKl.A00, context.getString(2132026535), context.getString(2132026536), context.getString(2132026571), this.A01, function0);
    }

    public final C41626Jkh A02(Function0 function0) {
        EnumC39807IvE enumC39807IvE = EnumC39807IvE.A02;
        Context context = this.A00;
        return new C41626Jkh(enumC39807IvE, C42763KKk.A00, context.getString(2132026548), context.getString(2132026549), context.getString(2132026571), this.A01, function0);
    }
}
