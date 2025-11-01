package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Arrays;

/* renamed from: X.A0m */
/* loaded from: classes5.dex */
public final class C21059A0m {
    public DialogInterfaceC37358Hog A00;
    public final C273418w A01 = C273318u.A00(68401);
    public final InterfaceC22214Ahr A02 = new C9RC(this, 1);

    public static final void A00(Context context, FbUserSession fbUserSession, C21059A0m c21059A0m, Integer num, Object... objArr) {
        C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(c21059A0m.A01)).A04(context);
        c23061AwOA04.A0M(2132032378);
        c23061AwOA04.A0J(num != null ? context.getString(num.intValue(), Arrays.copyOf(objArr, objArr.length)) : null);
        c23061AwOA04.A0A(null);
        c23061AwOA04.A0H(new DDG(fbUserSession, c21059A0m, 4));
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA04.A0L();
        c21059A0m.A00 = dialogInterfaceC37358HogA0L;
        ((InterfaceC22289Aj9) C1C7.A02(null, fbUserSession, 68165)).A6M(c21059A0m.A02);
        dialogInterfaceC37358HogA0L.show();
    }
}
