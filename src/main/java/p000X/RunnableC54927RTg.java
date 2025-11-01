package p000X;

import com.facebook.graphql.enums.EnumHelper;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.RTg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54927RTg implements Runnable {
    public static final String __redex_internal_original_name = "UnifiedSubscriptionManager$processSubscriptionForResponse$r$1";
    public final /* synthetic */ C52383PmL A00;
    public final /* synthetic */ C200529er A01;
    public final /* synthetic */ boolean[] A02;

    public RunnableC54927RTg(C52383PmL c52383PmL, C200529er c200529er, boolean[] zArr) {
        this.A02 = zArr;
        this.A01 = c200529er;
        this.A00 = c52383PmL;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WeakReference weakReference;
        C1735088j c1735088j;
        boolean[] zArr = this.A02;
        C200529er c200529er = this.A01;
        C52383PmL c52383PmL = this.A00;
        boolean z = false;
        if (c200529er.A03.get() != null && (weakReference = c200529er.A02) != null && (c1735088j = (C1735088j) weakReference.get()) != null) {
            List<C52647Pqu> list = c52383PmL.A00;
            boolean z2 = true;
            if (list == null || list.isEmpty()) {
                z = true;
            } else {
                for (C52647Pqu c52647Pqu : list) {
                    C52700Prs c52700Prs = c200529er.A01;
                    if (C24750yX.areEqual(c52700Prs.A07, c52647Pqu.A04) && C24750yX.areEqual(c52700Prs.A04, c52647Pqu.A02)) {
                        c52700Prs.A06 = c52647Pqu.A03;
                        c200529er.A00 = 0;
                        C1734988i c1734988i = c1735088j.A00;
                        C167327sI c167327sI = (C167327sI) c1734988i.A03.get();
                        if (c167327sI == null) {
                            c1734988i.A00 = null;
                            c1734988i.A01 = null;
                            z2 = false;
                        } else {
                            C52382PmK c52382PmK = c52647Pqu.A01;
                            if (c52382PmK != null) {
                                C6IC c6icA14 = c167327sI.A14();
                                String str = c52647Pqu.A04;
                                String str2 = c52647Pqu.A02;
                                QT8.A00(c52382PmK.A00, "c");
                                QT8.A00(c52382PmK.A00, "loc");
                                QT8.A00(c52382PmK.A00, "lcc");
                                QT8.A00(c52382PmK.A00, "lvc");
                                QT8.A00(c52382PmK.A00, "ljc");
                                String strA01 = QT8.A01(c52382PmK.A00, "bs", null);
                                C24750yX.A0H(str, 1, str2);
                                C9VG c9vg = new C9VG();
                                EnumHelper.A00(strA01, C6J2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                c1734988i.A02 = c9vg;
                                c1734988i.A02 = c9vg;
                                if (c6icA14 != null) {
                                    c6icA14.A0A(c9vg);
                                }
                            }
                            C52459Pnj c52459Pnj = c52647Pqu.A00;
                            if (c52459Pnj != null) {
                                String str3 = c52459Pnj.A01;
                                if (MDo.__redex_internal_original_name.equals(str3)) {
                                    c200529er.A00 = c52459Pnj.A00;
                                } else if (MDp.__redex_internal_original_name.equals(str3)) {
                                    c1734988i.A00 = null;
                                    c1734988i.A01 = null;
                                    c1734988i.A02 = null;
                                }
                            }
                        }
                        z = z2;
                    }
                }
                z = true;
            }
        }
        zArr[0] = z;
    }
}
