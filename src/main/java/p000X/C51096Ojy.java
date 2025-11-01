package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.ArrayList;

/* renamed from: X.Ojy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51096Ojy implements InterfaceC09600Lq {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C51056OjJ A01;

    public C51096Ojy(FbUserSession fbUserSession, C51056OjJ c51056OjJ) {
        this.A01 = c51056OjJ;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        return AbstractC16250gj.A1D(new IntentFilter("android.intent.action.HEADSET_PLUG"));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    @Override // p000X.InterfaceC09600Lq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CO9(Context context, Intent intent, C0NL c0nl) throws NumberFormatException {
        boolean z;
        C24750yX.A0H(intent, 1, c0nl);
        if (c0nl.isInitialStickyBroadcast()) {
            return;
        }
        C51056OjJ c51056OjJ = this.A01;
        if (c51056OjJ.A0G.A00()) {
            Integer num = intent.getIntExtra("state", 1) != 0 ? C0RG.A0C : C0RG.A01;
            C6IC c6ic = c51056OjJ.A0H;
            if (c6ic != null) {
                C24750yX.A0G(num, 1);
                c6ic.A0A(new C51833P5m());
            }
            FbUserSession fbUserSession = this.A00;
            VideoPlayerParams videoPlayerParamsAi8 = c51056OjJ.A09.Ai8();
            C115545c3 c115545c3 = c51056OjJ.A0A;
            boolean zA1W = C18O.A1W(num, C0RG.A0C);
            C77173i9 c77173i9 = videoPlayerParamsAi8 != null ? videoPlayerParamsAi8.A0d : null;
            C6I3 c6i3B6N = c51056OjJ.B6N();
            String str = EnumC105054wK.A2g.value;
            int iAhp = c51056OjJ.Ahp();
            String str2 = c51056OjJ.A0K;
            if (str2 == null) {
                str2 = XplatRemoteAsset.UNKNOWN;
            }
            PlayerOrigin playerOriginB6J = c51056OjJ.B6J();
            C18O.A1M(fbUserSession, 0, str);
            C24750yX.A0G(str2, 6);
            C2R7 c2r7 = new C2R7(AbstractC115555c4.A01(zA1W ? C0RG.A0M : C0RG.A0O));
            c2r7.A0E("debug_reason", str);
            c2r7.A0B("video_time_position", iAhp / 1000.0f);
            AbstractC50963Ohj.A02(c2r7, videoPlayerParamsAi8, str2);
            if (videoPlayerParamsAi8 != null) {
                z = videoPlayerParamsAi8.A1i;
            }
            C115545c3.A09(c2r7, fbUserSession, c6i3B6N, playerOriginB6J, c115545c3, c77173i9, str2, null, z, false);
        }
    }
}
