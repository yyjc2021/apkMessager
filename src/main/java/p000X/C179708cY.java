package p000X;

import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8cY */
/* loaded from: classes5.dex */
public final class C179708cY {
    public final C273418w A00 = C273518x.A00(16494);

    public static final QuickPerformanceLogger A00(C179708cY c179708cY) {
        return (QuickPerformanceLogger) c179708cY.A00.A00.get();
    }

    @NeverInline
    public static void A01(C179708cY c179708cY, String str, int i) {
        A00(c179708cY).markerAnnotate(i, C18M.A00(75), str);
    }

    public final void A02() {
        if (A00(this).isMarkerOn(947008942)) {
            A00(this).markerEnd(947008942, (short) 3);
        }
    }

    public final void A03() {
        if (A00(this).isMarkerOn(947009982)) {
            A00(this).markerDrop(947009982);
        }
    }

    public final void A04(GroupInviteLinkData groupInviteLinkData) {
        A00(this).markerStart(946996509, true);
        FLX flx = groupInviteLinkData.A04;
        A01(this, flx == FLX.A06 ? "social" : flx == FLX.A05 ? "broadcast" : "default", 946996509);
        A00(this).markerAnnotate(946996509, "requires_admin_approval", groupInviteLinkData.A0N);
        A00(this).markerAnnotate(946996509, "query_type", "MSYS");
        A00(this).markerAnnotate(946996509, "is_channel_preview", ConstantsKt.CAMERA_ID_FRONT);
    }

    public final void A05(ThreadKey threadKey) {
        A00(this).markerStart(946996509, true);
        A01(this, threadKey.A06 == C2M9.A0S ? "social" : threadKey.A1J() ? "broadcast" : "default", 946996509);
        A00(this).markerAnnotate(946996509, "is_channel_preview", ConstantsKt.CAMERA_ID_BACK);
    }

    @NeverInline
    public final void A06(ThreadKey threadKey, String str) {
        if (A00(this).isMarkerOn(947008942)) {
            A00(this).markerPoint(947008942, str);
            A01(this, threadKey.A1J() ? "broadcast" : "social", 947008942);
        }
    }

    public final void A07(ThreadKey threadKey, String str) {
        if (A00(this).isMarkerOn(947008942)) {
            A00(this).markerPoint(947008942, str);
            String str2 = threadKey.A1J() ? "broadcast" : "social";
            A00(this).markerAnnotate(947008942, "is_thread_preview_loaded", true);
            A01(this, str2, 947008942);
        }
    }

    public final void A08(ThreadKey threadKey, String str) {
        if (A00(this).isMarkerOn(947008942) && threadKey != null && threadKey.A18()) {
            String str2 = threadKey.A1J() ? "broadcast" : "social";
            A00(this).markerPoint(947008942, str);
            A01(this, str2, 947008942);
        }
    }

    public final void A09(ThreadViewParams threadViewParams, String str) {
        if (!A00(this).isMarkerOn(947008942) || threadViewParams == null) {
            return;
        }
        String str2 = threadViewParams.A0D == FKV.A02 ? "broadcast" : "social";
        A00(this).markerPoint(947008942, str);
        A01(this, str2, 947008942);
    }

    public final void A0A(String str) {
        A00(this).markerStart(947009982, true);
        A00(this).markerAnnotate(947009982, "join_entry_point", str);
        A00(this).markerAnnotate(947009982, "query_type", "MSYS");
    }

    @NeverInline
    public final void A0B(String str) {
        if (A00(this).isMarkerOn(947008942)) {
            A00(this).markerPoint(947008942, str);
        }
    }

    public final void A0C(String str) {
        A00(this).markerAnnotate(947009982, "error", str);
        A00(this).markerEnd(947009982, (short) 3);
    }

    public final void A0D(boolean z, String str) {
        short s;
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        if (z) {
            s = 2;
        } else {
            if (str == null) {
                str = "";
            }
            quickPerformanceLoggerA00.markerAnnotate(946996509, "error", str);
            quickPerformanceLoggerA00 = A00(this);
            s = 3;
        }
        quickPerformanceLoggerA00.markerEnd(946996509, s);
    }
}
