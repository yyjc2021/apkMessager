package p000X;

import com.facebook.messaging.sharing.broadcastflow.model.SendButtonStates;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.FoY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33379FoY {
    public static final boolean A00(G6C g6c) {
        C24750yX.A0G(g6c, 0);
        SendButtonStates sendButtonStates = g6c.A0I;
        if (!C0DB.A00(sendButtonStates.A06(SendState.SENT)) && !C0DB.A00(sendButtonStates.A06(SendState.UNDO))) {
            ImmutableMap immutableMap = g6c.A0F.A00;
            if ((immutableMap.containsKey("SHARE_ROOM_TO_FACEBOOK_ID") ? immutableMap.get("SHARE_ROOM_TO_FACEBOOK_ID") : FKH.INCOMPLETE) != FKH.COMPLETE && !g6c.A0G.A0D) {
                return false;
            }
        }
        return true;
    }
}
