package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kab, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43193Kab implements Runnable {
    public static final String __redex_internal_original_name = "FDSIconButton$render$$inlined$traceRender$1";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ IRI A01;
    public final /* synthetic */ C479229a A02;
    public final /* synthetic */ C03G A03;

    public RunnableC43193Kab(C41797Jnk c41797Jnk, IRI iri, C479229a c479229a, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A03 = c03g;
        this.A01 = iri;
        this.A02 = c479229a;
    }

    public static long A00(IRI iri, InterfaceC881248q interfaceC881248q, AnonymousClass277 anonymousClass277, int i) {
        return C2H6.A00(AbstractC480329m.A01(interfaceC881248q), IRI.A05(iri, anonymousClass277)) - i;
    }

    public static final EnumC39822IvT A01(Integer num) {
        switch (C18P.A02(num)) {
            case 0:
                return EnumC39822IvT.A07;
            case 1:
                return EnumC39822IvT.A02;
            case 2:
                return EnumC39822IvT.A03;
            case 3:
                return EnumC39822IvT.A04;
            case 4:
                return EnumC39822IvT.A06;
            case 5:
                return EnumC39822IvT.A05;
            default:
                throw C18N.A16();
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r37v0 ??
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: java.lang.NullPointerException
     */
    /* JADX WARN: Not initialized variable reg: 37, insn: 0x031e: MOVE (r0 I:??[OBJECT, ARRAY]) = (r37 I:??[OBJECT, ARRAY]), block:B:73:0x031e */
    @Override // java.lang.Runnable
    public final void run() {
        RunnableC43193Kab runnableC43193Kab;
        EnumC39929IxC enumC39929IxC;
        EnumC39898Iwh enumC39898Iwh;
        C1GB c1gbA0T;
        try {
            C41797Jnk c41797Jnk = this.A00;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "FDSIconButton");
            c41797Jnk.A00();
            C03G c03g = this.A03;
            IRI iri = this.A01;
            C479229a c479229a = this.A02;
            C41681s6 c41681s6 = c479229a.A06;
            if (C18N.A1X(C41868Jqo.A00(), 72342273060315682L)) {
                EnumC39925Ix8 enumC39925Ix8 = iri.A03;
                EnumC40079Izt enumC40079Izt = enumC39925Ix8.iconSize;
                float f = enumC39925Ix8.pressedStateSize;
                Context contextA00 = C41681s6.A00(c41681s6);
                C24750yX.A0G(enumC40079Izt, 0);
                int iA00 = C0CS.A00(contextA00, (f - enumC40079Izt.mSizeDp) / 2.0f);
                if (enumC39925Ix8 == EnumC39925Ix8.A05) {
                    int iA002 = C0CS.A00(contextA00, (44.0f - enumC40079Izt.mSizeDp) / 2.0f);
                    boolean z = iri.A07;
                    SY2 sy2 = iri.A00;
                    EnumC40081Izv enumC40081Izv = iri.A01;
                    EnumC40081Izv enumC40081Izv2 = enumC40081Izv;
                    if (enumC40081Izv == null) {
                        enumC40081Izv2 = EnumC40081Izv.FILLED;
                    }
                    EnumC41571rt enumC41571rt = z ? iri.A04.iconColor : EnumC41571rt.A0c;
                    EnumC39822IvT enumC39822IvTA01 = A01(iri.A06);
                    I1H i1h = HTO.A00;
                    C28u c28u = C28u.CENTER;
                    HTO hto = (HTO) i1h.A0P(c28u);
                    long jA04 = AbstractC22352AkD.A04(f);
                    HTO htoA0X = hto.A0U(jA04).A0T(jA04).A0X(z);
                    AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
                    long jA00 = A00(iri, c479229a, anonymousClass277, iA002) | 9221401712017801216L;
                    AnonymousClass277 anonymousClass2772 = AnonymousClass277.END;
                    long jA002 = A00(iri, c479229a, anonymousClass2772, iA002) | 9221401712017801216L;
                    AnonymousClass277 anonymousClass2773 = AnonymousClass277.TOP;
                    long jA003 = A00(iri, c479229a, anonymousClass2773, iA002) | 9221401712017801216L;
                    AnonymousClass277 anonymousClass2774 = AnonymousClass277.BOTTOM;
                    HTO hto2 = (HTO) I1I.A0E(htoA0X, AbstractC22352AkD.A0f(jA00), AbstractC22352AkD.A0f(jA003), AbstractC22352AkD.A0f(jA002), AbstractC22352AkD.A0f(A00(iri, c479229a, anonymousClass2774, iA002) | 9221401712017801216L));
                    C2H6 c2h6A0n = AbstractC36437HSs.A0n(4.5d);
                    C29Y c29y = C29X.A02;
                    HTO hto3 = (HTO) ((HTO) hto2.A0J(null, C80U.A00(null, C0RG.A15, c2h6A0n.A00))).A0J(null, C80U.A00(null, C0RG.A1G, AbstractC22352AkD.A0f(f < 44.0f ? AbstractC22352AkD.A04(Math.max(0.0f, (44.0f - f) / 2.0f)) : AbstractC165617oR.A04()).A00));
                    I1L i1l = iri.A02;
                    if (i1l != null) {
                        hto3 = (HTO) hto3.A0J(null, i1l.A01);
                    }
                    IRE ire = new IRE(sy2, enumC40079Izt, enumC40081Izv2, enumC41571rt, hto3, enumC39822IvTA01);
                    C29X c29xA0Y = AbstractC22362AkN.A0Y(AbstractC22362AkN.A0X(AbstractC165647oU.A0P(null, C0RG.A00, 0, AbstractC22357AkI.A08()), AbstractC22354AkF.A0o(0, A00(iri, c479229a, anonymousClass277, iA002) | 9221401712017801216L), 0, A00(iri, c479229a, anonymousClass2773, iA002) | 9221401712017801216L), AbstractC165607oQ.A0s(C0RG.A0B, 0, A00(iri, c479229a, anonymousClass2772, iA002) | 9221401712017801216L), 0, 9221401712017801216L | A00(iri, c479229a, anonymousClass2774, iA002));
                    EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
                    C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                    C40711JPe c40711JPe = iri.A05;
                    c2h4A0V.A00(AbstractC41981JtC.A03(iri.A04.A00(), new JWS(c40711JPe.A00, c40711JPe.A01), K7K.A00, ire, c2h4A0V, "android.widget.Button"));
                    c1gbA0T = C2H5.A0l(c41681s6, c2h4A0V, c29xA0Y, c28u, enumC49622Gn);
                } else {
                    SY2 sy22 = iri.A00;
                    EnumC40081Izv enumC40081Izv3 = iri.A01;
                    boolean z2 = iri.A07;
                    EnumC41571rt enumC41571rt2 = z2 ? iri.A04.iconColor : EnumC41571rt.A0c;
                    EnumC39822IvT enumC39822IvTA012 = A01(iri.A06);
                    if (enumC40081Izv3 == null) {
                        enumC40081Izv3 = EnumC40081Izv.FILLED;
                    }
                    I1H i1h2 = HTO.A00;
                    long jA042 = AbstractC22352AkD.A04(f);
                    HTO htoA0X2 = ((HTO) I1I.A0E(i1h2.A0U(jA042).A0T(jA042), AbstractC22352AkD.A0f(A00(iri, c479229a, AnonymousClass277.START, iA00) | 9221401712017801216L), AbstractC22352AkD.A0f(A00(iri, c479229a, AnonymousClass277.TOP, iA00) | 9221401712017801216L), AbstractC22352AkD.A0f(A00(iri, c479229a, AnonymousClass277.END, iA00) | 9221401712017801216L), AbstractC22352AkD.A0f(A00(iri, c479229a, AnonymousClass277.BOTTOM, iA00) | 9221401712017801216L))).A0X(z2);
                    C2H6 c2h6A0f = AbstractC22352AkD.A0f(f < 44.0f ? AbstractC22352AkD.A04(Math.max(0.0f, (44.0f - f) / 2.0f)) : AbstractC165617oR.A04());
                    C29Y c29y2 = C29X.A02;
                    HTO hto4 = (HTO) htoA0X2.A0J(null, C80U.A00(null, C0RG.A1G, c2h6A0f.A00));
                    I1L i1l2 = iri.A02;
                    if (i1l2 != null) {
                        hto4 = (HTO) hto4.A0J(null, i1l2.A01);
                    }
                    IRE ire2 = new IRE(sy22, enumC40079Izt, enumC40081Izv3, enumC41571rt2, hto4, enumC39822IvTA012);
                    EnumC40015Iye enumC40015Iye = iri.A04;
                    Function1 hv6 = z2 ? new HV6(AbstractC165607oQ.A0b(iri.A05.A01), 13) : null;
                    String str = iri.A05.A00;
                    if (hv6 == null) {
                        hv6 = C43821Klt.A00;
                    }
                    c1gbA0T = AbstractC41981JtC.A03(enumC40015Iye.A00(), new JWS(str, hv6), K7K.A00, ire2, c479229a, "android.widget.Button");
                }
            } else {
                I0Y i0y = new I0Y(c41681s6);
                i0y.A0q(iri.A00);
                C40711JPe c40711JPe2 = iri.A05;
                i0y.A07 = c40711JPe2.A00;
                i0y.A06 = AbstractC165607oQ.A0b(c40711JPe2.A01);
                EnumC39823IvU enumC39823IvUA00 = AbstractC40389JCg.A00(iri.A06);
                C24750yX.A0G(enumC39823IvUA00, 0);
                ((I17) i0y).A05 = enumC39823IvUA00;
                i0y.A08 = iri.A07;
                switch (AbstractC36436HSr.A0D(iri.A03, 0)) {
                    case 0:
                        enumC39929IxC = EnumC39929IxC.A04;
                        break;
                    case 1:
                        enumC39929IxC = EnumC39929IxC.A02;
                        break;
                    case 2:
                        enumC39929IxC = EnumC39929IxC.A08;
                        break;
                    case 3:
                        enumC39929IxC = EnumC39929IxC.A03;
                        break;
                    case 4:
                        enumC39929IxC = EnumC39929IxC.A07;
                        break;
                    case 5:
                        enumC39929IxC = EnumC39929IxC.A06;
                        break;
                    default:
                        throw C18N.A16();
                }
                ((I17) i0y).A02 = enumC39929IxC;
                switch (AbstractC36436HSr.A0D(iri.A04, 0)) {
                    case 0:
                        enumC39898Iwh = EnumC39898Iwh.A03;
                        break;
                    case 1:
                        enumC39898Iwh = EnumC39898Iwh.A06;
                        break;
                    case 2:
                        enumC39898Iwh = EnumC39898Iwh.A05;
                        break;
                    case 3:
                        enumC39898Iwh = EnumC39898Iwh.A08;
                        break;
                    case 4:
                        enumC39898Iwh = EnumC39898Iwh.A04;
                        break;
                    case 5:
                        enumC39898Iwh = EnumC39898Iwh.A07;
                        break;
                    case 6:
                        enumC39898Iwh = EnumC39898Iwh.A02;
                        break;
                    default:
                        throw C18N.A16();
                }
                i0y.A0r(enumC39898Iwh);
                EnumC40081Izv enumC40081Izv4 = iri.A01;
                if (enumC40081Izv4 == null) {
                    enumC40081Izv4 = EnumC40081Izv.FILLED;
                }
                ((I17) i0y).A01 = enumC40081Izv4;
                AnonymousClass277 anonymousClass2775 = AnonymousClass277.ALL;
                i0y.A0h(anonymousClass2775, AbstractC165617oR.A02(c479229a, IRI.A05(iri, anonymousClass2775)));
                I1L i1l3 = iri.A02;
                i0y.A0c(i1l3 != null ? i1l3.A01 : null);
                c1gbA0T = i0y.A0T(IRI.A08);
            }
            c03g.element = c1gbA0T;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(runnableC43193Kab.A00);
            throw th;
        }
    }
}
