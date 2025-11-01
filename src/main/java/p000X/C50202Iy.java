package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* renamed from: X.2Iy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50202Iy {
    public static final C50202Iy A01 = new C50202Iy();
    public static final C50212Iz A00 = new InterfaceC878547h() { // from class: X.2Iz
        @Override // p000X.InterfaceC878547h
        public void Bp1(InterfaceC76573fZ interfaceC76573fZ) {
            C24750yX.A0G(interfaceC76573fZ, 0);
            interfaceC76573fZ.CqC();
        }

        @Override // p000X.InterfaceC878547h
        public void CFZ(C55P c55p) {
        }

        @Override // p000X.InterfaceC878547h
        public void onFailure(Throwable th) {
        }
    };

    public int A00(C2J0 c2j0) {
        return C2J1.A00(c2j0);
    }

    public int A01(C2J0 c2j0) {
        return C2J1.A00(c2j0);
    }

    public int A02(Integer num) {
        C24750yX.A0G(num, 1);
        return C2J1.A01(num);
    }

    public int A03(Integer num) {
        C24750yX.A0G(num, 0);
        return C2J1.A01(num);
    }

    public Drawable A04(Context context, AnonymousClass473 anonymousClass473, C2J0 c2j0) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(anonymousClass473, 1);
        int iA00 = C2J1.A00(c2j0);
        Drawable drawable = context.getDrawable(iA00);
        if (drawable != null) {
            return drawable;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Failed to resolve resId ");
        sbA0k.append(iA00);
        throw AnonymousClass002.A05(c2j0, " for MetaAI asset ", sbA0k);
    }

    public Drawable A05(Context context, C2J0 c2j0) {
        int iA00 = C2J1.A00(c2j0);
        Drawable drawable = context.getDrawable(iA00);
        if (drawable != null) {
            return drawable;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Failed to resolve resId ");
        sbA0k.append(iA00);
        throw AnonymousClass002.A05(c2j0, " for MetaAI asset ", sbA0k);
    }

    public void A06(Context context, Integer num) {
        C24750yX.A0G(num, 2);
        int iA01 = C2J1.A01(num);
        C50212Iz c50212Iz = A00;
        C24750yX.A0G(c50212Iz, 2);
        try {
            Drawable drawable = context.getDrawable(iA01);
            if (drawable != null) {
                if (drawable instanceof AbstractC45871zv) {
                    drawable = ((AbstractC45871zv) drawable).A00;
                }
                if (drawable instanceof AbstractC57882iW) {
                    AnonymousClass486 anonymousClass486 = (AnonymousClass486) drawable;
                    anonymousClass486.mutate();
                    ((AbstractC57882iW) anonymousClass486).A0B(c50212Iz);
                    return;
                }
            }
        } catch (Resources.NotFoundException unused) {
        }
        throw AbstractC10760Rg.A05("Failed to resolve resId ", " for MetaAI asset", iA01);
    }
}
