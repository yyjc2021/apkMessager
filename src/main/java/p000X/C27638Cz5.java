package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.ComposerKeyboardManager;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.sharedimage.sharedmediareactions.SharedMediaWithReactions;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Cz5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27638Cz5 {
    public long A00;
    public Context A01;
    public View A02;
    public FrameLayout A03;
    public C0X0 A04;
    public FbUserSession A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C136646ar A09;
    public C7n9 A0A;
    public C26922Cll A0B;
    public C26923Clm A0C;
    public MediaViewerTheme A0D;
    public ThreadKey A0E;
    public MediaMessageItem A0F;
    public InterfaceC164267lr A0G;
    public FbTextView A0H;
    public C43961wV A0I;
    public Integer A0J;
    public String A0K;
    public String A0L;
    public C0K4 A0M;
    public boolean A0N;

    public static final void A00(C27638Cz5 c27638Cz5) {
        FrameLayout frameLayout = c27638Cz5.A03;
        frameLayout.setVisibility(0);
        C43961wV c43961wV = c27638Cz5.A0I;
        if (c43961wV.A05()) {
            c43961wV.A04();
        }
        C136646ar c136646ar = c27638Cz5.A09;
        if (c136646ar != null) {
            c136646ar.A1b();
        }
        C136646ar c136646ar2 = c27638Cz5.A09;
        if (c136646ar2 == null) {
            Fragment fragmentA0X = c27638Cz5.A04.A0X(c27638Cz5.A03.getId());
            if (!(fragmentA0X instanceof C136646ar) || (c136646ar2 = (C136646ar) fragmentA0X) == null) {
                int id = c27638Cz5.A03.getId();
                c136646ar2 = new C136646ar();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putBoolean(AbstractC93724aA.A00(484), true);
                c136646ar2.setArguments(bundleA0G);
                C0A7 c0a7 = new C0A7(c27638Cz5.A04);
                c0a7.A0P(c136646ar2, id);
                c0a7.A06();
                ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource = ComposerInitParamsSpec$ComposerLaunchSource.A04;
                c136646ar2.A0K = composerInitParamsSpec$ComposerLaunchSource;
                ComposerKeyboardManager composerKeyboardManager = c136646ar2.A0A;
                if (composerKeyboardManager != null) {
                    composerKeyboardManager.A04 = composerInitParamsSpec$ComposerLaunchSource;
                }
            }
        }
        FbUserSession fbUserSession = c27638Cz5.A05;
        ((C6T5) C18N.A0q(c27638Cz5.A0M)).A00 = c27638Cz5.A0G;
        c136646ar2.A0G = c27638Cz5.A0A;
        ThreadKey threadKey = c27638Cz5.A0E;
        UserKey userKeyA0R = ThreadKey.A0R(threadKey);
        if (userKeyA0R != null) {
            Context context = c27638Cz5.A01;
            ((C2BR) C273318u.A05(context, 66826)).A00(context, fbUserSession, userKeyA0R).A02(new C35084GkI(1, c27638Cz5, fbUserSession, c136646ar2));
        } else {
            c136646ar2.A1t(null, threadKey, null, null, Capabilities.A02, C60V.A00, "media_viewer_show_composer", false);
        }
        c27638Cz5.A09 = c136646ar2;
        frameLayout.post(new RunnableC28604Ddf(c27638Cz5));
        long j = c27638Cz5.A00;
        MediaMessageItem mediaMessageItem = c27638Cz5.A0F;
        if ((mediaMessageItem instanceof SharedMediaWithReactions) && c27638Cz5.A0J == C0RG.A0N) {
            C26923Clm c26923Clm = c27638Cz5.A0C;
            ThreadKey threadKey2 = c27638Cz5.A0E;
            String str = ((SharedMediaWithReactions) mediaMessageItem).A00;
            C18O.A1K(threadKey2, 0, str);
            C22470AmA.A03(EnumC26024CNy.MEDIA_VIEWER, EnumC26018CNs.MEDIA_VIEWER, threadKey2, AbstractC22357AkI.A0Y(c26923Clm.A00), "click", "text_input_reply", AbstractC22360AkL.A0u(Long.parseLong(str)), null, j);
        }
    }

    public final void A01() {
        C136646ar c136646ar = this.A09;
        if (c136646ar != null) {
            c136646ar.A1c();
            c136646ar.A1f();
            c136646ar.A1b();
        }
        this.A03.setVisibility(8);
    }

    public final void A02() {
        this.A0N = true;
        FbTextView fbTextView = this.A0H;
        if (fbTextView != null) {
            fbTextView.setVisibility(8);
        }
        this.A02.setVisibility(8);
        C136646ar c136646ar = this.A09;
        if (c136646ar != null) {
            c136646ar.A1d();
            A01();
        }
    }

    public final void A03() {
        this.A0N = false;
        FbTextView fbTextView = this.A0H;
        if (fbTextView != null) {
            fbTextView.setVisibility(0);
        }
        this.A02.setVisibility(0);
    }
}
