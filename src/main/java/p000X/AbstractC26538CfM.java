package p000X;

import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.CfM */
/* loaded from: classes6.dex */
public abstract class AbstractC26538CfM {
    public static void A00(EnumC34131dQ enumC34131dQ, ImmutableList.Builder builder, CharSequence charSequence) {
        C24750yX.A0I(enumC34131dQ, charSequence);
        CYA cya = new CYA();
        cya.A01 = charSequence;
        cya.A00 = enumC34131dQ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        DSX dsx = new DSX();
        dsx.A00 = cya;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) dsx);
    }
}
