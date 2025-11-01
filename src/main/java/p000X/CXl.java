package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.themepreview.ThemePreviewFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* loaded from: classes6.dex */
public final class CXl {
    public C0X0 A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public ThreadThemeInfo A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public void A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadThemeInfo threadThemeInfo) {
        int iA04 = AbstractC93754aD.A04(fbUserSession, threadThemeInfo, 0);
        if (threadKey != null) {
            String strBLV = threadThemeInfo.BLV();
            C24750yX.A0C(strBLV);
            EnumC26012CNm enumC26012CNmA00 = AbstractC26364CcG.A00(strBLV);
            if (threadKey.A15()) {
                C273418w.A0G(this.A01);
                long j = threadThemeInfo.A0S;
                AbstractC22359AkK.A0r(fbUserSession).A01(new GxF(fbUserSession, enumC26012CNmA00, threadKey, "chat_theme_picker", iA04, j), threadKey.A01);
            } else {
                C273418w.A0G(this.A03);
                GSY.A01(enumC26012CNmA00, threadKey, "chat_theme_picker", threadThemeInfo.A0S);
            }
        }
        C27397CuK c27397CuK = ThemePreviewFragment.A0C;
        ThreadThemeInfo threadThemeInfo2 = this.A04;
        C273418w.A0G(this.A02);
        ThemePreviewFragment themePreviewFragmentA00 = c27397CuK.A00(threadKey, null, threadThemeInfo, threadThemeInfo2, this.A05, this.A08, false, this.A06, this.A09, this.A07, this.A0A, this.A0B);
        C0X0 c0x0 = this.A00;
        if (c0x0.A0B || c0x0.A1S()) {
            return;
        }
        themePreviewFragmentA00.A0x(c0x0, "CustomizeThemePlugin");
    }
}
