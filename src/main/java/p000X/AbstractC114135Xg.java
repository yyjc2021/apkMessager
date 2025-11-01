package p000X;

import android.net.Uri;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.5Xg */
/* loaded from: classes4.dex */
public abstract class AbstractC114135Xg {
    public static final String[] A00 = {"UNSET_OR_UNRECOGNIZED_ENUM_VALUE", "NORMAL", "DARK", "NONE"};
    public static final String[] A01 = {"UNSET_OR_UNRECOGNIZED_ENUM_VALUE", "COLOR_GRADIENT", "THEME", "THIRD_PARTY", "INTERACTIVE", "IGD_CHANNEL_CUSTOMIZED_THEME", "AI_AGENT", "AI_GENERATED_THEME", "AI_STUDIO_GENERATED_THEME", "AI_INTERACTIVE_THEME", "AI_INTERACTIVE_THEME_GENERATED", "MSGR_CUSTOM_THEME"};

    public static final Uri A00(C0C9 c0c9, Long l, String str, String str2) {
        String strA04 = l == null ? c0c9.A04(null, str, str2, false) : c0c9.A04(l, str, str2, false);
        Uri uriA04 = null;
        if (strA04 == null) {
            return null;
        }
        try {
            uriA04 = C0C4.A04(strA04);
            return uriA04;
        } catch (SecurityException | UnsupportedOperationException unused) {
            return uriA04;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01c8 A[Catch: NumberFormatException -> 0x01db, LOOP:1: B:225:0x01c2->B:227:0x01c8, LOOP_END, TryCatch #0 {NumberFormatException -> 0x01db, blocks: (B:216:0x019e, B:218:0x01aa, B:219:0x01ae, B:221:0x01b4, B:223:0x01ba, B:224:0x01be, B:225:0x01c2, B:227:0x01c8, B:228:0x01d8), top: B:324:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0390  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ThreadThemeInfo A01(C0C9 c0c9, C5O9 c5o9, int i) {
        ImmutableList immutableListM410of;
        List listA0t;
        Iterator it;
        C24750yX.A0G(c0c9, 1);
        ECS ecs = (ECS) c5o9;
        Uri uriA00 = A00(c0c9, ecs.mResultSet.getNullableLong(i, 15), ecs.mResultSet.getString(i, 13), ecs.mResultSet.getString(i, 14));
        Uri uriA002 = A00(c0c9, ecs.mResultSet.getNullableLong(i, 19), ecs.mResultSet.getString(i, 17), ecs.mResultSet.getString(i, 18));
        Uri uriA003 = A00(c0c9, ecs.mResultSet.getNullableLong(i, 80), ecs.mResultSet.getString(i, 78), ecs.mResultSet.getString(i, 79));
        Uri uriA004 = A00(c0c9, ecs.mResultSet.getNullableLong(i, 84), ecs.mResultSet.getString(i, 82), ecs.mResultSet.getString(i, 83));
        HashSet hashSet = new HashSet();
        ImmutableList.m410of();
        ImmutableList.m410of();
        ImmutableList.m410of();
        ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        String string = ecs.mResultSet.getString(i, 6);
        if (string != null) {
            int integer = ecs.mResultSet.getInteger(i, 8);
            String[] strArr = A00;
            String str = 4 <= integer ? strArr[0] : strArr[integer];
            if (str != null) {
                if (!hashSet.contains("appColorMode")) {
                    HashSet hashSet2 = new HashSet(hashSet);
                    hashSet = hashSet2;
                    hashSet2.add("appColorMode");
                }
                ImmutableList immutableListA02 = A02(ecs.mResultSet.getString(i, 16));
                String string2 = ecs.mResultSet.getString(i, 12);
                Integer nullableInteger = ecs.mResultSet.getNullableInteger(i, 10);
                int iIntValue = nullableInteger != null ? nullableInteger.intValue() : 0;
                int integer2 = ecs.mResultSet.getInteger(i, 4);
                Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(i, 40);
                int iIntValue2 = nullableInteger2 != null ? nullableInteger2.intValue() : 0;
                boolean z = ecs.mResultSet.getBoolean(i, 5);
                boolean z2 = ecs.mResultSet.getBoolean(i, 3);
                Integer nullableInteger3 = ecs.mResultSet.getNullableInteger(i, 32);
                int iIntValue3 = nullableInteger3 != null ? nullableInteger3.intValue() : 0;
                Integer nullableInteger4 = ecs.mResultSet.getNullableInteger(i, 47);
                int iIntValue4 = nullableInteger4 != null ? nullableInteger4.intValue() : 0;
                Integer nullableInteger5 = ecs.mResultSet.getNullableInteger(i, 9);
                int iIntValue5 = nullableInteger5 != null ? nullableInteger5.intValue() : 0;
                int integer3 = ecs.mResultSet.getInteger(i, 2);
                String[] strArr2 = A01;
                String str2 = 12 <= integer3 ? strArr2[0] : strArr2[integer3];
                if (str2 != null) {
                    if (!hashSet.contains("type")) {
                        HashSet hashSet3 = new HashSet(hashSet);
                        hashSet = hashSet3;
                        hashSet3.add("type");
                    }
                    Integer nullableInteger6 = ecs.mResultSet.getNullableInteger(i, 33);
                    int iIntValue6 = nullableInteger6 != null ? nullableInteger6.intValue() : 0;
                    String string3 = ecs.mResultSet.getString(i, 20);
                    String string4 = ecs.mResultSet.getString(i, 53);
                    String string5 = ecs.mResultSet.getString(i, 54);
                    if (string5 != null && string5.length() != 0) {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        try {
                            List listA0x = AbstractC93744aC.A0x(string5, ";", 0);
                            if (listA0x.isEmpty()) {
                                listA0t = C17700kr.A00;
                                it = listA0t.iterator();
                                while (it.hasNext()) {
                                }
                                immutableListM410of = builder.build();
                            } else {
                                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                                while (listIteratorA0z.hasPrevious()) {
                                    if (C18P.A09(listIteratorA0z) != 0) {
                                        listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                        break;
                                    }
                                }
                                listA0t = C17700kr.A00;
                                it = listA0t.iterator();
                                while (it.hasNext()) {
                                    builder.add((Object) Integer.valueOf(Integer.parseInt(AnonymousClass001.A0h(it))));
                                }
                                immutableListM410of = builder.build();
                            }
                        } catch (NumberFormatException unused) {
                            immutableListM410of = C18N.A0c();
                        }
                        long j = ecs.mResultSet.getLong(i, 0);
                        long j2 = ecs.mResultSet.getLong(i, 7);
                        Integer nullableInteger7 = ecs.mResultSet.getNullableInteger(i, 21);
                        int iIntValue7 = nullableInteger7 == null ? nullableInteger7.intValue() : 0;
                        Integer nullableInteger8 = ecs.mResultSet.getNullableInteger(i, 22);
                        int iIntValue8 = nullableInteger8 == null ? nullableInteger8.intValue() : 0;
                        Integer nullableInteger9 = ecs.mResultSet.getNullableInteger(i, 23);
                        int iIntValue9 = nullableInteger9 == null ? nullableInteger9.intValue() : 0;
                        Integer nullableInteger10 = ecs.mResultSet.getNullableInteger(i, 24);
                        int iIntValue10 = nullableInteger10 == null ? nullableInteger10.intValue() : 0;
                        Integer nullableInteger11 = ecs.mResultSet.getNullableInteger(i, 25);
                        int iIntValue11 = nullableInteger11 == null ? nullableInteger11.intValue() : 0;
                        Integer nullableInteger12 = ecs.mResultSet.getNullableInteger(i, 26);
                        int iIntValue12 = nullableInteger12 == null ? nullableInteger12.intValue() : 0;
                        Integer nullableInteger13 = ecs.mResultSet.getNullableInteger(i, 27);
                        int iIntValue13 = nullableInteger13 == null ? nullableInteger13.intValue() : 0;
                        Integer nullableInteger14 = ecs.mResultSet.getNullableInteger(i, 28);
                        int iIntValue14 = nullableInteger14 == null ? nullableInteger14.intValue() : 0;
                        Integer nullableInteger15 = ecs.mResultSet.getNullableInteger(i, 29);
                        int iIntValue15 = nullableInteger15 == null ? nullableInteger15.intValue() : 0;
                        Integer nullableInteger16 = ecs.mResultSet.getNullableInteger(i, 30);
                        int iIntValue16 = nullableInteger16 == null ? nullableInteger16.intValue() : 0;
                        Integer nullableInteger17 = ecs.mResultSet.getNullableInteger(i, 31);
                        int iIntValue17 = nullableInteger17 == null ? nullableInteger17.intValue() : 0;
                        Integer nullableInteger18 = ecs.mResultSet.getNullableInteger(i, 35);
                        int iIntValue18 = nullableInteger18 == null ? nullableInteger18.intValue() : 0;
                        Integer nullableInteger19 = ecs.mResultSet.getNullableInteger(i, 36);
                        int iIntValue19 = nullableInteger19 == null ? nullableInteger19.intValue() : 0;
                        Integer nullableInteger20 = ecs.mResultSet.getNullableInteger(i, 37);
                        int iIntValue20 = nullableInteger20 == null ? nullableInteger20.intValue() : 0;
                        Integer nullableInteger21 = ecs.mResultSet.getNullableInteger(i, 38);
                        int iIntValue21 = nullableInteger21 == null ? nullableInteger21.intValue() : 0;
                        Integer nullableInteger22 = ecs.mResultSet.getNullableInteger(i, 39);
                        int iIntValue22 = nullableInteger22 == null ? nullableInteger22.intValue() : 0;
                        Integer nullableInteger23 = ecs.mResultSet.getNullableInteger(i, 42);
                        int iIntValue23 = nullableInteger23 == null ? nullableInteger23.intValue() : 0;
                        Integer nullableInteger24 = ecs.mResultSet.getNullableInteger(i, 43);
                        int iIntValue24 = nullableInteger24 == null ? nullableInteger24.intValue() : 0;
                        Integer nullableInteger25 = ecs.mResultSet.getNullableInteger(i, 44);
                        int iIntValue25 = nullableInteger25 == null ? nullableInteger25.intValue() : 0;
                        Integer nullableInteger26 = ecs.mResultSet.getNullableInteger(i, 45);
                        int iIntValue26 = nullableInteger26 == null ? nullableInteger26.intValue() : 0;
                        Integer nullableInteger27 = ecs.mResultSet.getNullableInteger(i, 46);
                        return new ThreadThemeInfo(uriA004, uriA002, uriA00, uriA003, uriA00, immutableListA02, A02(ecs.mResultSet.getString(i, 34)), immutableListM410of, A02(ecs.mResultSet.getString(i, 41)), immutableListM410of2, string, str, string2, string3, str2, string4, hashSet, iIntValue17, iIntValue14, iIntValue15, iIntValue16, iIntValue13, iIntValue11, iIntValue12, iIntValue, integer2, iIntValue2, iIntValue24, iIntValue25, iIntValue26, nullableInteger27 == null ? nullableInteger27.intValue() : 0, iIntValue23, iIntValue19, iIntValue20, iIntValue21, iIntValue22, iIntValue18, iIntValue3, iIntValue4, iIntValue5, iIntValue10, iIntValue7, iIntValue8, iIntValue9, iIntValue6, j2, j, z2, z);
                    }
                    immutableListM410of = ImmutableList.m410of();
                    C24750yX.A0C(immutableListM410of);
                    long j3 = ecs.mResultSet.getLong(i, 0);
                    long j22 = ecs.mResultSet.getLong(i, 7);
                    Integer nullableInteger72 = ecs.mResultSet.getNullableInteger(i, 21);
                    if (nullableInteger72 == null) {
                    }
                    Integer nullableInteger82 = ecs.mResultSet.getNullableInteger(i, 22);
                    if (nullableInteger82 == null) {
                    }
                    Integer nullableInteger92 = ecs.mResultSet.getNullableInteger(i, 23);
                    if (nullableInteger92 == null) {
                    }
                    Integer nullableInteger102 = ecs.mResultSet.getNullableInteger(i, 24);
                    if (nullableInteger102 == null) {
                    }
                    Integer nullableInteger112 = ecs.mResultSet.getNullableInteger(i, 25);
                    if (nullableInteger112 == null) {
                    }
                    Integer nullableInteger122 = ecs.mResultSet.getNullableInteger(i, 26);
                    if (nullableInteger122 == null) {
                    }
                    Integer nullableInteger132 = ecs.mResultSet.getNullableInteger(i, 27);
                    if (nullableInteger132 == null) {
                    }
                    Integer nullableInteger142 = ecs.mResultSet.getNullableInteger(i, 28);
                    if (nullableInteger142 == null) {
                    }
                    Integer nullableInteger152 = ecs.mResultSet.getNullableInteger(i, 29);
                    if (nullableInteger152 == null) {
                    }
                    Integer nullableInteger162 = ecs.mResultSet.getNullableInteger(i, 30);
                    if (nullableInteger162 == null) {
                    }
                    Integer nullableInteger172 = ecs.mResultSet.getNullableInteger(i, 31);
                    if (nullableInteger172 == null) {
                    }
                    Integer nullableInteger182 = ecs.mResultSet.getNullableInteger(i, 35);
                    if (nullableInteger182 == null) {
                    }
                    Integer nullableInteger192 = ecs.mResultSet.getNullableInteger(i, 36);
                    if (nullableInteger192 == null) {
                    }
                    Integer nullableInteger202 = ecs.mResultSet.getNullableInteger(i, 37);
                    if (nullableInteger202 == null) {
                    }
                    Integer nullableInteger212 = ecs.mResultSet.getNullableInteger(i, 38);
                    if (nullableInteger212 == null) {
                    }
                    Integer nullableInteger222 = ecs.mResultSet.getNullableInteger(i, 39);
                    if (nullableInteger222 == null) {
                    }
                    Integer nullableInteger232 = ecs.mResultSet.getNullableInteger(i, 42);
                    if (nullableInteger232 == null) {
                    }
                    Integer nullableInteger242 = ecs.mResultSet.getNullableInteger(i, 43);
                    if (nullableInteger242 == null) {
                    }
                    Integer nullableInteger252 = ecs.mResultSet.getNullableInteger(i, 44);
                    if (nullableInteger252 == null) {
                    }
                    Integer nullableInteger262 = ecs.mResultSet.getNullableInteger(i, 45);
                    if (nullableInteger262 == null) {
                    }
                    Integer nullableInteger272 = ecs.mResultSet.getNullableInteger(i, 46);
                    if (nullableInteger272 == null) {
                    }
                    return new ThreadThemeInfo(uriA004, uriA002, uriA00, uriA003, uriA00, immutableListA02, A02(ecs.mResultSet.getString(i, 34)), immutableListM410of, A02(ecs.mResultSet.getString(i, 41)), immutableListM410of2, string, str, string2, string3, str2, string4, hashSet, iIntValue17, iIntValue14, iIntValue15, iIntValue16, iIntValue13, iIntValue11, iIntValue12, iIntValue, integer2, iIntValue2, iIntValue24, iIntValue25, iIntValue26, nullableInteger272 == null ? nullableInteger272.intValue() : 0, iIntValue23, iIntValue19, iIntValue20, iIntValue21, iIntValue22, iIntValue18, iIntValue3, iIntValue4, iIntValue5, iIntValue10, iIntValue7, iIntValue8, iIntValue9, iIntValue6, j22, j3, z2, z);
                }
                C2N6.A07(str2, "type");
            } else {
                C2N6.A07(str, "appColorMode");
            }
        } else {
            C2N6.A07(string, "accessibilityLabel");
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x004e A[LOOP:1: B:39:0x0048->B:41:0x004e, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImmutableList A02(String str) {
        List listA0p;
        Iterator it;
        ImmutableList immutableListBuild;
        if (str == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            List listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(str, 0);
            if (listA04.isEmpty()) {
                listA0p = C17700kr.A00;
                it = listA0p.iterator();
                while (it.hasNext()) {
                }
                immutableListBuild = builder.build();
            } else {
                ListIterator listIterator = listA04.listIterator(listA04.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listA0p = C17700kr.A00;
                it = listA0p.iterator();
                while (it.hasNext()) {
                    builder.add((Object) Integer.valueOf(Integer.parseInt((String) it.next())));
                }
                immutableListBuild = builder.build();
            }
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public static final String A03(int i) {
        if (i < 0 || i >= 4) {
            i = 0;
        }
        return A00[i];
    }
}
