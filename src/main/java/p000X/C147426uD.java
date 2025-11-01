package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Set;

/* renamed from: X.6uD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147426uD implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;

    public static final String A00(InterfaceC164647mX interfaceC164647mX) {
        return interfaceC164647mX instanceof C5W2 ? "text" : interfaceC164647mX instanceof C5WZ ? "photo" : interfaceC164647mX instanceof C113945We ? "video" : interfaceC164647mX instanceof C6BT ? "audio" : interfaceC164647mX instanceof C113935Wc ? "sticker" : interfaceC164647mX instanceof C5Wd ? "gif" : XplatRemoteAsset.UNKNOWN;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(MessageSentEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "MessengerSearchSendPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof MessageSentEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            MessageSentEvent messageSentEvent = (MessageSentEvent) composerEvent;
            C24750yX.A0G(messageSentEvent, 0);
            C24750yX.A0G(c137236bs, 1);
            ((C84473wG) C272118f.A01(67790)).A00(messageSentEvent.A01);
            FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
            C271818c c271818c = new C271818c(66086);
            C5TV c5tv = (C5TV) AbstractC29061Hl.A06(fbUserSessionA02, 49281);
            if (c5tv.A0P()) {
                c271818c.get();
                C24750yX.A0G(fbUserSessionA02, 0);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343308147763020L)) {
                    c5tv.A0N(A00(messageSentEvent.A00));
                }
            }
            AbstractC272018e.A05(67335);
            C2BJ c2bjA00 = C2B3.A00(c137236bs.A00, fbUserSessionA02, C2B8.A0O);
            if (c2bjA00.A0G()) {
                c271818c.get();
                if (C18N.A1X(AbstractC93734aB.A0o(fbUserSessionA02, 0), 72343308147763020L)) {
                    String strA00 = A00(messageSentEvent.A00);
                    if (c2bjA00.A07) {
                        C2BP c2bp = (C2BP) c2bjA00.A03.get();
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        AnonymousClass001.A1B(strA00, 1L, linkedHashMapA10);
                        C2BP.A00(EnumC1722082m.SEND, c2bp, linkedHashMapA10);
                        C2BJ.A01(c2bjA00).A01();
                        c2bjA00.A01 = true;
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
