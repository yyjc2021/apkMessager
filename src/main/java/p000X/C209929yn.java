package p000X;

import com.facebook.rsys.reactions.gen.ReactionsApi;
import com.facebook.rsys.reactions.gen.SendEmojiInputModel;

/* renamed from: X.9yn */
/* loaded from: classes5.dex */
public final class C209929yn {
    public static final void A00(String str, String str2, int i) {
        InterfaceC186928qq interfaceC186928qqA0U = AbstractC165617oR.A0U(str);
        if (interfaceC186928qqA0U == null) {
            C78343kV.A03.A05("EmojiReactionSender", AbstractC10760Rg.A0k("No call found for localCallId: ", str, ". Cannot send reaction."), C18N.A1Z());
            return;
        }
        ReactionsApi reactionsApi = (ReactionsApi) InterfaceC186928qq.A00(ReactionsApi.CONVERTER, interfaceC186928qqA0U);
        if (reactionsApi != null) {
            reactionsApi.sendEmoji(new SendEmojiInputModel(str2, 1, i));
        }
    }
}
