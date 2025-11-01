package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.intent.model.AiActivityShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ContactShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.FacebookStoryIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.LinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MontageShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.TextShareIntentModel;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GE0 {
    public C0M4 A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;

    public static final boolean A00(InterfaceC22304AjR interfaceC22304AjR) {
        C118265hN c118265hNBG0;
        ImmutableList immutableListBGY;
        return (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (immutableListBGY = c118265hNBG0.BGY()) == null || !immutableListBGY.contains(C6GL.A07)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(FbUserSession fbUserSession, BroadcastFlowIntentModel broadcastFlowIntentModel) {
        ForwardIntentModel forwardIntentModel;
        Message message;
        ThreadKey threadKey;
        C118275hO c118275hOA0y;
        C24750yX.A0G(fbUserSession, 0);
        if (broadcastFlowIntentModel == null) {
            return false;
        }
        C33835Fwb c33835Fwb = (C33835Fwb) C273418w.A0D(this.A02);
        if (!(broadcastFlowIntentModel instanceof FacebookStoryIntentModel) && !(broadcastFlowIntentModel instanceof MediaShareIntentModel) && !(broadcastFlowIntentModel instanceof TextShareIntentModel)) {
            boolean z = broadcastFlowIntentModel instanceof ForwardIntentModel;
            if (z) {
                Message message2 = ((ForwardIntentModel) broadcastFlowIntentModel).A00;
                InterfaceC22304AjR interfaceC22304AjR = message2.A09;
                if (interfaceC22304AjR != 0) {
                    if (!AbstractC33453Fps.A00(C6GL.A0b, interfaceC22304AjR)) {
                        ThreadKey threadKey2 = message2.A0V;
                        if (threadKey2 == null || !threadKey2.A15()) {
                            C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
                            if (c118265hNBG0 != null && (c118275hOA0y = c118265hNBG0.A0y()) != null) {
                                int intValue = c118275hOA0y.getIntValue(1208616083);
                                boolean zAreEqual = C24750yX.areEqual(((HT4) interfaceC22304AjR).A0m(), "XMAV2");
                                if (!C138996f9.A00.A00(fbUserSession, null, null, Integer.valueOf(intValue)) && !zAreEqual) {
                                }
                            }
                        }
                    }
                } else if (AbstractC165607oQ.A1a(message2.A10) && AbstractC165607oQ.A1a(message2.A18) && AbstractC29281Ij.A0A(AbstractC93734aB.A13(message2))) {
                    String str = message2.A1w;
                    if (!C5x9.A04(str) && (!C18N.A1X(C1CO.A08(), 36315739492001945L) || str == null)) {
                    }
                }
            } else {
                C273418w.A0G(c33835Fwb.A00);
                if ((!z || (forwardIntentModel = (ForwardIntentModel) broadcastFlowIntentModel) == null || (message = forwardIntentModel.A00) == null || (threadKey = message.A0V) == null || !threadKey.A1Q()) && !(broadcastFlowIntentModel instanceof MontageShareIntentModel) && !(broadcastFlowIntentModel instanceof LinkShareIntentModel) && !(broadcastFlowIntentModel instanceof ContactShareIntentModel) && !(broadcastFlowIntentModel instanceof AiActivityShareIntentModel) && (!z || !C24750yX.areEqual(((ForwardIntentModel) broadcastFlowIntentModel).A01.A05, C52N.A00(C0RG.A08)))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean A02(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        String str;
        if (!(broadcastFlowIntentModel instanceof TextShareIntentModel)) {
            if (broadcastFlowIntentModel instanceof ForwardIntentModel) {
                ForwardIntentModel forwardIntentModel = (ForwardIntentModel) broadcastFlowIntentModel;
                Message message = forwardIntentModel.A00;
                String str2 = forwardIntentModel.A02;
                if (str2 != null && str2.length() != 0) {
                    boolean z = C2A7.A0G(message) || !((str = message.A1w) == null || str.length() == 0);
                    C273418w.A0G(this.A04);
                    boolean zA00 = C8Vw.A00(ECH.A05(str2), null, null, null, 1);
                    if (z || zA00) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean A03(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        Message message;
        InterfaceC22304AjR interfaceC22304AjR;
        int iOrdinal;
        C118265hN c118265hNBG0;
        ImmutableList immutableListBGY;
        C118265hN c118265hNBG02;
        ImmutableList immutableListBGY2;
        ImmutableList immutableListBGY3;
        return !A02(broadcastFlowIntentModel) && ((broadcastFlowIntentModel instanceof FacebookStoryIntentModel) || !(broadcastFlowIntentModel instanceof ForwardIntentModel) || (!((interfaceC22304AjR = (message = ((ForwardIntentModel) broadcastFlowIntentModel).A00).A09) == null || (c118265hNBG02 = interfaceC22304AjR.BG0()) == null || (((immutableListBGY2 = c118265hNBG02.BGY()) == null || !immutableListBGY2.contains(C6GL.A1B)) && ((immutableListBGY3 = c118265hNBG02.BGY()) == null || !immutableListBGY3.contains(C6GL.A1G)))) || A00(interfaceC22304AjR) || (!(interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (immutableListBGY = c118265hNBG0.BGY()) == null || !immutableListBGY.contains(C6GL.A0e)) || (iOrdinal = C82883ss.A00((C82883ss) C273418w.A0D(this.A07), message).ordinal()) == 6 || iOrdinal == 8 || iOrdinal == 5 || iOrdinal == 7)));
    }

    public final boolean A04(ForwardIntentModel forwardIntentModel) {
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C24750yX.A0G(forwardIntentModel, 0);
        InterfaceC22304AjR interfaceC22304AjR = forwardIntentModel.A00.A09;
        if (!A00(interfaceC22304AjR) || interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || c118265hNBG0.BGY() == null) {
            return false;
        }
        String strA0t = c118275hOA0y.A0t(-2011102794);
        return C24750yX.areEqual(strA0t, "xma_open_contact_share") || C24750yX.areEqual(strA0t, AbstractC93724aA.A00(1728));
    }
}
