package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.http.interfaces.RequestPriority;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.net.URI;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;

/* renamed from: X.5Or */
/* loaded from: classes4.dex */
public class C112425Or {
    public static final ImmutableMap A06 = ImmutableMap.m428of((Object) "https", (Object) EnumC112435Os.HTTPS, (Object) "http", (Object) EnumC112435Os.HTTP, (Object) "content", (Object) EnumC112435Os.CONTENT, (Object) DGWRegionHintManager.SERVICE_KEY_MSYS, (Object) EnumC112435Os.MSYS, (Object) "file", (Object) EnumC112435Os.FILE);
    public final Uri A00;
    public final CallerContext A01;
    public final RequestPriority A02;
    public final InterfaceC162827jS A03;
    public final EnumC112435Os A04;
    public final ImmutableMap A05;

    public C112425Or(Uri uri, CallerContext callerContext, RequestPriority requestPriority, InterfaceC162827jS interfaceC162827jS, ImmutableMap immutableMap) {
        if (uri == null) {
            Preconditions.checkNotNull(uri);
            throw C0RU.createAndThrow();
        }
        this.A00 = uri;
        EnumC112435Os enumC112435Os = (EnumC112435Os) A06.get(uri.getScheme());
        this.A04 = enumC112435Os == null ? EnumC112435Os.UNSUPPORTED : enumC112435Os;
        this.A03 = interfaceC162827jS;
        this.A01 = callerContext;
        this.A02 = requestPriority;
        this.A05 = immutableMap;
    }

    public HttpUriRequest A00() {
        try {
            return new HttpGet(URI.create(this.A00.toString()));
        } catch (IllegalArgumentException unused) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Invalid URI: ");
            throw AnonymousClass001.A0H(AnonymousClass001.A0b(this.A00, sbA0k));
        }
    }

    public C112425Or(Uri uri, CallerContext callerContext, InterfaceC162827jS interfaceC162827jS) {
        this(uri, callerContext, RequestPriority.A00, interfaceC162827jS, RegularImmutableMap.A03);
    }
}
