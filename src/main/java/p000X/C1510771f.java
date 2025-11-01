package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: X.71f */
/* loaded from: classes4.dex */
public final class C1510771f implements TextWatcher {
    public C1511471m A00;
    public final LinkedList A01;

    public C1510771f(TextWatcher... textWatcherArr) {
        LinkedList linkedList = new LinkedList();
        this.A01 = linkedList;
        AbstractC11850Vz.A06(linkedList, textWatcherArr);
    }

    public final void A00(TextWatcher textWatcher) {
        C24750yX.A0G(textWatcher, 0);
        this.A01.addLast(textWatcher);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C24750yX.A0G(editable, 0);
        C1511471m c1511471m = this.A00;
        if (c1511471m != null && !c1511471m.A02.BaJ()) {
            Iterator it = c1511471m.A04.iterator();
            while (it.hasNext()) {
                c1511471m.A01.markerPoint(((Number) it.next()).intValue(), -599342816, "afterTextChanged_start");
            }
        }
        Iterator it2 = this.A01.iterator();
        while (it2.hasNext()) {
            ((TextWatcher) it2.next()).afterTextChanged(editable);
        }
        C1511471m c1511471m2 = this.A00;
        if (c1511471m2 == null || c1511471m2.A02.BaJ()) {
            return;
        }
        Iterator it3 = c1511471m2.A04.iterator();
        while (it3.hasNext()) {
            c1511471m2.A01.markerEnd(((Number) it3.next()).intValue(), -599342816, (short) 2);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C24750yX.A0G(charSequence, 0);
        C1511471m c1511471m = this.A00;
        if (c1511471m != null && !c1511471m.A02.BaJ()) {
            Iterator it = c1511471m.A04.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                QuickPerformanceLogger quickPerformanceLogger = c1511471m.A01;
                quickPerformanceLogger.markerStart(iIntValue, -599342816, "THREAD_VIEW_IMPL", "STAX");
                String str = c1511471m.A03;
                if (str == null) {
                    str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                }
                quickPerformanceLogger.markerAnnotate(iIntValue, -599342816, "thread_type", str);
            }
        }
        Iterator it2 = this.A01.iterator();
        while (it2.hasNext()) {
            ((TextWatcher) it2.next()).beforeTextChanged(charSequence, i, i2, i3);
        }
        C1511471m c1511471m2 = this.A00;
        if (c1511471m2 == null || c1511471m2.A02.BaJ()) {
            return;
        }
        Iterator it3 = c1511471m2.A04.iterator();
        while (it3.hasNext()) {
            c1511471m2.A01.markerPoint(((Number) it3.next()).intValue(), -599342816, "beforeTextChanged_end");
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C24750yX.A0G(charSequence, 0);
        C1511471m c1511471m = this.A00;
        if (c1511471m != null) {
            int i4 = i3 - i2;
            if (!c1511471m.A02.BaJ()) {
                Iterator it = c1511471m.A04.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    QuickPerformanceLogger quickPerformanceLogger = c1511471m.A01;
                    quickPerformanceLogger.markerPoint(iIntValue, -599342816, "TEXT_RENDERED");
                    quickPerformanceLogger.markerAnnotate(iIntValue, -599342816, "count", i4);
                    Map map = c1511471m.A00;
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            quickPerformanceLogger.markerAnnotate(iIntValue, -599342816, (String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                }
            }
        }
        Iterator it2 = this.A01.iterator();
        while (it2.hasNext()) {
            ((TextWatcher) it2.next()).onTextChanged(charSequence, i, i2, i3);
        }
        C1511471m c1511471m2 = this.A00;
        if (c1511471m2 == null || c1511471m2.A02.BaJ()) {
            return;
        }
        Iterator it3 = c1511471m2.A04.iterator();
        while (it3.hasNext()) {
            c1511471m2.A01.markerPoint(((Number) it3.next()).intValue(), -599342816, "onTextChanged_end");
        }
    }
}
