package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedGifClickEvent;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedMessageClickEvent;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedStickerClickEvent;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZD implements InterfaceC164527mK {
    public FbUserSession A00;
    public HighlightsFeedContent A01;
    public Object A02;
    public HashSet A03;
    public boolean A04;

    public static final C22710AqA A00(C137236bs c137236bs) {
        return ((C22711AqC) C272118f.A01(83094)).A00(c137236bs.A00);
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A03;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{StickerClickEvent.class, SuggestedMessageClickEvent.class, C74n.class, SuggestedGifClickEvent.class, SuggestedStickerClickEvent.class});
        this.A03 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "HighlightsTabComposerLoggingPlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        MemoryViewModel memoryViewModel;
        ChatWithFriendsRecViewModel chatWithFriendsRecViewModel;
        C22710AqA c22710AqAA00;
        Integer num;
        Integer num2;
        if (composerEvent instanceof SuggestedStickerClickEvent) {
            if (!this.A04) {
                this.A04 = true;
            }
            C24750yX.A0G(c137236bs, 0);
            c22710AqAA00 = A00(c137236bs);
            num = C0RG.A01;
        } else if (composerEvent instanceof SuggestedGifClickEvent) {
            if (!this.A04) {
                this.A04 = true;
            }
            C24750yX.A0G(c137236bs, 0);
            c22710AqAA00 = A00(c137236bs);
            num = C0RG.A0N;
        } else {
            if (composerEvent instanceof SuggestedMessageClickEvent) {
                if (!this.A04) {
                    this.A04 = true;
                }
                SuggestedMessageClickEvent suggestedMessageClickEvent = (SuggestedMessageClickEvent) composerEvent;
                C24750yX.A0I(c137236bs, suggestedMessageClickEvent);
                c22710AqAA00 = A00(c137236bs);
                num = C0RG.A0C;
                num2 = suggestedMessageClickEvent.A00;
                synchronized (c22710AqAA00) {
                    C24750yX.A0G(num, 0);
                    int iIntValue = num.intValue();
                    C03R c03rA17 = iIntValue != 0 ? iIntValue != 1 ? iIntValue != 3 ? C18N.A17(CO4.A05, EnumC26013CNn.COMPOSER_TEXT) : C18N.A17(CO4.A04, EnumC26013CNn.COMPOSER_GIF) : C18N.A17(CO4.A06, EnumC26013CNn.COMPOSER_STICKER) : C18N.A17(CO4.A02, EnumC26013CNn.COMPOSER_AVATAR);
                    CO4 co4 = (CO4) c03rA17.first;
                    EnumC26013CNn enumC26013CNn = (EnumC26013CNn) c03rA17.second;
                    AbstractC93754aD.A14(c22710AqAA00.A05);
                    C22710AqA.A07(c22710AqAA00, C29979E3u.A00(null, enumC26013CNn, c22710AqAA00, num2, 34), 1);
                    C22710AqA.A07(c22710AqAA00, C29979E3u.A00(null, num2, c22710AqAA00, co4, 35), 1);
                }
                return;
            }
            if (!(composerEvent instanceof StickerClickEvent)) {
                if (composerEvent instanceof C74n) {
                    if (!this.A04) {
                        this.A04 = true;
                    }
                    HighlightsFeedContent highlightsFeedContent = this.A01;
                    FbUserSession fbUserSession = this.A00;
                    Object obj = this.A02;
                    AbstractC93764aE.A0j(0, c137236bs, highlightsFeedContent, fbUserSession);
                    int i = highlightsFeedContent.A01;
                    if (i != CLU.A04.value) {
                        C22710AqA.A06(CO4.A0F, EnumC26013CNn.COMPOSER_TEXT, A00(c137236bs), null, highlightsFeedContent);
                    } else if ((obj instanceof ChatWithFriendsRecViewModel) && (chatWithFriendsRecViewModel = (ChatWithFriendsRecViewModel) obj) != null) {
                        C22710AqA c22710AqAA002 = A00(c137236bs);
                        CO4 co42 = CO4.A0F;
                        EnumC26013CNn enumC26013CNn2 = EnumC26013CNn.COMPOSER_TEXT;
                        HighlightsFeedContent highlightsFeedContent2 = chatWithFriendsRecViewModel.A03;
                        if (C22710AqA.A0B(highlightsFeedContent2.A01) || !C22710AqA.A0C(highlightsFeedContent2)) {
                            B22 b22 = new B22();
                            B21 b21 = new B21();
                            b21.A07("item_id", highlightsFeedContent2.A0O);
                            b21.A06("thread_id", Long.valueOf(chatWithFriendsRecViewModel.A02));
                            b22.A02(b21, "ids");
                            AbstractC22352AkD.A1A(CO2.A04, b22);
                            AbstractC22358AkJ.A17(b22, chatWithFriendsRecViewModel.A00);
                            AbstractC22359AkK.A1F(b22, chatWithFriendsRecViewModel.A01);
                            int iOrdinal = chatWithFriendsRecViewModel.A04.ordinal();
                            b22.A01(iOrdinal != 14 ? iOrdinal != 15 ? C2w4.NONE : C2w4.RECENTLY_ACTIVE : C2w4.ACTIVE_NOW, PresenceStreamHandler.STREAM_NAME);
                            B20 b20 = new B20();
                            b20.A01(co42, "target");
                            AbstractC165607oQ.A1I(b20, "action_result", 0);
                            b20.A01(enumC26013CNn2, "composer_send_type");
                            C22710AqA.A07(c22710AqAA002, C22383Akj.A0B(b20, b22, 20), 1);
                        }
                    }
                    if (i == CLU.A0F.value) {
                        ((C81433qH) C1C7.A05(fbUserSession, 83211)).A0I(EnumC81683qh.HIGHLIGHTS_TAB, 13);
                        return;
                    } else {
                        if (i != CLU.A0D.value || (memoryViewModel = (MemoryViewModel) highlightsFeedContent.A0q.getValue()) == null) {
                            return;
                        }
                        C120065lK.A02(AbstractC22358AkJ.A0h(), memoryViewModel, 6L, 7L, false);
                        return;
                    }
                }
                return;
            }
            if (!this.A04) {
                this.A04 = true;
            }
            C24750yX.A0G(c137236bs, 0);
            c22710AqAA00 = A00(c137236bs);
            num = C0RG.A00;
        }
        num2 = null;
        synchronized (c22710AqAA00) {
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A04) {
            return;
        }
        this.A04 = true;
    }
}
