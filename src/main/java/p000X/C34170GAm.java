package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableSet;
import com.google.common.p123io.Files;

/* renamed from: X.GAm */
/* loaded from: classes7.dex */
public final class C34170GAm {
    public static final ImmutableSet A04;
    public Context A00;
    public C1SJ A01;
    public C35221fa A02;
    public C1Ae A03;

    static {
        ImmutableSet immutableSetA07 = ImmutableSet.A07("avi", "flv", "mkv", "mpg", "webm", "wmv", new String[0]);
        C24750yX.A0C(immutableSetA07);
        A04 = immutableSetA07;
    }

    public final boolean A00(Uri uri, FbUserSession fbUserSession, String str) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, uri);
        DialogInterfaceOnClickListenerC34470GTz dialogInterfaceOnClickListenerC34470GTz = DialogInterfaceOnClickListenerC34470GTz.A00;
        String path = uri.getPath();
        if (path != null) {
            ImmutableSet immutableSet = A04;
            C24750yX.A0C(Files.A01(path));
            if (!immutableSet.contains(C24750yX.A04(r0))) {
                return zA0Q;
            }
        }
        C23061AwO c23061AwOA04 = ((C93784aG) AbstractC93744aC.A0f(this.A03, 68401)).A04(this.A00);
        c23061AwOA04.A0M(2132035196);
        c23061AwOA04.A05(2132035195);
        c23061AwOA04.A09(dialogInterfaceOnClickListenerC34470GTz);
        c23061AwOA04.A0K(false);
        c23061AwOA04.A03();
        this.A01.A0G("messenger_video_format_not_supported_dialog", C18O.A0x("fromModule", str), zA0Q);
        C35221fa c35221fa = this.A02;
        c35221fa.A06("fromModule", str);
        c35221fa.A09("messenger_video_format_not_supported_dialog", C18M.A00(31));
        return false;
    }
}
