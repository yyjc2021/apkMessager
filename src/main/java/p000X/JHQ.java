package p000X;

import android.content.Context;

/* loaded from: classes8.dex */
public abstract class JHQ {
    public static final int A00(Context context, EnumC39955Ixc enumC39955Ixc, EnumC40033Iyx enumC40033Iyx) {
        C24750yX.A0G(enumC39955Ixc, 2);
        KPS kps = new KPS(context);
        int iOrdinal = enumC39955Ixc.ordinal();
        boolean zA00 = true;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zA00 = false;
            } else {
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
                zA00 = JGK.A00(context);
            }
        }
        return kps.AGo(enumC40033Iyx, zA00);
    }
}
