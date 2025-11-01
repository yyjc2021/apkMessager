package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KP5 implements InterfaceC44396Kvz {
    public int A00;
    public C41513Jir A01;
    public String A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function1 A06;
    public boolean A07;

    @Override // p000X.InterfaceC44396Kvz
    public C1GB DF1() {
        int i = this.A00;
        String str = this.A02;
        Function0 function0 = this.A05;
        Function0 function02 = this.A04;
        Function0 function03 = this.A03;
        boolean z = this.A07;
        C41513Jir c41513Jir = this.A01;
        Function1 function1 = this.A06;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A06;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        C43666KjA c43666KjA = C43666KjA.A00;
        C29Y c29y = C29X.A02;
        C24750yX.A0G(str, 2);
        AbstractC22361AkM.A0z(6, function0, function02, function03);
        C24750yX.A0G(c43666KjA, 19);
        C24750yX.A0G(c29y, 23);
        C38504INx c38504INx = new C38504INx();
        c38504INx.A00 = i;
        c38504INx.A05 = str;
        c38504INx.A03 = enumC40028Iys;
        c38504INx.A09 = function0;
        c38504INx.A08 = function02;
        c38504INx.A07 = function03;
        c38504INx.A0A = function1;
        c38504INx.A0B = z;
        c38504INx.A04 = c41513Jir;
        c38504INx.A02 = enumC40033Iyx;
        c38504INx.A06 = c43666KjA;
        c38504INx.A01 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38504INx;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KP5) {
                KP5 kp5 = (KP5) obj;
                if (this.A00 != kp5.A00 || !C24750yX.areEqual(this.A02, kp5.A02) || !C24750yX.areEqual(this.A05, kp5.A05) || !C24750yX.areEqual(this.A04, kp5.A04) || !C24750yX.areEqual(this.A03, kp5.A03) || this.A07 != kp5.A07 || !C24750yX.areEqual(this.A01, kp5.A01) || !C24750yX.areEqual(this.A06, kp5.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A05, AnonymousClass001.A04(this.A02, this.A00 * 31)))), this.A07) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextSuggestion(id=");
        sbA0k.append(this.A00);
        sbA0k.append(", text=");
        sbA0k.append(this.A02);
        sbA0k.append(", resultOnVisible=");
        sbA0k.append(this.A05);
        sbA0k.append(", resultOnFullImpression=");
        sbA0k.append(this.A04);
        sbA0k.append(", resultOnClick=");
        sbA0k.append(this.A03);
        sbA0k.append(", isGradientRemovalEnabled=");
        sbA0k.append(this.A07);
        sbA0k.append(", suggestionDecorator=");
        sbA0k.append(this.A01);
        sbA0k.append(", feedbackOnClick=");
        return AnonymousClass001.A0a(this.A06, sbA0k);
    }
}
