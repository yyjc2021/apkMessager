package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes7.dex */
public final class F3T extends AbstractC35343GqP {
    public final DataSourceIdentifier A00;
    public final InterfaceC36382HQh A01 = new C35393GrH(this, 4);
    public final HR5 A02 = new C35400GrP(this);
    public final FbUserSession A03;

    public F3T(FbUserSession fbUserSession, DataSourceIdentifier dataSourceIdentifier) {
        this.A03 = fbUserSession;
        this.A00 = dataSourceIdentifier;
    }

    public static ImmutableMap A00(FbUserSession fbUserSession, C2B8 c2b8, GDU gdu, Object obj) {
        new F3T(fbUserSession, ClientDataSourceIdentifier.A0q);
        return ((C34147G9h) obj).A00(fbUserSession, c2b8, gdu);
    }
}
