package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import java.util.List;

/* renamed from: X.Ffn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32947Ffn {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C35382Gr3 A05;
    public Fz8 A06;
    public EVV A07;
    public C35292GpZ A08;
    public List A09;
    public boolean A0A;

    public void A00(User user) {
        if (C5S5.A00(user)) {
            return;
        }
        long jA0B = AbstractC22358AkJ.A0B(user);
        String strA0z = AbstractC22353AkE.A0z(user);
        ((GLK) C273418w.A0D(this.A03)).A02(new C31761EsB(FOX.A02, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, strA0z, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, jA0B));
    }
}
