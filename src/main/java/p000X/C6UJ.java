package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.6UJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6UJ extends C79Z implements InterfaceC162547iu {
    public final FbUserSession A00;
    public final C0M4 A01;
    public final EAJ A06;
    public final InterfaceC163707kt A07;
    public final InterfaceC163717ku A08;
    public final InterfaceC1519378y A09;
    public final C134726Tu A0A;
    public final Context A0B;
    public final C273418w A03 = C273518x.A00(100075);
    public final C273418w A05 = C273318u.A00(69174);
    public final C273418w A02 = C273518x.A00(66149);
    public final C273418w A04 = C273518x.A00(82594);

    public C6UJ(Context context, FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, EAJ eaj, InterfaceC163707kt interfaceC163707kt, InterfaceC163717ku interfaceC163717ku, InterfaceC1519378y interfaceC1519378y, C134726Tu c134726Tu) {
        this.A0B = context;
        this.A01 = C273318u.A01(context, 82602);
        interfaceC163697ks.Cm5(this);
        this.A09 = interfaceC1519378y;
        this.A08 = interfaceC163717ku;
        this.A07 = interfaceC163707kt;
        this.A06 = eaj;
        this.A0A = c134726Tu;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC162547iu
    public void Cfp(EnumC680338f enumC680338f, String str) {
        C24750yX.A0G(enumC680338f, 0);
        C273418w.A0G(this.A05);
        C0X0 childFragmentManager = this.A08.getChildFragmentManager();
        InterfaceC1519378y interfaceC1519378y = this.A09;
        ThreadKey threadKeyBIw = interfaceC1519378y.BIw();
        C60U c60uAiQ = interfaceC1519378y.AiQ();
        C157397Zw.A00(childFragmentManager, enumC680338f, threadKeyBIw, c60uAiQ.A02, this.A06.BJM().B0P(), (ThreadThemeInfo) c60uAiQ.A06.A01(ThreadThemeInfo.class), str);
    }
}
