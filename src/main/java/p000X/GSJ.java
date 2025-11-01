package p000X;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class GSJ {
    public static int A05 = 1;
    public static GSJ A06;
    public static final Map A07 = AnonymousClass001.A0w();
    public final int A00;
    public final String A02;
    public final Set A03 = AnonymousClass001.A0x();
    public final QuickPerformanceLogger A01 = (QuickPerformanceLogger) C272118f.A01(16494);
    public final ScheduledExecutorService A04 = (ScheduledExecutorService) C272118f.A01(16427);

    public GSJ(String str, int i) {
        this.A02 = str;
        this.A00 = i;
    }

    public static synchronized GSJ A00(Context context, FKA fka, String str, long j, long j2) {
        GSJ gsj;
        if (TextUtils.isEmpty(str) || j < 1) {
            gsj = A06;
            if (gsj == null) {
                gsj = new GSJ("", 0);
                A06 = gsj;
            }
        } else {
            int i = A05;
            A05 = i + 1;
            gsj = new GSJ(str, i);
            AbstractC93744aC.A17(context);
            gsj.A03.addAll(fka.steps);
            QuickPerformanceLogger quickPerformanceLogger = gsj.A01;
            int i2 = gsj.A00;
            quickPerformanceLogger.markerStart(50796197, i2, (j - SystemClock.elapsedRealtime()) + quickPerformanceLogger.currentMonotonicTimestamp(), TimeUnit.MILLISECONDS);
            MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(50796197, i2);
            markerEditorWithMarker.annotate(C18M.A00(2072), fka.name);
            markerEditorWithMarker.annotate("interaction_id", str);
            markerEditorWithMarker.annotate("provider_name", "messenger");
            markerEditorWithMarker.markerEditingCompleted();
            gsj.A04.schedule(new HBB(gsj), j2, TimeUnit.SECONDS);
            A07.put(str, gsj);
        }
        return gsj;
    }

    public static synchronized GSJ A01(String str) {
        GSJ gsj;
        Map map = A07;
        if (map.containsKey(str)) {
            gsj = (GSJ) map.get(str);
        } else {
            gsj = A06;
            if (gsj == null) {
                gsj = new GSJ("", 0);
                A06 = gsj;
            }
        }
        return gsj;
    }

    private void A02(EnumC32442FKj enumC32442FKj) {
        int i = this.A00;
        if (i != 0) {
            Set set = this.A03;
            set.remove(enumC32442FKj);
            if (set.isEmpty()) {
                this.A01.markerEnd(50796197, i, (short) 2);
                A07.remove(this.A02);
            }
        }
    }

    public void A03() {
        EnumC32442FKj enumC32442FKj = EnumC32442FKj.ActionCompleted;
        int i = this.A00;
        if (i == 0 || !this.A03.contains(enumC32442FKj)) {
            return;
        }
        this.A01.markerPoint(50796197, i, "action_completed");
        A02(enumC32442FKj);
    }

    public void A04() {
        EnumC32442FKj enumC32442FKj = EnumC32442FKj.RequestInitiated;
        int i = this.A00;
        if (i == 0 || !this.A03.contains(enumC32442FKj)) {
            return;
        }
        this.A01.markerPoint(50796197, i, "action_initiated");
        A02(enumC32442FKj);
    }

    public void A05() {
        EnumC32442FKj enumC32442FKj = EnumC32442FKj.RequestReceived;
        int i = this.A00;
        if (i == 0 || !this.A03.contains(enumC32442FKj)) {
            return;
        }
        this.A01.markerPoint(50796197, i, "request_received");
        A02(enumC32442FKj);
    }

    @NeverInline
    public void A06(String str) {
        int i = this.A00;
        if (i != 0) {
            A07.remove(this.A02);
            QuickPerformanceLogger quickPerformanceLogger = this.A01;
            MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(50796197, i);
            markerEditorWithMarker.point("action_completed");
            markerEditorWithMarker.annotate("failure_reason", str);
            markerEditorWithMarker.markerEditingCompleted();
            quickPerformanceLogger.markerEnd(50796197, i, (short) 3);
        }
    }

    public void A07(String str) {
        EnumC32442FKj enumC32442FKj = EnumC32442FKj.ActionIdSet;
        int i = this.A00;
        if (i == 0 || !this.A03.contains(enumC32442FKj)) {
            return;
        }
        this.A01.markerAnnotate(50796197, i, "action_id", str);
        A02(enumC32442FKj);
    }
}
