package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class JTO {
    public C0NH A00;
    public C1CI A01;
    public QPG A02;
    public InterfaceC76673fl A03;
    public C5VN A04;

    public static MediaResource A00(Uri uri, FbUserSession fbUserSession, JTO jto, C40825JUc c40825JUc, String str) throws IOException {
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A03(uri);
        c5vsA00.A02();
        c5vsA00.A06(c40825JUc.A04);
        c5vsA00.A09(c40825JUc.A07);
        c5vsA00.A0f = Integer.valueOf(c40825JUc.A00);
        c5vsA00.A0v = c40825JUc.A0B;
        c5vsA00.A0u = c40825JUc.A0A;
        c5vsA00.A0Y = c40825JUc.A06;
        c5vsA00.A05(c40825JUc.A03);
        c5vsA00.A0m = c40825JUc.A08;
        c5vsA00.A0A("is_full_screen", String.valueOf(false));
        c5vsA00.A0A(AbstractC93724aA.A00(143), c40825JUc.A0C);
        c5vsA00.A0x = str;
        c5vsA00.A0Q = c40825JUc.A05;
        c5vsA00.A0t = c40825JUc.A09;
        jto.A04.A0C(fbUserSession, c5vsA00);
        return AbstractC93734aB.A0p(c5vsA00);
    }
}
