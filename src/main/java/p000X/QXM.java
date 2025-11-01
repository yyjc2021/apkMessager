package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QXM {
    public C51316OqH A00;
    public InterfaceC55860RrE A01;
    public C52816Ptu A02;
    public QNL A03;
    public InterfaceC55736Rnb A04;
    public EnumC52195Pfc A05;
    public String A06;
    public String A07;
    public String A08;
    public Map A09;

    public static final void A00(P12 p12, QRb qRb, QXM qxm, String str) {
        A01(p12, qxm, C0RG.A0u, str);
        try {
            C51316OqH c51316OqH = qxm.A00;
            HashMap mapA12 = AbstractC50863Ofy.A12(c51316OqH.A0F);
            mapA12.put("X-MediaAccuracy-TimestampUs", String.valueOf(p12.A00));
            String str2 = p12.A05;
            if (!C24750yX.areEqual(str2, ConstantsKt.CAMERA_ID_FRONT)) {
                mapA12.put("X-Player-Session-Id", str2);
            }
            mapA12.put("X-Media-Id", str);
            Map map = qxm.A09;
            Object obj = map.get("media_features");
            if (obj != null) {
                mapA12.put("X-Media-Features", obj);
            }
            mapA12.put("X-Source-Type", qxm.A06);
            String strA00 = Q8Y.A00(p12.A02);
            mapA12.put("X-Snapshot-Type", strA00);
            mapA12.put("x-media-accuracy-tags", p12.A07);
            map.put("snapshot_type", strA00);
            mapA12.remove("devserver-forward-host");
            mapA12.remove("enable-video-processing-forwarding");
            mapA12.remove("xpv_override");
            mapA12.remove("usc_encoding_override");
            mapA12.remove("X-Instagram-Rupload-Params");
            mapA12.putAll(C54085QoJ.A01(qxm.A04, qxm.A05, qxm.A08));
            C51313OqE c51313OqE = new C51313OqE(c51316OqH);
            c51313OqE.A03(EnumC44931LCz.A13);
            c51313OqE.A0E = mapA12;
            qxm.A01.DBu(new C51316OqH(c51313OqE), new C44926LCt(AnonymousClass001.A0G(p12.A03), p12.A04), new R4V(p12, qRb, qxm, str));
        } catch (Throwable th) {
            qRb.A03(p12.A03);
            qxm.A02.A00(p12, C0RG.A1G, str, "Upload trigger failure", th, qxm.A09);
        }
    }

    public static final void A01(P12 p12, QXM qxm, Integer num, String str) {
        qxm.A02.A00(p12, num, str, null, null, qxm.A09);
    }
}
