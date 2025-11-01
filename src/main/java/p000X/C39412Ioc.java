package p000X;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* renamed from: X.Ioc */
/* loaded from: classes8.dex */
public final class C39412Ioc extends AbstractC56275RzR implements InterfaceC44802L6g {
    public OGO A00;
    public C41585Jk1 A01;
    public AbstractC56274RzQ A02;
    public C142236l4 A03;

    public static final void A00(C39412Ioc c39412Ioc) {
        AbstractC56274RzQ abstractC56274RzQ = c39412Ioc.A02;
        if (abstractC56274RzQ != null) {
            abstractC56274RzQ.onLoggerEnded(c39412Ioc, null);
        }
        c39412Ioc.A02 = null;
        C41585Jk1 c41585Jk1 = c39412Ioc.A01;
        OGO ogo = c39412Ioc.A00;
        if (ogo == null) {
            throw AnonymousClass001.A0L("Command must not be null");
        }
        c41585Jk1.A00.removeCallbacksAndMessages(ogo);
    }

    @Override // p000X.AbstractC56275RzR
    public void A08() {
        C142236l4 c142236l4 = this.A03;
        C06E c06e = AbstractC41991JtM.A01;
        C24750yX.A0G(c142236l4, 1);
        int i = c142236l4.A06;
        Map map = AbstractC41991JtM.A00;
        synchronized (map) {
            long jNow = AwakeTimeSinceBootClock.INSTANCE.now();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                J9G j9g = (J9G) entryA13.getKey();
                List list = (List) entryA13.getValue();
                Integer num = j9g.A00;
                Integer numValueOf = Integer.valueOf(i);
                if ((numValueOf != null && C24750yX.areEqual(num, numValueOf)) || num == null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj : list) {
                        if (((J9F) obj).A00 <= jNow) {
                            arrayListA0t.add(obj);
                        }
                    }
                    Iterator it = arrayListA0t.iterator();
                    Object obj2 = null;
                    if (it.hasNext()) {
                        Long lValueOf = Long.valueOf(((J9F) it.next()).A00);
                        while (it.hasNext()) {
                            Long lValueOf2 = Long.valueOf(((J9F) it.next()).A00);
                            if (lValueOf.compareTo(lValueOf2) < 0) {
                                lValueOf = lValueOf2;
                            }
                        }
                        if (lValueOf != null) {
                            long jLongValue = lValueOf.longValue();
                            ListIterator listIterator = arrayListA0t.listIterator(arrayListA0t.size());
                            while (true) {
                                if (!listIterator.hasPrevious()) {
                                    break;
                                }
                                Object objPrevious = listIterator.previous();
                                if (((J9F) objPrevious).A00 == jLongValue) {
                                    obj2 = objPrevious;
                                    break;
                                }
                            }
                            J9F j9f = (J9F) obj2;
                            if (j9f != null) {
                                Object obj3 = j9f.A01;
                                String str = j9g.A01;
                                if (obj3 instanceof String) {
                                    markerAnnotate(c142236l4, str, (String) obj3);
                                } else if (obj3 instanceof Integer) {
                                    markerAnnotate(c142236l4, str, AnonymousClass001.A01(obj3));
                                } else if (obj3 instanceof Long) {
                                    markerAnnotate(c142236l4, str, AnonymousClass001.A07(obj3));
                                } else if (obj3 instanceof Double) {
                                    markerAnnotate(c142236l4, str, ((Number) obj3).doubleValue());
                                } else if (obj3 instanceof Boolean) {
                                    markerAnnotate(c142236l4, str, AnonymousClass001.A1U(obj3));
                                }
                            }
                        }
                    }
                }
            }
        }
        C06E c06e2 = AbstractC41991JtM.A01;
        synchronized (c06e2) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator<E> it2 = c06e2.iterator();
            while (it2.hasNext()) {
                JAA jaa = (JAA) it2.next();
                Integer num2 = jaa.A02;
                Integer numValueOf2 = Integer.valueOf(i);
                if ((numValueOf2 != null && C24750yX.areEqual(num2, numValueOf2)) || num2 == null) {
                    Long l = c142236l4.A02;
                    long jLongValue2 = l != null ? l.longValue() : 0L;
                    long j = jaa.A00;
                    if (jLongValue2 < j) {
                        Boolean bool = jaa.A01;
                        if (C24750yX.areEqual(bool, true)) {
                            String str2 = jaa.A03;
                            if (!C24750yX.areEqual(linkedHashMapA10.get(str2), true)) {
                                linkedHashMapA10.put(str2, true);
                                markerPointStart(c142236l4, j, str2, null);
                            }
                        } else if (C24750yX.areEqual(bool, false)) {
                            String str3 = jaa.A03;
                            if (C24750yX.areEqual(linkedHashMapA10.get(str3), true)) {
                                markerPointEnd(c142236l4, j, str3, null);
                                linkedHashMapA10.put(str3, false);
                            }
                        } else {
                            markerPoint(c142236l4, j, jaa.A03, null, null);
                        }
                    }
                }
            }
        }
    }

    public void A09() {
        AbstractC56274RzQ abstractC56274RzQ = this.A02;
        if (abstractC56274RzQ == null || !abstractC56274RzQ.onLoggerStarted(this, null)) {
            return;
        }
        C142236l4 c142236l4 = this.A03;
        C24750yX.A0G(c142236l4, 0);
        super.A01.startForUserFlow(c142236l4, -1L, this);
        C41585Jk1 c41585Jk1 = this.A01;
        OGO ogo = this.A00;
        Handler handler = c41585Jk1.A00;
        C24750yX.A0G(ogo, 0);
        handler.postAtTime(new MEO(ogo), ogo, SystemClock.uptimeMillis() + 120000);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public Integer getInstanceKey() {
        return Integer.valueOf(this.A03.A06);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public EnumC142226l3 getMarkerStatus() {
        C142236l4 c142236l4 = this.A03;
        C24750yX.A0G(c142236l4, 0);
        return super.A01.getMarkerStatus(c142236l4);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public Long getStartTimestamp() {
        return this.A03.A02;
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public boolean isMarkerOn() {
        C142236l4 c142236l4 = this.A03;
        C24750yX.A0G(c142236l4, 0);
        return super.A01.isMarkerOn(c142236l4);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onAppBackgrounded(long j) {
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onEndFlowCancel(String str) {
        C142236l4 c142236l4 = this.A03;
        markerAnnotate(c142236l4, "end_reason", str);
        C24750yX.A0G(c142236l4, 0);
        super.A01.cancelForUserFlow(c142236l4, str, this);
        A00(this);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onEndFlowFail(String str) {
        C24750yX.A0G(str, 0);
        C142236l4 c142236l4 = this.A03;
        markerAnnotate(c142236l4, "fail_reason", str);
        C24750yX.A0G(c142236l4, 0);
        super.A01.failForUserFlow(c142236l4, str, this);
        A00(this);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onEndFlowTimeout(String str) {
        C24750yX.A0G(str, 0);
        C142236l4 c142236l4 = this.A03;
        C24750yX.A0G(c142236l4, 0);
        super.A01.timeoutForUserFlow(c142236l4, str, this);
        A00(this);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onLogClickEnd() {
    }
}
