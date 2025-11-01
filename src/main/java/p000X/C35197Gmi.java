package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.UserKey;
import org.json.JSONException;

/* renamed from: X.Gmi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35197Gmi implements HN5 {

    /* renamed from: $t */
    public final int f1874$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C35197Gmi(Context context, EHS ehs, Sticker sticker, UserKey userKey, String str, int i) {
        this.f1874$t = i;
        this.A00 = ehs;
        this.A01 = sticker;
        this.A04 = str;
        this.A03 = context;
        this.A02 = userKey;
    }

    @Override // p000X.HN5
    public final void CQk(FV1 fv1) throws JSONException, NumberFormatException {
        EHS ehs = (EHS) this.A00;
        Sticker sticker = (Sticker) this.A01;
        String str = this.A04;
        Context context = (Context) this.A03;
        MontageViewerFragment montageViewerFragment = (MontageViewerFragment) ehs.A00;
        A6P a6p = (A6P) montageViewerFragment.A1N.get();
        FbUserSession fbUserSessionA0K = ECF.A0K(montageViewerFragment);
        ThreadKey threadKey = fv1.A00;
        String str2 = sticker.A0D;
        C5QF c5qfA04 = A6P.A04(fbUserSessionA0K, threadKey, a6p);
        c5qfA04.A1w = str2;
        c5qfA04.A1k = str;
        MontageViewerFragment.A0H(context, C5QV.A0t, AbstractC93734aB.A0g(c5qfA04), montageViewerFragment);
        MontageViewerFragment.A0O(montageViewerFragment);
    }
}
