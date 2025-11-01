package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: X.HdC */
/* loaded from: classes8.dex */
public final class C36782HdC implements InterfaceC44383Kvl {
    public final C36781HdB A00;
    public final C36780HdA A01;
    public final WeakReference A02;

    public C36782HdC(C36780HdA c36780HdA, C36781HdB c36781HdB, WeakReference weakReference) {
        this.A02 = weakReference;
        this.A00 = c36781HdB;
        this.A01 = c36780HdA;
    }

    @Override // p000X.InterfaceC44383Kvl
    public void ASW(C36509HWk c36509HWk, HUH huh) {
        C118825ig c118825ig = (C118825ig) this.A02.get();
        if (c118825ig != null) {
            C36780HdA c36780HdA = this.A01;
            Set<HTZ> set = (Set) c36780HdA.A01.A01.get(c36780HdA.A00);
            if (set != null) {
                for (HTZ htz : set) {
                    C24750yX.A0G(htz, 0);
                    String string = htz.getString(38);
                    String strA01 = string != null ? string : "";
                    List list = htz.A0A;
                    if (htz.getBoolean(51, true) && list != null && !list.isEmpty()) {
                        String strA00 = AbstractC36694Hbh.A00(C0RG.A01, list);
                        C24750yX.A0C(strA00);
                        strA01 = AbstractC36694Hbh.A01(strA01, strA00);
                        C24750yX.A0F(strA01);
                    }
                    C36781HdB c36781HdB = this.A00;
                    C24750yX.A0G(strA01, 0);
                    FbSharedPreferences fbSharedPreferences = c36781HdB.A00;
                    C28051Cd c28051Cd = AbstractC28041Cc.A04;
                    C4JC c4jcA06 = c28051Cd.A06("bloks/impression-time-tracker/");
                    C24750yX.A0C(c4jcA06);
                    C4JC c4jcA062 = c4jcA06.A06(strA01);
                    C24750yX.A0C(c4jcA062);
                    boolean z = fbSharedPreferences.AxM((C28051Cd) c4jcA062, -2147483648L) != -2147483648L;
                    C4JC c4jcA063 = c28051Cd.A06("bloks/impression-time-tracker/");
                    C24750yX.A0C(c4jcA063);
                    C4JC c4jcA064 = c4jcA063.A06(strA01);
                    C24750yX.A0C(c4jcA064);
                    C36847HeI c36847HeI = new C36847HeI(c36509HWk, huh, Long.valueOf(fbSharedPreferences.AxM((C28051Cd) c4jcA064, -2147483648L)), z);
                    InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(35);
                    if (huh.A03(c36509HWk) == C0RG.A00 && interfaceC44543KyPAnO != null) {
                        C48c c48cEdit = fbSharedPreferences.edit();
                        C4JC c4jcA065 = c28051Cd.A06("bloks/impression-time-tracker/");
                        C24750yX.A0C(c4jcA065);
                        C4JC c4jcA066 = c4jcA065.A06(strA01);
                        C24750yX.A0C(c4jcA066);
                        c48cEdit.CkB((C28051Cd) c4jcA066, System.currentTimeMillis());
                        c48cEdit.commit();
                        C4JC c4jcA067 = c28051Cd.A06("bloks/impression-time-tracker/");
                        C24750yX.A0C(c4jcA067);
                        Set<C28051Cd> setAvC = fbSharedPreferences.AvC((C28051Cd) c4jcA067);
                        if (setAvC.size() > 200) {
                            int iMin = Math.min(setAvC.size() - 150, 500);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            C48c c48cEdit2 = fbSharedPreferences.edit();
                            int i = 0;
                            for (C28051Cd c28051Cd2 : setAvC) {
                                Object objBMb = fbSharedPreferences.BMb(c28051Cd2);
                                C24750yX.A0K(objBMb, AbstractC44809L6o.A00(0));
                                Number number = (Number) objBMb;
                                if (C24750yX.A01(number.longValue(), jCurrentTimeMillis) > 0) {
                                    c48cEdit2.Co4(c28051Cd2);
                                    i++;
                                } else {
                                    arrayListA0t.add(number);
                                }
                            }
                            if (iMin > i) {
                                Collections.sort(arrayListA0t);
                                Object obj = arrayListA0t.get((iMin - i) - 1);
                                C24750yX.A0C(obj);
                                long jA07 = AnonymousClass001.A07(obj);
                                for (C28051Cd c28051Cd3 : setAvC) {
                                    Object objBMb2 = fbSharedPreferences.BMb(c28051Cd3);
                                    C24750yX.A0K(objBMb2, AbstractC44809L6o.A00(0));
                                    if (C24750yX.A01(AnonymousClass001.A07(objBMb2), jA07) <= 0) {
                                        c48cEdit2.Co4(c28051Cd3);
                                    }
                                }
                            }
                            c48cEdit2.commit();
                        }
                        C36443HSz c36443HSz = new C36443HSz();
                        c36443HSz.A04(c36847HeI, 0);
                        c36443HSz.A04(c118825ig, 1);
                        AbstractC36766Hcw.A01(htz, c118825ig, new C44871L9k(c36443HSz.A00), interfaceC44543KyPAnO);
                    }
                    InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(36);
                    if (interfaceC44543KyPAnO2 != null && huh.A03(c36509HWk) == C0RG.A0C) {
                        C36443HSz c36443HSz2 = new C36443HSz();
                        c36443HSz2.A04(c36847HeI, 0);
                        c36443HSz2.A04(c118825ig, 1);
                        AbstractC36766Hcw.A01(htz, c118825ig, new C44871L9k(c36443HSz2.A00), interfaceC44543KyPAnO2);
                    }
                    InterfaceC44543KyP interfaceC44543KyPAnO3 = htz.AnO(40);
                    if (interfaceC44543KyPAnO3 != null && huh.A03(c36509HWk) == C0RG.A01) {
                        C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(c36847HeI);
                        c36443HSzA0k.A03(c118825ig);
                        AbstractC36766Hcw.A03(htz, c118825ig, c36443HSzA0k, interfaceC44543KyPAnO3);
                    }
                }
            }
        }
    }
}
