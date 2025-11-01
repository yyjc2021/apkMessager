package p000X;

import com.facebook.dsp.core.ColorData;

/* loaded from: classes8.dex */
public abstract class HY6 {
    public static OWA A00 = new K4J();

    public static final float A00(C4J2 c4j2) {
        if (c4j2 instanceof C49932Hw) {
            return 1.0f;
        }
        if (c4j2 instanceof C36996Hgl) {
            return ((C36996Hgl) c4j2).A00;
        }
        throw C18N.A16();
    }

    public static final float A01(Integer num) {
        return AbstractC36439HSu.A0N(num).DAz(num);
    }

    public static final int A02(S2E s2e, boolean z) {
        C24750yX.A0G(s2e, 0);
        ColorData colorDataA03 = A03(s2e);
        return z ? colorDataA03.A00 : colorDataA03.A01;
    }

    public static final ColorData A03(S2E s2e) {
        EnumC36988Hgc enumC36988HgcBIl = A00.BIl();
        C24750yX.A0G(enumC36988HgcBIl, 0);
        return S27.A00(enumC36988HgcBIl).AGp(s2e);
    }
}
