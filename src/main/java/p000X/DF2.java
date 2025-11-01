package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.themepreview.ThemePreviewFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* loaded from: classes6.dex */
public final class DF2 implements View.OnClickListener {
    public final /* synthetic */ ThemePreviewFragment A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ ThreadThemeInfo A03;
    public final /* synthetic */ ThreadThemeInfo A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;

    public DF2(ThemePreviewFragment themePreviewFragment, ThreadKey threadKey, ThreadSummary threadSummary, ThreadThemeInfo threadThemeInfo, ThreadThemeInfo threadThemeInfo2, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A09 = z;
        this.A00 = themePreviewFragment;
        this.A04 = threadThemeInfo;
        this.A05 = str;
        this.A07 = z2;
        this.A03 = threadThemeInfo2;
        this.A01 = threadKey;
        this.A02 = threadSummary;
        this.A08 = z3;
        this.A06 = z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0111  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        C23061AwO c23061AwOA04;
        boolean zA15;
        Context contextRequireContext;
        String string;
        String string2;
        int iA05 = C0DX.A05(1419419129);
        boolean z = this.A09;
        if (!z) {
            if (this.A07) {
            }
            C0DX.A0B(1048789356, iA05);
            return;
        }
        AbstractC272018e.A05(69529);
        FbUserSession fbUserSession = this.A00.A00;
        if (fbUserSession != null) {
            ThreadThemeInfo threadThemeInfo = this.A04;
            Long lValueOf = threadThemeInfo != null ? Long.valueOf(threadThemeInfo.A0S) : null;
            String str = this.A05;
            if (lValueOf == null || (string2 = lValueOf.toString()) == null) {
                string2 = ConstantsKt.CAMERA_ID_FRONT;
            }
            D0J.A00(fbUserSession, "branded_chat_theme_preview", "click", "add_button", str, C18O.A0x("theme", string2));
            if (this.A07) {
                ThemePreviewFragment themePreviewFragment = this.A00;
                if (!C18N.A1W(C273418w.A0B(((D4N) C273418w.A0D(themePreviewFragment.A08)).A00), D4N.A02) && this.A08 && this.A06) {
                    FbUserSession fbUserSession2 = themePreviewFragment.A00;
                    if (fbUserSession2 != null) {
                        ThreadThemeInfo threadThemeInfo2 = this.A04;
                        ThreadKey threadKey = this.A01;
                        ThreadSummary threadSummary = this.A02;
                        String str2 = this.A05;
                        Context contextRequireContext2 = themePreviewFragment.requireContext();
                        String strA0t = C18N.A0t(contextRequireContext2, 2132021254);
                        String strA0t2 = C18N.A0t(contextRequireContext2, 2132021251);
                        String strA0t3 = C18N.A0t(contextRequireContext2, 2132021253);
                        String strA0t4 = C18N.A0t(contextRequireContext2, 2132021252);
                        c23061AwOA04 = themePreviewFragment.A0A.A04(contextRequireContext2);
                        c23061AwOA04.A0P(strA0t);
                        c23061AwOA04.A0J(strA0t2);
                        c23061AwOA04.A0G(new DBe(fbUserSession2, themePreviewFragment, threadKey, threadSummary, threadThemeInfo2, str2, z), strA0t3);
                        c23061AwOA04.A0E(DialogInterfaceOnClickListenerC27892DCg.A00, strA0t4);
                        c23061AwOA04.A03();
                    }
                } else {
                    ThemePreviewFragment.A06(themePreviewFragment, this.A01, this.A04, this.A05, "chat_theme_preview", z);
                }
            } else {
                ThemePreviewFragment themePreviewFragment2 = this.A00;
                ThreadThemeInfo threadThemeInfo3 = this.A04;
                ThreadThemeInfo threadThemeInfo4 = this.A03;
                ThreadKey threadKey2 = this.A01;
                ThreadSummary threadSummary2 = this.A02;
                String str3 = this.A05;
                if (threadKey2 == null || !threadKey2.A15()) {
                    C273418w.A0G(themePreviewFragment2.A07);
                    if (themePreviewFragment2.A00 != null) {
                        if (threadKey2 != null && !(zA15 = threadKey2.A15())) {
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_customthreads_no_longer_available_dialog");
                            if (c62112rgA0A.isSampled()) {
                                AbstractC22354AkF.A19(c62112rgA0A);
                                c62112rgA0A.A7f("picker_location", "chat_theme_preview");
                                c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(zA15));
                                AbstractC22358AkJ.A18(c62112rgA0A, threadKey2);
                                c62112rgA0A.Beo();
                            }
                        }
                        contextRequireContext = themePreviewFragment2.requireContext();
                        if (threadThemeInfo4 != null || threadThemeInfo4.A0S == -1) {
                            string = contextRequireContext.getString(2132021290);
                            String strA14 = AbstractC165627oS.A14(contextRequireContext, string, 2132021288);
                            c23061AwOA04 = themePreviewFragment2.A0A.A04(contextRequireContext);
                            c23061AwOA04.A0P(strA14);
                            c23061AwOA04.A05(2132021285);
                            c23061AwOA04.A0D(new A6l(threadKey2, threadSummary2, themePreviewFragment2, threadThemeInfo3, str3, 0, z), 2132021287);
                            c23061AwOA04.A0B(DialogInterfaceOnClickListenerC27891DCf.A00, 2132021286);
                        } else {
                            string = threadThemeInfo4.A0f;
                            C24750yX.A0C(string);
                            if (string.length() <= 0) {
                            }
                            String strA142 = AbstractC165627oS.A14(contextRequireContext, string, 2132021288);
                            c23061AwOA04 = themePreviewFragment2.A0A.A04(contextRequireContext);
                            c23061AwOA04.A0P(strA142);
                            c23061AwOA04.A05(2132021285);
                            c23061AwOA04.A0D(new A6l(threadKey2, threadSummary2, themePreviewFragment2, threadThemeInfo3, str3, 0, z), 2132021287);
                            c23061AwOA04.A0B(DialogInterfaceOnClickListenerC27891DCf.A00, 2132021286);
                        }
                    }
                } else {
                    C273418w.A0G(themePreviewFragment2.A05);
                    FbUserSession fbUserSession3 = themePreviewFragment2.A00;
                    if (fbUserSession3 != null) {
                        ((C112715Pz) C1C7.A02(null, fbUserSession3, 66406)).A01(C22463Am3.A00(fbUserSession3, threadKey2, 41), threadKey2.A01);
                        contextRequireContext = themePreviewFragment2.requireContext();
                        if (threadThemeInfo4 != null) {
                            string = contextRequireContext.getString(2132021290);
                            String strA1422 = AbstractC165627oS.A14(contextRequireContext, string, 2132021288);
                            c23061AwOA04 = themePreviewFragment2.A0A.A04(contextRequireContext);
                            c23061AwOA04.A0P(strA1422);
                            c23061AwOA04.A05(2132021285);
                            c23061AwOA04.A0D(new A6l(threadKey2, threadSummary2, themePreviewFragment2, threadThemeInfo3, str3, 0, z), 2132021287);
                            c23061AwOA04.A0B(DialogInterfaceOnClickListenerC27891DCf.A00, 2132021286);
                        }
                    }
                }
                c23061AwOA04.A03();
            }
            C0DX.A0B(1048789356, iA05);
            return;
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
