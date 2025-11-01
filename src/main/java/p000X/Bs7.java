package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class Bs7 extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final FbUserSession A04;
    public final C45761zk A05;
    public final C45441zC A06;
    public final C62O A07;
    public final C22795Arn A08;
    public final C27377Ctq A09;
    public final MigColorScheme A0A;
    public final Function1 A0B;
    public final Function1 A0C;

    public /* synthetic */ Bs7(FbUserSession fbUserSession, C45761zk c45761zk, C62O c62o, C22795Arn c22795Arn, C27377Ctq c27377Ctq, MigColorScheme migColorScheme, Function1 function1, Function1 function12, int i, int i2, int i3, int i4, int i5) {
        Function1 function13 = function12;
        int iAeB = i;
        int iBCk = i2;
        int iAw9 = i3;
        int i6 = i4;
        Function1 function14 = (i5 & 16) != 0 ? c22795Arn.A0A : function1;
        function13 = (i5 & 32) != 0 ? c22795Arn.A0B : function13;
        iAeB = (i5 & 64) != 0 ? migColorScheme.AeB() : iAeB;
        iBCk = (i5 & 128) != 0 ? migColorScheme.BCk() : iBCk;
        iAw9 = (i5 & 256) != 0 ? migColorScheme.Aw9() : iAw9;
        C45441zC c45441zC = new C45441zC(Integer.valueOf(iAeB));
        i6 = (i5 & 1024) != 0 ? 35 : i6;
        c45761zk = (i5 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0 ? null : c45761zk;
        c62o = (i5 & 4096) != 0 ? null : c62o;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A0u(3, migColorScheme, c27377Ctq, function14, function13);
        this.A04 = fbUserSession;
        this.A08 = c22795Arn;
        this.A0A = migColorScheme;
        this.A09 = c27377Ctq;
        this.A0B = function14;
        this.A0C = function13;
        this.A00 = iAeB;
        this.A02 = iBCk;
        this.A03 = iAw9;
        this.A06 = c45441zC;
        this.A01 = i6;
        this.A05 = c45761zk;
        this.A07 = c62o;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final AnonymousClass271 A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, boolean z) {
        Drawable drawableA0A;
        String str;
        C45761zk c45761zk;
        Float f;
        C29X c29xA00;
        String strA0k;
        TextUtils.TruncateAt truncateAt;
        C28u c28u;
        C1287564u c1287564u;
        long jA05;
        C2H4 c2h4A0V;
        C27377Ctq c27377Ctq = this.A09;
        boolean z2 = c27377Ctq.A0C;
        if (z2 || !c27377Ctq.A0D) {
            C22795Arn c22795Arn = this.A08;
            EnumC34131dQ enumC34131dQ = c22795Arn.A03;
            if (enumC34131dQ == null || (c45761zk = this.A05) == null) {
                drawableA0A = null;
                if (!z2 && !c27377Ctq.A0D) {
                    str = c22795Arn.A07;
                }
                f = c27377Ctq.A08;
                if (f == null) {
                    float fFloatValue = f.floatValue();
                    C29Y c29y = C29X.A02;
                    c29xA00 = C61682qx.A00(null, C0RG.A0j, 0, AbstractC22352AkD.A04(fFloatValue));
                } else {
                    c29xA00 = null;
                }
                if (!z2) {
                    C22795Arn c22795Arn2 = this.A08;
                    String str2 = c22795Arn2.A05;
                    strA0k = str2.length() > 0 ? AbstractC10760Rg.A0k(str2, "  ", c22795Arn2.A09) : this.A08.A09;
                }
                C29T c29t = c27377Ctq.A07;
                C29V c29v = c27377Ctq.A06;
                MigColorScheme migColorScheme = this.A0A;
                truncateAt = c27377Ctq.A05;
                if (truncateAt == null) {
                    truncateAt = TextUtils.TruncateAt.END;
                }
                Integer num = c27377Ctq.A0A;
                C2H1 c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA0k, null, null, 1.0f, Float.MAX_VALUE, num == null ? num.intValue() : Integer.MAX_VALUE, true, false, true, false, false, false, false);
                c28u = C28u.CENTER;
                C29Y c29y2 = C29X.A02;
                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                C24750yX.A0G(c41681s6AgU, 0);
                if (z) {
                    c1287564u = new C1287564u(c41681s6AgU);
                } else {
                    c1287564u = new C1287564u(c41681s6AgU);
                    AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
                    c1287564u.A07(anonymousClass277, 0.25f);
                    c1287564u.A08(anonymousClass277, this.A03);
                    c1287564u.A02(AbstractC22356AkH.A02(interfaceC881248q, AbstractC480029j.A05(interfaceC881248q, c27377Ctq.A01)));
                }
                C29X c29xA0J = AbstractC165637oT.A0J(C61692qy.A01(null, C0RG.A01, c1287564u.A01(), 1), this.A01, 0);
                if (drawableA0A == null) {
                    Integer num2 = c27377Ctq.A09;
                    jA05 = AbstractC22352AkD.A05(num2 != null ? num2.intValue() : EnumC45451zD.A07.A00());
                } else {
                    jA05 = AbstractC480029j.A05(interfaceC881248q, c27377Ctq.A04);
                }
                long jA052 = AbstractC480029j.A05(interfaceC881248q, c27377Ctq.A04);
                Integer num3 = c27377Ctq.A0B;
                C29X c29xA002 = AbstractC165637oT.A0K(AbstractC22362AkN.A0W(c29xA0J, AbstractC165607oQ.A0s(C0RG.A1G, 0, jA05), 0, AbstractC480029j.A05(interfaceC881248q, C18P.A03(num3))), AbstractC165607oQ.A0s(C0RG.A02, 0, jA052), 0, AbstractC480029j.A05(interfaceC881248q, num3 != null ? num3.intValue() : 0)).A00(c29xA00);
                C41681s6 c41681s6AgU2 = interfaceC881248q.AgU();
                c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU2);
                if (drawableA0A != null) {
                    Integer num4 = c27377Ctq.A09;
                    int iIntValue = num4 != null ? num4.intValue() : EnumC45451zD.A07.A00();
                    C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA0A, c2h4A0V.A00, 0);
                    c49312FhA0g.A0k(c27377Ctq.A00);
                    c49312FhA0g.A0t(iIntValue);
                    AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0g);
                }
                if (str != null && str.length() != 0) {
                    CallerContext callerContextA0B = CallerContext.A0B("HScrollPillComponent");
                    C53F c53fA0C = AbstractC22362AkN.A0C();
                    C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
                    AbstractC22354AkF.A1E(c53eA0L, str);
                    c53eA0L.A0L();
                    c53eA0L.A0V(c27377Ctq.A00);
                    c53eA0L.A2R(c53fA0C);
                    c53eA0L.A2T(callerContextA0B);
                    c53eA0L.A0a(16.0f);
                    c53eA0L.A1o(c28u);
                    AbstractC165617oR.A1E(c53eA0L, EnumC45451zD.A07);
                    AbstractC22356AkH.A1B(c53eA0L, c2h4A0V);
                }
                return AbstractC165607oQ.A0c(c2h1, c41681s6AgU2, c2h4A0V, c29xA002);
            }
            drawableA0A = c45761zk.A0A(enumC34131dQ, c27377Ctq.A02);
        } else {
            C50202Iy c50202Iy = C50202Iy.A01;
            C24750yX.A0C(c50202Iy);
            Context contextA08 = AbstractC22356AkH.A08(interfaceC881248q);
            C24750yX.A0G(fbUserSession, 0);
            drawableA0A = c50202Iy.A04(contextA08, fbUserSession, C2J0.A0B);
        }
        str = null;
        f = c27377Ctq.A08;
        if (f == null) {
        }
        if (!z2) {
        }
        C29T c29t2 = c27377Ctq.A07;
        C29V c29v2 = c27377Ctq.A06;
        MigColorScheme migColorScheme2 = this.A0A;
        truncateAt = c27377Ctq.A05;
        if (truncateAt == null) {
        }
        Integer num5 = c27377Ctq.A0A;
        C2H1 c2h12 = new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v2, null, c29t2, migColorScheme2, null, strA0k, null, null, 1.0f, Float.MAX_VALUE, num5 == null ? num5.intValue() : Integer.MAX_VALUE, true, false, true, false, false, false, false);
        c28u = C28u.CENTER;
        C29Y c29y22 = C29X.A02;
        C41681s6 c41681s6AgU3 = interfaceC881248q.AgU();
        C24750yX.A0G(c41681s6AgU3, 0);
        if (z) {
        }
        C29X c29xA0J2 = AbstractC165637oT.A0J(C61692qy.A01(null, C0RG.A01, c1287564u.A01(), 1), this.A01, 0);
        if (drawableA0A == null) {
        }
        long jA0522 = AbstractC480029j.A05(interfaceC881248q, c27377Ctq.A04);
        Integer num32 = c27377Ctq.A0B;
        C29X c29xA0022 = AbstractC165637oT.A0K(AbstractC22362AkN.A0W(c29xA0J2, AbstractC165607oQ.A0s(C0RG.A1G, 0, jA05), 0, AbstractC480029j.A05(interfaceC881248q, C18P.A03(num32))), AbstractC165607oQ.A0s(C0RG.A02, 0, jA0522), 0, AbstractC480029j.A05(interfaceC881248q, num32 != null ? num32.intValue() : 0)).A00(c29xA00);
        C41681s6 c41681s6AgU22 = interfaceC881248q.AgU();
        c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU22);
        if (drawableA0A != null) {
        }
        if (str != null) {
            CallerContext callerContextA0B2 = CallerContext.A0B("HScrollPillComponent");
            C53F c53fA0C2 = AbstractC22362AkN.A0C();
            C53E c53eA0L2 = AbstractC22353AkE.A0L(c2h4A0V);
            AbstractC22354AkF.A1E(c53eA0L2, str);
            c53eA0L2.A0L();
            c53eA0L2.A0V(c27377Ctq.A00);
            c53eA0L2.A2R(c53fA0C2);
            c53eA0L2.A2T(callerContextA0B2);
            c53eA0L2.A0a(16.0f);
            c53eA0L2.A1o(c28u);
            AbstractC165617oR.A1E(c53eA0L2, EnumC45451zD.A07);
            AbstractC22356AkH.A1B(c53eA0L2, c2h4A0V);
        }
        return AbstractC165607oQ.A0c(c2h12, c41681s6AgU22, c2h4A0V, c29xA0022);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA05;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C190528y9 c190528y9 = new C190528y9(this, 49);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61692qy.A01(C61692qy.A01(AbstractC165627oS.A0Y(null, num, c190528y9), C0RG.A1G, C22540AnK.A01(this, zA1b ? 1 : 0), 2), C0RG.A04, C22540AnK.A01(this, 1), 2), C0RG.A0j, C22540AnK.A01(this, 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = this.A08.A08;
        if (str == null || str.length() == 0) {
            c1gbA05 = A05(this.A04, c2h4A0V, true);
        } else {
            FbUserSession fbUserSession = this.A04;
            C29X c29xA0Y2 = AbstractC165627oS.A0Y(null, num, new C190528y9(this, 48));
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            c2h4A0V2.A00(A05(fbUserSession, c2h4A0V2, zA1b));
            C27377Ctq c27377Ctq = this.A09;
            C29T c29t = c27377Ctq.A07;
            C29V c29v = C29V.A09;
            MigColorScheme migColorScheme = this.A0A;
            int i = c27377Ctq.A04;
            c1gbA05 = AbstractC165607oQ.A0Y(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0n(zA1b ? 1 : 0, AbstractC480029j.A05(c2h4A0V2, i)), zA1b ? 1 : 0, AbstractC480029j.A05(c2h4A0V2, i)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s62, c2h4A0V2, c29xA0Y2);
        }
        C6G4 c6g4A05 = C6G3.A05(c2h4A0V.A00);
        c6g4A05.A2d(c1gbA05);
        c6g4A05.A2i(true);
        C27377Ctq c27377Ctq2 = this.A09;
        c6g4A05.A2S(AbstractC22358AkJ.A01(c2h4A0V, AbstractC480029j.A05(c2h4A0V, c27377Ctq2.A01)));
        MigColorScheme migColorScheme2 = this.A0A;
        c6g4A05.A2c(migColorScheme2.CsG(new C2O6(migColorScheme2.AbD(), zA1b ? 1 : 0)));
        AbstractC22360AkL.A1H(c2h4A0V, c6g4A05, AbstractC480029j.A05(c2h4A0V, c27377Ctq2.A03));
        C45441zC c45441zC = this.A06;
        C6G3 c6g3 = c6g4A05.A01;
        c6g3.A0B = c45441zC;
        c6g3.A02 = AbstractC22352AkD.A01(c6g4A05, 0.0f);
        c6g4A05.A1Q(this.A07);
        return AbstractC165607oQ.A0Y(c6g4A05.A2N(), c41681s6, c2h4A0V, c29xA0Y);
    }
}
