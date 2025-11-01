package androidx.room;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C05A;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0GJ;
import p000X.C0MC;
import p000X.C0RU;
import p000X.C0WC;
import p000X.C102304q5;
import p000X.C102374qG;
import p000X.C103284sF;
import p000X.C18170lm;
import p000X.C186448q1;
import p000X.C186458q2;
import p000X.C186478q6;
import p000X.C24750yX;
import p000X.C4D0;
import p000X.C50875OgC;
import p000X.C79B;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC161867ho;
import p000X.L7W;

/* loaded from: classes4.dex */
public final class TriggerBasedInvalidationTracker {
    public static final String[] A0B = {"INSERT", "UPDATE", "DELETE"};
    public final C102374qG A01;
    public final ObservedTableVersions A02;
    public final C79B A03;
    public final Map A04;
    public final boolean A05;
    public final Map A06;
    public final Function1 A09;
    public final String[] A0A;
    public final AtomicBoolean A08 = new AtomicBoolean(false);
    public Function0 A00 = new C50875OgC(0);
    public final Map A07 = new LinkedHashMap();

    public TriggerBasedInvalidationTracker(C79B c79b, Map map, Map map2, Function1 function1, String[] strArr, boolean z) {
        this.A03 = c79b;
        this.A06 = map;
        this.A04 = map2;
        this.A05 = z;
        this.A09 = function1;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            C24750yX.A0C(lowerCase);
            this.A07.put(lowerCase, Integer.valueOf(i));
            String str2 = (String) this.A06.get(strArr[i]);
            if (str2 != null) {
                lowerCase = AbstractC93734aB.A1B(locale, str2);
            }
            strArr2[i] = lowerCase;
        }
        this.A0A = strArr2;
        Iterator it = this.A06.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            String strA0i = AnonymousClass001.A0i(entryA13);
            Locale locale2 = Locale.ROOT;
            String strA1B = AbstractC93734aB.A1B(locale2, strA0i);
            if (this.A07.containsKey(strA1B)) {
                String strA1B2 = AbstractC93734aB.A1B(locale2, AnonymousClass001.A0j(entryA13));
                Map map3 = this.A07;
                map3.put(strA1B2, C05A.A02(strA1B, map3));
            }
        }
        this.A01 = new C102374qG(this.A0A.length);
        this.A02 = new ObservedTableVersions(this.A0A.length);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(InterfaceC161867ho interfaceC161867ho, TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, InterfaceC09350Kg interfaceC09350Kg) {
        C186448q1 c186448q1;
        if (C186448q1.A00(0, interfaceC09350Kg)) {
            c186448q1 = (C186448q1) interfaceC09350Kg;
            int i = c186448q1.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186448q1.A00 = i - Integer.MIN_VALUE;
            } else {
                c186448q1 = new C186448q1(triggerBasedInvalidationTracker, interfaceC09350Kg, 0);
            }
        }
        Object objDK4 = c186448q1.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c186448q1.A00;
        if (i2 == 0) {
            if (objDK4 instanceof C0AK) {
                C0AX.A01(objDK4);
            }
            L7W l7w = new L7W(1);
            c186448q1.A01 = interfaceC161867ho;
            c186448q1.A00 = 1;
            objDK4 = interfaceC161867ho.DK4("SELECT * FROM room_table_modification_log WHERE invalidated = 1", c186448q1, l7w);
            if (objDK4 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                Object obj = c186448q1.A01;
                C0AX.A01(objDK4);
                return obj;
            }
            interfaceC161867ho = (InterfaceC161867ho) c186448q1.A01;
            C0AX.A01(objDK4);
        }
        Set set = (Set) objDK4;
        if (set.isEmpty()) {
            return set;
        }
        c186448q1.A01 = set;
        c186448q1.A00 = 2;
        return A03(interfaceC161867ho, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", c186448q1) == c0ay ? c0ay : set;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00d0 -> B:12:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object A01(p000X.InterfaceC161867ho r12, androidx.room.TriggerBasedInvalidationTracker r13, p000X.InterfaceC09350Kg r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker.A01(X.7ho, androidx.room.TriggerBasedInvalidationTracker, X.0Kg, int):java.lang.Object");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0069 -> B:13:0x0035). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object A02(p000X.InterfaceC161867ho r10, androidx.room.TriggerBasedInvalidationTracker r11, p000X.InterfaceC09350Kg r12, int r13) {
        /*
            r3 = 0
            boolean r0 = r12 instanceof p000X.C28988Dke
            if (r0 == 0) goto L6c
            r5 = r12
            X.Dke r5 = (p000X.C28988Dke) r5
            int r0 = r5.f1412$t
            if (r0 != r3) goto L6c
            int r2 = r5.A02
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6c
            int r2 = r2 - r1
            r5.A02 = r2
        L17:
            java.lang.Object r1 = r5.A06
            X.0AY r6 = p000X.C0AY.A02
            int r0 = r5.A02
            r4 = 1
            if (r0 == 0) goto L3c
            if (r0 != r4) goto L72
            int r9 = r5.A01
            int r3 = r5.A00
            java.lang.Object r8 = r5.A05
            java.lang.String[] r8 = (java.lang.String[]) r8
            java.lang.Object r7 = r5.A04
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r10 = r5.A03
            X.7ho r10 = (p000X.InterfaceC161867ho) r10
            p000X.C0AX.A01(r1)
        L35:
            int r3 = r3 + 1
            if (r3 < r9) goto L46
            X.0Es r6 = p000X.C0Es.A00
            return r6
        L3c:
            p000X.C0AX.A01(r1)
            java.lang.String[] r0 = r11.A0A
            r7 = r0[r13]
            java.lang.String[] r8 = androidx.room.TriggerBasedInvalidationTracker.A0B
            r9 = 3
        L46:
            r2 = r8[r3]
            java.lang.String r1 = "room_table_modification_trigger_"
            r0 = 95
            java.lang.String r2 = p000X.AbstractC10760Rg.A0n(r1, r7, r2, r0)
            java.lang.String r1 = "DROP TRIGGER IF EXISTS `"
            r0 = 96
            java.lang.String r0 = p000X.AbstractC10760Rg.A0a(r1, r2, r0)
            r5.A03 = r10
            r5.A04 = r7
            r5.A05 = r8
            r5.A00 = r3
            r5.A01 = r9
            r5.A02 = r4
            java.lang.Object r0 = A03(r10, r0, r5)
            if (r0 != r6) goto L35
            return r6
        L6c:
            X.Dke r5 = new X.Dke
            r5.<init>(r11, r12, r3)
            goto L17
        L72:
            java.lang.IllegalStateException r0 = p000X.AnonymousClass001.A0N()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker.A02(X.7ho, androidx.room.TriggerBasedInvalidationTracker, X.0Kg, int):java.lang.Object");
    }

    public static final Object A03(InterfaceC161867ho interfaceC161867ho, String str, InterfaceC09350Kg interfaceC09350Kg) {
        Object objDK4 = interfaceC161867ho.DK4(str, interfaceC09350Kg, new L7W(0));
        return objDK4 != C0AY.A02 ? C0Es.A00 : objDK4;
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00cc: INVOKE (r8 I:X.4q5) VIRTUAL call: X.4q5.A00():void A[MD:():void (m)], block:B:57:0x00cc */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, InterfaceC09350Kg interfaceC09350Kg) {
        C186458q2 c186458q2;
        C102304q5 c102304q5A00;
        C102304q5 c102304q5;
        boolean z;
        Object value;
        int[] iArr;
        if (C186458q2.A00(1, interfaceC09350Kg)) {
            c186458q2 = (C186458q2) interfaceC09350Kg;
            int i = c186458q2.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186458q2.A00 = i - Integer.MIN_VALUE;
            } else {
                c186458q2 = new C186458q2(triggerBasedInvalidationTracker, interfaceC09350Kg, 1);
            }
        }
        Object objA06 = c186458q2.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c186458q2.A00;
        try {
            if (i2 == 0) {
                if (objA06 instanceof C0AK) {
                    C0AX.A01(objA06);
                }
                C79B c79b = triggerBasedInvalidationTracker.A03;
                c102304q5 = c79b.A07;
                synchronized (c102304q5) {
                    if (c102304q5.A00.get()) {
                        z = false;
                    } else {
                        c102304q5.A01.incrementAndGet();
                        z = true;
                    }
                }
                if (!z) {
                    return C18170lm.A00;
                }
                if (!triggerBasedInvalidationTracker.A08.compareAndSet(true, false) || !((Boolean) triggerBasedInvalidationTracker.A00.invoke()).booleanValue()) {
                    C18170lm c18170lm = C18170lm.A00;
                    c102304q5.A00();
                    return c18170lm;
                }
                C186478q6 c186478q6 = new C186478q6(triggerBasedInvalidationTracker, null, 0);
                c186458q2.A01 = triggerBasedInvalidationTracker;
                c186458q2.A02 = c102304q5;
                c186458q2.A00 = 1;
                objA06 = c79b.A06(c186458q2, c186478q6, false);
                if (objA06 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                c102304q5 = (C102304q5) c186458q2.A02;
                triggerBasedInvalidationTracker = (TriggerBasedInvalidationTracker) c186458q2.A01;
                C0AX.A01(objA06);
            }
            Set set = (Set) objA06;
            if (!set.isEmpty()) {
                ObservedTableVersions observedTableVersions = triggerBasedInvalidationTracker.A02;
                if (!set.isEmpty()) {
                    C0WC c0wc = observedTableVersions.A00;
                    do {
                        value = c0wc.getValue();
                        int[] iArr2 = (int[]) value;
                        int length = iArr2.length;
                        iArr = new int[length];
                        for (int i3 = 0; i3 < length; i3++) {
                            boolean zContains = set.contains(Integer.valueOf(i3));
                            int i4 = iArr2[i3];
                            if (zContains) {
                                i4++;
                            }
                            iArr[i3] = i4;
                        }
                    } while (!c0wc.AH4(value, iArr));
                }
                triggerBasedInvalidationTracker.A09.invoke(set);
            }
            c102304q5.A00();
            return set;
        } catch (Throwable th) {
            c102304q5A00.A00();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(InterfaceC09350Kg interfaceC09350Kg) {
        C186448q1 c186448q1;
        C102304q5 c102304q5;
        boolean z;
        if (C186448q1.A00(1, interfaceC09350Kg)) {
            c186448q1 = (C186448q1) interfaceC09350Kg;
            int i = c186448q1.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186448q1.A00 = i - Integer.MIN_VALUE;
            } else {
                c186448q1 = new C186448q1(this, interfaceC09350Kg, 1);
            }
        }
        Object obj = c186448q1.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c186448q1.A00;
        try {
            if (i2 == 0) {
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
                C79B c79b = this.A03;
                c102304q5 = c79b.A07;
                synchronized (c102304q5) {
                    if (c102304q5.A00.get()) {
                        z = false;
                    } else {
                        c102304q5.A01.incrementAndGet();
                        z = true;
                    }
                }
                if (z) {
                    C186478q6 c186478q6 = new C186478q6(this, null, 2);
                    c186448q1.A01 = c102304q5;
                    c186448q1.A00 = 1;
                    if (c79b.A06(c186448q1, c186478q6, false) == c0ay) {
                        return c0ay;
                    }
                }
                return C0Es.A00;
            }
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c102304q5 = (C102304q5) c186448q1.A01;
            C0AX.A01(obj);
            return C0Es.A00;
        } finally {
            c102304q5.A00();
        }
    }

    public final C03R A06(String[] strArr) {
        C0GJ c0gj = new C0GJ();
        for (String str : strArr) {
            Map map = this.A04;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            C24750yX.A0C(lowerCase);
            Collection collection = (Collection) map.get(lowerCase);
            if (collection != null) {
                c0gj.addAll(collection);
            } else {
                c0gj.add(str);
            }
        }
        String[] strArr2 = (String[]) C0MC.A04(c0gj).toArray(new String[0]);
        int length = strArr2.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            String str2 = strArr2[i];
            Map map2 = this.A07;
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            C24750yX.A0C(lowerCase2);
            Number number = (Number) map2.get(lowerCase2);
            if (number == null) {
                throw AbstractC10760Rg.A04("There is no table with name ", str2);
            }
            iArr[i] = number.intValue();
        }
        return new C03R(strArr2, iArr);
    }

    public final void A07(Function0 function0, Function0 function02) {
        C24750yX.A0G(function0, 0);
        C24750yX.A0G(function02, 1);
        if (this.A08.compareAndSet(false, true)) {
            function0.invoke();
            C4D0 c4d0 = this.A03.A05;
            if (c4d0 == null) {
                C24750yX.A0O("coroutineScope");
                throw C0RU.createAndThrow();
            }
            AbstractC42681u7.A02(null, new C103284sF(), new C186478q6(this, function02, null, 1), c4d0, 2);
        }
    }
}
