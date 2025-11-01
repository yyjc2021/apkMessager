package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bq5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25076Bq5 extends C1H4 {
    public static final long A08 = Double.doubleToRawLongBits(17.0d);
    public static final long A09 = Double.doubleToRawLongBits(53.0d);
    public C45761zk A00;
    public MetaAiDigestItem A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;
    public Function1 A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, zA1b ? 1 : 0));
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        C45761zk c45761zk = this.A00;
        Function0 function0 = this.A03;
        Function1 function1 = this.A04;
        Function1 function12 = this.A05;
        long j = C25033BpO.A06;
        C24750yX.A0G(migColorScheme, 1);
        AbstractC22363AkO.A0u(2, c45761zk, function0, function1, function12);
        C25033BpO c25033BpO = new C25033BpO();
        c25033BpO.A01 = migColorScheme;
        c25033BpO.A00 = c45761zk;
        c25033BpO.A05 = zA1b;
        c25033BpO.A02 = function0;
        c25033BpO.A03 = function1;
        c25033BpO.A04 = function12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c25033BpO);
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0T = AbstractC165637oT.A0T(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(C0RG.A0G, zA1b ? 1 : 0, jA06), num, 100.0f, zA1b ? 1 : 0), C0RG.A04, C29962E3d.A00(this, 29));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(80.0d);
        C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(C18O.A05(EnumC45451zD.A04)), null, null);
        Boolean boolValueOf = Boolean.valueOf(zA1b);
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jDoubleToRawLongBits);
        C2H6 c2h6A0f2 = AbstractC22352AkD.A0f(jA06);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        C120905mt c120905mt = anonymousClass655A0Y.A01;
        MetaAiDigestItem metaAiDigestItem = this.A01;
        String str = metaAiDigestItem.A04;
        C29X c29xA0N = AbstractC22362AkN.A0N(null, 52.0d, zA1b ? 1 : 0);
        C29W c29w = C29W.A02;
        C29T c29t = C29T.A07;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme2 = this.A02;
        c120905mt.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0N, c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme2, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A11(metaAiDigestItem.A06), C29783DyQ.A00, C22602AoL.A01(this, 24));
        return AbstractC165607oQ.A0a(new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0T, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), c120905mt, null, null, null, null, c2h6A0f, c2h6A0f2, null, boolValueOf, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b), c41681s6, c2h4A0V, c29xA00);
    }
}
