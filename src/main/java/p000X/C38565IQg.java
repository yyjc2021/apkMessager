package p000X;

import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IQg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38565IQg extends C1H4 {
    public final CallerContext A00;
    public final EnumC41571rt A01;
    public final I1L A02;
    public final EnumC39869IwE A03;
    public final InterfaceC44238KtK A04;
    public final InterfaceC44239KtL A05;
    public final JW1 A06;
    public final JWT A07;
    public final BTQ A08;
    public final Boolean A09;
    public final Integer A0A;
    public final Integer A0B;
    public final Integer A0C;
    public final Integer A0D;
    public final Function1 A0E;
    public final boolean A0F;
    public final Function1 A0G;

    public C38565IQg(CallerContext callerContext, EnumC41571rt enumC41571rt, I1L i1l, EnumC39869IwE enumC39869IwE, InterfaceC44238KtK interfaceC44238KtK, InterfaceC44239KtL interfaceC44239KtL, JW1 jw1, JWT jwt, BTQ btq, Boolean bool, Integer num, Integer num2, Integer num3, Integer num4, Function1 function1, Function1 function12, boolean z) {
        C24750yX.A0G(num, 1);
        C24750yX.A0G(num2, 19);
        AbstractC22357AkI.A1S(num3, 21, enumC41571rt);
        C24750yX.A0G(num4, 27);
        this.A0A = num;
        this.A07 = jwt;
        this.A06 = jw1;
        this.A08 = btq;
        this.A0G = function1;
        this.A09 = bool;
        this.A0E = function12;
        this.A04 = interfaceC44238KtK;
        this.A03 = enumC39869IwE;
        this.A05 = interfaceC44239KtL;
        this.A0D = num2;
        this.A0F = z;
        this.A0C = num3;
        this.A01 = enumC41571rt;
        this.A00 = callerContext;
        this.A02 = i1l;
        this.A0B = num4;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Function1 hv6;
        C49332Fj c49332FjA0b;
        C24750yX.A0G(c479229a, 0);
        Boolean boolA0K = AnonymousClass001.A0K();
        String str = null;
        Boolean bool = this.A09;
        if (bool == null || this.A0E == null) {
            hv6 = this.A0G;
            if (hv6 == null) {
                c49332FjA0b = null;
            }
            if (!C24750yX.areEqual(this.A05, K7H.A00)) {
                str = "android.widget.Switch";
            } else if (bool != null) {
                str = "android.widget.CompoundButton";
            } else if (c49332FjA0b != null) {
                str = "android.widget.Button";
            }
            boolean zAreEqual = C24750yX.areEqual(bool, boolA0K);
            C41797Jnk c41797Jnk = new C41797Jnk();
            C03G c03gA0x = AbstractC22352AkD.A0x();
            return AbstractC36439HSu.A0S(new RunnableC43136KZg(c41797Jnk, this, c479229a, c49332FjA0b, str, c03gA0x, zAreEqual), "FDSListCellKComponent", c03gA0x);
        }
        hv6 = new HV6(this, 14);
        c49332FjA0b = AbstractC165607oQ.A0b(hv6);
        if (!C24750yX.areEqual(this.A05, K7H.A00)) {
        }
        boolean zAreEqual2 = C24750yX.areEqual(bool, boolA0K);
        C41797Jnk c41797Jnk2 = new C41797Jnk();
        C03G c03gA0x2 = AbstractC22352AkD.A0x();
        return AbstractC36439HSu.A0S(new RunnableC43136KZg(c41797Jnk2, this, c479229a, c49332FjA0b, str, c03gA0x2, zAreEqual2), "FDSListCellKComponent", c03gA0x2);
    }
}
