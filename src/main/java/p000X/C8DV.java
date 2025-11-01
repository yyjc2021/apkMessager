package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.8DV */
/* loaded from: classes5.dex */
public final class C8DV {
    public C174378Ce A00 = new C174378Ce(1, 1);
    public Integer A01;
    public final C8DW A02;
    public final /* synthetic */ C8DR A03;

    public C8DV(C8DR c8dr) {
        this.A03 = c8dr;
        this.A01 = c8dr.A0H.A01.BXU(77) ? C0RG.A00 : C0RG.A0N;
        this.A02 = new C8DW(this);
    }

    public static InterfaceC22252AiY A00(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) list.get(i);
            if (A02(interfaceC22252AiY)) {
                return interfaceC22252AiY;
            }
        }
        return null;
    }

    private boolean A01() {
        C174348Cb c174348Cb = this.A03.A0H;
        return c174348Cb.A01.BXU(79) && !c174348Cb.A02;
    }

    public static boolean A02(InterfaceC22252AiY interfaceC22252AiY) {
        return (A03(interfaceC22252AiY) ? interfaceC22252AiY.getHeight() : interfaceC22252AiY.getWidth()) > 1 && (A03(interfaceC22252AiY) ? interfaceC22252AiY.getWidth() : interfaceC22252AiY.getHeight()) > 1;
    }

    public static boolean A03(InterfaceC22252AiY interfaceC22252AiY) {
        if (!(interfaceC22252AiY instanceof InterfaceC22299AjM)) {
            return false;
        }
        int iBBr = ((InterfaceC22299AjM) interfaceC22252AiY).BBr();
        return (iBBr & 4) == 4 || (iBBr & 16) == 16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:204:0x0160, code lost:
    
        if (r5 <= 1) goto L217;
     */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C174378Ce A04(EnumC52169Pdz enumC52169Pdz, int i, int i2) {
        int i3;
        float f;
        C174378Ce c174378Ce;
        C205219oR c205219oR;
        C8DR c8dr = this.A03;
        if (c8dr.A0B) {
            C174348Cb c174348Cb = c8dr.A0H;
            InterfaceC22331Ajs interfaceC22331Ajs = c174348Cb.A01;
            AnonymousClass066.A04(interfaceC22331Ajs.BXU(77));
            Integer num = C0RG.A00;
            this.A01 = num;
            c8dr.A0B = false;
            if (i == 0 || i2 == 0) {
                i3 = 1;
                if (A01() && this.A01 == num && i == i && i3 == i2) {
                    this.A01 = C0RG.A01;
                }
                if (interfaceC22331Ajs.BXU(78)) {
                    if (!A01() && this.A01 == num && i == i && i3 == i2) {
                        this.A01 = C0RG.A01;
                    }
                    C174378Ce c174378Ce2 = this.A00;
                    int i4 = c174378Ce2.A01;
                    int i5 = c174378Ce2.A00;
                    if (i4 > 1) {
                        if (i5 > 1) {
                            if (i > 1) {
                            }
                        }
                    }
                }
                f = c8dr.A00;
                if (f > 0.0f) {
                    i = (int) (i * f);
                    i3 = (int) (i3 * f);
                }
                c174378Ce = this.A00;
                if (c174378Ce != null || Math.abs(c174378Ce.A01 - i) >= 16 || Math.abs(c174378Ce.A00 - i3) >= 16) {
                    c174378Ce = new C174378Ce(i, i3);
                }
                this.A00 = c174378Ce;
                return c174378Ce;
            }
            ArrayList arrayList = c8dr.A0c;
            if (A00(arrayList) != null) {
                EnumC52169Pdz enumC52169Pdz2 = EnumC52169Pdz.A02;
                i = enumC52169Pdz != enumC52169Pdz2 ? 0 : 1;
                InterfaceC22252AiY interfaceC22252AiYA00 = A00(arrayList);
                AnonymousClass066.A00(interfaceC22252AiYA00);
                int size = arrayList.size();
                boolean z = false;
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        z = true;
                        break;
                    }
                    InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) arrayList.get(i6);
                    if (A02(interfaceC22252AiY)) {
                        int width = interfaceC22252AiYA00.getWidth();
                        float height = interfaceC22252AiYA00.getHeight();
                        float f2 = width;
                        if (A03(interfaceC22252AiYA00)) {
                            height = f2;
                            f2 = height;
                        }
                        float f3 = height / f2;
                        int width2 = interfaceC22252AiY.getWidth();
                        int height2 = interfaceC22252AiY.getHeight();
                        float f4 = height2;
                        float f5 = width2;
                        if (A03(interfaceC22252AiY)) {
                            f4 = width2;
                            f5 = height2;
                        }
                        if ((f3 > f4 / f5 ? f3 / r5 : r5 / f3) - 1.0f >= 0.009999999776482582d || (interfaceC22252AiY.AtI() != null && interfaceC22252AiY.AtI() != enumC52169Pdz2)) {
                            break;
                        }
                    }
                    i6++;
                }
                if (c174348Cb.A02) {
                    if (i != 0 && !z) {
                        c205219oR = c8dr.A0I.A02;
                        if (c205219oR != null) {
                        }
                        if (A01()) {
                        }
                    }
                    i = i;
                    i3 = i2;
                } else {
                    if (i == 0) {
                        i = i;
                    } else {
                        if (z) {
                            InterfaceC22252AiY interfaceC22252AiYA002 = A00(arrayList);
                            AnonymousClass066.A00(interfaceC22252AiYA002);
                            int size2 = arrayList.size();
                            for (int i7 = 0; i7 < size2; i7++) {
                                InterfaceC22252AiY interfaceC22252AiY2 = (InterfaceC22252AiY) arrayList.get(i7);
                                if ((A03(interfaceC22252AiY2) ? interfaceC22252AiY2.getHeight() : interfaceC22252AiY2.getWidth()) > (A03(interfaceC22252AiYA002) ? interfaceC22252AiYA002.getHeight() : interfaceC22252AiYA002.getWidth())) {
                                    interfaceC22252AiYA002 = interfaceC22252AiY2;
                                }
                            }
                            float f6 = i2;
                            float f7 = i;
                            float f8 = f6 / f7;
                            int width3 = interfaceC22252AiYA002.getWidth();
                            float height3 = interfaceC22252AiYA002.getHeight();
                            float f9 = width3;
                            if (A03(interfaceC22252AiYA002)) {
                                height3 = f9;
                                f9 = height3;
                            }
                            float f10 = height3 / f9;
                            if (f8 < f10) {
                                i = (int) (f6 / f10);
                            } else {
                                i3 = (int) (f7 * f10);
                                i = i;
                            }
                        }
                        c205219oR = c8dr.A0I.A02;
                        if (c205219oR != null) {
                            c205219oR.A00++;
                        }
                        if (A01()) {
                            this.A01 = C0RG.A0C;
                        }
                        i = i;
                    }
                    i3 = i2;
                }
            }
            if (A01()) {
                this.A01 = C0RG.A01;
            }
            if (interfaceC22331Ajs.BXU(78)) {
            }
            f = c8dr.A00;
            if (f > 0.0f) {
            }
            c174378Ce = this.A00;
            if (c174378Ce != null) {
                c174378Ce = new C174378Ce(i, i3);
            }
            this.A00 = c174378Ce;
            return c174378Ce;
        }
        return this.A00;
    }
}
