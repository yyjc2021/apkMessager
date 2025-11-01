package p000X;

import com.facebook.share.model.LinksPreview;
import com.facebook.share.protocol.LinksPreviewParams;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Ghc */
/* loaded from: classes7.dex */
public final class C34923Ghc implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "LinksPreviewMethod";
    public final C47P A00 = (C47P) C272118f.A01(98421);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        LinksPreviewParams linksPreviewParams = (LinksPreviewParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        String str = linksPreviewParams.A03;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("url", str));
        }
        String str2 = linksPreviewParams.A02;
        if (str2 != null) {
            arrayListA0t.add(new BasicNameValuePair("id", str2));
        }
        String str3 = linksPreviewParams.A01;
        if (str3 != null) {
            arrayListA0t.add(new BasicNameValuePair(AbstractC93724aA.A00(7), str3));
        }
        ImmutableList immutableList = linksPreviewParams.A00;
        if (!immutableList.isEmpty()) {
            arrayListA0t.add(new BasicNameValuePair("requested_sizes", this.A00.A0T(immutableList)));
        }
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("raw_share_params", Boolean.TRUE.toString()), arrayListA0t);
        ECF.A1P(c864640tA0M, "links.preview");
        ECH.A1H(c864640tA0M, "links_preview", arrayListA0t);
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        C4Qu c4Qu = new C4Qu(null, ECG.A0h(c867842a));
        c4Qu.A00 = this.A00;
        return c4Qu.A1G(LinksPreview.class);
    }
}
