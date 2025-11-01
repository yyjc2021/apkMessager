package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.emoji.model.Emoji;

/* loaded from: classes6.dex */
public final class DYZ implements InterfaceC30138E9y {
    public FbUserSession A00;
    public C273418w A01;
    public ThreadKey A02;

    @Override // p000X.InterfaceC30138E9y
    public void Cy3(Context context, Emoji emoji, Long l) {
        ((C112715Pz) AbstractC29061Hl.A04(context, this.A00, 66406)).A07(C22463Am3.A00(context, this, 80), l, emoji != null ? emoji.A00() : null, this.A02.A01);
    }

    @Override // p000X.InterfaceC30138E9y
    public void Cy4(Context context, Emoji emoji) {
        ((C112715Pz) AbstractC29061Hl.A04(context, this.A00, 66406)).A07(C22463Am3.A00(context, this, 81), null, emoji != null ? emoji.A00() : null, this.A02.A01);
    }
}
