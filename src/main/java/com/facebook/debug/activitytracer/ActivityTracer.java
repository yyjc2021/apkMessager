package com.facebook.debug.activitytracer;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C03L;
import p000X.C09670Ly;
import p000X.C0G8;
import p000X.C0G9;
import p000X.C0GC;
import p000X.C0GD;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C19140nZ;
import p000X.C1CI;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C61612qq;
import p000X.C81163pn;
import p000X.EnumC37111iy;
import p000X.InterfaceC88614Az;
import p000X.RunnableC81173po;

/* loaded from: classes2.dex */
public class ActivityTracer {
    public C81163pn A00;
    public final C0M4 A02 = new C271818c(16424);
    public final InterfaceC88614Az A04 = (InterfaceC88614Az) C272118f.A01(147528);
    public final C61612qq A05 = (C61612qq) AbstractC272018e.A05(16928);
    public final Set A03 = C272118f.A02(100);
    public final Handler A01 = new Handler(Looper.getMainLooper());

    public static final String A00(long j) {
        long jA02 = C09670Ly.A02(j);
        return AbstractC10760Rg.A0b(C24750yX.A05(String.valueOf(100 + Math.max(0L, (jA02 / 1000) % 60)), 1, 3), C24750yX.A05(String.valueOf(1000 + Math.max(jA02 % 1000, 0L)), 1, 4), '.');
    }

    public static final String A01(long j) {
        String str;
        long jA02 = C09670Ly.A02(j);
        StringBuilder sbA0l = AnonymousClass001.A0l(10);
        if (jA02 < 10) {
            str = "____";
        } else if (jA02 < 100) {
            str = "___";
        } else {
            if (jA02 >= 1000) {
                if (jA02 < 10000) {
                    str = "_";
                }
                sbA0l.append(jA02);
                return C24750yX.A03(sbA0l);
            }
            str = "__";
        }
        sbA0l.append(str);
        sbA0l.append(jA02);
        return C24750yX.A03(sbA0l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x0109, code lost:
    
        if (r1 != 5) goto L219;
     */
    /* JADX WARN: Removed duplicated region for block: B:199:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0113 A[LOOP:1: B:222:0x0111->B:223:0x0113, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(ActivityTracer activityTracer, String str) {
        DataFetchDisposition dataFetchDisposition;
        StringBuilder sbA0k;
        List listA0t;
        String[] strArrA1b;
        int length;
        int i;
        Integer num;
        String str2;
        int i2;
        C81163pn c81163pn = activityTracer.A00;
        if (c81163pn != null) {
            InterfaceC88614Az interfaceC88614Az = activityTracer.A04;
            if (interfaceC88614Az.BVQ()) {
                if (interfaceC88614Az.BcA()) {
                    if (str == "draw") {
                        C81163pn c81163pn2 = activityTracer.A00;
                        if (!c81163pn2.A02) {
                            long j = c81163pn2.A00;
                            c81163pn2.A02 = true;
                            c81163pn2.A02(AbstractC10760Rg.A0Z("UILoadWait:", Long.toString(j)));
                        }
                    }
                } else if (interfaceC88614Az.BYM()) {
                    C81163pn c81163pn3 = activityTracer.A00;
                    C0GD c0gd = c81163pn3.A04;
                    c81163pn3.A00 = C0GD.A00(c0gd) / 1000000;
                    String simpleName = ActivityTracer.class.getSimpleName();
                    C0G9 c0g9 = c0gd.A03;
                    int i3 = c0gd.A01;
                    C0GC[] c0gcArr = c0g9.A02;
                    List listSubList = AbstractC16250gj.A1H(Arrays.copyOf(c0gcArr, c0gcArr.length)).subList(0, c0g9.A00);
                    if (listSubList != null) {
                        SparseArray sparseArray = c0g9.A03;
                        C24750yX.A0G(sparseArray, 4);
                        if (C18960nH.A01.BYv(3)) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            long jNanoTime = System.nanoTime();
                            int size = listSubList.size();
                            long j2 = -1;
                            long j3 = -1;
                            boolean z = false;
                            int i4 = 0;
                            for (int i5 = 0; i5 < size; i5++) {
                                C0GC c0gc = (C0GC) listSubList.get(i5);
                                if (c0gc != null) {
                                    if (z) {
                                        num = c0gc.A05;
                                        if (num != C0RG.A0j) {
                                            if (num == C0RG.A01 || num == C0RG.A0N) {
                                                if (i4 == 0) {
                                                    C18960nH.A02(C19140nZ.class, AnonymousClass001.A0Z(listSubList, "Trace contains a stop event without a corresponding start: ", AnonymousClass001.A0k()));
                                                } else {
                                                    i4--;
                                                }
                                            }
                                            sbA0k2.append(" ");
                                            sbA0k2.append(j3 == -1 ? "-----" : A01((c0gc.A01 - j3) / 1000000));
                                            sbA0k2.append(" ");
                                            sbA0k2.append(A00((c0gc.A01 - j2) / 1000000));
                                            Integer num2 = c0gc.A05;
                                            if (num2 == null) {
                                                str2 = " Comment  ...     ...   ";
                                                sbA0k2.append(str2);
                                                for (i2 = 0; i2 < i4; i2++) {
                                                    sbA0k2.append("|  ");
                                                }
                                                sbA0k2.append(c0gc.A00());
                                                sbA0k2.append(" ");
                                                j3 = c0gc.A01;
                                                sbA0k2.append("\n");
                                                if (num != C0RG.A00 || num == C0RG.A0C) {
                                                    i4++;
                                                }
                                            } else {
                                                int iIntValue = num2.intValue();
                                                if (iIntValue == 0) {
                                                    str2 = " Start    ...     ...   ";
                                                } else if (iIntValue == 2) {
                                                    str2 = " AStart   ...     ...   ";
                                                } else if (iIntValue == 1 || iIntValue == 3) {
                                                    sbA0k2.append(" Done ");
                                                    long j4 = c0gc.A01 - c0gc.A02;
                                                    long j5 = c0gc.A03 - c0gc.A04;
                                                    sbA0k2.append(A01(j4 / 1000000));
                                                    str2 = " ms ";
                                                    sbA0k2.append(" ms ");
                                                    sbA0k2.append(A01(j5));
                                                }
                                                sbA0k2.append(str2);
                                                while (i2 < i4) {
                                                }
                                                sbA0k2.append(c0gc.A00());
                                                sbA0k2.append(" ");
                                                j3 = c0gc.A01;
                                                sbA0k2.append("\n");
                                                if (num != C0RG.A00) {
                                                    i4++;
                                                }
                                            }
                                        }
                                        z = true;
                                    } else if (c0gc.A00 == i3) {
                                        j2 = c0gc.A01;
                                        num = c0gc.A05;
                                        if (num != C0RG.A0j) {
                                        }
                                        z = true;
                                    }
                                }
                            }
                            if (sparseArray.size() != 0) {
                                sbA0k2.append(" Unstopped timers:\n");
                                int size2 = sparseArray.size();
                                for (int i6 = 0; i6 < size2; i6++) {
                                    C0GC c0gc2 = (C0GC) sparseArray.valueAt(i6);
                                    long j6 = c0gc2.A01;
                                    sbA0k2.append("  ");
                                    sbA0k2.append(c0gc2);
                                    sbA0k2.append(" (");
                                    sbA0k2.append((jNanoTime - j6) / 1000000);
                                    sbA0k2.append(" ms, started at ");
                                    sbA0k2.append(A00(j6 / 1000000));
                                    sbA0k2.append("\n");
                                }
                            }
                            String strA03 = C24750yX.A03(sbA0k2);
                            int length2 = strA03.length();
                            if (length2 > 0) {
                                if (length2 > 4000) {
                                    List listA04 = new C03L("\n").A04(strA03, 0);
                                    if (listA04.isEmpty()) {
                                        listA0t = C17700kr.A00;
                                        strArrA1b = C18N.A1b(listA0t, 0);
                                        sbA0k = AnonymousClass001.A0k();
                                        C19140nZ.A01(null, null, sbA0k, 0);
                                        length = sbA0k.length();
                                        i = 0;
                                        int i7 = 0;
                                        while (i < strArrA1b.length) {
                                        }
                                        if (length > 0) {
                                        }
                                    } else {
                                        ListIterator listIterator = listA04.listIterator(listA04.size());
                                        while (listIterator.hasPrevious()) {
                                            if (C18P.A09(listIterator) != 0) {
                                                listA0t = C18P.A0t(listA04, listIterator);
                                                break;
                                            }
                                        }
                                        listA0t = C17700kr.A00;
                                        strArrA1b = C18N.A1b(listA0t, 0);
                                        sbA0k = AnonymousClass001.A0k();
                                        C19140nZ.A01(null, null, sbA0k, 0);
                                        length = sbA0k.length();
                                        i = 0;
                                        int i72 = 0;
                                        while (i < strArrA1b.length) {
                                            String str3 = i != 0 ? strArrA1b[i - 1] : null;
                                            String str4 = strArrA1b[i];
                                            if (length == 0 || str4.length() + length < 4000) {
                                                sbA0k.append(str4);
                                                sbA0k.append("\n");
                                                length += str4.length() + 1;
                                                i++;
                                            } else {
                                                C18960nH.A01(3, simpleName, sbA0k.toString());
                                                sbA0k.setLength(0);
                                                i72++;
                                                C19140nZ.A01(str3, str4, sbA0k, i72);
                                                length = sbA0k.length();
                                            }
                                        }
                                        if (length > 0) {
                                        }
                                    }
                                } else {
                                    sbA0k = AnonymousClass001.A0k();
                                    C19140nZ.A01(null, null, sbA0k, 0);
                                    sbA0k.append(strA03);
                                }
                                C18960nH.A01(3, simpleName, sbA0k.toString());
                            }
                        }
                        Iterator it = activityTracer.A03.iterator();
                        while (it.hasNext()) {
                            it.next();
                            C81163pn c81163pn4 = activityTracer.A00;
                            C24750yX.A0G(c81163pn4, 0);
                            C0M4 c0m4 = c81163pn4.A05;
                            ((C1CI) c0m4.get()).A01();
                            Map map = c81163pn4.A06;
                            Object obj = map.get("data_fetch_disposition");
                            if ((obj instanceof DataFetchDisposition) && (dataFetchDisposition = (DataFetchDisposition) obj) != null) {
                                ((C1CI) c0m4.get()).A01();
                                map.remove("data_fetch_disposition");
                                c81163pn4.A01(true, "data_fetch_disposition_succeeded");
                                c81163pn4.A01(Boolean.valueOf(dataFetchDisposition.A08), "data_fetch_disposition_has_data");
                                TriState triState = dataFetchDisposition.A04;
                                if (triState.isSet()) {
                                    c81163pn4.A01(Boolean.valueOf(triState.asBoolean()), "data_fetch_disposition_stale_data");
                                }
                                EnumC37111iy enumC37111iy = dataFetchDisposition.A07;
                                if (enumC37111iy != null) {
                                    c81163pn4.A01(enumC37111iy.toString(), "data_fetch_disposition_data_source");
                                }
                                TriState triState2 = dataFetchDisposition.A06;
                                if (triState2.isSet()) {
                                    c81163pn4.A01(Boolean.valueOf(triState2.asBoolean()), "data_fetch_disposition_synchronous_fetch");
                                }
                                TriState triState3 = dataFetchDisposition.A03;
                                if (triState3.isSet()) {
                                    c81163pn4.A01(Boolean.valueOf(triState3.asBoolean()), "data_fetch_disposition_incomplete_data");
                                }
                                TriState triState4 = dataFetchDisposition.A01;
                                if (triState4.isSet()) {
                                    c81163pn4.A01(Boolean.valueOf(triState4.asBoolean()), "data_fetch_disposition_server_error_fallback");
                                }
                            }
                            ((C1CI) c0m4.get()).A01();
                            Object obj2 = map.get("data_fetch_failed");
                            if ((obj2 instanceof Boolean) && obj2 != null) {
                                c81163pn4.A01(obj2, "data_fetch_failed");
                            }
                            if (C18960nH.A01.BYv(3)) {
                                ((C1CI) c0m4.get()).A01();
                                if (!map.isEmpty()) {
                                    Joiner joiner = new Joiner(", ");
                                    Set setEntrySet = map.entrySet();
                                    ArrayList arrayListA1R = AnonymousClass177.A1R(setEntrySet);
                                    Iterator it2 = setEntrySet.iterator();
                                    while (it2.hasNext()) {
                                        Map.Entry entryA13 = AnonymousClass001.A13(it2);
                                        arrayListA1R.add(AnonymousClass001.A0Z(entryA13.getValue(), "=>", AnonymousClass001.A0n(AnonymousClass001.A0j(entryA13))));
                                    }
                                    C24750yX.A0F(joiner.join(arrayListA1R));
                                }
                            }
                        }
                        activityTracer.A00 = null;
                        return true;
                    }
                    C24750yX.A0K(listSubList, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.debug.tracer.TraceEvent>");
                }
            }
            return false;
        }
        Preconditions.checkNotNull(c81163pn);
        throw C0RU.createAndThrow();
    }

    public C81163pn A03(FbUserSession fbUserSession, String str) {
        C0M4 c0m4 = this.A02;
        ((C1CI) c0m4.get()).A01();
        if (this.A00 != null) {
            return null;
        }
        C0GD c0gdA00 = C0G8.A00(str);
        AbstractC272018e.A0F(this.A05);
        try {
            C81163pn c81163pn = new C81163pn(c0gdA00);
            AbstractC272018e.A0D();
            this.A00 = c81163pn;
            ((C1CI) c0m4.get()).A06(new RunnableC81173po(fbUserSession, this));
            return this.A00;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
