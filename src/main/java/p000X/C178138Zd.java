package p000X;

import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.8Zd */
/* loaded from: classes5.dex */
public final class C178138Zd {
    public final C273418w A00 = C273518x.A00(65723);

    public static final void A00(C178138Zd c178138Zd, Message message, Integer num, String str) {
        C35291fi c35291fi = (C35291fi) C273418w.A0D(c178138Zd.A00);
        if (C193289Aa.A00 == null) {
            synchronized (C193289Aa.class) {
                if (C193289Aa.A00 == null) {
                    C193289Aa.A00 = new C193289Aa(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA3q = C193289Aa.A00.A00.A3q(str);
        if (abstractC62122riA3q.A0C()) {
            abstractC62122riA3q.A09("message_id", message.A1f);
            abstractC62122riA3q.A09("attribution_type", AbstractC202209iZ.A00(num));
            ContentAppAttribution contentAppAttribution = message.A0A;
            abstractC62122riA3q.A09("app_id", contentAppAttribution != null ? contentAppAttribution.A04 : null);
            abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "attribution_module");
            abstractC62122riA3q.A03();
        }
    }
}
