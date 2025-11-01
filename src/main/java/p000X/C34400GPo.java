package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Optional;

/* renamed from: X.GPo */
/* loaded from: classes7.dex */
public final class C34400GPo {
    public C31051EgG A00;
    public F4D A01;
    public String A02;
    public final C0M4 A04 = C271918d.A00(82758);
    public final HO9 A06 = new C35600Gvb(this, 2);
    public final InterfaceC36385HQk A07 = new C35601Gvc(this, 0);
    public final HNL A05 = new Go8(this, 1);
    public final Context A03 = AbstractC272018e.A00();

    public static F4D A00(C34400GPo c34400GPo) {
        return (F4D) Optional.fromNullable(c34400GPo.A01).get();
    }

    public static ThreadKey A01(C31044Eg9 c31044Eg9, C34400GPo c34400GPo) {
        EnumC32490FMi enumC32490FMi = EnumC32490FMi.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        Enum enumA0h = c31044Eg9.A0h(enumC32490FMi, 1931046991);
        String strA0t = c31044Eg9.A0t(-1562235024);
        String strA0t2 = c31044Eg9.A0t(-226345212);
        if (enumA0h == null || enumA0h == enumC32490FMi) {
            return null;
        }
        if (enumA0h == EnumC32490FMi.CM && strA0t != null) {
            return ThreadKey.A05(Long.parseLong(strA0t));
        }
        if (enumA0h == EnumC32490FMi.DISCOVERABLE_CHANNEL && strA0t != null) {
            return ThreadKey.A07(Long.parseLong(strA0t));
        }
        if (enumA0h != EnumC32490FMi.P2P || strA0t2 == null) {
            return null;
        }
        return ThreadKey.A0N(Long.parseLong(strA0t2), Long.parseLong((String) AbstractC272018e.A07(c34400GPo.A03, 66270)));
    }
}
