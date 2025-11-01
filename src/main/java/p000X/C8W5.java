package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.8W5 */
/* loaded from: classes5.dex */
public final class C8W5 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A01;

    public C8W5() {
        super("GifAttributionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Message message;
        ContentAppAttribution contentAppAttribution;
        int i;
        C181488gO c181488gO = this.A01;
        C24750yX.A0G(c41681s6, 0);
        if (c181488gO == null || (message = c181488gO.A03) == null || (contentAppAttribution = message.A0A) == null) {
            return null;
        }
        String str = contentAppAttribution.A04;
        if (C24750yX.areEqual(str, C9YS.A02.value)) {
            i = C01892.messenger_gif_attribution_giphy;
        } else {
            if (!C24750yX.areEqual(str, C9YS.A04.value)) {
                return null;
            }
            i = C01892.messenger_gif_attribution_tenor;
        }
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2S(i);
        c2ggA05.A0R();
        c2ggA05.A1K(C01882._name_removed__res_0x7f19002a);
        c2ggA05.A1A(C01882._name_removed__res_0x7f190015);
        c2ggA05.A12(0.0f);
        c2ggA05.A1v(AnonymousClass277.LEFT, 0.0f);
        c2ggA05.A0D();
        return c2ggA05.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
