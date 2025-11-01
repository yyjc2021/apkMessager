package p000X;

import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.PointEditor;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.0zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C25160zz implements LightweightQuickPerformanceLogger {
    public final AtomicReference A00;
    public final Lock A01;
    public final Lock A02;

    public static void A02(C25160zz c25160zz, Object obj, String str, TimeUnit timeUnit, int i, int i2, int i3, long j) {
        c25160zz.A01(new C25140zx(obj, null, str, timeUnit, i, i2, i3, j));
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEnd(int i, int i2, short s) {
        long jCurrentMonotonicTimestamp = currentMonotonicTimestamp();
        A02(this, Short.valueOf(s), "", TimeUnit.MILLISECONDS, 1, i, i2, jCurrentMonotonicTimestamp);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEndForUserFlow(int i, int i2, short s) {
        markerEndForUserFlow(i, null, i2, s);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartWithCancelPolicy(int i, boolean z, int i2) {
        markerStartWithCancelPolicy(i, z, i2, currentMonotonicTimestampNanos(), TimeUnit.NANOSECONDS);
    }

    public static void A00(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, C25140zx c25140zx) {
        Object obj;
        switch (c25140zx.A02) {
            case 0:
                int i = c25140zx.A01;
                obj = c25140zx.A04;
                if (obj != null) {
                    lightweightQuickPerformanceLogger.markerStartWithCancelPolicy(i, ((Boolean) obj).booleanValue(), c25140zx.A00, c25140zx.A03, c25140zx.A07);
                    return;
                }
                AnonymousClass066.A00(obj);
                throw C0RU.createAndThrow();
            case 1:
                int i2 = c25140zx.A01;
                int i3 = c25140zx.A00;
                obj = c25140zx.A04;
                if (obj != null) {
                    lightweightQuickPerformanceLogger.markerEnd(i2, i3, ((Number) obj).shortValue(), c25140zx.A03, c25140zx.A07);
                    return;
                }
                AnonymousClass066.A00(obj);
                throw C0RU.createAndThrow();
            case 2:
                lightweightQuickPerformanceLogger.markerPoint(c25140zx.A01, c25140zx.A00, c25140zx.A06, c25140zx.A03, c25140zx.A07);
                return;
            case 3:
                lightweightQuickPerformanceLogger.markerPoint(c25140zx.A01, c25140zx.A00, c25140zx.A06, (String) c25140zx.A04, c25140zx.A03, c25140zx.A07);
                return;
            case 4:
                lightweightQuickPerformanceLogger.markerAnnotate(c25140zx.A01, c25140zx.A00, c25140zx.A06, (String) c25140zx.A04);
                return;
            case 5:
                int i4 = c25140zx.A01;
                int i5 = c25140zx.A00;
                String str = c25140zx.A06;
                obj = c25140zx.A04;
                if (obj != null) {
                    lightweightQuickPerformanceLogger.markerAnnotate(i4, i5, str, ((Number) obj).intValue());
                    return;
                }
                AnonymousClass066.A00(obj);
                throw C0RU.createAndThrow();
            case 6:
                int i6 = c25140zx.A01;
                int i7 = c25140zx.A00;
                String str2 = c25140zx.A06;
                obj = c25140zx.A04;
                if (obj != null) {
                    lightweightQuickPerformanceLogger.markerAnnotate(i6, i7, str2, ((Boolean) obj).booleanValue());
                    return;
                }
                AnonymousClass066.A00(obj);
                throw C0RU.createAndThrow();
            case 7:
                lightweightQuickPerformanceLogger.markerTag(c25140zx.A01, c25140zx.A00, c25140zx.A06);
                return;
            case 8:
                int i8 = c25140zx.A01;
                int i9 = c25140zx.A00;
                String str3 = c25140zx.A06;
                Object obj2 = c25140zx.A04;
                AnonymousClass066.A00(obj2);
                lightweightQuickPerformanceLogger.markerAnnotate(i8, i9, str3, ((Number) obj2).doubleValue());
                return;
            case 9:
                int i10 = c25140zx.A01;
                int i11 = c25140zx.A00;
                String str4 = c25140zx.A06;
                Object obj3 = c25140zx.A04;
                AnonymousClass066.A00(obj3);
                lightweightQuickPerformanceLogger.markerAnnotate(i10, i11, str4, (String[]) obj3);
                return;
            case 10:
                int i12 = c25140zx.A01;
                int i13 = c25140zx.A00;
                String str5 = c25140zx.A06;
                Object obj4 = c25140zx.A04;
                AnonymousClass066.A00(obj4);
                lightweightQuickPerformanceLogger.markerAnnotate(i12, i13, str5, (int[]) obj4);
                return;
            case 11:
                int i14 = c25140zx.A01;
                int i15 = c25140zx.A00;
                String str6 = c25140zx.A06;
                obj = c25140zx.A04;
                if (obj != null) {
                    lightweightQuickPerformanceLogger.markerAnnotate(i14, i15, str6, ((Number) obj).longValue());
                    return;
                }
                AnonymousClass066.A00(obj);
                throw C0RU.createAndThrow();
            case 12:
                lightweightQuickPerformanceLogger.markerDrop(c25140zx.A01, c25140zx.A00);
                return;
            case 13:
                Object obj5 = c25140zx.A04;
                if (obj5 == null) {
                    AnonymousClass066.A00(obj5);
                    throw C0RU.createAndThrow();
                }
                C25120zu c25120zu = (C25120zu) obj5;
                MarkerEditor markerEditorWithMarker = lightweightQuickPerformanceLogger.withMarker(c25120zu.A01, c25120zu.A00);
                Iterator it = c25120zu.A02.iterator();
                while (true) {
                    PointEditor pointEditor = null;
                    while (it.hasNext()) {
                        C0F2 c0f2 = (C0F2) it.next();
                        switch (c0f2.A00) {
                            case 0:
                                Object obj6 = c0f2.A02;
                                AnonymousClass066.A00(obj6);
                                markerEditorWithMarker.withLevel(AnonymousClass001.A01(obj6));
                                break;
                            case 1:
                                markerEditorWithMarker.annotate(c0f2.A03, (String) c0f2.A02);
                                break;
                            case 2:
                                String str7 = c0f2.A03;
                                Object obj7 = c0f2.A02;
                                AnonymousClass066.A00(obj7);
                                markerEditorWithMarker.annotate(str7, AnonymousClass001.A01(obj7));
                                break;
                            case 3:
                                String str8 = c0f2.A03;
                                Object obj8 = c0f2.A02;
                                AnonymousClass066.A00(obj8);
                                markerEditorWithMarker.annotate(str8, AnonymousClass001.A07(obj8));
                                break;
                            case 4:
                                String str9 = c0f2.A03;
                                Object obj9 = c0f2.A02;
                                AnonymousClass066.A00(obj9);
                                markerEditorWithMarker.annotate(str9, ((Number) obj9).doubleValue());
                                break;
                            case 5:
                                markerEditorWithMarker.annotate(c0f2.A03, A03(c0f2.A02));
                                break;
                            case 6:
                                String str10 = c0f2.A03;
                                Object obj10 = c0f2.A02;
                                AnonymousClass066.A00(obj10);
                                markerEditorWithMarker.annotate(str10, (String[]) obj10);
                                break;
                            case 7:
                                String str11 = c0f2.A03;
                                Object obj11 = c0f2.A02;
                                AnonymousClass066.A00(obj11);
                                markerEditorWithMarker.annotate(str11, (int[]) obj11);
                                break;
                            case 8:
                                String str12 = c0f2.A03;
                                Object obj12 = c0f2.A02;
                                AnonymousClass066.A00(obj12);
                                markerEditorWithMarker.annotate(str12, (long[]) obj12);
                                break;
                            case 9:
                                String str13 = c0f2.A03;
                                Object obj13 = c0f2.A02;
                                AnonymousClass066.A00(obj13);
                                markerEditorWithMarker.annotate(str13, (double[]) obj13);
                                break;
                            case 10:
                                String str14 = c0f2.A03;
                                Object obj14 = c0f2.A02;
                                AnonymousClass066.A00(obj14);
                                markerEditorWithMarker.annotate(str14, (boolean[]) obj14);
                                break;
                            case 11:
                                markerEditorWithMarker.point(c0f2.A03, (String) c0f2.A02, c0f2.A01);
                                break;
                            case 12:
                                markerEditorWithMarker.pointWithMetadata(c0f2.A03, (String) c0f2.A02, c0f2.A01);
                                break;
                            case 13:
                                pointEditor = markerEditorWithMarker.pointEditor(c0f2.A03);
                                break;
                            case 14:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    break;
                                }
                            case 15:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    pointEditor.pointShouldIncludeMetadata(A03(c0f2.A02));
                                    break;
                                }
                            case 16:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    pointEditor.pointCustomTimestamp(c0f2.A01);
                                    break;
                                }
                            case 17:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    pointEditor.addPointData(c0f2.A03, (String) c0f2.A02);
                                    break;
                                }
                            case 18:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    String str15 = c0f2.A03;
                                    Object obj15 = c0f2.A02;
                                    AnonymousClass066.A00(obj15);
                                    pointEditor.addPointData(str15, AnonymousClass001.A01(obj15));
                                    break;
                                }
                            case 19:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    String str16 = c0f2.A03;
                                    Object obj16 = c0f2.A02;
                                    AnonymousClass066.A00(obj16);
                                    pointEditor.addPointData(str16, AnonymousClass001.A07(obj16));
                                    break;
                                }
                            case 20:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    String str17 = c0f2.A03;
                                    Object obj17 = c0f2.A02;
                                    AnonymousClass066.A00(obj17);
                                    pointEditor.addPointData(str17, ((Number) obj17).floatValue());
                                    break;
                                }
                            case 21:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    String str18 = c0f2.A03;
                                    Object obj18 = c0f2.A02;
                                    AnonymousClass066.A00(obj18);
                                    pointEditor.addPointData(str18, ((Number) obj18).doubleValue());
                                    break;
                                }
                            case 22:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    pointEditor.addPointData(c0f2.A03, A03(c0f2.A02));
                                    break;
                                }
                            case 23:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    String str19 = c0f2.A03;
                                    Object obj19 = c0f2.A02;
                                    AnonymousClass066.A00(obj19);
                                    pointEditor.addPointData(str19, (int[]) obj19);
                                    break;
                                }
                            case 24:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    String str20 = c0f2.A03;
                                    Object obj20 = c0f2.A02;
                                    AnonymousClass066.A00(obj20);
                                    pointEditor.addPointData(str20, (String[]) obj20);
                                    break;
                                }
                            case 25:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    String str21 = c0f2.A03;
                                    Object obj21 = c0f2.A02;
                                    AnonymousClass066.A00(obj21);
                                    pointEditor.addPointData(str21, (long[]) obj21);
                                    break;
                                }
                            case 26:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    String str22 = c0f2.A03;
                                    Object obj22 = c0f2.A02;
                                    AnonymousClass066.A00(obj22);
                                    pointEditor.addPointData(str22, (float[]) obj22);
                                    break;
                                }
                            case 27:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    String str23 = c0f2.A03;
                                    Object obj23 = c0f2.A02;
                                    AnonymousClass066.A00(obj23);
                                    pointEditor.addPointData(str23, (double[]) obj23);
                                    break;
                                }
                            case 28:
                                if (pointEditor == null) {
                                    break;
                                } else {
                                    String str24 = c0f2.A03;
                                    Object obj24 = c0f2.A02;
                                    AnonymousClass066.A00(obj24);
                                    pointEditor.addPointData(str24, (boolean[]) obj24);
                                    break;
                                }
                            default:
                                markerEditorWithMarker.setSurviveUserSwitch(A03(c0f2.A02));
                                break;
                        }
                    }
                    return;
                    pointEditor.pointEditingCompleted();
                    break;
                }
            case 14:
                obj = c25140zx.A04;
                if (obj != null) {
                    C25110zt c25110zt = (C25110zt) obj;
                    EventBuilder eventBuilderMarkEventBuilder = lightweightQuickPerformanceLogger.markEventBuilder(c25110zt.A01, c25110zt.A00, c25110zt.A02);
                    Iterator it2 = c25110zt.A03.iterator();
                    while (it2.hasNext()) {
                        C0zs c0zs = (C0zs) it2.next();
                        switch (c0zs.A00) {
                            case 0:
                                Object obj25 = c0zs.A01;
                                AnonymousClass066.A00(obj25);
                                eventBuilderMarkEventBuilder.setLevel(AnonymousClass001.A01(obj25));
                                continue;
                            case 1:
                                obj = c0zs.A01;
                                if (obj == null) {
                                    break;
                                } else {
                                    eventBuilderMarkEventBuilder.setActionId(((Number) obj).shortValue());
                                }
                            case 2:
                                eventBuilderMarkEventBuilder.annotate(c0zs.A02, (String) c0zs.A01);
                                continue;
                            case 3:
                                String str25 = c0zs.A02;
                                Object obj26 = c0zs.A01;
                                AnonymousClass066.A00(obj26);
                                eventBuilderMarkEventBuilder.annotate(str25, AnonymousClass001.A01(obj26));
                                continue;
                            case 4:
                                String str26 = c0zs.A02;
                                obj = c0zs.A01;
                                if (obj == null) {
                                    break;
                                } else {
                                    eventBuilderMarkEventBuilder.annotate(str26, ((Number) obj).longValue());
                                }
                            case 5:
                                String str27 = c0zs.A02;
                                Object obj27 = c0zs.A01;
                                AnonymousClass066.A00(obj27);
                                eventBuilderMarkEventBuilder.annotate(str27, ((Number) obj27).doubleValue());
                                continue;
                            case 6:
                                eventBuilderMarkEventBuilder.annotate(c0zs.A02, A03(c0zs.A01));
                                continue;
                            case 7:
                                String str28 = c0zs.A02;
                                Object obj28 = c0zs.A01;
                                AnonymousClass066.A00(obj28);
                                eventBuilderMarkEventBuilder.annotate(str28, (String[]) obj28);
                                continue;
                            case 8:
                                String str29 = c0zs.A02;
                                Object obj29 = c0zs.A01;
                                AnonymousClass066.A00(obj29);
                                eventBuilderMarkEventBuilder.annotate(str29, (int[]) obj29);
                                continue;
                            case 9:
                                String str30 = c0zs.A02;
                                Object obj30 = c0zs.A01;
                                AnonymousClass066.A00(obj30);
                                eventBuilderMarkEventBuilder.annotate(str30, (long[]) obj30);
                                continue;
                            case 10:
                                String str31 = c0zs.A02;
                                Object obj31 = c0zs.A01;
                                AnonymousClass066.A00(obj31);
                                eventBuilderMarkEventBuilder.annotate(str31, (double[]) obj31);
                                continue;
                            default:
                                String str32 = c0zs.A02;
                                Object obj32 = c0zs.A01;
                                AnonymousClass066.A00(obj32);
                                eventBuilderMarkEventBuilder.annotate(str32, (boolean[]) obj32);
                                continue;
                        }
                    }
                    eventBuilderMarkEventBuilder.report();
                    return;
                }
                AnonymousClass066.A00(obj);
                throw C0RU.createAndThrow();
            case 15:
                int i16 = c25140zx.A01;
                int i17 = c25140zx.A00;
                String str33 = c25140zx.A06;
                Object obj33 = c25140zx.A04;
                AnonymousClass066.A00(obj33);
                lightweightQuickPerformanceLogger.markerAnnotate(i16, i17, str33, (long[]) obj33);
                return;
            case 16:
                int i18 = c25140zx.A01;
                int i19 = c25140zx.A00;
                String str34 = c25140zx.A06;
                Object obj34 = c25140zx.A04;
                AnonymousClass066.A00(obj34);
                lightweightQuickPerformanceLogger.markerAnnotate(i18, i19, str34, (boolean[]) obj34);
                return;
            case 17:
                int i20 = c25140zx.A01;
                int i21 = c25140zx.A00;
                String str35 = c25140zx.A06;
                Object obj35 = c25140zx.A04;
                AnonymousClass066.A00(obj35);
                lightweightQuickPerformanceLogger.markerAnnotate(i20, i21, str35, (double[]) obj35);
                return;
            case 18:
                lightweightQuickPerformanceLogger.markerStartForUserFlow(c25140zx.A01, c25140zx.A00, c25140zx.A03, c25140zx.A07, A03(c25140zx.A04));
                return;
            case 19:
                int i22 = c25140zx.A01;
                String str36 = (String) c25140zx.A04;
                int i23 = c25140zx.A00;
                Object obj36 = c25140zx.A05;
                AnonymousClass066.A00(obj36);
                lightweightQuickPerformanceLogger.markerEndForUserFlow(i22, str36, i23, ((Number) obj36).shortValue());
                return;
            case 20:
                int i24 = c25140zx.A01;
                int i25 = c25140zx.A00;
                Object obj37 = c25140zx.A04;
                AnonymousClass066.A00(obj37);
                lightweightQuickPerformanceLogger.markerEndAtPointForUserFlow(i24, i25, ((Number) obj37).shortValue(), c25140zx.A06);
                return;
            case 21:
                lightweightQuickPerformanceLogger.markerDropForUserFlow(c25140zx.A01, c25140zx.A00);
                return;
            case 22:
                int i26 = c25140zx.A01;
                int i27 = c25140zx.A00;
                String str37 = c25140zx.A06;
                String str38 = (String) c25140zx.A04;
                long j = c25140zx.A03;
                TimeUnit timeUnit = c25140zx.A07;
                Object obj38 = c25140zx.A05;
                AnonymousClass066.A00(obj38);
                lightweightQuickPerformanceLogger.markerPoint(i26, i27, str37, str38, j, timeUnit, AnonymousClass001.A01(obj38));
                return;
            case 23:
                lightweightQuickPerformanceLogger.markerLinkPivot(c25140zx.A01, c25140zx.A00, c25140zx.A06);
                return;
            case 24:
                int i28 = c25140zx.A01;
                int i29 = c25140zx.A00;
                Object obj39 = c25140zx.A04;
                AnonymousClass066.A00(obj39);
                Object obj40 = c25140zx.A05;
                AnonymousClass066.A00(obj40);
                lightweightQuickPerformanceLogger.markerAnnotateCrucialForUserFlow(i28, i29, (String) obj39, (String) obj40);
                return;
            case 25:
                int i30 = c25140zx.A01;
                int i31 = c25140zx.A00;
                boolean zA03 = A03(c25140zx.A04);
                Object obj41 = c25140zx.A05;
                AnonymousClass066.A00(obj41);
                lightweightQuickPerformanceLogger.markerStartForUserFlow(i30, i31, zA03, AnonymousClass001.A07(obj41));
                return;
            case 26:
                int i32 = c25140zx.A01;
                int i33 = c25140zx.A00;
                String str39 = c25140zx.A06;
                boolean zA032 = A03(c25140zx.A04);
                Object obj42 = c25140zx.A05;
                AnonymousClass066.A00(obj42);
                lightweightQuickPerformanceLogger.markerStartForUserFlow(i32, i33, str39, zA032, AnonymousClass001.A07(obj42));
                return;
            case 27:
                int i34 = c25140zx.A01;
                int i35 = c25140zx.A00;
                String str40 = c25140zx.A06;
                boolean zA033 = A03(c25140zx.A04);
                Object obj43 = c25140zx.A05;
                AnonymousClass066.A00(obj43);
                lightweightQuickPerformanceLogger.markerStartForUserFlow(i34, i35, str40, zA033, AnonymousClass001.A07(obj43), c25140zx.A03, c25140zx.A07);
                return;
            case 28:
                int i36 = c25140zx.A01;
                int i37 = c25140zx.A00;
                long j2 = c25140zx.A03;
                TimeUnit timeUnit2 = c25140zx.A07;
                Object obj44 = c25140zx.A04;
                AnonymousClass066.A00(obj44);
                lightweightQuickPerformanceLogger.markerStart(i36, i37, j2, timeUnit2, AnonymousClass001.A01(obj44));
                return;
            case 29:
                Object obj45 = c25140zx.A04;
                AnonymousClass066.A00(obj45);
                C25130zw c25130zw = (C25130zw) obj45;
                lightweightQuickPerformanceLogger.markerGenerateWithAnnotations(c25130zw.A00, c25130zw.A04, c25130zw.A01, c25130zw.A03, c25130zw.A02);
                return;
            case 30:
                int i38 = c25140zx.A01;
                int i39 = c25140zx.A00;
                Object obj46 = c25140zx.A04;
                AnonymousClass066.A00(obj46);
                Object obj47 = c25140zx.A05;
                AnonymousClass066.A00(obj47);
                lightweightQuickPerformanceLogger.markerAnnotateCrucialForUserFlow(i38, i39, (String) obj46, AnonymousClass001.A01(obj47));
                return;
            default:
                int i40 = c25140zx.A01;
                int i41 = c25140zx.A00;
                boolean zA034 = A03(c25140zx.A04);
                Object obj48 = c25140zx.A05;
                AnonymousClass066.A00(obj48);
                lightweightQuickPerformanceLogger.markerStartForUserFlow(i40, i41, zA034, AnonymousClass001.A07(obj48), c25140zx.A03, c25140zx.A07);
                return;
        }
    }

    private void A01(C25140zx c25140zx) {
        Lock lock = this.A02;
        lock.lock();
        try {
            C25150zy c25150zy = (C25150zy) this.A00.get();
            if (c25150zy == null) {
                AnonymousClass066.A00(c25150zy);
                throw C0RU.createAndThrow();
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = c25150zy.A01;
            if (concurrentLinkedQueue != null) {
                concurrentLinkedQueue.add(c25140zx);
                return;
            }
            lock.unlock();
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c25150zy.A00;
            if (lightweightQuickPerformanceLogger != null) {
                A00(lightweightQuickPerformanceLogger, c25140zx);
            }
        } finally {
            lock.unlock();
        }
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public long currentMonotonicTimestamp() {
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime());
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public EventBuilder markEventBuilder(int i, int i2, String str) {
        return new C25110zt(this, str, i, i2);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotateCrucialForUserFlow(int i, int i2, String str, int i3) {
        A01(new C25140zx(str, Integer.valueOf(i3), "", TimeUnit.MILLISECONDS, 30, i, i2, 0L));
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerDrop(int i, int i2) {
        A02(this, "", "", TimeUnit.MILLISECONDS, 12, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerDropForUserFlow(int i, int i2) {
        A02(this, "", "", TimeUnit.MILLISECONDS, 21, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerGenerateWithAnnotations(int i, short s, long j, TimeUnit timeUnit, Map map) {
        A01(new C25140zx(new C25130zw(i, s, j, timeUnit, map), null, "", TimeUnit.MILLISECONDS, 29, 0, 0, 0L));
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerLinkPivot(int i, int i2, String str) {
        A02(this, "", str, TimeUnit.MILLISECONDS, 23, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    @Deprecated
    public void markerTag(int i, int i2, String str) {
        A02(this, "", str, TimeUnit.MILLISECONDS, 7, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public MarkerEditor withMarker(int i, int i2) {
        return new C25120zu(this, i, i2);
    }

    public C25160zz() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        C25150zy c25150zy = new C25150zy();
        c25150zy.A01 = concurrentLinkedQueue;
        c25150zy.A00 = null;
        this.A00 = new AtomicReference(c25150zy);
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.A02 = reentrantReadWriteLock.readLock();
        this.A01 = reentrantReadWriteLock.writeLock();
    }

    @NeverInline
    public static boolean A03(Object obj) {
        AnonymousClass066.A00(obj);
        return ((Boolean) obj).booleanValue();
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public long currentMonotonicTimestampNanos() {
        return System.nanoTime();
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public boolean isMarkerOn(int i, int i2, boolean z) {
        return z;
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEndAtPointForUserFlow(int i, int i2, short s, String str) {
        long jCurrentMonotonicTimestamp = currentMonotonicTimestamp();
        A01(new C25140zx(Short.valueOf(s), null, str, TimeUnit.MILLISECONDS, 20, i, i2, jCurrentMonotonicTimestamp));
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, String str, String str2) {
        markerStart(i);
        markerAnnotate(i, str, str2);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartForUserFlow(int i, int i2, String str, boolean z, long j, long j2, TimeUnit timeUnit) {
        A01(new C25140zx(Boolean.valueOf(z), Long.valueOf(j), str, timeUnit, 27, i, i2, j2));
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, String str) {
        A02(this, "", str, TimeUnit.MILLISECONDS, 2, i, 0, currentMonotonicTimestamp());
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, int i2, String str) {
        A02(this, "", str, TimeUnit.MILLISECONDS, 2, i, i2, currentMonotonicTimestamp());
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, boolean z) {
        A02(this, Boolean.valueOf(z), str, TimeUnit.MILLISECONDS, 6, i, 0, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, String str2) {
        A02(this, str2, str, TimeUnit.MILLISECONDS, 4, i, 0, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, String str2) {
        A02(this, str2, str, TimeUnit.MILLISECONDS, 4, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, int i2) {
        A02(this, Integer.valueOf(i2), str, TimeUnit.MILLISECONDS, 5, i, 0, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, long j) {
        A02(this, Long.valueOf(j), str, TimeUnit.MILLISECONDS, 11, i, 0, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, int i3) {
        A02(this, Integer.valueOf(i3), str, TimeUnit.MILLISECONDS, 5, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, int i2, String str, String str2) {
        A02(this, str2, str, TimeUnit.MILLISECONDS, 3, i, i2, currentMonotonicTimestamp());
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, String str, String str2) {
        A02(this, str2, str, TimeUnit.MILLISECONDS, 3, i, 0, currentMonotonicTimestamp());
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, String str, long j, TimeUnit timeUnit) {
        A02(this, "", str, timeUnit, 2, i, 0, j);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, double d) {
        A02(this, Double.valueOf(d), str, TimeUnit.MILLISECONDS, 8, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, long j) {
        A02(this, Long.valueOf(j), str, TimeUnit.MILLISECONDS, 11, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, boolean z) {
        A02(this, Boolean.valueOf(z), str, TimeUnit.MILLISECONDS, 6, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, double[] dArr) {
        A02(this, dArr, str, TimeUnit.MILLISECONDS, 17, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, int[] iArr) {
        A02(this, iArr, str, TimeUnit.MILLISECONDS, 10, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, long[] jArr) {
        A02(this, jArr, str, TimeUnit.MILLISECONDS, 15, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, String[] strArr) {
        A02(this, strArr, str, TimeUnit.MILLISECONDS, 9, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, int i2, String str, boolean[] zArr) {
        A02(this, zArr, str, TimeUnit.MILLISECONDS, 16, i, i2, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, double d) {
        A02(this, Double.valueOf(d), str, TimeUnit.MILLISECONDS, 8, i, 0, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, double[] dArr) {
        A02(this, dArr, str, TimeUnit.MILLISECONDS, 17, i, 0, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, int[] iArr) {
        A02(this, iArr, str, TimeUnit.MILLISECONDS, 10, i, 0, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, long[] jArr) {
        A02(this, jArr, str, TimeUnit.MILLISECONDS, 15, i, 0, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, String[] strArr) {
        A02(this, strArr, str, TimeUnit.MILLISECONDS, 9, i, 0, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotate(int i, String str, boolean[] zArr) {
        A02(this, zArr, str, TimeUnit.MILLISECONDS, 16, i, 0, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, int i2, String str, long j, TimeUnit timeUnit) {
        A02(this, "", str, timeUnit, 2, i, i2, j);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, int i2, String str, String str2, long j, TimeUnit timeUnit) {
        A02(this, str2, str, timeUnit, 3, i, i2, j);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, int i2, String str, String str2, long j, TimeUnit timeUnit, int i3) {
        A01(new C25140zx(str2, Integer.valueOf(i3), str, timeUnit, 22, i, i2, j));
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerPoint(int i, String str, String str2, long j, TimeUnit timeUnit) {
        A02(this, str2, str, timeUnit, 3, i, 0, j);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public EventBuilder markEventBuilder(int i, String str) {
        return new C25110zt(this, str, i, 0);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerAnnotateCrucialForUserFlow(int i, int i2, String str, String str2) {
        A01(new C25140zx(str, str2, "", TimeUnit.MILLISECONDS, 24, i, i2, 0L));
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerDrop(int i) {
        A02(this, "", "", TimeUnit.MILLISECONDS, 12, i, 0, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEnd(int i, short s, long j, TimeUnit timeUnit) {
        A02(this, Short.valueOf(s), "", timeUnit, 1, i, 0, j);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEndForUserFlow(int i, String str, int i2, short s) {
        long jCurrentMonotonicTimestamp = currentMonotonicTimestamp();
        A01(new C25140zx(str, Short.valueOf(s), "", TimeUnit.MILLISECONDS, 19, i, i2, jCurrentMonotonicTimestamp));
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i) {
        long jCurrentMonotonicTimestamp = currentMonotonicTimestamp();
        A02(this, Boolean.TRUE, "", TimeUnit.MILLISECONDS, 0, i, 0, jCurrentMonotonicTimestamp);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartForUserFlow(int i, int i2, boolean z, long j, long j2, TimeUnit timeUnit) {
        A01(new C25140zx(Boolean.valueOf(z), Long.valueOf(j), "", timeUnit, 31, i, i2, j2));
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartWithCancelPolicy(int i, boolean z, int i2, long j, TimeUnit timeUnit) {
        A02(this, Boolean.valueOf(z), "", timeUnit, 0, i, i2, j);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    @Deprecated
    public void markerTag(int i, String str) {
        A02(this, "", str, TimeUnit.MILLISECONDS, 7, i, 0, 0L);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public MarkerEditor withMarker(int i) {
        return new C25120zu(this, i, 0);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public boolean isMarkerOn(int i, boolean z) {
        return z;
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEnd(int i, short s) {
        long jCurrentMonotonicTimestamp = currentMonotonicTimestamp();
        A02(this, Short.valueOf(s), "", TimeUnit.MILLISECONDS, 1, i, 0, jCurrentMonotonicTimestamp);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, int i2) {
        long jCurrentMonotonicTimestamp = currentMonotonicTimestamp();
        A02(this, Boolean.TRUE, "", TimeUnit.MILLISECONDS, 0, i, i2, jCurrentMonotonicTimestamp);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartForUserFlow(int i, int i2, String str, boolean z, long j) {
        A01(new C25140zx(Boolean.valueOf(z), Long.valueOf(j), str, TimeUnit.MILLISECONDS, 26, i, i2, 0L));
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartWithCancelPolicy(int i, boolean z) {
        markerStartWithCancelPolicy(i, z, 0);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerEnd(int i, int i2, short s, long j, TimeUnit timeUnit) {
        A02(this, Short.valueOf(s), "", timeUnit, 1, i, i2, j);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, int i2, long j, TimeUnit timeUnit, int i3) {
        A02(this, Integer.valueOf(i3), "", timeUnit, 28, i, i2, j);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartForUserFlow(int i, int i2, long j, TimeUnit timeUnit, boolean z) {
        A02(this, Boolean.valueOf(z), "", timeUnit, 18, i, i2, j);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, int i2, String str, String str2) {
        markerStart(i, i2);
        markerAnnotate(i, i2, str, str2);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStartForUserFlow(int i, int i2, boolean z, long j) {
        A01(new C25140zx(Boolean.valueOf(z), Long.valueOf(j), "", TimeUnit.MILLISECONDS, 25, i, i2, 0L));
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, int i2, String str, String str2, long j, TimeUnit timeUnit) {
        markerStart(i, i2, j, timeUnit);
        markerAnnotate(i, i2, str, str2);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, String str, String str2, long j, TimeUnit timeUnit) {
        markerStart(i, 0, j, timeUnit);
        markerAnnotate(i, str, str2);
    }

    @Override // com.facebook.quicklog.LightweightQuickPerformanceLogger
    public void markerStart(int i, int i2, long j, TimeUnit timeUnit) {
        A02(this, Boolean.TRUE, "", timeUnit, 0, i, i2, j);
    }
}
