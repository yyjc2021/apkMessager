package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.fbservice.service.ServiceException;

/* loaded from: classes7.dex */
public final class H6R implements InterfaceC60126U9q {
    public Context A00;
    public C133746Pz A01;
    public boolean A02;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    @Override // p000X.InterfaceC60126U9q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bzs(Exception exc) {
        boolean z;
        if (exc instanceof ServiceException) {
            z = ((ServiceException) exc).errorCode != EnumC37701k2.CONNECTION_FAILURE;
        }
        Context context = this.A00;
        Resources resources = context.getResources();
        C125865w9 c125865w9 = (C125865w9) C28231Dh.A01(context, 49309);
        C125865w9 c125865w92 = new C125865w9(context, c125865w9.A01, c125865w9.A02, c125865w9.A03, c125865w9.A04);
        GD1 gd1 = new GD1(resources);
        gd1.A05 = resources.getString(2132034946);
        gd1.A04 = resources.getString(z ? 2132034945 : 2132034944);
        GRP.A01(gd1, c125865w92);
    }

    @Override // p000X.InterfaceC60126U9q
    public void Bzt() {
        AbstractC165617oR.A1T(this.A01, this.A02 ? 2132025757 : 2132025860);
    }
}
