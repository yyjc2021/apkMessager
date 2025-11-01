package p000X;

import android.net.Uri;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.7yt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC171177yt {
    public static final boolean A00(ThreadKey threadKey) {
        C64I c64i = (C64I) C272118f.A01(68484);
        C28061Ce c28061Ce = C64I.A03;
        String string = threadKey.toString();
        C24750yX.A0C(string);
        C28061Ce c28061CeA06 = C64I.A03.A06("/v2/");
        String strEncode = Uri.encode(string);
        C24750yX.A0C(strEncode);
        return c64i.A00(c28061CeA06.A06(strEncode)) < 1 && threadKey.A1F() && threadKey.A1T() && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324758920517504L);
    }
}
