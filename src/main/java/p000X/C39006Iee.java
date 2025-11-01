package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;

/* renamed from: X.Iee, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39006Iee extends AbstractC21295AGb {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C40828JUf A01;
    public final /* synthetic */ MontageBackgroundColor A02;
    public final /* synthetic */ boolean A03;

    public C39006Iee(FbUserSession fbUserSession, C40828JUf c40828JUf, MontageBackgroundColor montageBackgroundColor, boolean z) {
        this.A01 = c40828JUf;
        this.A00 = fbUserSession;
        this.A02 = montageBackgroundColor;
        this.A03 = z;
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        C40828JUf c40828JUf = this.A01;
        FbUserSession fbUserSession = this.A00;
        MontageBackgroundColor montageBackgroundColor = this.A02;
        boolean z = this.A03;
        if (montageBackgroundColor != null) {
            c40828JUf.A0B.A0q(montageBackgroundColor);
        }
        C273418w.A0E(c40828JUf.A04).execute(new RunnableC43097KXt(fbUserSession, c40828JUf, montageBackgroundColor, z));
    }
}
