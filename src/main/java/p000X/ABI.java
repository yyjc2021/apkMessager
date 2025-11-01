package p000X;

import android.net.Uri;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.attribution.AttributionVisibility;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes5.dex */
public final class ABI implements InterfaceC22234AiC {
    public static final AttributionVisibility A04 = new AttributionVisibility(true, false, false, false, false);
    public long A00;
    public C9YN A01;
    public Message A02;
    public String A03;

    @Override // p000X.InterfaceC22234AiC
    public CallToAction AZr() {
        return null;
    }

    @Override // p000X.InterfaceC22234AiC
    public AttributionVisibility AZs() {
        return A04;
    }

    @Override // p000X.InterfaceC22234AiC
    public Integer AdL() {
        int iOrdinal = this.A01.ordinal();
        if (iOrdinal == 0) {
            return C0RG.A02;
        }
        if (iOrdinal == 1) {
            return C0RG.A03;
        }
        throw AnonymousClass001.A0L("Unknown P2P attribution type");
    }

    @Override // p000X.InterfaceC22234AiC
    public Uri As8() {
        return null;
    }

    @Override // p000X.InterfaceC22234AiC
    public Message Az3() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22234AiC
    public void CyB(C199559bu c199559bu) {
    }

    @Override // p000X.InterfaceC22234AiC
    public String getIdentifier() {
        ThreadKey threadKey = this.A02.A0V;
        String strValueOf = String.valueOf(threadKey != null ? Long.valueOf(threadKey.A05) : null);
        C24750yX.A0C(strValueOf);
        return strValueOf;
    }

    @Override // p000X.InterfaceC22234AiC
    public String getName() {
        return "";
    }
}
