package p000X;

import androidx.compose.p002ui.unit.Constraints;
import java.util.List;

/* renamed from: X.TbE, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58702TbE implements InterfaceC60140UAg, UAe {
    public U93 A00;
    public InterfaceC60084U7b A01;

    @Override // p000X.UAe
    public long AJn(int i, int i2, int i3, boolean z) {
        return !z ? TVn.A05(0, i3, i, i2) : THp.A00(0, i3, i, i2);
    }

    @Override // p000X.UAe
    public int AMJ(TUX tux) {
        return tux.A01;
    }

    @Override // p000X.UAe
    public int Bi0(TUX tux) {
        return tux.A00;
    }

    @Override // p000X.InterfaceC60140UAg
    public int Bix(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        int iCsv = interfaceC60176UCg.Csv(this.A00.BF2());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            InterfaceC60139UAf interfaceC60139UAfA0Z = AbstractC56225RyY.A0Z(list, i3);
            C58448TGh c58448TGhA00 = AbstractC57358Sly.A00(interfaceC60139UAfA0Z);
            float f2 = c58448TGhA00 != null ? c58448TGhA00.A00 : 0.0f;
            int iBiw = interfaceC60139UAfA0Z.Biw(i);
            if (f2 == 0.0f) {
                i2 += iBiw;
            } else if (f2 > 0.0f) {
                f += f2;
                iMax = Math.max(iMax, AbstractC50863Ofy.A03(iBiw, f2));
            }
        }
        return AbstractC56226RyZ.A0N(list, f, iMax, i2, iCsv);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    @Override // p000X.InterfaceC60140UAg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Bj0(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        int iCsv = interfaceC60176UCg.Csv(this.A00.BF2());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min(AnonymousClass001.A05(list) * iCsv, i);
        int size = list.size();
        float f = 0.0f;
        int iMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            InterfaceC60139UAf interfaceC60139UAfA0Z = AbstractC56225RyY.A0Z(list, i2);
            C58448TGh c58448TGhA00 = AbstractC57358Sly.A00(interfaceC60139UAfA0Z);
            if (c58448TGhA00 != null) {
                float f2 = c58448TGhA00.A00;
                if (f2 == 0.0f) {
                    int i3 = i - iMin;
                    if (i == Integer.MAX_VALUE) {
                        i3 = Integer.MAX_VALUE;
                    }
                    int iMin2 = Math.min(interfaceC60139UAfA0Z.Biw(Integer.MAX_VALUE), i3);
                    iMin += iMin2;
                    iMax = Math.max(iMax, interfaceC60139UAfA0Z.Biz(iMin2));
                } else if (f2 > 0.0f) {
                    f += f2;
                }
            }
        }
        int iA04 = f == 0.0f ? 0 : AbstractC56226RyZ.A04(f, i, iMin);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            InterfaceC60139UAf interfaceC60139UAfA0Z2 = AbstractC56225RyY.A0Z(list, i4);
            C58448TGh c58448TGhA002 = AbstractC57358Sly.A00(interfaceC60139UAfA0Z2);
            if (c58448TGhA002 != null) {
                float f3 = c58448TGhA002.A00;
                if (f3 > 0.0f) {
                    iMax = Math.max(iMax, interfaceC60139UAfA0Z2.Biz(iA04 != Integer.MAX_VALUE ? AbstractC36435HSq.A0A(iA04, f3) : Integer.MAX_VALUE));
                }
            }
        }
        return iMax;
    }

    @Override // p000X.InterfaceC60140UAg
    public InterfaceC60141UAh Bjs(UCG ucg, List list, long j) {
        return AbstractC57359Slz.A00(this, ucg, list, new TUX[list.size()], Constraints.A02(j), Constraints.A03(j), Constraints.A00(j), Constraints.A01(j), ucg.Csv(this.A00.BF2()), list.size());
    }

    @Override // p000X.InterfaceC60140UAg
    public int BkI(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        int iCsv = interfaceC60176UCg.Csv(this.A00.BF2());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            InterfaceC60139UAf interfaceC60139UAfA0Z = AbstractC56225RyY.A0Z(list, i3);
            C58448TGh c58448TGhA00 = AbstractC57358Sly.A00(interfaceC60139UAfA0Z);
            float f2 = c58448TGhA00 != null ? c58448TGhA00.A00 : 0.0f;
            int iBkH = interfaceC60139UAfA0Z.BkH(i);
            if (f2 == 0.0f) {
                i2 += iBkH;
            } else if (f2 > 0.0f) {
                f += f2;
                iMax = Math.max(iMax, AbstractC50863Ofy.A03(iBkH, f2));
            }
        }
        return AbstractC56226RyZ.A0N(list, f, iMax, i2, iCsv);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    @Override // p000X.InterfaceC60140UAg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int BkL(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        int iCsv = interfaceC60176UCg.Csv(this.A00.BF2());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min(AnonymousClass001.A05(list) * iCsv, i);
        int size = list.size();
        float f = 0.0f;
        int iMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            InterfaceC60139UAf interfaceC60139UAfA0Z = AbstractC56225RyY.A0Z(list, i2);
            C58448TGh c58448TGhA00 = AbstractC57358Sly.A00(interfaceC60139UAfA0Z);
            if (c58448TGhA00 != null) {
                float f2 = c58448TGhA00.A00;
                if (f2 == 0.0f) {
                    int i3 = i - iMin;
                    if (i == Integer.MAX_VALUE) {
                        i3 = Integer.MAX_VALUE;
                    }
                    int iMin2 = Math.min(interfaceC60139UAfA0Z.Biw(Integer.MAX_VALUE), i3);
                    iMin += iMin2;
                    iMax = Math.max(iMax, interfaceC60139UAfA0Z.BkK(iMin2));
                } else if (f2 > 0.0f) {
                    f += f2;
                }
            }
        }
        int iA04 = f == 0.0f ? 0 : AbstractC56226RyZ.A04(f, i, iMin);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            InterfaceC60139UAf interfaceC60139UAfA0Z2 = AbstractC56225RyY.A0Z(list, i4);
            C58448TGh c58448TGhA002 = AbstractC57358Sly.A00(interfaceC60139UAfA0Z2);
            if (c58448TGhA002 != null) {
                float f3 = c58448TGhA002.A00;
                if (f3 > 0.0f) {
                    iMax = Math.max(iMax, interfaceC60139UAfA0Z2.BkK(iA04 != Integer.MAX_VALUE ? AbstractC36435HSq.A0A(iA04, f3) : Integer.MAX_VALUE));
                }
            }
        }
        return iMax;
    }

    @Override // p000X.UAe
    public InterfaceC60141UAh ChH(UCG ucg, int[] iArr, TUX[] tuxArr, int i, int i2) {
        return UCG.A00(ucg, new C36155HGt(i2, 0, this, ucg, iArr, tuxArr), i2, i);
    }

    @Override // p000X.UAe
    public void Chj(UCG ucg, int[] iArr, int[] iArr2, int i) {
        this.A00.A9V(ucg, iArr, iArr2, i);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58702TbE) {
                C58702TbE c58702TbE = (C58702TbE) obj;
                if (!C24750yX.areEqual(this.A00, c58702TbE.A00) || !C24750yX.areEqual(this.A01, c58702TbE.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ColumnMeasurePolicy(verticalArrangement=");
        sbA0k.append(this.A00);
        sbA0k.append(", horizontalAlignment=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
