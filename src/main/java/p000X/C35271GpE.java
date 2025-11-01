package p000X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLink;

/* renamed from: X.GpE, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35271GpE implements E83 {
    public final MutableLiveData A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final Context A06;

    public C35271GpE(FbUserSession fbUserSession, Context context) {
        C24750yX.A0H(fbUserSession, 1, context);
        this.A01 = fbUserSession;
        this.A06 = context;
        this.A03 = C273318u.A01(context, 66427);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A04 = C273518x.A00(82052);
        C273418w c273418wA00 = AbstractC29061Hl.A00(context, fbUserSession, 66479);
        this.A05 = c273418wA00;
        this.A00 = new MutableLiveData(new C31776EtB(true, AbstractC165627oS.A0j(c273418wA00).A09()));
    }

    public static final void A00(Context context, View view, C31774Et9 c31774Et9, C35271GpE c35271GpE) {
        VideoChatLink videoChatLink;
        C40611px c40611pxA0j = AbstractC165627oS.A0j(c35271GpE.A05);
        if (!c40611pxA0j.A0F() || (videoChatLink = c40611pxA0j.A01) == null || !videoChatLink.A0V) {
            AbstractC165627oS.A0d(c35271GpE.A02).DAQ(6);
            return;
        }
        Integer num = c31774Et9.A0A ? C0RG.A00 : C0RG.A01;
        AbstractC272018e.A05(147940);
        new GL0(c35271GpE.A01, context).A02(view, num, "messenger_lobby", "rooms_lobby_invite");
    }

    @Override // p000X.E83
    public void D7E(Context context, View view, C31774Et9 c31774Et9) {
        C24750yX.A0G(context, 1);
        C273418w.A0G(this.A04);
        C0M4 c0m4 = this.A03.A00;
        if (((C8QY) c0m4.get()).A02()) {
            ((C8QY) c0m4.get()).A01(new GzB(context, view, c31774Et9, this));
        } else {
            A00(context, view, c31774Et9, this);
        }
    }
}
