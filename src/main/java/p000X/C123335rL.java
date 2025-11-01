package p000X;

import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.5rL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C123335rL implements UAp {
    public final ArrayList A00 = new ArrayList();
    public final /* synthetic */ C28751Gc A01;

    public C123335rL(C28751Gc c28751Gc) {
        this.A01 = c28751Gc;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x005c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C123335rL c123335rL, AbstractC56261RzD abstractC56261RzD) throws Throwable {
        C123315rJ c123315rJ;
        String str;
        C28751Gc c28751Gc = c123335rL.A01;
        List list = (List) c28751Gc.A0A.remove(abstractC56261RzD);
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C123385rQ c123385rQ = (C123385rQ) list.get(i);
                C2GT c2gt = c123385rQ.A00;
                C123365rO c123365rO = (C123365rO) c28751Gc.A02.A02.get(c2gt);
                AnonymousClass488 anonymousClass488 = c123385rQ.A01;
                int i2 = c123365rO.A00;
                C123375rP c123375rP = (C123375rP) c123365rO.A07.get(anonymousClass488);
                if (i2 == 2) {
                    if (c123375rP == null) {
                        throw AnonymousClass001.A0T("Some animation bookkeeping is wrong: tried to remove an animation from the list of active animations, but it wasn't there.");
                    }
                    c123375rP.A00--;
                    if (c123365rO.A00 != 2) {
                        throw AnonymousClass001.A0T("This should only be checked for disappearing animations");
                    }
                    Iterator it = c123365rO.A07.values().iterator();
                    while (it.hasNext()) {
                        if (((C123375rP) it.next()).A00 > 0) {
                            break;
                        }
                    }
                    if (c123365rO.A02 != null) {
                        for (AnonymousClass488 anonymousClass4882 : c123365rO.A07.keySet()) {
                            C49892Hq c49892Hq = c123365rO.A02;
                            short s = c49892Hq.A00;
                            for (int i3 = 0; i3 < s; i3++) {
                                anonymousClass4882.Crq(c49892Hq.A01[c49892Hq.A01(i3)]);
                            }
                        }
                    }
                    if (c123365rO.A02 != null) {
                        C28751Gc.A05(c123365rO.A02, c28751Gc, true);
                    }
                    c123315rJ = c28751Gc.A06;
                    if (c123315rJ != null) {
                        C459520d c459520d = c123315rJ.A00;
                        C49892Hq c49892Hq2 = (C49892Hq) c459520d.A09.remove(c2gt);
                        if (c49892Hq2 != null) {
                            C459320b.A03(c49892Hq2, c123315rJ.A01);
                        } else {
                            if (!c459520d.A07.remove(c2gt) && (str = ((C459520d) c123315rJ.A01.A02).A06) != null) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Ending animation for id ");
                                sbA0k.append(c2gt);
                                Log.e(str, AnonymousClass001.A0e(" but it wasn't recorded as animating!", sbA0k));
                            }
                            C2HB c2hb = c459520d.A02;
                            if (c2hb != null) {
                                C24750yX.A0G(c2gt, 0);
                                C49892Hq c49892Hq3 = (C49892Hq) c2hb.A09.A0P.get(c2gt);
                                if (c49892Hq3 != null) {
                                    short s2 = c49892Hq3.A00;
                                    for (int i4 = 0; i4 < s2; i4++) {
                                        C459320b.A02(c459520d.A02, c123315rJ.A01, c459520d.A02.A00(((C2I1) c49892Hq3.A01[c49892Hq3.A01(i4)]).A01), false);
                                    }
                                }
                            }
                        }
                    }
                    C28751Gc.A07(c2gt, c28751Gc);
                    if (c123365rO.A01 != null) {
                        c123365rO.A01 = null;
                    }
                    if (c123365rO.A03 == null) {
                        c123365rO.A03 = null;
                    }
                } else {
                    if (c123375rP == null) {
                        throw AnonymousClass001.A0T("Some animation bookkeeping is wrong: tried to remove an animation from the list of active animations, but it wasn't there.");
                    }
                    int i5 = c123375rP.A00 - 1;
                    c123375rP.A00 = i5;
                    if (i5 <= 0) {
                        Map map = c123365rO.A07;
                        map.remove(anonymousClass488);
                        boolean zIsEmpty = map.isEmpty();
                        if (c123365rO.A02 != null) {
                            float fAVu = anonymousClass488.AVu((C2I1) c123365rO.A03.A02());
                            C49892Hq c49892Hq4 = c123365rO.A02;
                            short s3 = c49892Hq4.A00;
                            for (int i6 = 0; i6 < s3; i6++) {
                                anonymousClass488.Cvl(c49892Hq4.A01[c49892Hq4.A01(i6)], fAVu);
                            }
                        }
                        if (zIsEmpty) {
                            if (c123365rO.A02 != null) {
                            }
                            c123315rJ = c28751Gc.A06;
                            if (c123315rJ != null) {
                            }
                            C28751Gc.A07(c2gt, c28751Gc);
                            if (c123365rO.A01 != null) {
                            }
                            if (c123365rO.A03 == null) {
                            }
                        }
                    }
                }
            }
            C0AF c0af = c28751Gc.A01;
            String str2 = (String) AbstractC07690Bw.A00(c0af, abstractC56261RzD.hashCode());
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            c28751Gc.A07.ARI(str2, abstractC56261RzD.hashCode());
            c0af.A07(abstractC56261RzD.hashCode());
        }
    }

    private void A01(AbstractC56261RzD abstractC56261RzD) {
        ArrayList arrayList = this.A00;
        abstractC56261RzD.A0A(arrayList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C123395rR c123395rR = (C123395rR) arrayList.get(i);
            C123365rO c123365rO = (C123365rO) this.A01.A02.A02.get(c123395rR.A01.A00);
            if (c123365rO != null) {
                C123375rP c123375rP = (C123375rP) c123365rO.A07.get(c123395rR.A01.A01);
                c123375rP.A04 = Float.valueOf(c123395rR.A00);
                c123375rP.A02 = abstractC56261RzD;
            }
        }
        arrayList.clear();
    }

    @Override // p000X.UAp
    public void BtG(AbstractC56261RzD abstractC56261RzD) throws Throwable {
        A00(this, abstractC56261RzD);
    }

    @Override // p000X.UAp
    public void C5k(AbstractC56261RzD abstractC56261RzD) throws Throwable {
        C28751Gc c28751Gc = this.A01;
        List<C123385rQ> list = (List) c28751Gc.A0A.get(abstractC56261RzD);
        if (list != null && c28751Gc.A06 != null) {
            for (C123385rQ c123385rQ : list) {
                C4BK c4bk = (C4BK) abstractC56261RzD.A00;
                if (c4bk != null) {
                    AnonymousClass488 anonymousClass488 = c123385rQ.A01;
                    C155737Ou c155737Ou = new C155737Ou();
                    c155737Ou.A00 = anonymousClass488;
                    c4bk.ADH(c155737Ou);
                }
            }
        }
        A00(this, abstractC56261RzD);
    }

    @Override // p000X.UAp
    public void CRa(AbstractC56261RzD abstractC56261RzD) {
        A01(abstractC56261RzD);
    }

    @Override // p000X.UAp
    public void Cet(AbstractC56261RzD abstractC56261RzD) {
        A01(abstractC56261RzD);
        C28751Gc c28751Gc = this.A01;
        String str = (String) AbstractC07690Bw.A00(c28751Gc.A01, abstractC56261RzD.hashCode());
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c28751Gc.A07.ABH(str, abstractC56261RzD.hashCode());
    }

    @Override // p000X.UAp
    public boolean D8t(AbstractC56261RzD abstractC56261RzD) {
        C123375rP c123375rP;
        Float f;
        ArrayList arrayList = this.A00;
        abstractC56261RzD.A0A(arrayList);
        int size = arrayList.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            C123395rR c123395rR = (C123395rR) arrayList.get(i);
            C123365rO c123365rO = (C123365rO) this.A01.A02.A02.get(c123395rR.A01.A00);
            if (c123365rO == null || (c123375rP = (C123375rP) c123365rO.A07.get(c123395rR.A01.A01)) == null || (z && (f = c123375rP.A03) != null && f.floatValue() != c123395rR.A00)) {
                z = false;
            }
        }
        arrayList.clear();
        return z;
    }
}
