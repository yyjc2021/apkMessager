package p000X;

import com.facebook.inspiration.model.InspirationTTSParams;
import com.facebook.inspiration.model.InspirationTTSVoiceType;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QYi {
    public int A00;
    public InspirationTTSVoiceType A01;
    public String A02;
    public String A03;
    public Set A04;

    public QYi(InspirationTTSParams inspirationTTSParams) {
        this.A04 = AnonymousClass001.A0x();
        C2N6.A06(inspirationTTSParams);
        if (inspirationTTSParams == null) {
            throw AnonymousClass001.A0R("mTextForTTS");
        }
        this.A02 = inspirationTTSParams.A02;
        this.A00 = inspirationTTSParams.A00;
        this.A01 = inspirationTTSParams.A01;
        this.A03 = inspirationTTSParams.A03;
        this.A04 = C18N.A0y(inspirationTTSParams.A04);
    }

    public void A00(InspirationTTSVoiceType inspirationTTSVoiceType) {
        this.A01 = inspirationTTSVoiceType;
        C2N6.A07(inspirationTTSVoiceType, "ttsVoiceType");
        if (this.A04.contains("ttsVoiceType")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A04);
        this.A04 = hashSetA0y;
        hashSetA0y.add("ttsVoiceType");
    }

    public QYi() {
        this.A04 = AnonymousClass001.A0x();
        this.A02 = "";
        this.A00 = 0;
        this.A03 = "";
    }
}
