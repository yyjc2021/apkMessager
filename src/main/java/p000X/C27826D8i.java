package p000X;

import android.content.res.Resources;

/* renamed from: X.D8i, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27826D8i {
    public static final C27826D8i A00 = new C27826D8i();

    public static final float A00(Resources resources) {
        return (Math.max((int) (AbstractC165617oR.A00(resources, resources.getConfiguration().screenWidthDp) + 0.5f), (int) (AbstractC165617oR.A00(resources, resources.getConfiguration().screenHeightDp) + 0.5f)) * 2.0f) / 3.0f;
    }

    public final float A01(Resources resources) {
        float fA00 = AbstractC165617oR.A00(resources, AbstractC22353AkE.A01()) * 4.0f;
        float fA002 = A00(resources);
        float fA003 = ((int) (AbstractC165617oR.A00(resources, resources.getConfiguration().screenWidthDp) + 0.5f)) - fA00;
        if (fA003 <= 0.0f || fA002 <= 0.0f) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Unexpected content width less than 0.  MaxWidth ");
            sbA0k.append(fA002);
            sbA0k.append(", and screenWidthWithoutMargin ");
            sbA0k.append(fA003);
            sbA0k.append(" using margin ");
            sbA0k.append(fA00);
            C18960nH.A0G("DrawerSizeUtil", sbA0k.toString());
        }
        return Math.min(fA002, fA003);
    }
}
