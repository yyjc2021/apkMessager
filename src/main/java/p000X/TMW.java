package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.channelimageediting.model.EmojiGradientModel;
import com.facebook.messaging.communitymessaging.plugins.channelimageediting.defaultemojigradient.DefaultEmojiGradientProviderImplementation;
import com.facebook.messaging.communitymessaging.plugins.events.channelimageediting.EventChatEmojiGradientProviderImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.broadcastchats.plugins.channelimageediting.defaultemojigradient.PublicBroadcastChatEmojiGradientProviderImplementation;
import com.facebook.messaging.publicchats.plugins.channelimageediting.defaultemojigradient.PublicChatEmojiGradientProviderImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TMW {
    public C58324T9x A00;

    public static TMW A00(Context context, FbUserSession fbUserSession, CJM cjm, ThreadSummary threadSummary, boolean z) {
        C58324T9x c58324T9x = (C58324T9x) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_channelimageediting_ChannelImageProviderInterfaceSpec", "All", new Object[]{fbUserSession, context, Boolean.valueOf(z), threadSummary, cjm});
        TMW tmw = new TMW();
        tmw.A00 = c58324T9x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tmw;
    }

    public static final ImmutableList A01(String str) {
        try {
            Object objA0N = C37991kY.A00().A0N(new FGS(), str);
            C24750yX.A0C(objA0N);
            AbstractCollection abstractCollection = (AbstractCollection) objA0N;
            abstractCollection.size();
            return C18N.A0d(abstractCollection);
        } catch (C79393mV e) {
            C18960nH.A0H("DefaultEmojiGradientProviderInterfaceSpec", AbstractC22351AkC.A00(307), e);
            return C18N.A0c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public E6N A02() {
        EmojiGradientModel emojiGradientModelA00;
        long j;
        EmojiGradientModel emojiGradientModel;
        C58561TSp c58561TSp = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c58561TSp.A07;
        c1ye.A05("messaging.communitymessaging.channelimageediting.ChannelImageProviderInterfaceSpec", "getDefaultChannelImage");
        try {
            try {
                try {
                    if (C58561TSp.A01(c58561TSp)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.events.channelimageediting.EventChatEmojiGradientProviderImplementation", "getDefaultChannelImage");
                        EventChatEmojiGradientProviderImplementation eventChatEmojiGradientProviderImplementation = c58561TSp.A04;
                        Object objA0S = eventChatEmojiGradientProviderImplementation.A01.A0S(C18O.A0k(C22937Au9.A00(eventChatEmojiGradientProviderImplementation.A02.A00), 36879050221421490L), EmojiGradientModel.class);
                        C24750yX.A0C(objA0S);
                        emojiGradientModelA00 = (EmojiGradientModel) objA0S;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C58561TSp.A02(c58561TSp)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.broadcastchats.channelimageediting.defaultemojigradient.PublicBroadcastChatEmojiGradientProviderImplementation", "getDefaultChannelImage");
                        PublicBroadcastChatEmojiGradientProviderImplementation publicBroadcastChatEmojiGradientProviderImplementation = c58561TSp.A08;
                        if (((C53222Yx) C272118f.A01(68618)).A01()) {
                            User user = (User) AbstractC272018e.A05(66265);
                            C24750yX.A0G(user, 1);
                            C28078DKx c28078DKx = new C28078DKx();
                            c28078DKx.A00 = user;
                            C24750yX.A0C(user.A17);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            emojiGradientModel = c28078DKx;
                        } else {
                            Object objA0S2 = publicBroadcastChatEmojiGradientProviderImplementation.A02.A0S(C18O.A0k(C22937Au9.A00(publicBroadcastChatEmojiGradientProviderImplementation.A03.A00), 36879050221552564L), EmojiGradientModel.class);
                            C24750yX.A0C(objA0S2);
                            emojiGradientModel = (EmojiGradientModel) objA0S2;
                        }
                        emojiGradientModelA00 = emojiGradientModel;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C58561TSp.A03(c58561TSp)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.channelimageediting.defaultemojigradient.PublicChatEmojiGradientProviderImplementation", "getDefaultChannelImage");
                        PublicChatEmojiGradientProviderImplementation publicChatEmojiGradientProviderImplementation = c58561TSp.A09;
                        Object objA0S3 = publicChatEmojiGradientProviderImplementation.A01.A0S(C18O.A0k(C22937Au9.A00(publicChatEmojiGradientProviderImplementation.A02.A00), 36879050221487027L), EmojiGradientModel.class);
                        C24750yX.A0C(objA0S3);
                        emojiGradientModelA00 = (EmojiGradientModel) objA0S3;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!C58561TSp.A00(c58561TSp)) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channelimageediting.defaultemojigradient.DefaultEmojiGradientProviderImplementation", "getDefaultChannelImage");
                        emojiGradientModelA00 = DefaultEmojiGradientProviderImplementation.A00(c58561TSp.A03);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return emojiGradientModelA00;
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } catch (Exception e) {
                throw e;
            }
        } finally {
            c1ye.A00();
        }
    }

    public C27109Cp0 A03() {
        C27109Cp0 c27109Cp0;
        long j;
        C58561TSp c58561TSp = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c58561TSp.A07;
        c1ye.A05("messaging.communitymessaging.channelimageediting.ChannelImageProviderInterfaceSpec", "getChannelImagePresets");
        try {
            try {
                try {
                    if (C58561TSp.A01(c58561TSp)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.events.channelimageediting.EventChatEmojiGradientProviderImplementation", "getChannelImagePresets");
                        EventChatEmojiGradientProviderImplementation eventChatEmojiGradientProviderImplementation = c58561TSp.A04;
                        Object objA0S = eventChatEmojiGradientProviderImplementation.A01.A0S(C18O.A0k(C22937Au9.A00(eventChatEmojiGradientProviderImplementation.A02.A00), 36879050221421490L), EmojiGradientModel.class);
                        C24750yX.A0C(objA0S);
                        c27109Cp0 = new C27109Cp0((EmojiGradientModel) objA0S, A01(C18O.A0k(C22937Au9.A00(eventChatEmojiGradientProviderImplementation.A02.A00), 36879050224436151L)));
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C58561TSp.A02(c58561TSp)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.broadcastchats.channelimageediting.defaultemojigradient.PublicBroadcastChatEmojiGradientProviderImplementation", "getChannelImagePresets");
                        PublicBroadcastChatEmojiGradientProviderImplementation publicBroadcastChatEmojiGradientProviderImplementation = c58561TSp.A08;
                        Object objA0S2 = publicBroadcastChatEmojiGradientProviderImplementation.A02.A0S(C18O.A0k(C22937Au9.A00(publicBroadcastChatEmojiGradientProviderImplementation.A03.A00), 36879050221552564L), EmojiGradientModel.class);
                        C24750yX.A0C(objA0S2);
                        c27109Cp0 = new C27109Cp0((EmojiGradientModel) objA0S2, A01(C18O.A0k(C22937Au9.A00(publicBroadcastChatEmojiGradientProviderImplementation.A03.A00), 36879050219848618L)));
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C58561TSp.A03(c58561TSp)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.channelimageediting.defaultemojigradient.PublicChatEmojiGradientProviderImplementation", "getChannelImagePresets");
                        PublicChatEmojiGradientProviderImplementation publicChatEmojiGradientProviderImplementation = c58561TSp.A09;
                        Object objA0S3 = publicChatEmojiGradientProviderImplementation.A01.A0S(C18O.A0k(C22937Au9.A00(publicChatEmojiGradientProviderImplementation.A02.A00), 36879050221487027L), EmojiGradientModel.class);
                        C24750yX.A0C(objA0S3);
                        c27109Cp0 = new C27109Cp0((EmojiGradientModel) objA0S3, A01(C18O.A0k(C22937Au9.A00(publicChatEmojiGradientProviderImplementation.A02.A00), 36879050219848618L)));
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!C58561TSp.A00(c58561TSp)) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channelimageediting.defaultemojigradient.DefaultEmojiGradientProviderImplementation", "getChannelImagePresets");
                        DefaultEmojiGradientProviderImplementation defaultEmojiGradientProviderImplementation = c58561TSp.A03;
                        c27109Cp0 = new C27109Cp0(DefaultEmojiGradientProviderImplementation.A00(defaultEmojiGradientProviderImplementation), A01(C18O.A0k(C22937Au9.A00(defaultEmojiGradientProviderImplementation.A02.A00), 36879050224305077L)));
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c27109Cp0;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }
}
