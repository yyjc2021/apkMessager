package p000X;

import com.facebook.inspiration.model.InspirationPostAction;
import com.facebook.inspiration.model.InspirationPublishState;
import com.facebook.inspiration.model.PendingStoryShortcutAudience;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QZm {
    public InspirationPostAction A00;
    public PendingStoryShortcutAudience A01;
    public String A02;
    public Set A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public QZm(InspirationPublishState inspirationPublishState) {
        this.A03 = AnonymousClass001.A0x();
        C2N6.A06(inspirationPublishState);
        this.A04 = inspirationPublishState.A04;
        this.A05 = inspirationPublishState.A05;
        this.A06 = inspirationPublishState.A06;
        this.A07 = inspirationPublishState.A07;
        this.A01 = inspirationPublishState.A01;
        this.A00 = inspirationPublishState.A00;
        this.A02 = inspirationPublishState.A02;
        this.A08 = inspirationPublishState.A08;
        this.A03 = C18N.A0y(inspirationPublishState.A03);
    }

    public void A00(InspirationPostAction inspirationPostAction) {
        this.A00 = inspirationPostAction;
        C2N6.A07(inspirationPostAction, "postAction");
        if (this.A03.contains("postAction")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A03);
        this.A03 = hashSetA0y;
        hashSetA0y.add("postAction");
    }

    public void A01(String str) {
        this.A02 = str;
        C2N6.A07(str, "publishPreProcessingStatus");
    }

    public QZm() {
        this.A03 = AnonymousClass001.A0x();
        this.A02 = "not_started";
    }
}
