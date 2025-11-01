package p000X;

import android.os.Looper;
import android.os.SystemClock;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Functions$FunctionForMapNoDefault;
import com.google.common.collect.ByFunctionOrdering;
import com.google.common.collect.CompoundOrdering;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSortedMap;
import com.google.common.collect.NaturalOrdering;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import redex.C$StoreFenceHelper;

/* renamed from: X.5ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC125115ug {
    public static ImmutableList A00(List list) {
        Collections.sort(list, new C187398ri(3));
        ImmutableList.Builder builder = ImmutableList.builder();
        if (!list.isEmpty()) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                Object key = entryA13.getKey();
                long jA07 = AnonymousClass001.A07(entryA13.getValue());
                if (!(key instanceof FutureTask) || !((FutureTask) key).isDone()) {
                    builder.add((Object) AbstractC10760Rg.A0u("", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, key == null ? "null task" : AbstractC10760Rg.A0k(C08390Fa.A01(key), " - ", AnonymousClass001.A0Y(key)), jUptimeMillis - jA07));
                }
            }
        }
        return builder.build();
    }

    public static RejectedExecutionException A01(String str, Collection collection, List list, List list2, int i) {
        Integer numValueOf = Integer.valueOf(collection.size());
        Integer numValueOf2 = Integer.valueOf(i);
        ImmutableList immutableListA00 = A00(list);
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String strA0k = next == null ? "null task" : AbstractC10760Rg.A0k(C08390Fa.A01(next), " - ", AnonymousClass001.A0Y(next));
            Number number = (Number) mapA0w.get(strA0k);
            int iIntValue = 1;
            if (number != null) {
                iIntValue = number.intValue() + 1;
            }
            AnonymousClass001.A1E(strA0k, mapA0w, iIntValue);
        }
        NaturalOrdering naturalOrdering = NaturalOrdering.A02;
        Functions$FunctionForMapNoDefault functions$FunctionForMapNoDefault = new Functions$FunctionForMapNoDefault();
        functions$FunctionForMapNoDefault.map = mapA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s queue is full, size=%d, max_tasks=%d, running tasks=%s, queued tasks=%s", str, numValueOf, numValueOf2, immutableListA00, ImmutableSortedMap.A05(new CompoundOrdering(new ByFunctionOrdering(functions$FunctionForMapNoDefault, naturalOrdering).A03(), naturalOrdering), mapA0w));
        if (list2 != null) {
            strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s, other running tasks=%s", strLocaleSafe, A00(list2));
        }
        RejectedExecutionException rejectedExecutionException = new RejectedExecutionException(strLocaleSafe);
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Thread thread = Looper.getMainLooper().getThread();
        allStackTraces.put(thread, thread.getStackTrace());
        for (StackTraceElement stackTraceElement : rejectedExecutionException.getStackTrace()) {
            arrayListA0t.add(stackTraceElement);
        }
        Iterator itA12 = AnonymousClass001.A12(allStackTraces);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Thread thread2 = (Thread) entryA13.getKey();
            arrayListA0t.add(new StackTraceElement("--- RejectedExecutionException stack trace --- thread --> ", thread2.getName(), thread2.getState().toString(), 1));
            for (StackTraceElement stackTraceElement2 : (StackTraceElement[]) entryA13.getValue()) {
                arrayListA0t.add(stackTraceElement2);
            }
        }
        rejectedExecutionException.setStackTrace((StackTraceElement[]) arrayListA0t.toArray(new StackTraceElement[arrayListA0t.size()]));
        return rejectedExecutionException;
    }
}
