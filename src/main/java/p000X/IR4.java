package p000X;

import android.graphics.drawable.Drawable;
import androidx.core.view.inputmethod.EditorInfoCompat;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IR4 extends C1H4 {
    public long A00;
    public long A01;
    public long A02;
    public C1GB A03;
    public C29X A04;
    public EnumC49622Gn A05;
    public EnumC40033Iyx A06;
    public EnumC40033Iyx A07;
    public EnumC40033Iyx A08;
    public EnumC40028Iys A09;
    public CharSequence A0A;
    public Function0 A0B;
    public Function0 A0C;

    public /* synthetic */ IR4(C1GB c1gb, C29X c29x, EnumC40033Iyx enumC40033Iyx, EnumC40033Iyx enumC40033Iyx2, EnumC40033Iyx enumC40033Iyx3, CharSequence charSequence, Function0 function0, Function0 function02, int i) {
        Function0 function03 = (i & 2) != 0 ? null : function0;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0B;
        long jA07 = AbstractC22356AkH.A07();
        long jA03 = AbstractC165617oR.A03();
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        c1gb = (i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0 ? null : c1gb;
        c29x = (i & 4096) != 0 ? C29X.A02 : c29x;
        AbstractC22357AkI.A1Q(charSequence, 1, c29x);
        this.A0A = charSequence;
        this.A0C = function03;
        this.A0B = function02;
        this.A08 = enumC40033Iyx;
        this.A09 = enumC40028Iys;
        this.A06 = enumC40033Iyx2;
        this.A07 = enumC40033Iyx3;
        this.A00 = jA07;
        this.A02 = jA03;
        this.A01 = jA03;
        this.A05 = enumC49622Gn;
        this.A03 = c1gb;
        this.A04 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private final AnonymousClass271 A05(Drawable drawable, InterfaceC881248q interfaceC881248q) {
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC93754aD.A0S(C0RG.A01, 0.0f, 1), C0RG.A0C, 0.0f, 1);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0L(C80U.A00(C61692qy.A01(AbstractC165637oT.A0T(c29xA00, num, drawable), num, C28u.FLEX_START, 1), C0RG.A1G, AbstractC165617oR.A05()), AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC165627oS.A0G()), 0, AbstractC165617oR.A03()), num, C43984Kob.A00(this, 10));
        EnumC49622Gn enumC49622Gn = this.A05;
        C29X c29xA002 = c29xA0Y.A00(this.A04);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        c2h4A0V.A00(this.A03);
        CharSequence charSequence = this.A0A;
        EnumC40028Iys enumC40028Iys = this.A09;
        c2h4A0V.A00(new IQY(null, null, EnumC65342xb.TEXT_START, null, this.A08, enumC40028Iys, new C39688ItG(this.A02, this.A01), charSequence, null, null, null, 1, 0, false));
        return C2H5.A0n(c41681s6AgU, c2h4A0V, c29xA002, enumC49622Gn);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EnumC40033Iyx enumC40033Iyx = this.A06;
        int iA03 = AbstractC42038JuL.A03(c479229a, enumC40033Iyx, null);
        EnumC40033Iyx enumC40033Iyx2 = this.A07;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C43381KeT(this, AbstractC42038JuL.A03(c479229a, enumC40033Iyx2, null), c479229a, iA03, 1), new Object[]{enumC40033Iyx, enumC40033Iyx2});
        Function0 function0 = this.A0B;
        if (function0 == null) {
            return A05(drawable, c479229a);
        }
        AnonymousClass271 anonymousClass271A05 = A05(drawable, c479229a);
        Integer num = C0RG.A01;
        return AbstractC36435HSq.A16(anonymousClass271A05, C29X.A02, new KKZ(num, C0RG.A00, num), function0, null);
    }
}
