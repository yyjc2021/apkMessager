package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate;
import com.facebook.inject.FbInjector;
import com.facebook.traffic.nts.TasosInterface;
import com.facebook.traffic.nts.tasos.bwemanager.BWEManagerV2;

/* renamed from: X.5bC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC115055bC {
    public static boolean A01;
    public static boolean A02;
    public static final C96514fa A04 = AbstractC96244f4.A00(C18N.A0D(), new C96224f2(C0RG.A01, "android_device"));
    public static final Handler A03 = AnonymousClass001.A09();
    public static long A00 = 10000;
    public static final Runnable A05 = new Runnable() { // from class: X.5bD
        public static final String __redex_internal_original_name = "FBBweRelay$task$1";

        @Override // java.lang.Runnable
        public void run() {
            TasosInterface tasosInterface;
            BWEManagerV2 bWEManager;
            Long bandwidthEstimate;
            try {
                boolean z = AbstractC115055bC.A01;
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                if (AbstractC115055bC.A02 && (tasosInterface = TasosInterface.Companion._instance) != null && (bWEManager = tasosInterface.getBWEManager()) != null && (bandwidthEstimate = bWEManager.getFbFeedEstimateSnapshot().getBandwidthEstimate()) != null) {
                    AbstractC115055bC.A04.A00(EnumC96304fB.A0U, String.valueOf(bandwidthEstimate.longValue()));
                }
                if (AbstractC115055bC.A01) {
                    VideoBandwidthEstimate videoBandwidthEstimateA04 = C115075bE.A04.A00().A04(null);
                    long estimatedBitrate = videoBandwidthEstimateA04.getEstimatedBitrate(450000L, 25, null);
                    long estimatedBitrate2 = videoBandwidthEstimateA04.getEstimatedBitrate(450000L, 50, null);
                    long estimatedBitrate3 = videoBandwidthEstimateA04.getEstimatedBitrate(450000L, 75, null);
                    C96514fa c96514fa = AbstractC115055bC.A04;
                    c96514fa.A00(EnumC96304fB.A07, String.valueOf(estimatedBitrate));
                    c96514fa.A00(EnumC96304fB.A09, String.valueOf(estimatedBitrate2));
                    c96514fa.A00(EnumC96304fB.A06, String.valueOf(estimatedBitrate3));
                }
            } finally {
                AbstractC115055bC.A03.postDelayed(this, AbstractC115055bC.A00);
            }
        }
    };
}
