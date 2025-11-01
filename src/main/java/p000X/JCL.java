package p000X;

import android.graphics.Color;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JCL {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(I1C i1c, C41681s6 c41681s6, L02 l02, C118825ig c118825ig) {
        EnumC39945IxS enumC39945IxS;
        int iAf3;
        String string = l02.getString(48);
        if (string == null || string.length() == 0) {
            string = l02.getString(71);
        }
        i1c.A04 = L02.A08(l02, "FLEXIBLE", 58).equals("FLEXIBLE") ? EnumC39912Iwv.A03 : EnumC39912Iwv.A02;
        String strBGC = l02.BGC(43, "");
        if (strBGC != null) {
            switch (strBGC.hashCode()) {
                case -734564498:
                    if (!strBGC.equals("SECONDARY_ON_COLOR")) {
                        enumC39945IxS = EnumC39945IxS.A02;
                        break;
                    } else {
                        enumC39945IxS = EnumC39945IxS.A07;
                        break;
                    }
                case -725635089:
                    if (strBGC.equals("SECONDARY_ON_MEDIA")) {
                        enumC39945IxS = EnumC39945IxS.A08;
                        break;
                    }
                    break;
                case -689219807:
                    if (strBGC.equals("PRIMARY_ON_MEDIA")) {
                        enumC39945IxS = EnumC39945IxS.A05;
                        break;
                    }
                    break;
                case 316031968:
                    if (strBGC.equals("PRIMARY_DEEMPHASIZED")) {
                        enumC39945IxS = EnumC39945IxS.A03;
                        break;
                    }
                    break;
                case 1968996692:
                    if (strBGC.equals("SECONDARY")) {
                        enumC39945IxS = EnumC39945IxS.A06;
                        break;
                    }
                    break;
            }
        }
        i1c.A03 = enumC39945IxS;
        EnumC39935IxI enumC39935IxIValueOf = EnumC39935IxI.valueOf(L02.A08(l02, "MEDIUM", 54));
        if (enumC39935IxIValueOf != null) {
            i1c.A02 = enumC39935IxIValueOf;
        }
        i1c.A0t(l02.getString(49));
        i1c.A00 = JCT.A00(c41681s6, string);
        i1c.A0A = !l02.getBoolean(44, false);
        i1c.A0B = l02.getBoolean(59, false);
        l02.getInt(61, 0);
        l02.getString(62);
        if (l02.getLong(63, 0L) >= 1 && (iAf3 = l02.Af3(c118825ig, 69, 70, 0)) != 0) {
            Color.parseColor("#1F203E5C");
            C41673JlX c41673JlX = new C41673JlX(iAf3, iAf3);
            InterfaceC44609KzT interfaceC44609KzT = JIW.A00;
            JSR jsr = new JSR();
            jsr.A00 = interfaceC44609KzT;
            jsr.A02 = c41673JlX;
            jsr.A01 = c41673JlX;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            i1c.A05 = jsr;
        }
        i1c.A06 = JCR.A00(C36597Ha8.A05(l02, c118825ig, 55));
        ((AbstractC37931I1b) i1c).A01 = true;
        JCS.A00(i1c, l02);
        if (l02.getString(38) != null) {
            i1c.A07 = l02.getString(38);
        }
    }
}
