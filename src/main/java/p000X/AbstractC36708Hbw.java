package p000X;

import com.facebook.orca.R;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.WeakHashMap;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Hbw */
/* loaded from: classes8.dex */
public abstract class AbstractC36708Hbw {
    public static final HashMap A03 = AnonymousClass001.A0w();
    public int A00;
    public final Set A02 = AnonymousClass001.A0x();
    public final LinkedList A01 = C18N.A11();

    private void A03() {
        int i = this.A00 - 1;
        this.A00 = i;
        if (i < 0) {
            C18960nH.A0E(this instanceof C36709Hbx ? "BloksUniversalTemplateContextStore" : "UniversalTemplateContextStore", "Ongoing mutations is less than zero");
        }
        if (this.A00 == 0) {
            Set set = this.A02;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((InterfaceC44486KxS) it.next()).ARZ();
            }
            set.clear();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0028, code lost:
    
        if (r0 != null) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JQL A01(C118825ig c118825ig, String str, String str2) {
        JQL jql;
        L02 l02A03;
        if (this instanceof C36709Hbx) {
            C36709Hbx c36709Hbx = (C36709Hbx) this;
            jql = null;
            if (str != null) {
                HTZ htz = HYL.A04(c118825ig).A06;
                WeakHashMap weakHashMap = c36709Hbx.A00;
                AbstractMap abstractMap = (AbstractMap) weakHashMap.get(htz);
                if (abstractMap != null) {
                    Reference reference = (Reference) abstractMap.get(str);
                    if (reference != null) {
                        l02A03 = (HTZ) reference.get();
                    }
                } else {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    weakHashMap.put(htz, mapA0w);
                    HTZ[] htzArr = new HTZ[1];
                    C36845HeF.A00(htz, new C42744KJr(c36709Hbx, new C36941Hfr(str), mapA0w, htzArr), 2);
                    l02A03 = htzArr[0];
                }
            }
            return jql;
        }
        jql = null;
        if (str != null) {
            l02A03 = AbstractC42032JuC.A03(c118825ig).A03(c118825ig, str);
            if (l02A03 == null) {
                C118825ig c118825ig2 = (C118825ig) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0f9b);
                if (c118825ig2 != null) {
                    return A01(c118825ig2, str, str2);
                }
                if (str2 == null) {
                    C36600HaB.A01(c118825ig);
                }
                LinkedList linkedList = this.A01;
                synchronized (linkedList) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        C118825ig c118825ig3 = (C118825ig) ((WeakReference) it.next()).get();
                        if (c118825ig3 == null) {
                            it.remove();
                        } else {
                            L02 l02A032 = AbstractC42032JuC.A03(c118825ig3).A03(c118825ig3, str);
                            if (l02A032 != null) {
                                return new JQL(l02A032, c118825ig3);
                            }
                        }
                    }
                    return null;
                }
            }
            return new JQL(l02A03, c118825ig);
        }
        return jql;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0013, code lost:
    
        if (r0 == null) goto L28;
     */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public L02 A02(C118825ig c118825ig, String str, String str2) {
        JQL jqlA01;
        if (this instanceof C36709Hbx) {
            if (str != null) {
                jqlA01 = A01(c118825ig, str, str2 != null ? AbstractC10760Rg.A0Z("UTS.templateForId.", str2) : null);
            }
            return null;
        }
        jqlA01 = A01(c118825ig, str, str2 != null ? AbstractC10760Rg.A0Z("UTS.templateForId.", str2) : null);
        if (jqlA01 == null) {
            return null;
        }
        return jqlA01.A00;
    }

    @Deprecated
    public void A04(C118825ig c118825ig, Object obj, String str, int i, int i2) {
        if (this instanceof C36709Hbx) {
            if (obj != null) {
                HYP hypA04 = HYL.A04(c118825ig);
                A07(hypA04, "nt_refs_set_attributes");
                C39373Inu c39373Inu = new C39373Inu();
                c39373Inu.A00 = i;
                c39373Inu.A01 = obj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                hypA04.A0E(new C36915HfP(i2), c39373Inu);
                return;
            }
            return;
        }
        C38916IcM c38916IcM = (C38916IcM) this;
        JQL jqlA00 = C38916IcM.A00(c38916IcM, c118825ig, AbstractC10760Rg.A0Z("UTS.setAttributesForClientId.", str), i2);
        if (jqlA00 != null) {
            C118825ig c118825ig2 = jqlA00.A01;
            AbstractC36436HSr.A1T(c118825ig2);
            if (obj != null) {
                obj.toString();
            }
            c38916IcM.A07(AbstractC42032JuC.A02(c118825ig2), "nt_refs_set_attributes");
            KK2 kk2A02 = AbstractC42032JuC.A02(c118825ig2);
            if (i2 == 0) {
                throw AnonymousClass001.A0q("Only implemented in LtRModelMutator.");
            }
            JWX jwx = kk2A02.A04;
            C42614KEj c42614KEj = new C42614KEj();
            c42614KEj.A03 = C0RG.A01;
            c42614KEj.A05 = "";
            c42614KEj.A01 = i2;
            c42614KEj.A02 = c118825ig2;
            c42614KEj.A00 = i;
            c42614KEj.A04 = obj;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            jwx.A00(c42614KEj);
        }
    }

    @Deprecated
    public void A05(C118825ig c118825ig, Object obj, String str, String str2, int i) {
        JQL jqlA01;
        if (this instanceof C36709Hbx) {
            if (obj == null || (jqlA01 = A01(c118825ig, str, str2)) == null) {
                return;
            }
            HYP hypA04 = HYL.A04(jqlA01.A01);
            A07(hypA04, "nt_action_set_attributes");
            C36941Hfr c36941Hfr = new C36941Hfr(str);
            C39373Inu c39373Inu = new C39373Inu();
            c39373Inu.A00 = i;
            c39373Inu.A01 = obj;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            hypA04.A0E(c36941Hfr, c39373Inu);
            return;
        }
        JQL jqlA012 = A01(c118825ig, str, str2);
        if (jqlA012 != null) {
            C118825ig c118825ig2 = jqlA012.A01;
            AbstractC36436HSr.A1T(c118825ig2);
            if (obj != null) {
                obj.toString();
            }
            A07(AbstractC42032JuC.A02(c118825ig2), "nt_action_set_attributes");
            KK2 kk2A02 = AbstractC42032JuC.A02(c118825ig2);
            if (str == null) {
                throw AnonymousClass001.A0q("Only implemented in LtRModelMutator.");
            }
            JWX jwx = kk2A02.A04;
            C42614KEj c42614KEj = new C42614KEj();
            c42614KEj.A03 = C0RG.A00;
            c42614KEj.A05 = str;
            c42614KEj.A01 = 0;
            c42614KEj.A02 = c118825ig2;
            c42614KEj.A00 = i;
            c42614KEj.A04 = obj;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            jwx.A00(c42614KEj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.Hbw] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.Hbw, X.Hbx] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.Hbw] */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.Hbw, X.IcM] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Deprecated
    public void A06(C118825ig c118825ig, Runnable runnable) {
        ?? r3;
        Runnable runnableC43067KWp;
        try {
            if (this instanceof C38916IcM) {
                r3 = (C38916IcM) this;
                if (Thread.currentThread() != C42033JuD.A00.getLooper().getThread()) {
                    runnableC43067KWp = new RunnableC43063KWl(r3, c118825ig, runnable);
                    C42033JuD.A07(runnableC43067KWp);
                    return;
                }
                try {
                    r3.A00++;
                    runnable.run();
                    r3 = r3;
                } catch (Exception e) {
                    C36600HaB.A00(c118825ig).BQM(e, AbstractC42032JuC.A08(c118825ig));
                    r3 = r3;
                }
            }
            r3 = (C36709Hbx) this;
            if (Thread.currentThread() != C42033JuD.A00.getLooper().getThread()) {
                runnableC43067KWp = new RunnableC43067KWp(r3, c118825ig, runnable);
                C42033JuD.A07(runnableC43067KWp);
                return;
            }
            try {
                r3.A00++;
                r3.A07(HYL.A04(c118825ig), "doUpdates");
                runnable.run();
                r3 = r3;
            } catch (Exception e2) {
                C36600HaB.A00(c118825ig).BQM(e2, AbstractC42032JuC.A08(c118825ig));
                r3 = r3;
            }
        } finally {
            r3.A03();
        }
    }

    public final void A07(InterfaceC44486KxS interfaceC44486KxS, String str) {
        if (this.A00 <= 0) {
            C18960nH.A0E(this instanceof C36709Hbx ? "BloksUniversalTemplateContextStore" : "UniversalTemplateContextStore", "Ongoing mutations is zero. Did you forget to call beginUpdates?");
        }
        if (this.A02.add(interfaceC44486KxS)) {
            interfaceC44486KxS.ABS(str);
        }
    }

    @Deprecated
    public boolean A08(JWE jwe, C118825ig c118825ig, String str, String str2) {
        JQL jqlA01;
        if (this instanceof C36709Hbx) {
            C36709Hbx c36709Hbx = (C36709Hbx) this;
            if (str == null || (jqlA01 = c36709Hbx.A01(c118825ig, str, str2)) == null) {
                return false;
            }
            C36845HeF.A00((HTZ) jqlA01.A00, new C42743KJq(jqlA01, c36709Hbx, jwe), 2);
        } else {
            C38916IcM c38916IcM = (C38916IcM) this;
            JQL jqlA012 = c38916IcM.A01(c118825ig, str, str2);
            if (jqlA012 == null) {
                return false;
            }
            AbstractC41936Js2.A03(new C42610KEe(c38916IcM, jqlA012, jwe), jqlA012.A00);
        }
        return true;
    }
}
