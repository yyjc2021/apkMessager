package p000X;

import android.net.Uri;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.attribution.AttributionVisibility;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;

/* loaded from: classes5.dex */
public final class ABJ implements InterfaceC22234AiC {
    public Uri A00;
    public C199559bu A01;
    public final CallToAction A02;
    public final Message A03;
    public final Integer A04;

    public ABJ(Message message, Integer num) {
        this.A03 = message;
        ContentAppAttribution contentAppAttribution = message.A0A;
        if (contentAppAttribution == null) {
            throw AnonymousClass001.A0O();
        }
        this.A04 = num;
        this.A02 = contentAppAttribution.A00;
    }

    @Override // p000X.InterfaceC22234AiC
    public CallToAction AZr() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22234AiC
    public AttributionVisibility AZs() {
        AttributionVisibility attributionVisibility;
        ContentAppAttribution contentAppAttribution = this.A03.A0A;
        if (contentAppAttribution == null || (attributionVisibility = contentAppAttribution.A01) == null) {
            throw AnonymousClass001.A0O();
        }
        return attributionVisibility;
    }

    @Override // p000X.InterfaceC22234AiC
    public Integer AdL() {
        return this.A04;
    }

    @Override // p000X.InterfaceC22234AiC
    public Uri As8() {
        String str;
        ContentAppAttribution contentAppAttribution = this.A03.A0A;
        if (contentAppAttribution != null && (str = contentAppAttribution.A09) != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null) {
                return uriA04;
            }
        }
        return this.A00;
    }

    @Override // p000X.InterfaceC22234AiC
    public Message Az3() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22234AiC
    public synchronized void CyB(C199559bu c199559bu) {
        this.A01 = c199559bu;
    }

    @Override // p000X.InterfaceC22234AiC
    public String getIdentifier() {
        String str;
        ContentAppAttribution contentAppAttribution = this.A03.A0A;
        return (contentAppAttribution == null || (str = contentAppAttribution.A04) == null) ? "" : str;
    }

    @Override // p000X.InterfaceC22234AiC
    public String getName() {
        String str;
        ContentAppAttribution contentAppAttribution = this.A03.A0A;
        return (contentAppAttribution == null || (str = contentAppAttribution.A06) == null) ? "" : str;
    }
}
