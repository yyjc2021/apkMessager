package p000X;

import android.content.Context;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.io.File;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RCI implements InterfaceC55878RrX {
    public C54044Qmv A03;
    public InterfaceC56181RxL A04;
    public final Context A05;
    public final InterfaceC55724RnP A06;
    public final C54070Qnh A07;
    public final InterfaceC55875RrU A08;
    public final InterfaceC55726RnR A09;
    public final InterfaceC55877RrW A0A;
    public final InterfaceC55918RsM A0B;
    public final C54583RBs A0C;
    public final QSX A0D;
    public final InterfaceC55735Rna A0E;
    public final HashSet A0F;
    public int A00 = -1;
    public int A02 = -1;
    public int A01 = 0;

    public RCI(Context context, InterfaceC55724RnP interfaceC55724RnP, C54070Qnh c54070Qnh, InterfaceC55875RrU interfaceC55875RrU, InterfaceC55726RnR interfaceC55726RnR, InterfaceC56181RxL interfaceC56181RxL, InterfaceC55877RrW interfaceC55877RrW, InterfaceC55918RsM interfaceC55918RsM, C54583RBs c54583RBs, QSX qsx, InterfaceC55735Rna interfaceC55735Rna, HashSet hashSet) {
        this.A05 = context;
        this.A0F = hashSet;
        this.A08 = interfaceC55875RrU;
        this.A0B = interfaceC55918RsM;
        this.A09 = interfaceC55726RnR;
        this.A0A = interfaceC55877RrW;
        this.A0E = interfaceC55735Rna;
        this.A0D = qsx;
        this.A07 = c54070Qnh;
        this.A06 = interfaceC55724RnP == null ? new C54548RAj() : interfaceC55724RnP;
        this.A0C = c54583RBs;
        this.A04 = interfaceC56181RxL;
    }

    private InterfaceC55874RrT A00(C53733QZw c53733QZw, C53734QZx c53734QZx, QQI qqi, PfG pfG, InterfaceC55971RtU interfaceC55971RtU, File file, long j, long j2, long j3, boolean z, boolean z2) {
        AbstractMap abstractMapA10;
        C54563RAy c54563RAy = new C54563RAy(this, pfG, interfaceC55971RtU);
        C53692QXa c53692QXa = new C53692QXa();
        c53692QXa.A0H = null;
        c53692QXa.A0F = file;
        C54044Qmv c54044Qmv = this.A03;
        c53692QXa.A0A = c54044Qmv;
        c53692QXa.A04 = qqi.A07;
        c53692QXa.A00 = qqi.A06;
        c53692QXa.A08 = c53734QZx;
        c53692QXa.A09 = c54563RAy;
        c53692QXa.A0M = z2;
        QSX qsx = this.A0D;
        c53692QXa.A0D = qsx;
        c53692QXa.A02 = j;
        c53692QXa.A0P = z;
        c53692QXa.A03 = j2;
        c53692QXa.A01 = j3;
        c53692QXa.A0Q = qqi.A0m;
        c53692QXa.A0I = this.A0F;
        AbstractC54083QoE.A0B(c54044Qmv, c53692QXa, new C53862QhZ(2));
        if (pfG != PfG.A03) {
            c53692QXa.A0L = AbstractC93744aC.A1X(pfG, PfG.A04);
            c53692QXa.A0G = "g";
            c53692QXa.A0K = pfG != PfG.A02;
        }
        QZ6 qz6 = new QZ6(c53692QXa);
        C54044Qmv c54044Qmv2 = qz6.A0C;
        if (c54044Qmv2 != null) {
            c54070Qnh = (AbstractC54082QoB.A0B(c54044Qmv2) || c54044Qmv2.A0I(PfR.A02)) ? this.A07 : null;
            if (qsx != null && (abstractMapA10 = AbstractC50863Ofy.A10(PfR.A05, c54044Qmv2.A03)) != null) {
                Iterator itA10 = AnonymousClass001.A10(abstractMapA10);
                while (true) {
                    if (!itA10.hasNext()) {
                        break;
                    }
                    Iterator itA1E = AbstractC50864Ofz.A1E(((C53778Qax) C18P.A0g(itA10)).A06);
                    while (itA1E.hasNext()) {
                        if (((C52850PuV) itA1E.next()).A00 < 0.0f) {
                            C54583RBs c54583RBs = this.A0C;
                            if (c54583RBs != null) {
                                Context context = this.A05;
                                InterfaceC56077RvR interfaceC56077RvR = qqi.A0R;
                                AnonymousClass066.A00(interfaceC56077RvR);
                                InterfaceC55918RsM interfaceC55918RsM = this.A0B;
                                return new C54556RAr(context, qqi.A0D, qqi.A0M, this.A06, c54070Qnh, interfaceC56077RvR, this.A08, this.A09, AbstractC54083QoE.A09(this.A04, this.A0A, qz6), interfaceC55918RsM, c54583RBs, qz6, this.A0E, AnonymousClass001.A0F(context.getCacheDir(), "transcodeCache"));
                            }
                        }
                    }
                }
            }
        }
        Context context2 = this.A05;
        InterfaceC56077RvR interfaceC56077RvR2 = qqi.A0R;
        AnonymousClass066.A00(interfaceC56077RvR2);
        return new C54557RAs(context2, qqi.A0D, qqi.A0M, this.A06, c54070Qnh, c53733QZw, interfaceC56077RvR2, this.A08, this.A09, AbstractC54083QoE.A09(this.A04, this.A0A, qz6), this.A0B, qz6, this.A0E);
    }

    @Override // p000X.InterfaceC55878RrX
    public boolean ADj() {
        return this.A0B.ADj() && this.A0A.ADj();
    }

    @Override // p000X.InterfaceC55878RrX
    public boolean ADk() {
        return this.A0B.ADk();
    }

    @Override // p000X.InterfaceC55878RrX
    public List AM6(C53733QZw c53733QZw, C53734QZx c53734QZx, C54044Qmv c54044Qmv, QQI qqi, InterfaceC55971RtU interfaceC55971RtU, PeU peU, File file, List list, List list2, long j, long j2, boolean z, boolean z2, boolean z3) throws IOException {
        boolean zA07;
        boolean z4;
        PfG pfG;
        C54044Qmv c54044Qmv2;
        C53733QZw c53733QZw2;
        this.A03 = c54044Qmv;
        Iterator it = list2.iterator();
        long j3 = 0;
        boolean z5 = false;
        long j4 = 0;
        long j5 = 0;
        boolean z6 = false;
        boolean z7 = false;
        while (it.hasNext()) {
            C53774Qan c53774Qan = (C53774Qan) it.next();
            int iOrdinal = c53774Qan.A0L.ordinal();
            if (iOrdinal == 0) {
                j4 += c53774Qan.A0J;
                z5 |= c53774Qan.A0O;
            } else if (iOrdinal == 1) {
                j5 += c53774Qan.A0J;
                z7 |= c53774Qan.A0O;
            } else if (iOrdinal == 2) {
                j3 += c53774Qan.A0J;
                z6 |= c53774Qan.A0O;
            }
        }
        PfG pfG2 = PfG.A02;
        C24750yX.A0G(list, 1);
        Iterator it2 = list.iterator();
        int iMax = -1;
        while (it2.hasNext()) {
            C52882Pv4 c52882Pv4 = (C52882Pv4) it2.next();
            if (pfG2 == c52882Pv4.A04) {
                iMax = Math.max(iMax, c52882Pv4.A00);
            }
        }
        this.A00 = iMax;
        PfG pfG3 = PfG.A04;
        Iterator it3 = list.iterator();
        int iMax2 = -1;
        while (it3.hasNext()) {
            C52882Pv4 c52882Pv42 = (C52882Pv4) it3.next();
            if (pfG3 == c52882Pv42.A04) {
                iMax2 = Math.max(iMax2, c52882Pv42.A00);
            }
        }
        this.A00++;
        this.A02 = iMax2 + 1;
        AnonymousClass066.A00(c53733QZw);
        C52401Pmh c52401Pmh = qqi.A0X;
        if (c52401Pmh == null || (c54044Qmv2 = c52401Pmh.A00) == null) {
            zA07 = c53733QZw.A0M;
        } else {
            QSX qsx = this.A0D;
            if (qsx == null || !qsx.A1m()) {
                zA07 = AbstractC54082QoB.A07(c53733QZw);
            } else {
                try {
                    C24750yX.A0G(c53733QZw, 1);
                    PfR pfR = PfR.A02;
                    HashMap mapA0E = c54044Qmv2.A0E(pfR);
                    HashMap map = c53733QZw.A0K;
                    AbstractMap abstractMapA10 = map != null ? AbstractC50863Ofy.A10(pfR, map) : null;
                    if (mapA0E == null) {
                        throw AnonymousClass001.A0H("No audio tracks found in mediaComposition");
                    }
                    if (abstractMapA10 != null) {
                        Iterator itA10 = AnonymousClass001.A10(mapA0E);
                        loop3: while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            Object key = entryA13.getKey();
                            C24750yX.A0C(key);
                            Object value = entryA13.getValue();
                            C24750yX.A0C(value);
                            C53778Qax c53778Qax = (C53778Qax) value;
                            List listA14 = AbstractC50863Ofy.A14(key, abstractMapA10);
                            if (listA14 != null && (c53733QZw2 = (C53733QZw) AbstractC12100Xa.A0U(listA14)) != null) {
                                Iterator it4 = c53778Qax.A07.iterator();
                                boolean z8 = false;
                                while (true) {
                                    if (it4.hasNext()) {
                                        MediaEffect mediaEffectA00 = C53906QiN.A00(it4);
                                        if (mediaEffectA00 instanceof P6T) {
                                            if (c53733QZw2.A0M && !AbstractC18580mU.A00(((P6T) mediaEffectA00).A00, 0.0f)) {
                                                break loop3;
                                            }
                                            z8 = true;
                                        }
                                    } else if (z8 || !c53733QZw2.A0M) {
                                    }
                                }
                                zA07 = true;
                                break loop3;
                            }
                        }
                        zA07 = false;
                    } else {
                        zA07 = false;
                    }
                } catch (IOException unused) {
                    zA07 = AbstractC54082QoB.A07(c53733QZw);
                }
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (peU == PeU.A02) {
            if (!qqi.A0j && zA07) {
                pfG3 = PfG.A03;
                j5 = j3;
                z7 = z6;
            }
            if (!z7) {
                pfG = pfG3;
                z4 = false;
                arrayListA0t.add(A00(c53733QZw, c53734QZx, qqi, pfG, interfaceC55971RtU, file, j5, j, j2, z4, z));
            }
        } else {
            if (zA07 && !qqi.A0j && !z5) {
                arrayListA0t.add(A00(c53733QZw, c53734QZx, qqi, pfG2, interfaceC55971RtU, file, j4, j, j2, false, z));
            }
            if (!z7) {
                z4 = z2;
                pfG = pfG3;
                arrayListA0t.add(A00(c53733QZw, c53734QZx, qqi, pfG, interfaceC55971RtU, file, j5, j, j2, z4, z));
            }
        }
        return arrayListA0t;
    }
}
