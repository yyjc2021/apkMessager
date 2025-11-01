package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.JuL */
/* loaded from: classes8.dex */
public abstract class AbstractC42038JuL {
    public static final float A00(InterfaceC881248q interfaceC881248q, EnumC40024Iyo enumC40024Iyo) {
        C24750yX.A0I(interfaceC881248q, enumC40024Iyo);
        return C41837JqI.A00(AbstractC41986JtH.A03(interfaceC881248q)).AIg(enumC40024Iyo);
    }

    public static final float A01(InterfaceC881248q interfaceC881248q, EnumC40029Iyt enumC40029Iyt) {
        C24750yX.A0I(interfaceC881248q, enumC40029Iyt);
        return C41837JqI.A00(AbstractC41986JtH.A03(interfaceC881248q)).DAv(enumC40029Iyt);
    }

    public static final float A02(InterfaceC881248q interfaceC881248q, EnumC40030Iyu enumC40030Iyu) {
        return C41837JqI.A00(AbstractC41986JtH.A02(interfaceC881248q)).DBW(enumC40030Iyu);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A03(InterfaceC881248q interfaceC881248q, EnumC40033Iyx enumC40033Iyx, String str) {
        InterfaceC44637Kzw interfaceC44637KzwA00;
        C03R c03r;
        C24750yX.A0I(interfaceC881248q, enumC40033Iyx);
        InterfaceC44222Kt4 interfaceC44222Kt4A03 = AbstractC41986JtH.A03(interfaceC881248q);
        if (str == null || (c03r = C82K.A00) == null) {
            interfaceC44637KzwA00 = C41837JqI.A00(interfaceC44222Kt4A03);
        } else {
            Object obj = c03r.first;
            interfaceC44637KzwA00 = (InterfaceC44637Kzw) c03r.second;
            if (!C24750yX.areEqual(obj, str) || interfaceC44637KzwA00 == null) {
            }
        }
        return InterfaceC44637Kzw.A00(interfaceC44222Kt4A03, interfaceC44637KzwA00, enumC40033Iyx);
    }

    public static long A04(InterfaceC881248q interfaceC881248q, EnumC40024Iyo enumC40024Iyo) {
        return Double.doubleToRawLongBits(A00(interfaceC881248q, enumC40024Iyo));
    }

    public static long A05(InterfaceC881248q interfaceC881248q, EnumC40029Iyt enumC40029Iyt) {
        return Double.doubleToRawLongBits(A01(interfaceC881248q, enumC40029Iyt));
    }

    public static long A06(InterfaceC881248q interfaceC881248q, EnumC40030Iyu enumC40030Iyu) {
        return Double.doubleToRawLongBits(A02(interfaceC881248q, enumC40030Iyu));
    }

    public static ColorDrawable A07(InterfaceC881248q interfaceC881248q, EnumC40033Iyx enumC40033Iyx) {
        return new ColorDrawable(A03(interfaceC881248q, enumC40033Iyx, null));
    }

    public static final Drawable A08(InterfaceC881248q interfaceC881248q, int i) {
        C24750yX.A0G(interfaceC881248q, 0);
        Drawable drawable = AbstractC480329m.A00(interfaceC881248q).getDrawable(i);
        if (drawable != null) {
            return drawable;
        }
        throw C18O.A0V("Unable to find the drawable for icon ", i);
    }

    public static final Drawable A09(InterfaceC881248q interfaceC881248q, EnumC40032Iyw enumC40032Iyw, EnumC40032Iyw enumC40032Iyw2, Integer num) {
        boolean zA0V = C24750yX.A0V(interfaceC881248q, enumC40032Iyw);
        Object objA0M = interfaceC881248q.AgU().A0M(JAC.class);
        if (objA0M == null) {
            throw AnonymousClass001.A0O();
        }
        InterfaceC44544KyQ interfaceC44544KyQ = ((JAC) objA0M).A01;
        boolean zA1T = AbstractC93754aD.A1T(AbstractC165617oR.A0A(AbstractC480329m.A00(interfaceC881248q)).getLayoutDirection(), zA0V ? 1 : 0);
        if (enumC40032Iyw2 != null && zA1T) {
            enumC40032Iyw = enumC40032Iyw2;
        }
        Drawable drawableA08 = A08(interfaceC881248q, interfaceC44544KyQ.As7(enumC40032Iyw));
        if (num == null) {
            return drawableA08;
        }
        Drawable drawableMutate = drawableA08.mutate();
        AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawableMutate, num.intValue());
        return drawableMutate;
    }

    public static final Drawable A0A(InterfaceC881248q interfaceC881248q, EnumC40032Iyw enumC40032Iyw, EnumC40033Iyx enumC40033Iyx) {
        C24750yX.A0I(interfaceC881248q, enumC40032Iyw);
        return A09(interfaceC881248q, enumC40032Iyw, null, enumC40033Iyx != null ? A0B(interfaceC881248q, enumC40033Iyx, null) : null);
    }

    public static Integer A0B(InterfaceC881248q interfaceC881248q, EnumC40033Iyx enumC40033Iyx, String str) {
        return Integer.valueOf(A03(interfaceC881248q, enumC40033Iyx, str));
    }

    public static void A0C(GradientDrawable gradientDrawable, InterfaceC881248q interfaceC881248q, EnumC40033Iyx enumC40033Iyx) {
        gradientDrawable.setColor(A03(interfaceC881248q, enumC40033Iyx, null));
    }

    public static void A0D(C1287564u c1287564u, InterfaceC881248q interfaceC881248q, AnonymousClass277 anonymousClass277, EnumC40033Iyx enumC40033Iyx, String str) {
        c1287564u.A08(anonymousClass277, A03(interfaceC881248q, enumC40033Iyx, str));
    }

    @NeverInline
    public static final boolean A0E(InterfaceC881248q interfaceC881248q, EnumC40025Iyp enumC40025Iyp) {
        return C41837JqI.A00(AbstractC41986JtH.A02(interfaceC881248q)).AUs(enumC40025Iyp);
    }
}
