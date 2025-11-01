package p000X;

import android.os.RemoteException;
import android.widget.FrameLayout;
import androidx.media3.common.Timeline;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.OsG, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51388OsG extends FrameLayout {
    public InterfaceC44634Kzt A00;

    public final void A00() {
        C54037Qmk c54037Qmk;
        InterfaceC44634Kzt interfaceC44634Kzt = this.A00;
        if (interfaceC44634Kzt == null || (c54037Qmk = ((KPF) interfaceC44634Kzt).A00) == null) {
            return;
        }
        C54037Qmk.A00(c54037Qmk).A0V(XplatRemoteAsset.UNKNOWN, 0.0f);
    }

    public final void A01() {
        C54037Qmk c54037Qmk;
        InterfaceC44634Kzt interfaceC44634Kzt = this.A00;
        if (interfaceC44634Kzt == null || (c54037Qmk = ((KPF) interfaceC44634Kzt).A00) == null) {
            return;
        }
        C54037Qmk.A00(c54037Qmk).A0V(XplatRemoteAsset.UNKNOWN, 1.0f);
    }

    public final void A02(long j) {
        KPF kpf;
        C54037Qmk c54037Qmk;
        C116755eB c116755eB;
        C4D0 c4d0;
        InterfaceC44634Kzt interfaceC44634Kzt = this.A00;
        if (interfaceC44634Kzt == null || (c54037Qmk = (kpf = (KPF) interfaceC44634Kzt).A00) == null) {
            return;
        }
        C50950OhW c50950OhW = C54037Qmk.A00(c54037Qmk).A0H;
        try {
            C118835ih c118835ih = c50950OhW.A0E;
            if (!c118835ih.A0W()) {
                C118835ih.A0A(c118835ih, "Before isSeekable, service player was evicted. Skip refreshing service player state", new Object[0]);
                return;
            }
            C118845ii c118845iiA00 = C50950OhW.A00(c50950OhW).A0g.A00(c118835ih.A0W);
            if (c118845iiA00 == null || (c116755eB = c118845iiA00.A1N) == null) {
                return;
            }
            C7AQ c7aq = (C7AQ) c116755eB.A03;
            Timeline timelineAi2 = c7aq.Ai2();
            if (timelineAi2.A0D()) {
                return;
            }
            if (AbstractC93744aC.A0B(c7aq.A00, timelineAi2, c7aq.Ahj()).A0F) {
                C54037Qmk c54037Qmk2 = kpf.A00;
                if (c54037Qmk2 != null) {
                    c54037Qmk2.A0D[c54037Qmk2.A00 % 2].A00(j);
                }
                C54037Qmk c54037Qmk3 = kpf.A00;
                if (c54037Qmk3 == null || C54037Qmk.A00(c54037Qmk3).A0X() || (c4d0 = kpf.A02) == null) {
                    return;
                }
                AbstractC42681u7.A02(null, null, new C43334Kdb(kpf, null, 22), c4d0, 3);
            }
        } catch (RemoteException e) {
            C118835ih.A09(c50950OhW.A0E, "Error occurs while selectSubtitle", e, new Object[0]);
        }
    }

    public final void A03(Integer num, String str, String str2, int i, int i2, boolean z) {
        boolean zA0V = C24750yX.A0V(str, str2);
        InterfaceC44634Kzt interfaceC44634Kzt = this.A00;
        if (interfaceC44634Kzt != null) {
            KPF kpf = (KPF) interfaceC44634Kzt;
            if (num != null) {
                C18960nH.A0F("FacebookMetaAiVideoPlayer", "Resize mode not supported");
            }
            C54037Qmk c54037Qmk = kpf.A00;
            if (c54037Qmk != null) {
                c54037Qmk.A08 = zA0V;
            }
            C53475QIz c53475QIz = new C53475QIz(str2, str, str);
            C24750yX.A0G(C0RG.A0C, zA0V ? 1 : 0);
            C54037Qmk c54037Qmk2 = kpf.A00;
            C132016Je c132016JeA00 = Q80.A00(c54037Qmk2 != null ? new R4D(c54037Qmk2) : null, c53475QIz, "", i, i2, z);
            Integer num2 = C0RG.A00(3)[2];
            C24750yX.A0C(num2);
            BTS bts = new BTS(c132016JeA00, num2);
            C54037Qmk c54037Qmk3 = kpf.A00;
            if (c54037Qmk3 != null) {
                c54037Qmk3.A06(bts);
            }
        }
    }
}
