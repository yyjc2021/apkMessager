package p000X;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Cyh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27617Cyh {
    public Context A00;
    public View A01;
    public InputMethodManager A02;
    public FrameLayout A03;
    public LinearLayout A04;
    public Fragment A05;
    public FbUserSession A06;
    public InterfaceC875145m A07;
    public C273418w A08;
    public LithoView A09;
    public MontageViewerReactionsOverlayView A0A;
    public NotePromptResponse A0B;
    public BS3 A0C;
    public C27607CyU A0D;
    public EB2 A0E;
    public C27332Csq A0F;
    public EB0 A0G;
    public C0K4 A0H;
    public boolean A0I;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C2KS c2ks, C27617Cyh c27617Cyh, int i) throws JSONException {
        EnumC81693qi enumC81693qi;
        BS3 bs3 = c27617Cyh.A0C;
        String str = bs3.A06.A07;
        if (str == null) {
            str = "{}";
        }
        JSONObject jSONObject = new JSONObject(str);
        C2KN c2knA05 = AbstractC22354AkF.A05(bs3.A0A ? 1 : 0);
        int i2 = bs3.A00;
        boolean z = bs3.A09;
        String string = jSONObject.getString("r");
        double d = jSONObject.getDouble("rs");
        String string2 = jSONObject.getString("rfv");
        ThreadKey threadKey = bs3.A05;
        long jA0w = threadKey == null ? -1L : ThreadKey.A0W(threadKey) ? threadKey.A01 : threadKey.A0w();
        C2QP c2qp = (C2QP) C273418w.A0D(c27617Cyh.A08);
        FbUserSession fbUserSession = c27617Cyh.A06;
        if (i == 13) {
            enumC81693qi = EnumC81693qi.A1f;
        } else if (i == 14) {
            enumC81693qi = EnumC81693qi.A1R;
        } else if (i == 17) {
            enumC81693qi = EnumC81693qi.A0w;
        } else if (i == 18) {
            enumC81693qi = EnumC81693qi.A1n;
        }
        NotePromptResponse notePromptResponse = c27617Cyh.A0B;
        c2qp.A09(enumC81693qi, c2knA05, EnumC81763qp.OFFLINE, c2ks, fbUserSession, Long.valueOf(notePromptResponse.A01), string, string2, d, i2, jA0w, AbstractC93754aD.A0A(AbstractC22357AkI.A0i(notePromptResponse.A03)), z, true);
    }

    public final void A01() {
        C27332Csq c27332Csq = this.A0F;
        if (c27332Csq == null) {
            C24750yX.A0O("replyComposerController");
            throw C0RU.createAndThrow();
        }
        AbstractC167517se.A02(c27332Csq.A05, DeactivatePluginsAndSoftInputEvent.A03);
        View view = this.A01;
        if (view != null) {
            AbstractC22359AkK.A1A(view, this.A02);
        }
    }

    public final void A02() {
        this.A0I = false;
        this.A0D.A02(16);
        LinearLayout linearLayout = this.A04;
        if (linearLayout != null) {
            linearLayout.setPadding(0, 0, 0, 0);
        }
        FrameLayout frameLayout = this.A03;
        if (frameLayout != null) {
            frameLayout.setVisibility(4);
        }
    }
}
