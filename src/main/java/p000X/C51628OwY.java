package p000X;

import java.util.Iterator;

/* renamed from: X.OwY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51628OwY extends OGP {
    public static final String __redex_internal_original_name = "GestureDetector$1";
    public final /* synthetic */ C52731PsP A00;

    public C51628OwY(C52731PsP c52731PsP) {
        this.A00 = c52731PsP;
    }

    @Override // p000X.OGP, java.lang.Runnable
    public void run() {
        C52731PsP c52731PsP = this.A00;
        InterfaceC55526Rjr interfaceC55526Rjr = c52731PsP.A0O;
        float f = c52731PsP.A0A;
        float f2 = c52731PsP.A0B;
        AbstractC51389OsH abstractC51389OsH = (AbstractC51389OsH) interfaceC55526Rjr;
        AbstractC51389OsH.A07(abstractC51389OsH);
        AbstractC53782Qb4 abstractC53782Qb4 = abstractC51389OsH.A0V;
        if (abstractC53782Qb4 != null && abstractC53782Qb4.A06()) {
            R1V r1v = abstractC51389OsH.A0T;
            AbstractC53782Qb4 abstractC53782Qb42 = abstractC51389OsH.A0V;
            AbstractC53782Qb4 abstractC53782Qb43 = r1v.A0D;
            if (abstractC53782Qb43 != null && abstractC53782Qb43 != abstractC53782Qb42 && (abstractC53782Qb43 instanceof C51616OwM)) {
                C51616OwM c51616OwM = (C51616OwM) abstractC53782Qb43;
                if (c51616OwM.A0Q && ((AbstractC53782Qb4) c51616OwM).A03 != 1) {
                    ((AbstractC53782Qb4) c51616OwM).A03 = 1;
                    c51616OwM.A09();
                }
                c51616OwM.A0Q = false;
            }
            r1v.A0D = abstractC53782Qb42;
            return;
        }
        abstractC51389OsH.A0a.Cv4("gesture_single_tap");
        R1V r1v2 = abstractC51389OsH.A0T;
        AbstractC53782Qb4 abstractC53782Qb44 = r1v2.A0D;
        if (abstractC53782Qb44 != null && (abstractC53782Qb44 instanceof C51616OwM)) {
            C51616OwM c51616OwM2 = (C51616OwM) abstractC53782Qb44;
            if (c51616OwM2.A0Q && ((AbstractC53782Qb4) c51616OwM2).A03 != 1) {
                ((AbstractC53782Qb4) c51616OwM2).A03 = 1;
                c51616OwM2.A09();
            }
            c51616OwM2.A0Q = false;
        }
        r1v2.A0D = null;
        R1V r1v3 = abstractC51389OsH.A0T;
        C53369QEe c53369QEe = r1v3.A0Q;
        if (c53369QEe != null) {
            r1v3.A0F.A04(f, f2);
            Iterator it = c53369QEe.A00.A03.iterator();
            while (it.hasNext()) {
                ((InterfaceC55672RmZ) it.next()).CDi();
            }
        }
    }
}
