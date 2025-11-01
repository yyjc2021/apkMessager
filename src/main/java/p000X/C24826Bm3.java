package p000X;

import android.graphics.Typeface;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.Sticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bm3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24826Bm3 extends C1H4 {
    public int A00;
    public View A01;
    public Fragment A02;
    public AbstractC89334Eq A03;
    public FbUserSession A04;
    public C146426sY A05;
    public InterfaceC22548AnS A06;
    public C4H5 A07;
    public C27857DAn A08;
    public CQ4 A09;
    public CQ5 A0A;
    public InterfaceC163967lM A0B;

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ac  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Object obj;
        Iterator it;
        C1GB c1gbA0Z;
        String str;
        C24750yX.A0G(c479229a, 0);
        boolean zA1U = AnonymousClass001.A1U(C2J4.A00(c479229a, new C187248rS(this, 13), new Object[]{this.A04}));
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, new C187248rS(this, 14));
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C22405Al5(this, 32));
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0d(num));
        Integer num2 = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(c29xA0d, num2, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = this.A00;
        CQ5 cq5 = this.A0A;
        CQ4 cq4 = this.A09;
        C27857DAn c27857DAn = this.A08;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        boolean z = cq4 instanceof CGX;
        if (!z) {
            if (!(cq4 instanceof CGW)) {
                throw C18N.A16();
            }
            List list = ((CGW) cq4).A00;
            if (!list.isEmpty()) {
                arrayListA0t.add(C25848CGq.A00);
                int i2 = 0;
                for (Object obj2 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        break;
                    }
                    Sticker sticker = (Sticker) obj2;
                    COR cor = COR.A0A;
                    String str2 = sticker.A0D;
                    C24750yX.A0G(str2, 4);
                    C25845CGn c25845CGn = new C25845CGn();
                    c25845CGn.A01 = sticker;
                    c25845CGn.A02 = cor;
                    c25845CGn.A00 = i2;
                    c25845CGn.A03 = str2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(c25845CGn);
                    i2 = i3;
                }
            }
            AbstractC16250gj.A1L();
            throw C0RU.createAndThrow();
        }
        arrayListA0t.add(C25848CGq.A00);
        arrayListA0t.add(C25847CGp.A00);
        arrayListA0t.add(C25851CGt.A00);
        if (cq5 instanceof CGZ) {
            obj = C25849CGr.A00;
        } else if (cq5 instanceof C25832CGa) {
            obj = C25850CGs.A00;
        } else {
            if (!(cq5 instanceof CGY)) {
                throw C18N.A16();
            }
            List list2 = ((CGY) cq5).A00;
            if (!list2.isEmpty()) {
                int i4 = 0;
                for (Object obj3 : list2) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    Sticker sticker2 = (Sticker) obj3;
                    COR cor2 = COR.A0A;
                    String str3 = sticker2.A0D;
                    C24750yX.A0G(str3, 4);
                    C25845CGn c25845CGn2 = new C25845CGn();
                    c25845CGn2.A01 = sticker2;
                    c25845CGn2.A02 = cor2;
                    c25845CGn2.A00 = i4;
                    c25845CGn2.A03 = str3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(c25845CGn2);
                    i4 = i5;
                }
                AbstractC89334Eq abstractC89334Eq = this.A03;
                long jA04 = AbstractC165617oR.A04();
                C4FK c4fk = C120885mr.A0S;
                C41681s6 c41681s62 = c2h4A0V.A00;
                AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z2 = anonymousClass050.A0Y;
                C120895ms c120895ms = new C120895ms(c41681s62);
                it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    CQ7 cq7 = (CQ7) it.next();
                    if (cq7 instanceof C25849CGr) {
                        C29X c29xA0O = AbstractC22361AkM.A0O(null, num, 1);
                        C41681s6 c41681s63 = c120895ms.A00;
                        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                        C1071951t c1071951tA05 = C1071851s.A05(c2h4A0V2.A00, 0);
                        c1071951tA05.A0v(25.0f);
                        c1071951tA05.A2O();
                        c1071951tA05.A1K(2132344938);
                        c1071951tA05.A1A(2132344938);
                        c1071951tA05.A0D();
                        c1gbA0Z = AbstractC165607oQ.A0Z(c1071951tA05.A01, c41681s63, c2h4A0V2, c29xA0O);
                        str = "loading_row";
                    } else if (cq7 instanceof C25850CGs) {
                        BZ3 bz3A05 = C25470Bx8.A05(c120895ms.A00);
                        bz3A05.A01.A00 = this.A06.CsH(C0RG.A0e);
                        bz3A05.A2P(2132022432);
                        C25470Bx8 c25470Bx8 = bz3A05.A01;
                        c25470Bx8.A04 = true;
                        c25470Bx8.A03 = new RunnableC28672Dev(c27857DAn);
                        c1gbA0Z = bz3A05.A2N();
                        C24750yX.A0C(c1gbA0Z);
                        str = "search_error";
                    } else if (cq7 instanceof C25846CGo) {
                        InterfaceC22548AnS interfaceC22548AnS = this.A06;
                        C29X c29xA0W = AbstractC22362AkN.A0W(C61672qw.A00(null, num, 1.0f, 1), AbstractC165607oQ.A0r(0, C8t6.A02(C0RG.A0C)), 0, C8t6.A02(num2));
                        C28u c28u = C28u.CENTER;
                        C41681s6 c41681s64 = c120895ms.A00;
                        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
                        C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(num, 1.0f, 1), num2, c28u, 1);
                        String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132022433);
                        int iCsH = interfaceC22548AnS.CsH(C0RG.A0e);
                        long jA05 = AbstractC480029j.A05(c2h4A0V3, C01882._name_removed__res_0x7f190031);
                        Typeface typeface = Typeface.DEFAULT;
                        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V3.A00, strA08, 0, iCsH);
                        AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y, 0, jA05);
                        AbstractC165647oU.A0r(typeface, c2h4A0V3, c2imA0Y, jA04);
                        AbstractC22363AkO.A1M(c2imA0Y, false);
                        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V3, c2imA0Y, jA04), true, false);
                        AbstractC165637oT.A14(null, c2h4A0V3, c29xA0N, c2imA0Y);
                        c1gbA0Z = C2H5.A0W(c41681s64, c2h4A0V3, c29xA0W);
                        str = "empty_search_result";
                    } else if (cq7 instanceof C25851CGt) {
                        C29X c29xA0K = AbstractC165637oT.A0K(C61682qx.A00(C61672qw.A00(null, num, 1.0f, 1), C0RG.A1G, 0, C8t6.A02(num2)), AbstractC22353AkE.A0l(0, C8t6.A02(C0RG.A0N)), 0, C8t6.A02(num));
                        C41681s6 c41681s65 = c120895ms.A00;
                        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s65);
                        C29X c29xA0T = AbstractC165637oT.A0T(C61692qy.A01(null, num2, true, 0), C0RG.A0u, true);
                        String strA082 = AbstractC480029j.A08(c2h4A0V4, 2132022434);
                        long jA052 = AbstractC480029j.A05(c2h4A0V4, C01882._name_removed__res_0x7f190017);
                        int iCsH2 = this.A06.CsH(C0RG.A0e);
                        C29W c29w = C29W.A08;
                        Typeface typeface2 = Typeface.DEFAULT;
                        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c2h4A0V4.A00, strA082, 0, iCsH2);
                        AbstractC165637oT.A1D(c2h4A0V4, c2imA0Y2, 1, jA052);
                        AbstractC165647oU.A0r(typeface2, c2h4A0V4, c2imA0Y2, jA04);
                        AbstractC165637oT.A1G(c2imA0Y2, c29w, false);
                        c2imA0Y2.A2T();
                        c2imA0Y2.A33(null);
                        AbstractC165647oU.A17(c2imA0Y2, AbstractC165627oS.A07(c2h4A0V4, c2imA0Y2, jA04), true, false);
                        AbstractC165637oT.A14(null, c2h4A0V4, c29xA0T, c2imA0Y2);
                        c1gbA0Z = C2H5.A0Y(c41681s65, c2h4A0V4, c29xA0K);
                        str = "sticker_section_title";
                    } else if (cq7 instanceof C25845CGn) {
                        C25845CGn c25845CGn3 = (C25845CGn) cq7;
                        String str4 = c25845CGn3.A03;
                        Sticker sticker3 = c25845CGn3.A01;
                        C120895ms.A05(c120895ms, str4, new C29728DxL(7, this, function1A01, cq7, zA1U), new Object[]{sticker3.A0D, sticker3.A01, sticker3.A08}, false);
                    } else if (cq7 instanceof C25848CGq) {
                        C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
                        long jA02 = C8t6.A02(num2);
                        long jA022 = C8t6.A02(num);
                        long jA023 = C8t6.A02(C0RG.A0N);
                        Integer num3 = C0RG.A1G;
                        C29X c29xA0K2 = AbstractC165637oT.A0K(AbstractC22362AkN.A0W(c29xA00, AbstractC165607oQ.A0s(num3, 0, jA02), 0, jA023), AbstractC165607oQ.A0s(C0RG.A02, 0, jA02), 0, jA022);
                        C41681s6 c41681s66 = c120895ms.A00;
                        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s66);
                        String strA083 = AbstractC480029j.A08(c2h4A0V5, 2132022430);
                        long jA053 = AbstractC480029j.A05(c2h4A0V5, C01882._name_removed__res_0x7f190017);
                        InterfaceC22548AnS interfaceC22548AnS2 = this.A06;
                        Integer num4 = C0RG.A0e;
                        int iCsH3 = interfaceC22548AnS2.CsH(num4);
                        C29W c29w2 = C29W.A08;
                        Typeface typeface3 = Typeface.DEFAULT;
                        C41681s6 c41681s67 = c2h4A0V5.A00;
                        C2IM c2imA0Y3 = AbstractC165637oT.A0Y(c41681s67, strA083, 0, iCsH3);
                        AbstractC165637oT.A1D(c2h4A0V5, c2imA0Y3, 1, jA053);
                        AbstractC165647oU.A0r(typeface3, c2h4A0V5, c2imA0Y3, jA04);
                        AbstractC165637oT.A1G(c2imA0Y3, c29w2, false);
                        c2imA0Y3.A2T();
                        c2imA0Y3.A33(null);
                        AbstractC165647oU.A17(c2imA0Y3, AbstractC165627oS.A07(c2h4A0V5, c2imA0Y3, jA04), true, false);
                        AbstractC165627oS.A1K(c2h4A0V5, c2imA0Y3);
                        C29X c29xA0T2 = AbstractC165637oT.A0T(null, num3, new C22405Al5(function0A00, 33));
                        String strA084 = AbstractC480029j.A08(c2h4A0V5, 2132022431);
                        long jA054 = AbstractC480029j.A05(c2h4A0V5, C01882._name_removed__res_0x7f190017);
                        C2IM c2imA0Y4 = AbstractC165637oT.A0Y(c41681s67, strA084, 0, z ? interfaceC22548AnS2.CsH(num4) : interfaceC22548AnS2.CsH(C0RG.A0F));
                        AbstractC165637oT.A1D(c2h4A0V5, c2imA0Y4, 1, jA054);
                        AbstractC165647oU.A0r(typeface3, c2h4A0V5, c2imA0Y4, jA04);
                        AbstractC165637oT.A1G(c2imA0Y4, c29w2, false);
                        c2imA0Y4.A2T();
                        c2imA0Y4.A33(null);
                        AbstractC165647oU.A17(c2imA0Y4, AbstractC165627oS.A07(c2h4A0V5, c2imA0Y4, jA04), true, false);
                        AbstractC165637oT.A14(null, c2h4A0V5, c29xA0T2, c2imA0Y4);
                        c1gbA0Z = C2H5.A0b(c41681s66, c2h4A0V5, c29xA0K2);
                        str = "generated_stickers_title";
                    } else {
                        if (!(cq7 instanceof C25847CGp)) {
                            throw C18N.A16();
                        }
                        InterfaceC22548AnS interfaceC22548AnS3 = this.A06;
                        C120895ms.A02(new C24964BoH(interfaceC22548AnS3.CsH(C0RG.A0C), interfaceC22548AnS3.CsH(C0RG.A0Q), i, 1), c120895ms, "generated_sticker_loading");
                    }
                    C120895ms.A02(c1gbA0Z, c120895ms, str);
                }
                return AbstractC22355AkG.A0I(new C120995n2(c4fk, null, null, abstractC89334Eq, null, null, null, AnonymousClass657.A00(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), i, z2), c120895ms.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V, c29xA0P);
            }
            obj = C25846CGo.A00;
        }
        arrayListA0t.add(obj);
        AbstractC89334Eq abstractC89334Eq2 = this.A03;
        long jA042 = AbstractC165617oR.A04();
        C4FK c4fk2 = C120885mr.A0S;
        C41681s6 c41681s622 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass0502 = c41681s622.A03.A01;
        C77983jn c77983jn2 = anonymousClass0502.A02;
        boolean z22 = anonymousClass0502.A0Y;
        C120895ms c120895ms2 = new C120895ms(c41681s622);
        it = arrayListA0t.iterator();
        while (it.hasNext()) {
        }
        return AbstractC22355AkG.A0I(new C120995n2(c4fk2, null, null, abstractC89334Eq2, null, null, null, AnonymousClass657.A00(c41681s622, c77983jn2, AbstractC165617oR.A02(c2h4A0V, jA042), i, z22), c120895ms2.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V, c29xA0P);
    }
}
