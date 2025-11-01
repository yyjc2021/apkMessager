package p000X;

import androidx.compose.p002ui.unit.Constraints;
import java.util.List;

/* renamed from: X.TbF, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58703TbF implements InterfaceC60140UAg, UAe {
    public U92 A00;
    public U64 A01;

    @Override // p000X.UAe
    public long AJn(int i, int i2, int i3, boolean z) {
        return !z ? TVn.A05(i, i2, 0, i3) : THp.A01(i, i2, 0, i3);
    }

    @Override // p000X.UAe
    public int AMJ(TUX tux) {
        return tux.A00;
    }

    @Override // p000X.UAe
    public int Bi0(TUX tux) {
        return tux.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    @Override // p000X.InterfaceC60140UAg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Bix(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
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
                    int iMin2 = Math.min(interfaceC60139UAfA0Z.Biz(Integer.MAX_VALUE), i3);
                    iMin += iMin2;
                    iMax = Math.max(iMax, interfaceC60139UAfA0Z.Biw(iMin2));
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
                    iMax = Math.max(iMax, interfaceC60139UAfA0Z2.Biw(iA04 != Integer.MAX_VALUE ? AbstractC36435HSq.A0A(iA04, f3) : Integer.MAX_VALUE));
                }
            }
        }
        return iMax;
    }

    @Override // p000X.InterfaceC60140UAg
    public int Bj0(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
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
            int iBiz = interfaceC60139UAfA0Z.Biz(i);
            if (f2 == 0.0f) {
                i2 += iBiz;
            } else if (f2 > 0.0f) {
                f += f2;
                iMax = Math.max(iMax, AbstractC50863Ofy.A03(iBiz, f2));
            }
        }
        return AbstractC56226RyZ.A0N(list, f, iMax, i2, iCsv);
    }

    @Override // p000X.InterfaceC60140UAg
    public InterfaceC60141UAh Bjs(UCG ucg, List list, long j) {
        return AbstractC57359Slz.A00(this, ucg, list, new TUX[list.size()], Constraints.A03(j), Constraints.A02(j), Constraints.A01(j), Constraints.A00(j), ucg.Csv(this.A00.BF2()), list.size());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    @Override // p000X.InterfaceC60140UAg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int BkI(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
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
                    int iMin2 = Math.min(interfaceC60139UAfA0Z.Biz(Integer.MAX_VALUE), i3);
                    iMin += iMin2;
                    iMax = Math.max(iMax, interfaceC60139UAfA0Z.BkH(iMin2));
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
                    iMax = Math.max(iMax, interfaceC60139UAfA0Z2.BkH(iA04 != Integer.MAX_VALUE ? AbstractC36435HSq.A0A(iA04, f3) : Integer.MAX_VALUE));
                }
            }
        }
        return iMax;
    }

    @Override // p000X.InterfaceC60140UAg
    public int BkL(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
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
            int iBkK = interfaceC60139UAfA0Z.BkK(i);
            if (f2 == 0.0f) {
                i2 += iBkK;
            } else if (f2 > 0.0f) {
                f += f2;
                iMax = Math.max(iMax, AbstractC50863Ofy.A03(iBkK, f2));
            }
        }
        return AbstractC56226RyZ.A0N(list, f, iMax, i2, iCsv);
    }

    @Override // p000X.UAe
    public InterfaceC60141UAh ChH(UCG ucg, int[] iArr, TUX[] tuxArr, int i, int i2) {
        return UCG.A00(ucg, new C59826TyI(i2, 0, iArr, tuxArr, this), i, i2);
    }

    @Override // p000X.UAe
    public void Chj(UCG ucg, int[] iArr, int[] iArr2, int i) {
        this.A00.A9W(ucg, ucg.Avp(), iArr, iArr2, i);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58703TbF) {
                C58703TbF c58703TbF = (C58703TbF) obj;
                if (!C24750yX.areEqual(this.A00, c58703TbF.A00) || !C24750yX.areEqual(this.A01, c58703TbF.A01)) {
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
        sbA0k.append("RowMeasurePolicy(horizontalArrangement=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC36434HSp.A00(170));
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
