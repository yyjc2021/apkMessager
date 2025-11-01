package p000X;

import android.net.Uri;
import com.facebook.orca.R;

/* renamed from: X.IOu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38527IOu extends C1H4 {
    public final C29X A00;
    public final InterfaceC44192Ksa A01;
    public final boolean A02;

    public C38527IOu(C29X c29x, InterfaceC44192Ksa interfaceC44192Ksa, boolean z) {
        C24750yX.A0G(interfaceC44192Ksa, 3);
        this.A00 = c29x;
        this.A02 = z;
        this.A01 = interfaceC44192Ksa;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float f;
        EnumC40033Iyx enumC40033Iyx;
        EnumC40033Iyx enumC40033Iyx2;
        C29Y c29y;
        Integer num;
        boolean z;
        C41760Jn5 c41760Jn5;
        C24750yX.A0G(c479229a, 0);
        long jA05 = AbstractC42038JuL.A05(c479229a, EnumC40029Iyt.A0Y);
        InterfaceC44192Ksa interfaceC44192Ksa = this.A01;
        KP6 kp6 = KP6.A00;
        if (C24750yX.areEqual(interfaceC44192Ksa, kp6)) {
            f = 0.2f;
        } else if (C24750yX.areEqual(interfaceC44192Ksa, KPA.A00)) {
            f = 0.8f;
        } else {
            if (!C24750yX.areEqual(interfaceC44192Ksa, KP9.A00) && !C24750yX.areEqual(interfaceC44192Ksa, KP7.A00) && !C24750yX.areEqual(interfaceC44192Ksa, KP8.A00)) {
                throw C18N.A16();
            }
            f = 1.0f;
        }
        if (C24750yX.areEqual(interfaceC44192Ksa, kp6)) {
            enumC40033Iyx = EnumC40033Iyx.A31;
        } else if (C24750yX.areEqual(interfaceC44192Ksa, KP7.A00) || C24750yX.areEqual(interfaceC44192Ksa, KPA.A00)) {
            enumC40033Iyx = EnumC40033Iyx.A1u;
        } else {
            if (!C24750yX.areEqual(interfaceC44192Ksa, KP9.A00) && !C24750yX.areEqual(interfaceC44192Ksa, KP8.A00)) {
                throw C18N.A16();
            }
            enumC40033Iyx = EnumC40033Iyx.A3f;
        }
        if (C24750yX.areEqual(interfaceC44192Ksa, kp6) || C24750yX.areEqual(interfaceC44192Ksa, KP9.A00)) {
            enumC40033Iyx2 = EnumC40033Iyx.A1t;
        } else if (C24750yX.areEqual(interfaceC44192Ksa, KPA.A00)) {
            enumC40033Iyx2 = EnumC40033Iyx.A1s;
        } else {
            if (!C24750yX.areEqual(interfaceC44192Ksa, KP7.A00) && !C24750yX.areEqual(interfaceC44192Ksa, KP8.A00)) {
                throw C18N.A16();
            }
            enumC40033Iyx2 = EnumC40033Iyx.A1n;
        }
        KP7 kp7 = KP7.A00;
        if (C24750yX.areEqual(interfaceC44192Ksa, kp7)) {
            Uri uriA04 = C0C4.A04(C82V.A00(JJS.A00).A02);
            Integer numA0B = AbstractC42038JuL.A0B(c479229a, enumC40033Iyx2, null);
            c29y = C29X.A02;
            num = C0RG.A00;
            z = true;
            c41760Jn5 = new C41760Jn5(uriA04, AbstractC22363AkO.A0Q(null, num, 100.0f, 0), null, num, 270, numA0B);
        } else {
            Integer numValueOf = Integer.valueOf(R.raw.white_sparkle_anim);
            Integer numA0B2 = AbstractC42038JuL.A0B(c479229a, enumC40033Iyx2, null);
            c29y = C29X.A02;
            num = C0RG.A00;
            z = true;
            c41760Jn5 = new C41760Jn5(null, AbstractC120875mq.A00(AbstractC165647oU.A0P(null, num, 0, jA05), f), numValueOf, num, null, numA0B2);
        }
        long jA0E = C24750yX.areEqual(interfaceC44192Ksa, kp7) ? AbstractC165627oS.A0E() : AbstractC165617oR.A04();
        C29X c29x = this.A00;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A0N, Boolean.valueOf(z), 2);
        if (c29x == c29y) {
            c29x = null;
        }
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0Q(AbstractC22362AkN.A0P(AbstractC165607oQ.A0d(c29x, c61692qyA0t), 16.0d, 0), num, AbstractC42038JuL.A03(c479229a, enumC40033Iyx, null), 2), C0RG.A05, C37262Hm3.A00(c479229a, jA0E), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (!this.A02) {
            c2h4A0V.A00(new C38589IRf(c41760Jn5));
        }
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA01);
    }
}
