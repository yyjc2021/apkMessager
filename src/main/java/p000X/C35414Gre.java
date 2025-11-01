package p000X;

import android.view.inputmethod.InputMethodManager;
import com.facebook.litho.LithoView;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.Gre, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35414Gre implements InterfaceC36302HNd {
    public final /* synthetic */ Fz9 A00;

    public C35414Gre(Fz9 fz9) {
        this.A00 = fz9;
    }

    @Override // p000X.InterfaceC36302HNd
    public void DKz(User user) {
        C32947Ffn c32947Ffn = this.A00.A00;
        UserKey userKey = user.A0n;
        C24750yX.A0C(userKey);
        EVV evv = c32947Ffn.A07;
        if (evv != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) evv.A05.getValue();
            LithoView lithoView = evv.A00;
            if (lithoView == null) {
                C24750yX.A0O("lithoView");
                throw C0RU.createAndThrow();
            }
            AbstractC22359AkK.A1A(lithoView, inputMethodManager);
        }
        ((C30299EHe) C273418w.A0D(c32947Ffn.A04)).A03(new C35065Gjw(c32947Ffn, 7), userKey);
    }
}
