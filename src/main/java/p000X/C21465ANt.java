package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.Map;
import kotlin.Deprecated;

@Deprecated(message = "by using the noop implementation which causes data attribution issue for media rendering performance data, please reach out to messenger_thread_image_pre if you still plan to use it in prod")
/* renamed from: X.ANt, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21465ANt implements InterfaceC147926v3 {
    public static final C21465ANt A00 = new C21465ANt();

    @Override // p000X.InterfaceC147926v3
    public /* synthetic */ Map AyY(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX, C83B c83b, int i) {
        return C05A.A0E();
    }

    @Override // p000X.InterfaceC147926v3
    public /* synthetic */ Map AyZ(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX, Photo photo) {
        return C05A.A0E();
    }

    @Override // p000X.InterfaceC147926v3
    public /* synthetic */ void D5R(boolean z, long j) {
    }
}
