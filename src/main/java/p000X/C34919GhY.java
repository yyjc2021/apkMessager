package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONException;

/* renamed from: X.GhY */
/* loaded from: classes7.dex */
public final class C34919GhY implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SetProfilePictureMethod";
    public final NF1 A00 = (NF1) C272118f.A01(100995);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) throws JSONException {
        MediaResource mediaResource = (MediaResource) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair(AbstractC22351AkC.A00(726), AnonymousClass001.A15().put("x", 0).put("y", 0).put(Property.ICON_TEXT_FIT_WIDTH, 1).put(Property.ICON_TEXT_FIT_HEIGHT, 1).toString()), arrayListA0t);
        ECF.A1P(c864640tA0M, "set_profile_photo");
        c864640tA0M.A0J = arrayListA0t;
        c864640tA0M.A06 = C0RG.A01;
        c864640tA0M.A02();
        String strA02 = mediaResource.A02();
        if (strA02 != null) {
            c864640tA0M.A0F = StringFormatUtil.formatStrLocaleSafe("me/picture/%s", strA02);
        } else {
            C864240o c864240o = new C864240o(this.A00.A01(mediaResource), Property.SYMBOL_Z_ORDER_SOURCE);
            c864640tA0M.A0F = "me/picture";
            c864640tA0M.A0I = ImmutableList.m411of((Object) c864240o);
        }
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
