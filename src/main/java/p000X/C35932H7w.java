package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.Address;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.H7w, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35932H7w implements InterfaceC878647k {
    public final /* synthetic */ double A00;
    public final /* synthetic */ double A01;
    public final /* synthetic */ Context A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C32184F4j A04;
    public final /* synthetic */ String A05;

    public C35932H7w(Context context, FbUserSession fbUserSession, C32184F4j c32184F4j, String str, double d, double d2) {
        this.A04 = c32184F4j;
        this.A05 = str;
        this.A00 = d;
        this.A01 = d2;
        this.A02 = context;
        this.A03 = fbUserSession;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        J3T j3t = (J3T) obj;
        C32184F4j c32184F4j = this.A04;
        String str = this.A05;
        double d = this.A00;
        double d2 = this.A01;
        FbUserSession fbUserSession = this.A03;
        ThreadKey threadKey = j3t.A00;
        if (threadKey == null) {
            return C1E6.A09(GSH.error(FN3.A0T));
        }
        threadKey.A0z();
        boolean z = j3t.A01;
        Location location = new Location(AnonymousClass001.A0x(), d, d2, -1, c32184F4j.A00.now());
        threadKey.A0z();
        InterfaceC44516Kxy interfaceC44516Kxy = (InterfaceC44516Kxy) C1C7.A04(fbUserSession, z ? 100924 : 82899);
        SettableFuture settableFutureA0f = C18N.A0f();
        String strA0z = threadKey.A0z();
        Address address = new Address(location, "", true);
        C34583Gbu c34583Gbu = new C34583Gbu(location, c32184F4j, settableFutureA0f, str);
        if (interfaceC44516Kxy instanceof AbstractC42502KAa) {
            ((AbstractC42502KAa) interfaceC44516Kxy).A02(c34583Gbu, address, strA0z, null);
            return settableFutureA0f;
        }
        interfaceC44516Kxy.D7D(c34583Gbu, address, strA0z);
        return settableFutureA0f;
    }
}
