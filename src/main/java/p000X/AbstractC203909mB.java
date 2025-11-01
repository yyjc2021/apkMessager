package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.fbgrootplayer.FbGrootDebugDataModel;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.9mB */
/* loaded from: classes5.dex */
public abstract class AbstractC203909mB {
    public static final FbGrootDebugDataModel.Player A00(C167327sI c167327sI) {
        List<FbGrootDebugDataModel.PlayerEvent> listEmptyList;
        String strValueOf;
        FbGrootDebugDataModel.Player player;
        if (c167327sI != null) {
            PlayerOrigin playerOriginB6J = c167327sI.B6J();
            C6IX c6ixB6L = c167327sI.B6L();
            String strBNI = c167327sI.BNI();
            String strA16 = AbstractC165627oS.A16(c167327sI);
            String string = playerOriginB6J.toString();
            String str = c167327sI.B6N().value;
            AtomicReference atomicReference = c167327sI.A1z;
            Object obj = atomicReference.get();
            String strA0v = obj != null ? AbstractC165617oR.A0v(obj) : "nullGrootPlayer";
            C24750yX.A0C(strA0v);
            String strValueOf2 = String.valueOf(c167327sI.A13());
            String str2 = c6ixB6L.value;
            String strA00 = AbstractC18990nK.A00(c167327sI.A14());
            C24750yX.A0C(strA00);
            String strA1A = c167327sI.A1A();
            String strA18 = c167327sI.A18();
            String strA002 = AbstractC18990nK.A00(c167327sI.A04);
            C24750yX.A0C(strA002);
            InterfaceC22337Ajy interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference);
            String strValueOf3 = String.valueOf(interfaceC22337AjyA0v != null ? interfaceC22337AjyA0v.BNd() : null);
            if (strBNI == null || strBNI.length() == 0) {
                strBNI = StrictModeDI.empty;
            }
            String strValueOf4 = String.valueOf(c167327sI.A0L);
            strValueOf = String.valueOf(c167327sI.A0d);
            listEmptyList = Collections.emptyList();
            C24750yX.A0C(listEmptyList);
            player = new FbGrootDebugDataModel.Player();
            player.playerId = strA16;
            player.playerOrigin = string;
            player.playerFormat = str;
            player.grootPlayerId = strA0v;
            player.heroPlayerId = strValueOf2;
            player.playbackState = str2;
            player.eventBus = strA00;
            player.surfaceState = strA1A;
            player.playerViewState = strA18;
            player.playerContainer = strA002;
            player.surfaceId = strValueOf3;
            player.videoId = strBNI;
            player.playerReleased = strValueOf4;
        } else {
            listEmptyList = null;
            strValueOf = StrictModeDI.empty;
            player = new FbGrootDebugDataModel.Player();
            player.playerId = StrictModeDI.empty;
            player.playerOrigin = StrictModeDI.empty;
            player.playerFormat = StrictModeDI.empty;
            player.grootPlayerId = StrictModeDI.empty;
            player.heroPlayerId = StrictModeDI.empty;
            player.playbackState = StrictModeDI.empty;
            player.eventBus = StrictModeDI.empty;
            player.surfaceState = StrictModeDI.empty;
            player.playerViewState = StrictModeDI.empty;
            player.playerContainer = StrictModeDI.empty;
            player.surfaceId = StrictModeDI.empty;
            player.videoId = StrictModeDI.empty;
            player.playerReleased = StrictModeDI.empty;
        }
        player.playerForceTextureViewMatchParent = strValueOf;
        player.playerEvents = listEmptyList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return player;
    }
}
