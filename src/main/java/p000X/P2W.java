package p000X;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P2W extends P38 implements InterfaceC56130RwV {
    public InterfaceC56056Rv4 A00;
    public HashMap A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final InterfaceC55806Rq0 A06;
    public final InterfaceC55821RqH A07;
    public final InterfaceC55872RrR A08;
    public final boolean A09;
    public final InterfaceC21883Ac2 A0A;
    public final C200009cx A0B;
    public volatile InterfaceC56148Rwn A0C;
    public volatile InterfaceC56033Ruf A0D;

    public P2W(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        R5V r5v = new R5V(this);
        this.A0A = r5v;
        this.A08 = new RAV(this);
        this.A07 = new RAS(this);
        this.A06 = new R87(this);
        C200009cx c200009cx = new C200009cx();
        c200009cx.A01 = r5v;
        c200009cx.A00 = AbstractC204439n2.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c200009cx;
        this.A09 = AbstractC22358AkJ.A1a((Boolean) ((P38) this).A00.Afr(QBb.A00));
    }

    public static RAT A00(P2W p2w) {
        P2N p2n = (P2N) ((InterfaceC56148Rwn) p2w.A0D(InterfaceC56148Rwn.A01));
        P2N.A00(p2n);
        QRD qrd = p2n.A04;
        if (qrd == null) {
            C24750yX.A0O("arEngineHelper");
            throw C0RU.createAndThrow();
        }
        P30 p30 = qrd.A02;
        if (p30 != null) {
            return p30.A0J;
        }
        throw AnonymousClass001.A0P("AREngineHelper glProcessorGraph is not initialized");
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r9v0 X.P2W) */
    public static synchronized void A01(P2W p2w, Boolean bool, Boolean bool2) {
        boolean z;
        C205199oP c205199oP;
        WeakReference weakReferenceA1C;
        synchronized (p2w) {
            InterfaceC56033Ruf interfaceC56033Ruf = p2w.A0D;
            if (interfaceC56033Ruf != null && p2w.A05) {
                boolean z2 = p2w.A04;
                boolean z3 = p2w.A03;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : z2;
                p2w.A04 = zBooleanValue;
                boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : z3;
                p2w.A03 = zBooleanValue2;
                if (zBooleanValue != z2 || zBooleanValue2 != z3) {
                    HashMap map = p2w.A01;
                    HashMap mapA0w = map != null ? (HashMap) map.clone() : AnonymousClass001.A0w();
                    if (p2w.A03) {
                        C24750yX.A0G(mapA0w, 0);
                        Boolean boolA0K = AnonymousClass001.A0K();
                        mapA0w.put(AbstractC165597oP.A00(515), boolA0K);
                        mapA0w.put(AbstractC165597oP.A00(513), boolA0K);
                        mapA0w.put(AbstractC165597oP.A00(514), boolA0K);
                        mapA0w.put(AbstractC165597oP.A00(516), boolA0K);
                    }
                    if (p2w.A04 || p2w.A03) {
                        InterfaceC56103Rvt.A02(((P38) p2w).A00, InterfaceC56158Rwx.A00).BfJ("camera_arcore_enabled", "BasicArCoreComponent", null, AbstractC165607oQ.A06(p2w));
                    }
                    C53735QZy c53735QZy = new C53735QZy();
                    C53393QFe c53393QFe = AbstractC53883Qhv.A0M;
                    if (!p2w.A04) {
                        z = false;
                        if (p2w.A03) {
                        }
                        c53735QZy.A02(c53393QFe, Boolean.valueOf(z));
                        C53393QFe c53393QFe2 = AbstractC53883Qhv.A02;
                        C06D.A02(mapA0w);
                        c53735QZy.A02(c53393QFe2, mapA0w);
                        interfaceC56033Ruf.BkU(new C51795P3a(p2w, 11), c53735QZy.A01());
                        if (!p2w.A04 || p2w.A03) {
                            C200009cx c200009cx = p2w.A0B;
                            c205199oP = c200009cx.A00;
                            weakReferenceA1C = AbstractC93734aB.A1C(c200009cx);
                        } else {
                            c205199oP = p2w.A0B.A00;
                            WeakReference weakReference = c205199oP.A00;
                            if (weakReference != null) {
                                weakReference.clear();
                                weakReferenceA1C = null;
                            }
                        }
                        c205199oP.A00 = weakReferenceA1C;
                    }
                    z = true;
                    c53735QZy.A02(c53393QFe, Boolean.valueOf(z));
                    C53393QFe c53393QFe22 = AbstractC53883Qhv.A02;
                    C06D.A02(mapA0w);
                    c53735QZy.A02(c53393QFe22, mapA0w);
                    interfaceC56033Ruf.BkU(new C51795P3a(p2w, 11), c53735QZy.A01());
                    if (p2w.A04) {
                    }
                    C200009cx c200009cx2 = p2w.A0B;
                    c205199oP = c200009cx2.A00;
                    weakReferenceA1C = AbstractC93734aB.A1C(c200009cx2);
                    c205199oP.A00 = weakReferenceA1C;
                }
            }
        }
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        return InterfaceC56130RwV.A00;
    }
}
