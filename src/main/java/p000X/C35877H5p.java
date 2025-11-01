package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.xanalytics.XAnalyticsNative;
import com.facebook.xanalytics.provider.NativeXAnalyticsProvider;
import com.mapbox.mapboxsdk.BuildConfig;

/* renamed from: X.H5p */
/* loaded from: classes7.dex */
public final class C35877H5p implements XAnalyticsNative.XAnalyticsPropertiesProvider {
    public final /* synthetic */ NativeXAnalyticsProvider A00;

    public C35877H5p(NativeXAnalyticsProvider nativeXAnalyticsProvider) {
        this.A00 = nativeXAnalyticsProvider;
    }

    @Override // com.facebook.xanalytics.XAnalyticsNative.XAnalyticsPropertiesProvider
    public String[] get() {
        String str = ((FbUserSessionImpl) C1BN.A01()).A00;
        NativeXAnalyticsProvider nativeXAnalyticsProvider = this.A00;
        nativeXAnalyticsProvider.A01.get();
        return new String[]{BuildConfig.VERSION_NAME, str, ((C30851Pw) nativeXAnalyticsProvider.A02.get()).A03()};
    }
}
