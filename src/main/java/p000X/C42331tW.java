package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1tW */
/* loaded from: classes2.dex */
public final class C42331tW {
    public final C273418w A00 = C273318u.A00(65552);
    public final Set A01;

    public C42331tW() {
        Set setA0A = AbstractC272018e.A0A(29);
        C24750yX.A0C(setA0A);
        this.A01 = setA0A;
    }

    public final void A00(Activity activity, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        for (C42341tX c42341tX : this.A01) {
            if (c42341tX.A01.A00.get() == C02P.A0D) {
                C1PD c1pd = (C1PD) C273418w.A0D(c42341tX.A00);
                synchronized (c1pd) {
                    Map map = c1pd.A0B;
                    if (C18P.A1X(activity, map)) {
                        C07260Aa.A00(c1pd.A09).remove((C32I) C18P.A0f(activity, map));
                        map.remove(C18O.A0Y(activity));
                    }
                    LinkedList linkedListA05 = c1pd.A05();
                    if (!C24750yX.areEqual(c1pd.A02, linkedListA05)) {
                        AbstractC62972t5 abstractC62972t5 = c1pd.A04;
                        ImmutableList immutableList = C1PD.A0C;
                        C24750yX.A0D(immutableList);
                        if (abstractC62972t5.A07(immutableList)) {
                            abstractC62972t5.A05(new C3HB(C0RG.A01, C1PD.A01(c1pd), c1pd.A05()), immutableList, C1E5.A01);
                            c1pd.A02 = linkedListA05;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0089 A[Catch: all -> 0x00bb, TryCatch #1 {, blocks: (B:65:0x003c, B:67:0x0042, B:69:0x0048, B:71:0x0050, B:73:0x0058, B:74:0x005b, B:84:0x007f, B:77:0x0060, B:79:0x0064, B:80:0x006b, B:86:0x0084, B:87:0x0085, B:89:0x0089, B:91:0x0095, B:93:0x00a2), top: B:103:0x003c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(Fragment fragment) {
        Activity activityA00;
        Map map;
        C32I c32iA00;
        for (C42341tX c42341tX : this.A01) {
            FbUserSession fbUserSession = C19p.A07;
            C24750yX.A0G(C1BN.A06((InterfaceC90234Iy) this.A00.A00.get()), 0);
            if (c42341tX.A01.A00.get() == C02P.A0D) {
                Object objA0D = C273418w.A0D(c42341tX.A00);
                C1PD c1pd = (C1PD) objA0D;
                synchronized (objA0D) {
                    Context context = fragment.getContext();
                    if (context != null && (activityA00 = C0A0.A00(context)) != 0) {
                        try {
                            map = c1pd.A0B;
                        } catch (IllegalStateException | NullPointerException unused) {
                        }
                        if (C18P.A1X(activityA00, map)) {
                            c32iA00 = (C32I) C18P.A0f(activityA00, map);
                            if (c32iA00 != null) {
                            }
                            if (fragment.mUserVisibleHint && c32iA00 != null) {
                                c32iA00.A03(fragment);
                            }
                            if (fragment.mUserVisibleHint) {
                                LinkedList linkedListA05 = c1pd.A05();
                                if (!C24750yX.areEqual(c1pd.A02, linkedListA05)) {
                                    AbstractC62972t5 abstractC62972t5 = c1pd.A04;
                                    ImmutableList immutableList = C1PD.A0C;
                                    C24750yX.A0D(immutableList);
                                    if (abstractC62972t5.A07(immutableList)) {
                                        abstractC62972t5.A05(new C3HB(C0RG.A00, C1PD.A01(c1pd), c1pd.A05()), immutableList, C1E5.A01);
                                        c1pd.A02 = linkedListA05;
                                    }
                                }
                            }
                        } else {
                            c32iA00 = C1PD.A00(activityA00, c1pd, activityA00 instanceof InterfaceC83863v3 ? ((InterfaceC83863v3) activityA00).AYw() : null);
                            c1pd.A09.addFirst(c32iA00);
                            C18N.A1M(c32iA00, map, c32iA00.A00);
                        }
                        C32I.A00(fragment, c32iA00);
                        if (fragment.mUserVisibleHint) {
                            c32iA00.A03(fragment);
                        }
                        if (fragment.mUserVisibleHint) {
                        }
                    }
                }
            }
        }
    }

    public final void A02(Fragment fragment) {
        Activity activityA00;
        C32I c32i;
        for (C42341tX c42341tX : this.A01) {
            FbUserSession fbUserSession = C19p.A07;
            C24750yX.A0G(C1BN.A06((InterfaceC90234Iy) this.A00.A00.get()), 0);
            if (c42341tX.A01.A00.get() == C02P.A0D) {
                C1PD c1pd = (C1PD) C273418w.A0D(c42341tX.A00);
                synchronized (c1pd) {
                    Context context = fragment.getContext();
                    if (context != null && (activityA00 = C0A0.A00(context)) != null) {
                        Map map = c1pd.A0B;
                        if (C18P.A1X(activityA00, map) && (c32i = (C32I) C18P.A0f(activityA00, map)) != null) {
                            C32I.A00(fragment, c32i);
                            c32i.A03(fragment);
                            C32H c32h = c32i.A05;
                            if (c32h != null) {
                                String str = c32h.A0I;
                                if (str != null && !str.equals(c1pd.A00) && !str.equals(c32i.A0C)) {
                                    C1PE c1pe = c1pd.A05;
                                    ImmutableList immutableList = C1PD.A0C;
                                    C24750yX.A0D(immutableList);
                                    if (c1pe.A07(immutableList)) {
                                        c1pe.A05(new C683739s(), immutableList, C1E5.A01);
                                    }
                                }
                                c1pd.A00 = str;
                            }
                        }
                        LinkedList linkedListA05 = c1pd.A05();
                        if (!C24750yX.areEqual(c1pd.A02, linkedListA05)) {
                            AbstractC62972t5 abstractC62972t5 = c1pd.A04;
                            ImmutableList immutableList2 = C1PD.A0C;
                            C24750yX.A0D(immutableList2);
                            if (abstractC62972t5.A07(immutableList2)) {
                                abstractC62972t5.A05(new C3HB(C0RG.A0C, C1PD.A01(c1pd), c1pd.A05()), immutableList2, C1E5.A01);
                                c1pd.A02 = linkedListA05;
                            }
                        }
                    }
                }
            }
        }
    }
}
