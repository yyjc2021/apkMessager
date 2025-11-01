package p000X;

import android.graphics.Color;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JCM {
    public static final I1B A00(C41681s6 c41681s6, L02 l02, C118825ig c118825ig) {
        int iAf3;
        boolean z = l02.getBoolean(52, false);
        I1B i1b = new I1B(c41681s6);
        i1b.A03 = EnumC39912Iwv.A02;
        i1b.A01 = EnumC39935IxI.A03;
        EnumC39916Iwz enumC39916Iwz = EnumC39916Iwz.A03;
        i1b.A05 = enumC39916Iwz;
        i1b.A0B = true;
        i1b.A04 = JSR.A03;
        i1b.A02 = i1b.A0D ? enumC39916Iwz.active : enumC39916Iwz.inactive;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        i1b.A0D = z;
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825ig, 59);
        AbstractC41993JtO abstractC41993JtOA052 = C36597Ha8.A05(l02, c118825ig, 61);
        i1b.A06 = (abstractC41993JtOA05 == null || abstractC41993JtOA052 == null) ? null : AbstractC165607oQ.A0b(new C22829AsN(l02.Aeo(), 0, c118825ig, abstractC41993JtOA05, abstractC41993JtOA052));
        i1b.A00 = JCT.A00(c41681s6, l02.getString(z ? 42 : 50));
        String string = l02.getString(43);
        String string2 = l02.getString(51);
        i1b.A09 = string;
        i1b.A0A = string2;
        EnumC39916Iwz enumC39916Iwz2 = (EnumC39916Iwz) L02.A01(l02, EnumC39916Iwz.class, "", 45).mo10or(enumC39916Iwz);
        if (enumC39916Iwz2 != null) {
            i1b.A05 = enumC39916Iwz2;
        }
        EnumC39935IxI enumC39935IxI = (EnumC39935IxI) L02.A01(l02, EnumC39935IxI.class, "MEDIUM", 57).orNull();
        if (enumC39935IxI != null) {
            i1b.A01 = enumC39935IxI;
        }
        EnumC39912Iwv enumC39912Iwv = (EnumC39912Iwv) L02.A01(l02, EnumC39912Iwv.class, "FLEXIBLE", 63).orNull();
        if (enumC39912Iwv != null) {
            i1b.A03 = enumC39912Iwv;
        }
        i1b.A0B = !l02.getBoolean(46, false);
        if (l02.getLong(66, 0L) >= 1 && (iAf3 = l02.Af3(c118825ig, 68, 69, 0)) != 0) {
            Color.parseColor("#1F203E5C");
            C41673JlX c41673JlX = new C41673JlX(iAf3, iAf3);
            InterfaceC44609KzT interfaceC44609KzT = JIW.A00;
            JSR jsr = new JSR();
            jsr.A00 = interfaceC44609KzT;
            jsr.A02 = c41673JlX;
            jsr.A01 = c41673JlX;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            i1b.A04 = jsr;
        }
        i1b.A0C = l02.getBoolean(74, false);
        i1b.A0n(l02.getString(58));
        String string3 = l02.getString(38);
        String string4 = l02.getString(38);
        i1b.A07 = string3;
        i1b.A08 = string4;
        JCS.A00(i1b, l02);
        return i1b;
    }
}
