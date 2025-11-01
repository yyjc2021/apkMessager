package p000X;

import android.os.Parcelable;
import android.util.SparseArray;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.0fk */
/* loaded from: classes.dex */
public abstract class AbstractC15690fk {
    public static final C09990Nr A07 = C09990Nr.A00("LifecycleCodeCallbacksHolder");
    public static final Object A08 = "N/A";
    public final C15720fn A01;
    public final C15790fu A02;
    public final String A04;
    public final C15620fd A05;
    public final C17140ji A06;
    public final Object A03 = AnonymousClass001.A0S();
    public final SparseArray A00 = new SparseArray();

    public abstract Parcelable A00(Object obj);

    public abstract boolean A02(int i);

    public abstract boolean A04(AbstractC15740fp abstractC15740fp, Object obj);

    public final void A01(Object obj, int i, Object obj2) {
        InterfaceC15800fy interfaceC15800fy;
        Object obj3 = obj;
        if (obj == null) {
            obj3 = "";
        }
        C09990Nr c09990Nr = A07;
        String str = this.A04;
        Integer numValueOf = Integer.valueOf(i);
        synchronized (this.A03) {
            interfaceC15800fy = (InterfaceC15800fy) this.A00.get(i, null);
        }
        if (interfaceC15800fy != null) {
            C17820l4 c17820l4 = C17830l5.A04;
            C17830l5 c17830l5 = (C17830l5) (c17820l4.A03 != null ? C17820l4.A01(c17820l4, AbstractC15740fp.class, null, 0, 0) : C17820l4.A02(c17820l4, AbstractC15740fp.class));
            AbstractC15500fO abstractC15500fOAf0 = interfaceC15800fy.Af0();
            try {
                Parcelable parcelableA00 = interfaceC15800fy.Bl3() ? A00(obj2) : null;
                InterfaceC15540fS[] interfaceC15540fSArrAdP = interfaceC15800fy.AdP(parcelableA00, abstractC15500fOAf0, c17830l5);
                if (interfaceC15540fSArrAdP != null && (interfaceC15540fSArrAdP.length) != 0 && c17830l5.A03) {
                    AbstractC15740fp abstractC15740fp = (AbstractC15740fp) c17830l5.A00;
                    if (abstractC15740fp == null) {
                        c09990Nr.A08("Can't call hooks for %s %s with code %d since we failed to get the parsed result. Has Client Transaction: %s \n\t Lifecycle Code: %s  \n\t State: %s", str, obj3, numValueOf, parcelableA00 != null ? "Y" : "N", abstractC15500fOAf0, interfaceC15800fy.Aw6());
                    } else {
                        AbstractC17840l7.A01(A04(abstractC15740fp, obj2), 1);
                        for (InterfaceC15540fS interfaceC15540fS : interfaceC15540fSArrAdP) {
                            try {
                                interfaceC15540fS.BsX(abstractC15740fp);
                            } catch (Error | RuntimeException e) {
                                e.getMessage();
                            }
                        }
                    }
                }
            } finally {
                c17830l5.A02(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A03(AbstractC15510fP abstractC15510fP, InterfaceC15540fS interfaceC15540fS, EnumC15550fT enumC15550fT) throws ClassNotFoundException {
        int length;
        Integer numValueOf;
        boolean z;
        InterfaceC15800fy interfaceC15800fy;
        C15810fz c15810fz;
        Class clsA02;
        String str = abstractC15510fP.A03;
        C09990Nr c09990Nr = A07;
        String str2 = this.A04;
        C17140ji c17140ji = this.A06;
        C15620fd c15620fdA00 = this.A05;
        AnonymousClass066.A00(c17140ji);
        AbstractC15500fO[] abstractC15500fOArr = abstractC15510fP.A01;
        if (abstractC15500fOArr == null) {
            C09990Nr c09990Nr2 = AbstractC15510fP.A05;
            AbstractC15500fO[] abstractC15500fOArr2 = abstractC15510fP.A04;
            int length2 = abstractC15500fOArr2.length;
            if (c15620fdA00 == null) {
                AnonymousClass066.A00(c17140ji);
                c15620fdA00 = C15620fd.A00(c17140ji);
            }
            AnonymousClass066.A00(c15620fdA00);
            if (length2 <= 0) {
                abstractC15500fOArr = (AbstractC15500fO[]) AbstractC17610ki.A00(abstractC15510fP.A02, 0);
            } else {
                Arrays.toString(abstractC15500fOArr2);
                ArrayList arrayListA0u = AnonymousClass001.A0u(length2);
                int i = 0;
                do {
                    AbstractC15500fO abstractC15500fO = abstractC15500fOArr2[i];
                    if (!abstractC15500fO.A02 && (clsA02 = abstractC15500fO.A02(c15620fdA00, c17140ji)) != null) {
                        String str3 = abstractC15500fO.A06;
                        String str4 = abstractC15500fO.A05;
                        if (str4 == null || c17140ji.A0L(str4) != null) {
                            try {
                                Field fieldA03 = abstractC15500fO.A03(c17140ji, clsA02, str3);
                                if (fieldA03 != null) {
                                    Class<?> declaringClass = fieldA03.getDeclaringClass();
                                    try {
                                        Integer num = (Integer) fieldA03.get(null);
                                        if (num != null) {
                                            int iIntValue = num.intValue();
                                            int i2 = abstractC15500fO.A04;
                                            if (i2 == -19842 || iIntValue == i2) {
                                                abstractC15500fO.A00 = iIntValue;
                                                abstractC15500fO.A03 = iIntValue != -19842;
                                            } else {
                                                AbstractC15500fO.A09.A08("For code %s, we found the field %s.%s has a value of %d which is different from the expected value %d.", abstractC15500fO.A07, declaringClass.getName(), fieldA03.getName(), num, Integer.valueOf(i2));
                                                abstractC15500fO.A01 = iIntValue;
                                            }
                                        }
                                    } catch (Exception e) {
                                        AbstractC15500fO.A09.A0C(e, "Could not get %s code key value for %s.%s.", abstractC15500fO.A07, declaringClass.getName(), fieldA03.getName());
                                    }
                                }
                            } finally {
                                abstractC15500fO.A02 = true;
                            }
                        }
                    }
                    if (!abstractC15500fO.A04()) {
                        AbstractC17840l7.A00(str);
                    } else if (abstractC15500fO.A01() == -19842) {
                        c09990Nr2.A08("Potential %s Code %s is not viable. We got an unknown lifecycle code to use. \n\t %s Code: %s \n\t State: %s", str, abstractC15510fP.A00.friendlyName, AbstractC17840l7.A00(str), abstractC15500fO, abstractC15510fP.A00);
                    } else {
                        AbstractC17840l7.A00(str);
                        AbstractC17840l7.A00(str);
                        arrayListA0u.add(abstractC15500fO);
                    }
                    i++;
                } while (i < length2);
                Class cls = abstractC15510fP.A02;
                AnonymousClass066.A00(cls);
                int size = arrayListA0u.size();
                abstractC15500fOArr = (AbstractC15500fO[]) (size == 0 ? AbstractC17610ki.A00(cls, 0) : arrayListA0u.toArray(AbstractC17610ki.A00(cls, size)));
                if (abstractC15500fOArr.length == 0) {
                    EnumC15550fT enumC15550fT2 = abstractC15510fP.A00;
                    c09990Nr2.A07("Could not find a place to add a hook for %s %s codes. \n\t State: %s", enumC15550fT2.friendlyName, str, enumC15550fT2);
                } else {
                    AbstractC17840l7.A00(str);
                    Arrays.toString(abstractC15500fOArr);
                }
            }
            AnonymousClass066.A00(abstractC15500fOArr);
            abstractC15510fP.A01 = abstractC15500fOArr;
        }
        if (abstractC15500fOArr == null || (length = abstractC15500fOArr.length) == 0) {
            c09990Nr.A08("Adding hook failed for state %s because we found no usable %s codes. \n\t State: %s", enumC15550fT.friendlyName, str2, enumC15550fT);
            return false;
        }
        int i3 = 0;
        int i4 = 0;
        do {
            AbstractC15500fO abstractC15500fO2 = abstractC15500fOArr[i3];
            AnonymousClass066.A05(abstractC15500fO2.A04());
            int iA01 = abstractC15500fO2.A01();
            AnonymousClass066.A05(iA01 != -19842);
            numValueOf = Integer.valueOf(length);
            Integer numValueOf2 = Integer.valueOf(iA01);
            AbstractC17840l7.A00(str);
            boolean zA02 = false;
            if (iA01 == -19842) {
                c09990Nr.A07("Could not add hook for state %s since the given %s code could not be found. \n\t %s Code: %s \n\t State: %s", enumC15550fT.friendlyName, str2, AbstractC17840l7.A00(str), abstractC15500fO2, enumC15550fT);
            } else {
                synchronized (this.A03) {
                    SparseArray sparseArray = this.A00;
                    InterfaceC15800fy interfaceC15800fy2 = (InterfaceC15800fy) sparseArray.get(iA01, null);
                    if (interfaceC15800fy2 == null) {
                        if (abstractC15500fO2.A08) {
                            C15720fn c15720fn = this.A01;
                            if (c15720fn != null) {
                                C15820g0 c15820g0 = new C15820g0();
                                c15820g0.A01 = enumC15550fT;
                                c15820g0.A00 = abstractC15500fO2;
                                c15820g0.A02 = c15720fn;
                                int length3 = EnumC15550fT.A00;
                                if (length3 < 0) {
                                    length3 = EnumC15550fT.values().length - 1;
                                    EnumC15550fT.A00 = length3;
                                }
                                c15820g0.A03 = new HashMap(length3);
                                c15810fz = c15820g0;
                            } else {
                                c09990Nr.A08("Cannot construct hook holder since it requires client transaction (platform supported: %s Have ClientTransaction deps: %s). \n\t %s code: %s \n\tState: %s", "Y", "N", str2, abstractC15500fO2, enumC15550fT);
                            }
                        } else {
                            C15790fu c15790fu = this.A02;
                            C15810fz c15810fz2 = new C15810fz();
                            c15810fz2.A01 = enumC15550fT;
                            c15810fz2.A00 = abstractC15500fO2;
                            c15810fz2.A02 = c15790fu;
                            c15810fz2.A03 = AnonymousClass001.A0u(2);
                            c15810fz = c15810fz2;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        sparseArray.put(iA01, c15810fz);
                        z = true;
                        interfaceC15800fy = c15810fz;
                    } else {
                        z = false;
                        interfaceC15800fy = interfaceC15800fy2;
                    }
                    interfaceC15800fy.A6n(interfaceC15540fS, enumC15550fT);
                    if (z) {
                        zA02 = A02(iA01);
                        AbstractC17840l7.A01(zA02, 1);
                        AbstractC17840l7.A00(str);
                    } else {
                        zA02 = true;
                        c09990Nr.A09("Adding hook %s for state %s with the given %s code value %d (%d / %d). \n\t %s Code: %s \n\t State: %s", new Object[]{!zA02 ? "succeeded" : "failed", enumC15550fT.friendlyName, str2, numValueOf2, Integer.valueOf(i3 + 1), numValueOf, AbstractC17840l7.A00(str), abstractC15500fO2, enumC15550fT}, i);
                        if (zA02) {
                            i4++;
                        }
                        i3++;
                    }
                }
            }
            int i5 = zA02 ? 3 : 5;
            c09990Nr.A09("Adding hook %s for state %s with the given %s code value %d (%d / %d). \n\t %s Code: %s \n\t State: %s", new Object[]{!zA02 ? "succeeded" : "failed", enumC15550fT.friendlyName, str2, numValueOf2, Integer.valueOf(i3 + 1), numValueOf, AbstractC17840l7.A00(str), abstractC15500fO2, enumC15550fT}, i5);
            if (zA02) {
            }
            i3++;
        } while (i3 < length);
        boolean z2 = false;
        int i6 = 6;
        if (i4 > 0) {
            z2 = true;
            i6 = 3;
        }
        c09990Nr.A09("%s hooked %s for %s with %d of %d attempted hooks. \n\t %s Codes: %s \n\t State: %s", new Object[]{AbstractC17840l7.A01(z2, 2), enumC15550fT.friendlyName, str2, Integer.valueOf(i4), numValueOf, AbstractC17840l7.A00(str), Arrays.toString(abstractC15500fOArr), enumC15550fT}, i6);
        return z2;
    }

    public AbstractC15690fk(C15620fd c15620fd, C15720fn c15720fn, C15790fu c15790fu, C17140ji c17140ji, String str) {
        this.A04 = str;
        this.A06 = c17140ji;
        this.A05 = c15620fd;
        this.A01 = c15720fn;
        this.A02 = c15790fu;
    }
}
