package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NicknamesMap;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.6UL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6UL extends C79Z implements InterfaceC163707kt {
    public final C273418w A00 = C273518x.A00(100075);
    public final EAJ A01;
    public final InterfaceC1519378y A02;
    public final Context A03;
    public final InterfaceC162547iu A04;

    public C6UL(Context context, InterfaceC163697ks interfaceC163697ks, EAJ eaj, InterfaceC162547iu interfaceC162547iu, InterfaceC1519378y interfaceC1519378y) {
        this.A03 = context;
        interfaceC163697ks.Cm5(this);
        this.A02 = interfaceC1519378y;
        this.A04 = interfaceC162547iu;
        this.A01 = eaj;
    }

    @Override // p000X.InterfaceC163707kt
    public void CBh(Emoji emoji, String str, String str2) {
        String strA00;
        FbUserSession fbUserSessionA0K = C18P.A0K();
        InterfaceC1519378y interfaceC1519378y = this.A02;
        ThreadKey threadKeyBIw = interfaceC1519378y.BIw();
        if (threadKeyBIw == null) {
            throw AnonymousClass001.A0O();
        }
        C60U c60uAiQ = interfaceC1519378y.AiQ();
        C273418w.A0G(this.A00);
        if (emoji == null || (strA00 = emoji.A00()) == null) {
            strA00 = "";
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC22351AkC.A00(71));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(AbstractC22351AkC.A00(678), "like_sticker_fullscreen");
            c62112rgA0A.A7f("picker_type", "like_sticker_picker");
            c62112rgA0A.A7f("thread_key", threadKeyBIw.A0y());
            c62112rgA0A.A7f("new_emoji", strA00);
            c62112rgA0A.Beo();
        }
        NicknamesMap nicknamesMap = new NicknamesMap();
        ThreadCustomization threadCustomization = c60uAiQ.A02;
        if (threadCustomization != null) {
            nicknamesMap = threadCustomization.A00;
        }
        ThreadCustomization threadCustomization2 = new ThreadCustomization(nicknamesMap, str, emoji != null ? emoji.A00() : null);
        ((C32899FeL) AbstractC29061Hl.A06(fbUserSessionA0K, 100120)).A00(null, new C28095DLp(threadCustomization2, c60uAiQ, this), new ModifyThreadParams(C2PZ.A00(threadKeyBIw), threadCustomization2, null, null, null, str2, false, true, false, false), null);
    }

    @Override // p000X.InterfaceC163707kt
    public void Cfo() {
        this.A04.Cfp(EnumC680338f.A04, "admin_msg");
    }
}
