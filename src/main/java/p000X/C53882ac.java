package p000X;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

@Deprecated
/* renamed from: X.2ac */
/* loaded from: classes2.dex */
public final class C53882ac {
    public static void A00(Context context, EnumC51172Oe enumC51172Oe, C53612aB c53612aB, C53892ad c53892ad) {
        if (enumC51172Oe == null) {
            enumC51172Oe = EnumC51172Oe.A0T;
        }
        C53932ah c53932ah = (C53932ah) AbstractC272018e.A05(16805);
        Number number = (Number) c53612aB.A07.get(enumC51172Oe);
        int iIntValue = number != null ? number.intValue() : enumC51172Oe.shouldDrawBackgroundBehindBadge ? c53612aB.A00 : 0;
        boolean z = enumC51172Oe.canResizeBadgeIcon;
        InterfaceC53942ai interfaceC53942ai = (InterfaceC53942ai) ((enumC51172Oe != EnumC51172Oe.A0a || AbstractC29281Ij.A0A(c53612aB.A0B)) ? c53612aB.A08.get(enumC51172Oe) : c53932ah.A00.get());
        Drawable drawableAJZ = interfaceC53942ai != null ? interfaceC53942ai.AJZ(context, c53612aB) : null;
        C51192Og c51192Og = c53612aB.A08;
        InterfaceC53942ai interfaceC53942ai2 = (InterfaceC53942ai) c51192Og.get(enumC51172Oe);
        int iAb1 = interfaceC53942ai2 == null ? c53612aB.A01 : interfaceC53942ai2.Ab1();
        InterfaceC53942ai interfaceC53942ai3 = (InterfaceC53942ai) c51192Og.get(enumC51172Oe);
        int iA00 = interfaceC53942ai3 == null ? 0 : C0CS.A00(context, interfaceC53942ai3.Ab2());
        if (c53892ad.A07 != drawableAJZ) {
            c53892ad.A07 = drawableAJZ;
            if (drawableAJZ != null) {
                drawableAJZ.mutate();
                c53892ad.A07.setAlpha(c53892ad.A00);
                ColorFilter colorFilter = c53892ad.A06;
                if (colorFilter != null) {
                    c53892ad.A07.setColorFilter(colorFilter);
                }
                C53892ad.A00(c53892ad.A07, c53892ad);
            }
            c53892ad.invalidateSelf();
        }
        c53892ad.A0A.setColor(iIntValue);
        c53892ad.invalidateSelf();
        Integer num = z ? c53612aB.A0A : C0RG.A01;
        c53892ad.A08 = c53612aB.A09;
        C53892ad.A00(c53892ad.A07, c53892ad);
        c53892ad.invalidateSelf();
        int i = c53612aB.A03;
        int i2 = c53612aB.A04;
        c53892ad.A04 = i;
        c53892ad.A05 = i2;
        c53892ad.invalidateSelf();
        c53892ad.A09 = num;
        C53892ad.A00(c53892ad.A07, c53892ad);
        c53892ad.invalidateSelf();
        if (iAb1 == -1) {
            iAb1 = c53892ad.A03;
        }
        if (iAb1 >= 0 && c53892ad.A01 != iAb1) {
            c53892ad.A01 = iAb1;
            c53892ad.invalidateSelf();
        }
        if (iA00 < 0 || c53892ad.A02 == iA00) {
            return;
        }
        c53892ad.A02 = iA00;
        c53892ad.invalidateSelf();
    }
}
