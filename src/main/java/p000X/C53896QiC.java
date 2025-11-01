package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.QiC */
/* loaded from: classes10.dex */
public final class C53896QiC {
    public long A00 = 0;
    public C6JJ A01;
    public VideoPlayerParams A02;
    public C115545c3 A03;
    public Map A04;

    public C53896QiC(C6JJ c6jj, VideoPlayerParams videoPlayerParams, C115545c3 c115545c3) {
        this.A02 = videoPlayerParams;
        this.A03 = c115545c3;
        this.A01 = c6jj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static HashMap A00(int i, int i2, int i3) {
        HashMap mapA0w = AnonymousClass001.A0w();
        AnonymousClass001.A1E("pos", mapA0w, i);
        if (i2 > 0) {
            AnonymousClass001.A1E("stall_count", mapA0w, i2);
            AnonymousClass001.A1E("stall_time", mapA0w, i3);
        }
        return mapA0w;
    }

    public static void A01(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, C53896QiC c53896QiC, String str, Map map, Map map2) throws NumberFormatException {
        Map map3 = c53896QiC.A04;
        if (map3 == null) {
            C6JJ c6jj = c53896QiC.A01;
            String str2 = c53896QiC.A02.A0u;
            C24750yX.A0G(str2, 0);
            map3 = (Map) c6jj.A00.A03(str2);
            c53896QiC.A04 = map3;
            if (map3 == null) {
                return;
            }
        }
        ImmutableMap.Builder builderA15 = ECF.A15();
        builderA15.putAll(map3);
        C2L6 c2l6A0H = new C47P().A0H();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object value = entryA13.getValue();
            boolean z = value instanceof Integer;
            String strA0j = AnonymousClass001.A0j(entryA13);
            if (z) {
                c2l6A0H.A0n(strA0j, AnonymousClass001.A01(value));
            } else {
                c2l6A0H.A0r(strA0j, value.toString());
            }
        }
        builderA15.put("metadata", c2l6A0H);
        if (map2 != null) {
            builderA15.putAll(map2);
        }
        C115545c3 c115545c3 = c53896QiC.A03;
        VideoPlayerParams videoPlayerParams = c53896QiC.A02;
        String str3 = videoPlayerParams.A0u;
        long j = c53896QiC.A00;
        c53896QiC.A00 = 1 + j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        ImmutableMap immutableMapBuild = builderA15.build();
        boolean zA1Z = AbstractC22357AkI.A1Z(str3);
        AbstractC22360AkL.A1P(playerOrigin, c6i3);
        C24750yX.A0G(c77173i9, 8);
        C2R7 c2r7 = new C2R7(str);
        c2r7.A0E(TraceFieldType.AdhocEventName, AbstractC93754aD.A0t(AbstractC93734aB.A18(str, 11)));
        c2r7.A0E("trace_id", ConstantsKt.CAMERA_ID_FRONT);
        c2r7.A0D("event_id", j);
        c2r7.A0D(AbstractC93724aA.A00(1131), jCurrentTimeMillis);
        C2R7.A03(c2r7, immutableMapBuild, false);
        AbstractC50963Ohj.A02(c2r7, videoPlayerParams, str3);
        if (c2r7.A08("event_severity") == null) {
            c2r7.A0E("event_severity", "INFO");
        }
        C115545c3.A09(c2r7, fbUserSession, c6i3, playerOrigin, c115545c3, c77173i9, str3, null, videoPlayerParams.A1i, zA1Z);
    }

    public void A02(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, String str, int i) throws NumberFormatException {
        HashMap mapA0w = AnonymousClass001.A0w();
        AnonymousClass001.A1E("pos", mapA0w, i);
        if (str == null) {
            str = XplatRemoteAsset.UNKNOWN;
        }
        mapA0w.put("reason", str);
        A01(fbUserSession, c6i3, playerOrigin, this, "live_video_error", mapA0w, ECF.A16(ECF.A15(), "event_severity", "ERROR"));
    }
}
