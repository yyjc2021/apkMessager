package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8qt */
/* loaded from: classes5.dex */
public final class C186958qt {
    public int A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C4BO A0C;
    public AbstractC191298zS A0D;
    public Set A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public int[] A0J;

    public static final QuickPerformanceLogger A00(C186958qt c186958qt) {
        return C273418w.A0C(c186958qt.A07);
    }

    public static final C8oM A01(C186958qt c186958qt) {
        return (C8oM) c186958qt.A08.A00.get();
    }

    public static final void A02(C186958qt c186958qt) {
        if ((!"".equals(((C40531pn) ((C49W) c186958qt.A03.get())).A0j) && c186958qt.A0H && c186958qt.A0I) || C273418w.A0B(c186958qt.A06).Ac7(AbstractC103204s7.A0N, false)) {
            A03(c186958qt, 16252929);
            c186958qt.A0H = false;
            c186958qt.A0I = false;
        }
    }

    public static final void A03(C186958qt c186958qt, int i) {
        String str;
        ArrayList arrayList;
        CallModel callModelA00 = C8QN.A00(c186958qt.A02);
        int size = (callModelA00 == null || (arrayList = callModelA00.remoteParticipants) == null) ? 0 : arrayList.size();
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c186958qt.A07);
        C0M4 c0m4 = c186958qt.A03;
        quickPerformanceLoggerA0C.markerAnnotate(i, "local_call_id", ((C40531pn) ((C49W) c0m4.get())).A0j);
        C273418w.A0C(c186958qt.A07).markerAnnotate(i, "is_group_call", size > 1);
        RtcCallStartParams rtcCallStartParams = ((C40531pn) ((C49W) c0m4.get())).A08;
        if (rtcCallStartParams == null || (str = rtcCallStartParams.A0H) == null) {
            str = "";
        }
        if (str.length() != 0) {
            C273418w.A0C(c186958qt.A07).markerAnnotate(i, "call_trigger", str);
        }
        A05(c186958qt, i, (short) 2);
    }

    public static final void A04(C186958qt c186958qt, int i) {
        String str;
        ArrayList arrayList;
        CallModel callModelA00 = C8QN.A00(c186958qt.A02);
        int size = (callModelA00 == null || (arrayList = callModelA00.remoteParticipants) == null) ? 0 : arrayList.size();
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c186958qt.A07);
        C0M4 c0m4 = c186958qt.A03;
        quickPerformanceLoggerA0C.markerAnnotate(16252930, i, "local_call_id", ((C40531pn) ((C49W) c0m4.get())).A0j);
        C273418w.A0C(c186958qt.A07).markerAnnotate(16252930, i, "is_group_call", size > 1);
        RtcCallStartParams rtcCallStartParams = ((C40531pn) ((C49W) c0m4.get())).A08;
        if (rtcCallStartParams == null || (str = rtcCallStartParams.A0H) == null) {
            str = "";
        }
        if (str.length() != 0) {
            C273418w.A0C(c186958qt.A07).markerAnnotate(16252930, i, "call_trigger", str);
        }
        if (C273418w.A0C(c186958qt.A07).isMarkerOn(16252930, i)) {
            C273418w.A0C(c186958qt.A07).markerEnd(16252930, i, (short) 2);
        }
    }

    public static final void A05(C186958qt c186958qt, int i, short s) {
        if (C273418w.A0C(c186958qt.A07).isMarkerOn(i)) {
            C273418w.A0C(c186958qt.A07).markerEnd(i, s);
        }
    }

    public static final void A06(C186958qt c186958qt, String str, int i) {
        if (C273418w.A0C(c186958qt.A07).isMarkerOn(16252930, i)) {
            C273418w.A0C(c186958qt.A07).markerAnnotate(16252930, i, "cancel_reason", str);
            if (C273418w.A0C(c186958qt.A07).isMarkerOn(16252930, i)) {
                C273418w.A0C(c186958qt.A07).markerEnd(16252930, i, (short) 4);
            }
        }
    }

    public static void A07(C186958qt c186958qt, String str, String str2, int i) {
        A00(c186958qt).markerAnnotate(16252930, i, "local_call_id", str);
        if (str2 != null) {
            A00(c186958qt).markerAnnotate(16252930, i, "server_info_data", str2);
        }
    }

    public static final void A08(C186958qt c186958qt, Function1 function1, long j) {
        Integer numValueOf = Integer.valueOf((int) (j & KeyPairVersion.UINT32MAX));
        if (A09(c186958qt, numValueOf, 16260658)) {
            function1.invoke(numValueOf);
        }
    }

    public static final boolean A09(C186958qt c186958qt, Integer num, int i) {
        if (num == null) {
            return false;
        }
        return C273418w.A0C(c186958qt.A07).isMarkerOn(i, num.intValue());
    }

    public final void A0A() {
        C8oM.A02(this).Bip("InCallActivity_newIntent", null);
    }

    public final void A0B(ThreadKey threadKey, boolean z) {
        C273418w.A0C(this.A07).markerStart(16252929);
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A07);
        Integer numAmN = ((C125145uo) C273418w.A0D(this.A0B)).A00().AmN();
        Integer num = C0RG.A00;
        quickPerformanceLoggerA0C.markerAnnotate(16252929, "is_cold", C18O.A1W(numAmN, num));
        C273418w.A0C(this.A07).markerAnnotate(16252929, "engine_variant", "new_stack");
        C273418w.A0C(this.A07).markerAnnotate(16252929, "is_async_engine", ((C125145uo) C273418w.A0D(this.A0B)).A01);
        C273418w.A0C(this.A07).markerTag(16252929, z ? "video" : "audio");
        if (((C125145uo) C273418w.A0D(this.A0B)).A00().AmN() == num && C18N.A1X(C1CO.A08(), 36319385916292391L)) {
            C273418w.A0C(this.A07).markerStart(51592696, false);
        }
        C273418w.A0C(this.A07).markerAnnotate(16252929, "is_e2ee", threadKey != null ? threadKey.A15() : false);
    }

    public final void A0C(String str, String str2) {
        MarkerEditor markerEditorWithMarker = C273418w.A0C(this.A07).withMarker(16252929);
        markerEditorWithMarker.annotate("fail_reason", str2);
        markerEditorWithMarker.annotate("fail_source", str);
        markerEditorWithMarker.markerEditingCompleted();
        C273418w.A0C(this.A07).markEvent(16252929, str, 3);
        A05(this, 16252929, (short) 87);
    }

    public final void A0D(boolean z) {
        CallModel callModelA00 = C8QN.A00(this.A02);
        C273418w.A0C(this.A07).markerStart(16252964);
        C273418w.A0C(this.A07).markerAnnotate(16252964, "user_initiated", z);
        C273418w.A0C(this.A07).markerAnnotate(16252964, "is_group_call", C8R2.A0L(callModelA00));
    }
}
