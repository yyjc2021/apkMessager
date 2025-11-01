package p000X;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* renamed from: X.TKt, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58522TKt {
    public static final List A01;
    public static final List A02;
    public final Map A00 = AnonymousClass001.A0w();

    static {
        SUU suu = SUU.CLIENT_GAME_START_QS_PLAYER;
        SUU suu2 = SUU.CLIENT_GAME_START_PRELOAD;
        SUU suu3 = SUU.CLIENT_GAME_START_LOAD;
        A01 = Arrays.asList(suu, suu2, suu3, SUU.CLIENT_GAME_START_WEBRTC, SUU.PEER_CONNECTION_CREATED, SUU.CLIENT_SEND_SDP_OFFER, SUU.CLIENT_RECEIVE_SDP_ANSWER, SUU.PEER_CONNECTION_CONNECTED, SUU.DATA_CHANNEL_OPENED, SUU.GAME_READY);
        A02 = Arrays.asList(suu, suu2, suu3);
    }
}
