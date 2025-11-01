package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.J7d, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40262J7d {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public JOX A04;
    public Sticker A05;
    public InterfaceC164747mh A06;

    public final void A00() {
        JOX jox = this.A04;
        if (jox != null) {
            Sticker sticker = this.A05;
            int i = this.A00;
            C24750yX.A0G(sticker, 0);
            C37489Hrk c37489Hrk = jox.A00;
            InterfaceC44608KzS interfaceC44608KzS = c37489Hrk.A0B;
            if (interfaceC44608KzS != null) {
                interfaceC44608KzS.CWn(sticker, c37489Hrk.A0F, false, c37489Hrk.A0I, ((C208809w7) C273418w.A0D(c37489Hrk.A04)).A00(sticker), i);
            }
        }
    }
}
