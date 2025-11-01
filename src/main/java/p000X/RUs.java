package p000X;

import android.net.NetworkInfo;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;

/* loaded from: classes10.dex */
public final class RUs implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$logPlayerSeek$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ EnumC105054wK A02;
    public final /* synthetic */ C51073Oja A03;

    public RUs(EnumC105054wK enumC105054wK, C51073Oja c51073Oja, int i, int i2) {
        this.A03 = c51073Oja;
        this.A02 = enumC105054wK;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String typeName;
        C51073Oja c51073Oja = this.A03;
        C115545c3 c115545c3 = c51073Oja.A0c;
        VideoPlayerParams videoPlayerParams = c51073Oja.A0b;
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        C6I3 c6i3 = c51073Oja.A0D;
        String str = this.A02.value;
        int i = this.A01;
        int i2 = this.A00;
        String str2 = videoPlayerParams.A0u;
        PlayerOrigin playerOrigin = c51073Oja.A0F;
        boolean z = videoPlayerParams.A1i;
        boolean z2 = videoPlayerParams.A1a;
        C24750yX.A0G(str, 2);
        FbUserSession fbUserSessionA03 = C1BN.A03();
        ((C52R) C273418w.A0D(c115545c3.A0c)).A07(fbUserSessionA03, c6i3, playerOrigin, str2, i, i2, false);
        if (AbstractC50963Ohj.A03(playerOrigin, str2, c115545c3.A0g.A06())) {
            C143506nH c143506nH = (C143506nH) C273418w.A0D(c115545c3.A0b);
            int i3 = AbstractC165617oR.A0A(c115545c3.A05).orientation;
            String str3 = i3 != 1 ? i3 != 2 ? XplatRemoteAsset.UNKNOWN : "landscape" : "portrait";
            JS8 js8 = str2 == null ? null : (JS8) c115545c3.A09.A03(str2);
            C24750yX.A0G(fbUserSessionA03, 0);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c143506nH.A04), C18M.A00(536));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f(TraceFieldType.VideoId, str2);
                c62112rgA0A.A7f("video_play_reason", EnumC105054wK.A2g.value);
                c62112rgA0A.A0K(AbstractC93724aA.A00(1694), Float.valueOf(i / 1000.0f));
                c62112rgA0A.A0K("video_time_position", Float.valueOf(i2 / 1000.0f));
                c62112rgA0A.A7f("debug_reason", str);
                c62112rgA0A.A5N("playback_is_live_streaming", Boolean.valueOf(z2));
                c62112rgA0A.A0E(AbstractC93724aA.A00(1245));
                NetworkInfo networkInfoA0A = ((FbNetworkManager) C273418w.A0D(c143506nH.A02)).A0A();
                if (networkInfoA0A == null) {
                    typeName = AbstractC93724aA.A00(421);
                } else {
                    typeName = networkInfoA0A.getTypeName();
                    C24750yX.A0C(typeName);
                }
                c62112rgA0A.A7f("connection", typeName);
                c62112rgA0A.A7f(AnonymousClass000.A00(29), (AnonymousClass001.A1U(C273418w.A0D(c143506nH.A01)) ? EnumC51011OiV.A03 : EnumC51011OiV.A02).value);
                c62112rgA0A.A7f(AbstractC93724aA.A00(143), str3);
                c62112rgA0A.A5N("sponsored", Boolean.valueOf(z));
                c62112rgA0A.A7f("player", c6i3.value);
                if (js8 != null) {
                    c62112rgA0A.A7f(AbstractC93724aA.A00(1220), String.valueOf(js8.A01));
                    c62112rgA0A.A7f("autoplay_failure_reasons", new JSONArray((Collection) js8.A02).toString());
                    c62112rgA0A.A7f(AbstractC93724aA.A00(978), js8.A00);
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (c77173i9 != null) {
                    Iterator itA0O = c77173i9.A0O();
                    while (itA0O.hasNext()) {
                        arrayListA0t.add(AbstractC18140lj.A0Y(C24750yX.A03(itA0O.next()), "\\", ""));
                    }
                    c62112rgA0A.A7u("tracking", arrayListA0t);
                }
                c62112rgA0A.A7f("player_origin", playerOrigin.A00);
                c62112rgA0A.A7f("player_suborigin", playerOrigin.A01);
                if (C18N.A1X(C1CO.A08(), 36314279200563442L)) {
                    c62112rgA0A.A6X(AbstractC93724aA.A00(1121), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                c62112rgA0A.Beo();
            }
        }
    }
}
