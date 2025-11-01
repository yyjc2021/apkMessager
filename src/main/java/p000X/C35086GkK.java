package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.user.model.User;

/* renamed from: X.GkK, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35086GkK implements InterfaceC75793dd {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ GD9 A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C35086GkK(Context context, C0X0 c0x0, FbUserSession fbUserSession, GD9 gd9, String str, String str2) {
        this.A03 = gd9;
        this.A04 = str;
        this.A05 = str2;
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A01 = c0x0;
    }

    @Override // p000X.InterfaceC75793dd
    public void CQL(User user) {
        if (user != null) {
            GD9 gd9 = this.A03;
            C5QF c5qf = new C5QF();
            c5qf.A0D(this.A04);
            c5qf.A1w = this.A05;
            c5qf.A0L = new ParticipantInfo(user);
            gd9.A03 = AbstractC93734aB.A0g(c5qf);
            new C6W0(this.A00).A03(this.A01, this.A02, new FRXParams(gd9));
        }
    }
}
