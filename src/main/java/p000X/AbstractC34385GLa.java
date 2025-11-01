package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.GLa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34385GLa {
    public static final boolean A00(EnumC32496FMo enumC32496FMo, C33901cz c33901cz) {
        C183368jz c183368jz = (C183368jz) c33901cz.A01(C183368jz.class);
        if (c183368jz != null) {
            return c183368jz.A01.contains(enumC32496FMo);
        }
        return false;
    }

    public static final boolean A01(C33901cz c33901cz) {
        C183368jz c183368jz = (C183368jz) c33901cz.A01(C183368jz.class);
        if (c183368jz == null) {
            return false;
        }
        ImmutableList immutableList = c183368jz.A01;
        return !immutableList.isEmpty() && immutableList.get(0) == EnumC32496FMo.PRIVACY;
    }

    public static final boolean A02(C33901cz c33901cz) {
        EnumC183358jy enumC183358jy;
        C24750yX.A0G(c33901cz, 0);
        C183368jz c183368jz = (C183368jz) c33901cz.A01(C183368jz.class);
        return c183368jz == null || (enumC183358jy = c183368jz.A00) == EnumC183358jy.CONTROL_GROUP || enumC183358jy == EnumC183358jy.EXCLUDED_FROM_EXPERIMENT;
    }
}
