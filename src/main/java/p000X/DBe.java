package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.themepreview.ThemePreviewFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* loaded from: classes6.dex */
public final class DBe implements DialogInterface.OnClickListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThemePreviewFragment A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ ThreadSummary A03;
    public final /* synthetic */ ThreadThemeInfo A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;

    public DBe(FbUserSession fbUserSession, ThemePreviewFragment themePreviewFragment, ThreadKey threadKey, ThreadSummary threadSummary, ThreadThemeInfo threadThemeInfo, String str, boolean z) {
        this.A01 = themePreviewFragment;
        this.A00 = fbUserSession;
        this.A04 = threadThemeInfo;
        this.A02 = threadKey;
        this.A03 = threadSummary;
        this.A06 = z;
        this.A05 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        AbstractC22357AkI.A18(dialogInterface);
        ThemePreviewFragment themePreviewFragment = this.A01;
        C18N.A1I(C273418w.A0A(((D4N) C273418w.A0D(themePreviewFragment.A08)).A00), D4N.A02, true);
        ThreadThemeInfo threadThemeInfo = this.A04;
        ThemePreviewFragment.A06(themePreviewFragment, this.A02, threadThemeInfo, this.A05, "chat_theme_preview", this.A06);
    }
}
