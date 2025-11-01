package p000X;

import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;

/* renamed from: X.GFb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34257GFb {
    public static final boolean A00(DataSourceIdentifier dataSourceIdentifier) {
        C24750yX.A0G(dataSourceIdentifier, 0);
        return (dataSourceIdentifier instanceof ClientDataSourceIdentifier) && AbstractC18140lj.A0d(((ClientDataSourceIdentifier) dataSourceIdentifier)._loggingName, "local_", false);
    }

    public static final boolean A01(DataSourceIdentifier dataSourceIdentifier) {
        return (dataSourceIdentifier instanceof ClientDataSourceIdentifier) && AbstractC18140lj.A0d(((ClientDataSourceIdentifier) dataSourceIdentifier)._loggingName, "server_", false);
    }
}
