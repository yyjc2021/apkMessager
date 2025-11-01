package p000X;

import android.util.SparseArray;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterManagerImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class R6M implements InterfaceC55910RsC, InterfaceC56156Rwv {
    public QYK A00;
    public InterfaceC56154Rwt A01;

    private InterfaceC56154Rwt A01(InterfaceC55992Rtt interfaceC55992Rtt, QjH qjH) {
        InterfaceC55801Rpv interfaceC55801RpvA02 = A02();
        C53584QPs c53584QPsB9n = interfaceC55992Rtt.B9n();
        if (!(this instanceof P32) || ((P32) this).A07) {
            QH2 qh2 = c53584QPsB9n.A01;
            Q67 q67 = QH2.A0E;
            if (AnonymousClass001.A1U(AbstractC50864Ofz.A0t(qh2, q67, C18N.A0g()))) {
                Q68 q68Aus = A02().Aus();
                C24750yX.A0I(q68Aus, interfaceC55801RpvA02);
                if (!AnonymousClass001.A1U(AbstractC50864Ofz.A0t(c53584QPsB9n.A01, q67, C18N.A0g()))) {
                    throw AnonymousClass001.A0q("getRenderer() is not enabled");
                }
                if (c53584QPsB9n.A00 == null) {
                    throw AnonymousClass001.A0P("GlContext is not available");
                }
                HashMap map = c53584QPsB9n.A04;
                InterfaceC56154Rwt interfaceC56154Rwt = (InterfaceC56154Rwt) map.get(q68Aus);
                if (interfaceC56154Rwt != null) {
                    return interfaceC56154Rwt;
                }
                InterfaceC56154Rwt interfaceC56154RwtALZ = interfaceC55801RpvA02.ALZ();
                interfaceC56154RwtALZ.BTP(c53584QPsB9n.A02);
                interfaceC56154RwtALZ.AAP(c53584QPsB9n.A00);
                map.put(q68Aus, interfaceC56154RwtALZ);
                return interfaceC56154RwtALZ;
            }
        }
        if (this.A01 == null) {
            InterfaceC56154Rwt interfaceC56154RwtALZ2 = interfaceC55801RpvA02.ALZ();
            this.A01 = interfaceC56154RwtALZ2;
            interfaceC56154RwtALZ2.BTP(qjH);
            this.A01.AAP(interfaceC55992Rtt);
        }
        return this.A01;
    }

    public InterfaceC55801Rpv A02() {
        return this instanceof P33 ? ((P33) this).A07 : ((P32) this).A05;
    }

    public InterfaceC55999Ru2 A03(InterfaceC56154Rwt interfaceC56154Rwt, InterfaceC55999Ru2 interfaceC55999Ru2, InterfaceC56016RuM interfaceC56016RuM, InterfaceC55993Rtu interfaceC55993Rtu, Long l) {
        InterfaceC55999Ru2 interfaceC55999Ru2A00;
        C51792P2x c51792P2x;
        boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        C52644Pqq c52644PqqA00;
        if (!(this instanceof P33)) {
            P32 p32 = (P32) this;
            C51787P2s c51787P2s = (C51787P2s) interfaceC56154Rwt;
            List list = p32.A06;
            InterfaceC55982Rti interfaceC55982Rti = p32.A02;
            C53437QHg c53437QHg = p32.A04;
            int i = p32.A01;
            int i2 = p32.A00;
            synchronized (interfaceC56154Rwt) {
                if (c51787P2s.A05()) {
                    try {
                        AbstractC53794QbQ.A01("IgluFilterMediaGraphRenderer.render");
                        interfaceC55999Ru2A00 = C51787P2s.A00(interfaceC55982Rti, c53437QHg, c51787P2s, interfaceC55999Ru2, interfaceC56016RuM, interfaceC55993Rtu, l, list, i, i2, AnonymousClass001.A1S(interfaceC56016RuM));
                        return interfaceC55999Ru2A00;
                    } finally {
                    }
                }
                return interfaceC55999Ru2;
            }
        }
        P33 p33 = (P33) this;
        C51786P2r c51786P2r = (C51786P2r) interfaceC56154Rwt;
        C53754QaM c53754QaM = (C53754QaM) p33.A05.get(p33.AjC());
        int i3 = p33.A01;
        int i4 = p33.A00;
        boolean z2 = p33.A04;
        int i5 = p33.A02;
        int i6 = p33.A03;
        synchronized (interfaceC56154Rwt) {
            try {
                AbstractC53794QbQ.A01("LayoutMediaGraph.onRender");
                if (c51786P2r.A02 == null) {
                    c51786P2r.A02 = new C51792P2x();
                }
                if (c53754QaM == null || !c53754QaM.A03()) {
                    c51792P2x = c51786P2r.A02;
                    if (c53754QaM != null) {
                        z = true;
                        if (!c53754QaM.A02) {
                        }
                        f = 0.0f;
                        f2 = 1.0f;
                        f3 = 0.0f;
                        f4 = 0.0f;
                    }
                    z = false;
                    f = 0.0f;
                    f2 = 1.0f;
                    f3 = 0.0f;
                    f4 = 0.0f;
                } else {
                    double dA00 = AbstractC36437HSs.A00(interfaceC55999Ru2.getTimestamp());
                    if (c53754QaM.A07) {
                        synchronized (c53754QaM.A06) {
                            c52644PqqA00 = C53754QaM.A00(c53754QaM, dA00);
                        }
                    } else {
                        c52644PqqA00 = C53754QaM.A00(c53754QaM, dA00);
                    }
                    c51792P2x = c51786P2r.A02;
                    f = c52644PqqA00.A01;
                    f3 = c52644PqqA00.A04;
                    f2 = c52644PqqA00.A03;
                    f4 = c52644PqqA00.A02;
                    z = c53754QaM.A02;
                }
                c51792P2x.A0C(f, f3, f2, f4, z);
                if (interfaceC56016RuM != null) {
                    R69 r69A03 = c51786P2r.A03();
                    InterfaceC55992Rtt interfaceC55992Rtt = ((R6O) c51786P2r).A00;
                    AnonymousClass066.A00(interfaceC55992Rtt);
                    r69A03.A01(interfaceC55992Rtt, interfaceC55999Ru2, interfaceC56016RuM, c51786P2r.A02, C51786P2r.A00(c51786P2r, i5, i6, z2), true, false);
                    AbstractC53794QbQ.A00();
                    return interfaceC55999Ru2;
                }
                R6I r6iA01 = C51786P2r.A01(c51792P2x, c51786P2r, i3, i4);
                R69 r69A032 = c51786P2r.A03();
                InterfaceC55992Rtt interfaceC55992Rtt2 = ((R6O) c51786P2r).A00;
                AnonymousClass066.A00(interfaceC55992Rtt2);
                r69A032.A01(interfaceC55992Rtt2, interfaceC55999Ru2, r6iA01, c51786P2r.A02, C51786P2r.A00(c51786P2r, i5, i6, z2), true, false);
                interfaceC55999Ru2A00 = r6iA01.A0A;
                AbstractC53794QbQ.A00();
                return interfaceC55999Ru2A00;
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0209 A[Catch: all -> 0x025c, Merged into TryCatch #4 {all -> 0x026a, all -> 0x025c, blocks: (B:11:0x0039, B:13:0x0047, B:14:0x004f, B:20:0x005f, B:22:0x0063, B:23:0x006a, B:25:0x0077, B:27:0x0087, B:29:0x0091, B:31:0x0097, B:32:0x00a8, B:94:0x0260, B:38:0x00b2, B:40:0x00bb, B:41:0x00c2, B:44:0x00da, B:87:0x0252, B:88:0x0255, B:93:0x025d, B:95:0x0261, B:46:0x00ea, B:48:0x00fd, B:50:0x0107, B:52:0x0129, B:54:0x012f, B:55:0x013d, B:73:0x01cc, B:75:0x01fc, B:77:0x0200, B:79:0x0204, B:85:0x0218, B:86:0x0236, B:82:0x0209, B:56:0x0141, B:58:0x0147, B:60:0x017b, B:61:0x017d, B:69:0x01ad, B:72:0x01b9, B:91:0x025b, B:68:0x01a9, B:63:0x017f, B:65:0x01a3, B:66:0x01a7), top: B:125:0x0033, outer: #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(InterfaceC56154Rwt interfaceC56154Rwt, InterfaceC55993Rtu interfaceC55993Rtu, Long l) {
        InterfaceC55999Ru2 interfaceC55999Ru2AtE;
        C53554QNu c53554QNuBOC;
        int iA0A;
        int iA0A2;
        float f;
        float f2;
        C54442R6a c54442R6a;
        float f3;
        C52644Pqq c52644PqqA00;
        float f4;
        float f5;
        int iA0A3;
        int iA0A4;
        int iA0A5;
        int iA0A6;
        C51790P2v c51790P2v;
        if (this instanceof P33) {
            P33 p33 = (P33) this;
            C51786P2r c51786P2r = (C51786P2r) interfaceC56154Rwt;
            SparseArray sparseArray = p33.A05;
            int i = p33.A01;
            int i2 = p33.A00;
            boolean z = p33.A04;
            int i3 = p33.A02;
            int i4 = p33.A03;
            synchronized (interfaceC56154Rwt) {
                if (c51786P2r.A05()) {
                    InterfaceC55992Rtt interfaceC55992Rtt = ((R6O) c51786P2r).A00;
                    AnonymousClass066.A00(interfaceC55992Rtt);
                    try {
                        if (interfaceC55992Rtt.B9n().A01()) {
                            RWK rwkA00 = C51786P2r.A00(c51786P2r, i3, i4, z);
                            AbstractC53794QbQ.A01("LayoutMediaGraph.renderSingleInput");
                            int i5 = 0;
                            AnonymousClass066.A05(AbstractC93754aD.A1R(interfaceC55993Rtu.AqG()));
                            List listAqH = interfaceC55993Rtu.AqH();
                            synchronized (listAqH) {
                                try {
                                    if (!listAqH.isEmpty()) {
                                        InterfaceC56016RuM interfaceC56016RuM = (InterfaceC56016RuM) listAqH.get(0);
                                        if (interfaceC56016RuM != null) {
                                            if (c51786P2r.A02 == null) {
                                                c51786P2r.A02 = new C51792P2x();
                                            }
                                            C54448R6h c54448R6h = (C54448R6h) interfaceC55993Rtu;
                                            int size = c54448R6h.A06.A00.size();
                                            while (true) {
                                                if (i5 < size) {
                                                    if (c54448R6h.A06.A00.get(AbstractC10760Rg.A0V("input_", i5)) == null || ((C53754QaM) sparseArray.get(i5)) == null) {
                                                        i5++;
                                                    } else {
                                                        InterfaceC55999Ru2 interfaceC55999Ru2AtE2 = interfaceC55993Rtu.AtE(i5);
                                                        if (interfaceC55999Ru2AtE2 != null) {
                                                            R69 r69A03 = c51786P2r.A03();
                                                            InterfaceC55992Rtt interfaceC55992Rtt2 = ((R6O) c51786P2r).A00;
                                                            AnonymousClass066.A00(interfaceC55992Rtt2);
                                                            r69A03.A01(interfaceC55992Rtt2, interfaceC55999Ru2AtE2, interfaceC56016RuM, c51786P2r.A02, rwkA00, true, false);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } finally {
                                }
                            }
                            break;
                        } else {
                            AbstractC53794QbQ.A01("LayoutMediaGraph.renderMultipleInput");
                            C51790P2v c51790P2v2 = c51786P2r.A03;
                            if (c51790P2v2 == null) {
                                c51790P2v2 = new C51790P2v();
                                c51786P2r.A03 = c51790P2v2;
                            }
                            R6I r6iA01 = C51786P2r.A01(c51790P2v2, c51786P2r, i, i2);
                            C54448R6h c54448R6h2 = (C54448R6h) interfaceC55993Rtu;
                            int size2 = c54448R6h2.A06.A00.size();
                            boolean z2 = true;
                            for (int i6 = 0; i6 < size2; i6++) {
                                if (c54448R6h2.A06.A00.get(AbstractC10760Rg.A0V("input_", i6)) != null) {
                                    AbstractC53794QbQ.A01(AbstractC10760Rg.A0V("render ", i6));
                                    C53754QaM c53754QaM = (C53754QaM) sparseArray.get(i6);
                                    if (c53754QaM != null && (c53554QNuBOC = (interfaceC55999Ru2AtE = interfaceC55993Rtu.AtE(i6)).BOC()) != null) {
                                        c53754QaM.A05.A00 = interfaceC55999Ru2AtE;
                                        int iA0A7 = AbstractC36435HSq.A0A(c53754QaM.A03.width(), c53554QNuBOC.A01);
                                        int iA0A8 = AbstractC36435HSq.A0A(c53754QaM.A03.height(), c53554QNuBOC.A00);
                                        if (c53754QaM.A02 && !c53754QaM.A03()) {
                                            f3 = 1.0f;
                                            f2 = 0.0f;
                                            iA0A = 0;
                                            f = -1.0f;
                                            c54442R6a = c53754QaM.A05;
                                            iA0A2 = 0;
                                        } else if (c53754QaM.A03()) {
                                            int i7 = c53554QNuBOC.A01;
                                            int i8 = c53554QNuBOC.A00;
                                            Integer numValueOf = Integer.valueOf(iA0A7);
                                            Integer numA10 = AbstractC93734aB.A10();
                                            P33.A00(numValueOf, numA10, Integer.valueOf(i7));
                                            P33.A00(Integer.valueOf(iA0A8), numA10, Integer.valueOf(i8));
                                            int i9 = (i7 - iA0A7) / 2;
                                            int i10 = (i8 - iA0A8) / 2;
                                            double dA00 = AbstractC36437HSs.A00(interfaceC55999Ru2AtE.getTimestamp());
                                            if (c53754QaM.A07) {
                                                synchronized (c53754QaM.A06) {
                                                    c52644PqqA00 = C53754QaM.A00(c53754QaM, dA00);
                                                }
                                            } else {
                                                c52644PqqA00 = C53754QaM.A00(c53754QaM, dA00);
                                            }
                                            C54442R6a c54442R6a2 = c53754QaM.A05;
                                            float f6 = c52644PqqA00.A03;
                                            c54442R6a2.A00(f6 * (c53754QaM.A02 ? -1.0f : 1.0f), f6, c52644PqqA00.A02, i9, i10, iA0A7, iA0A8);
                                            f4 = c52644PqqA00.A01;
                                            f5 = c52644PqqA00.A04;
                                            float f7 = i;
                                            iA0A3 = AbstractC36435HSq.A0A(f4 + c53754QaM.A04.left, f7);
                                            float f8 = i2;
                                            iA0A4 = AbstractC36435HSq.A0A(f5 + c53754QaM.A04.top, f8);
                                            iA0A5 = AbstractC36435HSq.A0A(c53754QaM.A04.width(), f7);
                                            iA0A6 = AbstractC36435HSq.A0A(c53754QaM.A04.height(), f8);
                                            c51790P2v = c51786P2r.A03;
                                            if (c51790P2v.A02 == iA0A3 || c51790P2v.A03 != iA0A4 || c51790P2v.A01 != iA0A5 || c51790P2v.A00 != iA0A6) {
                                                c51790P2v.A02 = iA0A3;
                                                c51790P2v.A03 = iA0A4;
                                                c51790P2v.A01 = iA0A5;
                                                c51790P2v.A00 = iA0A6;
                                                ((AbstractC54072Qnj) c51790P2v).A01 = true;
                                            }
                                            if (z2 && z) {
                                                InterfaceC55974Rta interfaceC55974Rta = r6iA01.A00;
                                                AnonymousClass066.A00(interfaceC55974Rta);
                                                QU6.A01(new RE0(c51786P2r, i3, i4, 0), "LayoutMediaGraphRenderer::renderGradientBackground", interfaceC55974Rta.getFrameBufferId(), interfaceC55974Rta.getWidth(), interfaceC55974Rta.getHeight());
                                                z2 = false;
                                            }
                                            R69 r69A032 = c51786P2r.A03();
                                            InterfaceC55992Rtt interfaceC55992Rtt3 = ((R6O) c51786P2r).A00;
                                            AnonymousClass066.A00(interfaceC55992Rtt3);
                                            r69A032.A01(interfaceC55992Rtt3, c53754QaM.A05, r6iA01, null, null, z2, true);
                                            z2 = false;
                                        } else {
                                            iA0A = AbstractC36435HSq.A0A(c53754QaM.A03.left, c53554QNuBOC.A01);
                                            iA0A2 = AbstractC36435HSq.A0A(c53754QaM.A03.top, c53554QNuBOC.A00);
                                            f = 1.0f;
                                            f2 = 0.0f;
                                            c54442R6a = c53754QaM.A05;
                                            f3 = 1.0f;
                                        }
                                        c54442R6a.A00(f, f3, f2, iA0A, iA0A2, iA0A7, iA0A8);
                                        f4 = 0.0f;
                                        f5 = 0.0f;
                                        float f72 = i;
                                        iA0A3 = AbstractC36435HSq.A0A(f4 + c53754QaM.A04.left, f72);
                                        float f82 = i2;
                                        iA0A4 = AbstractC36435HSq.A0A(f5 + c53754QaM.A04.top, f82);
                                        iA0A5 = AbstractC36435HSq.A0A(c53754QaM.A04.width(), f72);
                                        iA0A6 = AbstractC36435HSq.A0A(c53754QaM.A04.height(), f82);
                                        c51790P2v = c51786P2r.A03;
                                        if (c51790P2v.A02 == iA0A3) {
                                            c51790P2v.A02 = iA0A3;
                                            c51790P2v.A03 = iA0A4;
                                            c51790P2v.A01 = iA0A5;
                                            c51790P2v.A00 = iA0A6;
                                            ((AbstractC54072Qnj) c51790P2v).A01 = true;
                                            if (z2) {
                                                InterfaceC55974Rta interfaceC55974Rta2 = r6iA01.A00;
                                                AnonymousClass066.A00(interfaceC55974Rta2);
                                                QU6.A01(new RE0(c51786P2r, i3, i4, 0), "LayoutMediaGraphRenderer::renderGradientBackground", interfaceC55974Rta2.getFrameBufferId(), interfaceC55974Rta2.getWidth(), interfaceC55974Rta2.getHeight());
                                                z2 = false;
                                            }
                                            R69 r69A0322 = c51786P2r.A03();
                                            InterfaceC55992Rtt interfaceC55992Rtt32 = ((R6O) c51786P2r).A00;
                                            AnonymousClass066.A00(interfaceC55992Rtt32);
                                            r69A0322.A01(interfaceC55992Rtt32, c53754QaM.A05, r6iA01, null, null, z2, true);
                                            z2 = false;
                                        }
                                    }
                                }
                            }
                            interfaceC55993Rtu.CvN(r6iA01.A0A);
                        }
                        AbstractC53794QbQ.A00();
                    } catch (Throwable th) {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        P32 p32 = (P32) this;
        C51787P2s c51787P2s = (C51787P2s) interfaceC56154Rwt;
        List list = p32.A06;
        InterfaceC55982Rti interfaceC55982Rti = p32.A02;
        C53437QHg c53437QHg = p32.A04;
        int i11 = p32.A01;
        int i12 = p32.A00;
        synchronized (interfaceC56154Rwt) {
            if (c51787P2s.A05()) {
                try {
                    AbstractC53794QbQ.A01("IgluFilterMediaGraphRenderer.render");
                    InterfaceC55999Ru2 interfaceC55999Ru2AtE3 = interfaceC55993Rtu.AtE(0);
                    InterfaceC55992Rtt interfaceC55992Rtt4 = ((R6O) c51787P2s).A00;
                    AnonymousClass066.A00(interfaceC55992Rtt4);
                    interfaceC55992Rtt4.Akx();
                    interfaceC55993Rtu.CvN(C51787P2s.A00(interfaceC55982Rti, c53437QHg, c51787P2s, interfaceC55999Ru2AtE3, null, interfaceC55993Rtu, l, list, i11, i12, false));
                    AbstractC53794QbQ.A00();
                } finally {
                }
            }
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public final void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
    }

    @Override // p000X.InterfaceC55910RsC
    public final void AO1() {
        if (this instanceof P32) {
            C53437QHg c53437QHg = ((P32) this).A04;
            C51787P2s c51787P2s = c53437QHg.A01;
            if (c51787P2s != null) {
                QPw qPw = C51787P2s.A09;
                synchronized (c51787P2s) {
                    c51787P2s.A08.remove(c53437QHg);
                }
                c53437QHg.A01 = null;
            }
            FilterManagerImpl filterManagerImpl = c53437QHg.A00;
            if (filterManagerImpl != null) {
                filterManagerImpl.release();
                c53437QHg.A00 = null;
            }
        }
        InterfaceC56154Rwt interfaceC56154Rwt = this.A01;
        if (interfaceC56154Rwt != null) {
            interfaceC56154Rwt.AO1();
            this.A01.release();
            this.A01 = null;
        }
    }

    @Override // p000X.InterfaceC56156Rwv
    public int Adz() {
        return 0;
    }

    @Override // p000X.InterfaceC56156Rwv
    public /* synthetic */ int AjC() {
        if (!(this instanceof P33)) {
            return 0;
        }
        ArrayList arrayList = ((P33) this).A08;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return AbstractC50864Ofz.A0D(arrayList, 0);
    }

    @Override // p000X.InterfaceC56156Rwv
    public boolean BRv() {
        return true;
    }

    @Override // p000X.InterfaceC55910RsC
    public final void BTP(QjH qjH) {
    }

    @Override // p000X.InterfaceC56156Rwv
    public /* synthetic */ boolean BWx(InterfaceC55993Rtu interfaceC55993Rtu) {
        if ((this instanceof P32) && ((P32) this).A02 == null) {
            if (((C54448R6h) interfaceC55993Rtu).A06.A00.get(AbstractC10760Rg.A0V("input_", 1011)) == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC56156Rwv
    public /* synthetic */ boolean BaY() {
        return (this instanceof P33) || (this instanceof P32);
    }

    @Override // p000X.InterfaceC56156Rwv
    public final void Cps(InterfaceC55993Rtu interfaceC55993Rtu, Long l) {
        QjH qjH = ((C54448R6h) interfaceC55993Rtu).A03;
        InterfaceC55992Rtt interfaceC55992Rtt = qjH.A0F;
        if (interfaceC55992Rtt != null) {
            A04(A01(interfaceC55992Rtt, qjH), interfaceC55993Rtu, l);
        }
    }

    @Override // p000X.InterfaceC56156Rwv
    public InterfaceC55999Ru2 Cpt(InterfaceC55999Ru2 interfaceC55999Ru2, InterfaceC56016RuM interfaceC56016RuM, InterfaceC55993Rtu interfaceC55993Rtu, Long l) {
        QjH qjH = ((C54448R6h) interfaceC55993Rtu).A03;
        InterfaceC55992Rtt interfaceC55992Rtt = qjH.A0F;
        return interfaceC55992Rtt == null ? interfaceC55999Ru2 : A03(A01(interfaceC55992Rtt, qjH), interfaceC55999Ru2, interfaceC56016RuM, interfaceC55993Rtu, l);
    }

    @Override // p000X.InterfaceC56156Rwv
    public void DIl(int i, int i2, int i3, int i4, int i5, boolean z) {
        if (this instanceof P33) {
            P33 p33 = (P33) this;
            p33.A01 = i4;
            p33.A00 = i5;
        } else if (this instanceof P32) {
            P32 p32 = (P32) this;
            p32.A01 = i4;
            p32.A00 = i5;
        }
    }

    @Override // p000X.InterfaceC56156Rwv
    public void DJt(Object obj) {
    }

    @Override // p000X.InterfaceC55910RsC
    public final void release() {
    }
}
