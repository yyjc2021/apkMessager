package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.4pi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102094pi {
    public InterfaceC161887hq A00;
    public Executor A03;
    public Executor A04;
    public boolean A05;
    public final Context A07;
    public final String A09;
    public final InterfaceC09800Mt A0E;
    public final List A0B = new ArrayList();
    public final List A0C = new ArrayList();
    public Integer A01 = C0RG.A00;
    public final C102104pj A08 = new C102104pj();
    public Set A02 = new LinkedHashSet();
    public final Set A0D = new LinkedHashSet();
    public final List A0A = new ArrayList();
    public boolean A06 = true;

    public C102094pi(Context context, Class cls, String str) {
        this.A0E = new C08O(cls);
        this.A07 = context;
        this.A09 = str;
    }

    public static final Executor A00(AbstractC63382tr abstractC63382tr) {
        AbstractC63392ts abstractC63392ts;
        Executor executorA00;
        if ((abstractC63382tr instanceof AbstractC63392ts) && (abstractC63392ts = (AbstractC63392ts) abstractC63382tr) != null && (executorA00 = abstractC63392ts.A00()) != null) {
            return executorA00;
        }
        ExecutorC102604qf executorC102604qf = new ExecutorC102604qf();
        executorC102604qf.A00 = abstractC63382tr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return executorC102604qf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0300, code lost:
    
        r8[r6] = true;
        r1 = r9.get(r6);
        p000X.C24750yX.A0G(r1, 1);
        r4.A09.put(r10, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01a0, code lost:
    
        r7[r11] = true;
        r6.put(r12, r13.get(r11));
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C79B A01() throws ClassNotFoundException {
        String name;
        String strA0b;
        InterfaceC09530Lf coroutineContext;
        AbstractC63382tr abstractC63382trA00;
        InterfaceC09530Lf interfaceC09530LfPlus;
        ActivityManager activityManager;
        Executor executor = this.A03;
        Executor executor2 = this.A04;
        if (executor == null) {
            if (executor2 == null) {
                executor2 = C0SC.A02;
                this.A04 = executor2;
            }
            this.A03 = executor2;
        } else if (executor2 == null) {
            this.A04 = executor;
        }
        Set set = this.A0D;
        Set set2 = this.A02;
        C24750yX.A0G(set, 0);
        C24750yX.A0G(set2, 1);
        if (!set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (set2.contains(Integer.valueOf(iIntValue))) {
                    throw AbstractC10760Rg.A03("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: ", iIntValue);
                }
            }
        }
        InterfaceC161887hq c158387bk = this.A00;
        if (c158387bk == null) {
            c158387bk = new C158387bk();
        }
        Context context = this.A07;
        String str = this.A09;
        C102104pj c102104pj = this.A08;
        List list = this.A0B;
        Integer num = this.A01;
        C24750yX.A0G(context, 0);
        if (num == C0RG.A00) {
            Object systemService = context.getSystemService("activity");
            num = (!(systemService instanceof ActivityManager) || (activityManager = (ActivityManager) systemService) == null || activityManager.isLowRamDevice()) ? C0RG.A01 : C0RG.A0C;
        }
        Executor executor3 = this.A03;
        if (executor3 == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        Executor executor4 = this.A04;
        if (executor4 == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        C102284q2 c102284q2 = new C102284q2(context, null, c102104pj, null, c158387bk, null, num, str, list, this.A0C, this.A0A, set2, null, executor3, executor4, null, this.A06, this.A05);
        Class clsA00 = AbstractC069308o.A00(this.A0E);
        Package r0 = clsA00.getPackage();
        if (r0 == null || (name = r0.getName()) == null) {
            name = "";
        }
        String canonicalName = clsA00.getCanonicalName();
        if (canonicalName == null) {
            C24750yX.A0F(canonicalName);
        }
        int length = name.length();
        if (length != 0) {
            canonicalName = canonicalName.substring(length + 1);
            C24750yX.A0C(canonicalName);
        }
        C24750yX.A0G(canonicalName, 0);
        String strReplace = canonicalName.replace('.', '_');
        C24750yX.A0C(strReplace);
        String strA0Z = AbstractC10760Rg.A0Z(strReplace, "_Impl");
        if (length == 0) {
            strA0b = strA0Z;
        } else {
            try {
                strA0b = AbstractC10760Rg.A0b(name, strA0Z, '.');
            } catch (ClassNotFoundException e) {
                throw C18N.A0r(AbstractC10760Rg.A12("Cannot find implementation for ", clsA00.getCanonicalName(), ". ", strA0Z, " does not exist. Is Room annotation processor correctly configured?"), e);
            } catch (IllegalAccessException e2) {
                throw C18N.A0r(AbstractC10760Rg.A0Z("Cannot access the constructor ", clsA00.getCanonicalName()), e2);
            } catch (InstantiationException e3) {
                throw C18N.A0r(AbstractC10760Rg.A0Z("Failed to create an instance of ", clsA00.getCanonicalName()), e3);
            }
        }
        Class<?> cls = Class.forName(strA0b, true, clsA00.getClassLoader());
        if (cls == null) {
            C24750yX.A0K(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.util.KClassUtil.findAndInstantiateDatabaseImpl>");
            throw C0RU.createAndThrow();
        }
        C79B c79b = (C79B) cls.getDeclaredConstructor(null).newInstance(null);
        c79b.A06 = true;
        try {
            C79C c79c = (C79C) c79b.A04();
            if (c79c != null) {
                c79b.A01 = new C4q7(c102284q2, c79c);
                c79b.A00 = c79b.A02();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(hashSet, 10));
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    Class cls2 = (Class) it2.next();
                    C24750yX.A0G(cls2, 0);
                    arrayList.add(AbstractC93734aB.A1G(cls2));
                }
                Set<InterfaceC09800Mt> setA0x = AbstractC12100Xa.A0x(arrayList);
                int size = setA0x.size();
                boolean[] zArr = new boolean[size];
                loop2: for (InterfaceC09800Mt interfaceC09800Mt : setA0x) {
                    List list2 = c102284q2.A08;
                    int iA05 = AnonymousClass001.A05(list2);
                    if (iA05 >= 0) {
                        while (true) {
                            int i = iA05 - 1;
                            if (interfaceC09800Mt.BYW(list2.get(iA05))) {
                                break;
                            }
                            if (i < 0) {
                                break loop2;
                            }
                            iA05 = i;
                        }
                    }
                    throw C18O.A0S("A required auto migration spec (", AbstractC069208n.A00(((C08O) interfaceC09800Mt).A00), ") is missing in the database configuration.");
                }
                int size2 = c102284q2.A08.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i2 = size2 - 1;
                        if (size2 >= size || !zArr[size2]) {
                            break;
                        }
                        if (i2 < 0) {
                            break;
                        }
                        size2 = i2;
                    }
                    throw AnonymousClass001.A0L("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(C03S.A00(linkedHashMap.size()));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    linkedHashMap2.put(AbstractC069308o.A00((InterfaceC09800Mt) entry.getKey()), entry.getValue());
                }
                Iterator it3 = c79b.A07().iterator();
                while (it3.hasNext()) {
                    C79D c79d = (C79D) it3.next();
                    C102104pj c102104pj2 = c102284q2.A02;
                    int i3 = c79d.A01;
                    int i4 = c79d.A00;
                    Map map = c102104pj2.A00;
                    Integer numValueOf = Integer.valueOf(i3);
                    if (map.containsKey(numValueOf)) {
                        Map mapA0E = (Map) map.get(numValueOf);
                        if (mapA0E == null) {
                            mapA0E = C05A.A0E();
                        }
                        if (!mapA0E.containsKey(Integer.valueOf(i4))) {
                        }
                    }
                    c102104pj2.A00(c79d);
                }
                Set<Map.Entry> setEntrySet = c79b.A08().entrySet();
                int iA00 = C03S.A00(AnonymousClass177.A1Q(setEntrySet, 10));
                if (iA00 < 16) {
                    iA00 = 16;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA00);
                for (Map.Entry entry2 : setEntrySet) {
                    Class cls3 = (Class) entry2.getKey();
                    List<Class> list3 = (List) entry2.getValue();
                    C24750yX.A0G(cls3, 0);
                    C08O c08o = new C08O(cls3);
                    ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(list3, 10));
                    for (Class cls4 : list3) {
                        C24750yX.A0G(cls4, 0);
                        arrayList2.add(AbstractC93734aB.A1G(cls4));
                    }
                    linkedHashMap3.put(c08o, arrayList2);
                }
                boolean[] zArr2 = new boolean[linkedHashMap3.size()];
                loop9: for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
                    InterfaceC09800Mt interfaceC09800Mt2 = (InterfaceC09800Mt) entry3.getKey();
                    for (InterfaceC09800Mt interfaceC09800Mt3 : (List) entry3.getValue()) {
                        List list4 = c102284q2.A0A;
                        int iA052 = AnonymousClass001.A05(list4);
                        if (iA052 >= 0) {
                            while (true) {
                                int i5 = iA052 - 1;
                                if (interfaceC09800Mt3.BYW(list4.get(iA052))) {
                                    break;
                                }
                                if (i5 < 0) {
                                    break loop9;
                                }
                                iA052 = i5;
                            }
                        }
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A12("A required type converter (", AbstractC069208n.A00(((C08O) interfaceC09800Mt3).A00), ") for ", AbstractC069208n.A00(((C08O) interfaceC09800Mt2).A00), " is missing in the database configuration."));
                    }
                }
                List list5 = c102284q2.A0A;
                int size3 = list5.size() - 1;
                if (size3 >= 0) {
                    while (true) {
                        int i6 = size3 - 1;
                        if (!zArr2[size3]) {
                            Object obj = list5.get(size3);
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Unexpected type converter ");
                            sbA0k.append(obj);
                            throw AnonymousClass001.A0M(". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.", sbA0k);
                        }
                        if (i6 < 0) {
                            break;
                        }
                        size3 = i6;
                    }
                }
                InterfaceC09530Lf interfaceC09530Lf = c102284q2.A0F;
                String str2 = "internalQueryExecutor";
                if (interfaceC09530Lf == null) {
                    c79b.A02 = c102284q2.A0D;
                    c79b.A03 = new ExecutorC102584qd(c102284q2.A0E);
                    Executor executor5 = c79b.A02;
                    if (executor5 != null) {
                        C43081up c43081upA02 = AbstractC42831uN.A02(C0AQ.A02(AbstractC102594qe.A00(executor5), new C42451tj(null)));
                        c79b.A05 = c43081upA02;
                        coroutineContext = c43081upA02.A00;
                        Executor executor6 = c79b.A03;
                        if (executor6 == null) {
                            str2 = "internalTransactionExecutor";
                        } else {
                            abstractC63382trA00 = AbstractC102594qe.A00(executor6);
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                C0LZ c0lz = interfaceC09530Lf.get(C17K.A00);
                C24750yX.A0K(c0lz, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
                AbstractC63382tr abstractC63382tr = (AbstractC63382tr) c0lz;
                Executor executorA00 = A00(abstractC63382tr);
                c79b.A02 = executorA00;
                c79b.A03 = new ExecutorC102584qd(executorA00);
                c79b.A05 = AbstractC42831uN.A02(interfaceC09530Lf.plus(new C42451tj((InterfaceC880948m) interfaceC09530Lf.get(InterfaceC880948m.A00))));
                boolean zA0F = c79b.A0F();
                C4D0 c4d0 = c79b.A05;
                if (zA0F) {
                    if (c4d0 != null) {
                        coroutineContext = c4d0.getCoroutineContext();
                        abstractC63382trA00 = abstractC63382tr.limitedParallelism(1, null);
                    }
                } else if (c4d0 != null) {
                    interfaceC09530LfPlus = c4d0.getCoroutineContext();
                    c79b.A04 = interfaceC09530LfPlus;
                    str2 = "connectionManager";
                    if (c79b.A01 != null) {
                        Intent intent = c102284q2.A01;
                        if (intent != null) {
                            String str3 = c102284q2.A07;
                            if (str3 == null) {
                                throw AnonymousClass001.A0L("Required value was null.");
                            }
                            c79b.A03().A01(c102284q2.A00, intent, str3);
                        }
                        return c79b;
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0O("coroutineScope");
                throw C0RU.createAndThrow();
                interfaceC09530LfPlus = coroutineContext.plus(abstractC63382trA00);
                c79b.A04 = interfaceC09530LfPlus;
                str2 = "connectionManager";
                if (c79b.A01 != null) {
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            }
        } catch (C25040zi unused) {
        }
        new C4q7(c102284q2, new S1O(c79b, 2));
        throw C0RU.createAndThrow();
    }

    public void A02(C79D... c79dArr) {
        C24750yX.A0G(c79dArr, 0);
        int length = c79dArr.length;
        for (C79D c79d : c79dArr) {
            Set set = this.A0D;
            set.add(Integer.valueOf(c79d.A01));
            set.add(Integer.valueOf(c79d.A00));
        }
        C102104pj c102104pj = this.A08;
        C79D[] c79dArr2 = (C79D[]) Arrays.copyOf(c79dArr, length);
        C24750yX.A0G(c79dArr2, 0);
        for (C79D c79d2 : c79dArr2) {
            c102104pj.A00(c79d2);
        }
    }
}
