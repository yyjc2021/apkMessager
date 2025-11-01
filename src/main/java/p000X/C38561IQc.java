package p000X;

import android.widget.ImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.IQc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38561IQc extends C1H4 {
    public C29X A00;
    public ImageAspectRatio A01;
    public List A02;
    public Function1 A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public Function1 A09;
    public Function1 A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q, C29X c29x, C29X c29x2, InterfaceC44260Kth interfaceC44260Kth, J9S j9s, C38561IQc c38561IQc, Function1 function1, boolean z, boolean z2) {
        Integer num;
        C38503INw c38503INw;
        C1GB ir8;
        C1GB ipd;
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41906JrU c41906JrU = j9s.A01;
        Integer num2 = c41906JrU.A02;
        C40966JZv c40966JZv = c41906JrU.A00;
        String str = c40966JZv != null ? c40966JZv.A0B : null;
        Integer num3 = C0RG.A00;
        if (num2 == num3) {
            C41681s6 c41681s6 = c2h4A0V.A00;
            ipd = C2H5.A0Y(c41681s6, AbstractC165627oS.A0V(c41681s6), c29x);
        } else if (str == null || str.length() == 0 || !(num2 == (num = C0RG.A0N) || num2 == C0RG.A01)) {
            ipd = new IPD(c29x, null, C43746KkU.A00(c2h4A0V, 49), AbstractC165627oS.A0E());
        } else {
            if (z2) {
                EnumC39826IvX enumC39826IvX = c40966JZv.A01;
                if (enumC39826IvX != EnumC39826IvX.A07) {
                    boolean z3 = num2 == num;
                    C43760Kki c43760KkiA01 = C43760Kki.A01(function1, 0);
                    if (z) {
                        boolean z4 = enumC39826IvX == EnumC39826IvX.A04;
                        Function1 function12 = c38561IQc.A04;
                        Function1 function13 = c38561IQc.A09;
                        Function1 function14 = c38561IQc.A08;
                        Function1 function15 = c38561IQc.A0A;
                        Function1 function16 = c38561IQc.A06;
                        if (c38561IQc.A0C) {
                            boolean z5 = enumC39826IvX == EnumC39826IvX.A04;
                            C29Y c29y = C29X.A02;
                            C29X c29xA0S = AbstractC165637oT.A0S(AbstractC22363AkO.A0Q(null, num3, 100.0f, 0), C0RG.A0Y, C2GD.ABSOLUTE);
                            C24750yX.A0G(interfaceC44260Kth, 3);
                            AbstractC22362AkN.A1U(function13, function14, function15);
                            C24750yX.A0G(function16, 10);
                            c38503INw = new C38503INw();
                            c38503INw.A02 = c40966JZv;
                            c38503INw.A0B = z3;
                            c38503INw.A01 = interfaceC44260Kth;
                            c38503INw.A03 = c43760KkiA01;
                            c38503INw.A09 = z4;
                            c38503INw.A04 = function12;
                            c38503INw.A07 = function13;
                            c38503INw.A06 = function14;
                            c38503INw.A08 = function15;
                            c38503INw.A05 = function16;
                            c38503INw.A0A = z5;
                            c38503INw.A00 = c29xA0S;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                }
            } else {
                c38503INw = null;
            }
            if (c40966JZv.A01 == EnumC39826IvX.A07) {
                C29X c29xA0Y = AbstractC165627oS.A0Y(c29x, num3, C43987Koe.A00(function1, c40966JZv, 23));
                String str2 = c40966JZv.A03;
                KPE kpe = KPE.A00;
                long jA0E = AbstractC165627oS.A0E();
                C24750yX.A0G(kpe, 3);
                IO1 io1 = new IO1();
                io1.A05 = str;
                io1.A06 = str2;
                io1.A04 = kpe;
                io1.A0B = true;
                io1.A01 = 0L;
                io1.A0A = true;
                io1.A07 = null;
                io1.A00 = jA0E;
                io1.A02 = c38503INw;
                io1.A03 = c29xA0Y;
                io1.A0C = false;
                io1.A09 = null;
                io1.A08 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ir8 = io1;
            } else {
                InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(str, null);
                ir8 = new IR8(ImageView.ScaleType.CENTER_CROP, interfaceC162197iLA02, c38503INw, AbstractC165627oS.A0Y(c29x, num3, C43987Koe.A00(function1, c40966JZv, 24)), interfaceC162197iLA02 != null ? KP0.A00 : C42877KOz.A00, null, null, null, null, null, null, null, MapboxConstants.ANIMATION_DURATION_SHORT, AbstractC165627oS.A0E(), true, false);
            }
            ipd = ir8;
            if (num2 == C0RG.A01) {
                ipd = ir8;
                if (c38561IQc.A0C) {
                    String strA0Z = AbstractC10760Rg.A0Z("result_item_", c40966JZv.A03);
                    C57162hE c57162hE = C41744Jmp.A00(strA0Z).A00;
                    C1GB c1gbA16 = AbstractC36435HSq.A16(ir8, AbstractC165637oT.A0T(null, C0RG.A0D, strA0Z), new KKY(C0RG.A0C, null, 1.0f, 0.98f, false), C43752Kka.A00(c40966JZv, c38561IQc, 34), null);
                    AbstractC138016dJ.A00(c1gbA16, c57162hE);
                    ipd = c1gbA16;
                }
            }
        }
        return AbstractC22354AkF.A0b(ipd, c41681s6AgU, c2h4A0V, c29x2);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA0I;
        C24750yX.A0G(c479229a, 0);
        C120855mo c120855mo = (C120855mo) C2J4.A00(c479229a, C43634Kie.A00, new Object[0]);
        KAA kaaA01 = AbstractC41084Jbt.A01(c479229a, "android.permission.WRITE_EXTERNAL_STORAGE", null);
        Object objA00 = C2J4.A00(c479229a, C43752Kka.A00(c479229a, this, 30), new Object[0]);
        C4CK c4ck = (C4CK) C2J4.A00(c479229a, C43632Kic.A00, AbstractC22352AkD.A1a());
        C2JG c2jgA00 = C2JB.A00(c479229a, C43633Kid.A00);
        C2JI.A00(c479229a, C43752Kka.A00(c2jgA00, this, 29), new Object[]{c2jgA00});
        C37557Hsq c37557Hsq = new C37557Hsq(2, c2jgA00, c120855mo, this);
        if (this.A0E) {
            C29Y c29y = C29X.A02;
            c29xA0I = AbstractC22361AkM.A0I(null);
        } else {
            c29xA0I = null;
        }
        C29X c29x = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC44251wz enumC44251wz = EnumC44251wz.A03;
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        AnonymousClass655.A01(anonymousClass655A0Y, AbstractC12100Xa.A11(this.A02), C43986Kod.A00(this, 7), C43986Kod.A00(c2jgA00, 8), new C22608AoS(42, kaaA01, this, objA00));
        return AbstractC165607oQ.A0a(new C120995n2(c4fk, c4ck, null, c37557Hsq, null, c29xA0I, null, AnonymousClass657.A09(c41681s62, c77983jn, enumC44251wz, 0, 2147483646, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, c120855mo, null, null, null, null, null, null, false, false, null, 2, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V, c29x);
    }
}
