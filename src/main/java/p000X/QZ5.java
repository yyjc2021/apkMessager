package p000X;

import com.facebook.inspiration.model.movableoverlay.InspirationPollInfo;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QZ5 {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public int A05;
    public int A06;
    public PhX A07;
    public InspirationOverlayPosition A08;
    public Long A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public Set A0H;
    public boolean A0I;
    public boolean A0J;

    public QZ5(InspirationPollInfo inspirationPollInfo) {
        this.A0H = AnonymousClass001.A0x();
        this.A09 = inspirationPollInfo.A09;
        this.A0A = inspirationPollInfo.A0A;
        this.A0B = inspirationPollInfo.A0B;
        this.A05 = inspirationPollInfo.A05;
        this.A0C = inspirationPollInfo.A0C;
        this.A0D = inspirationPollInfo.A0D;
        this.A0I = inspirationPollInfo.A0I;
        this.A0J = inspirationPollInfo.A0J;
        this.A08 = inspirationPollInfo.A08;
        this.A0E = inspirationPollInfo.A0E;
        this.A00 = inspirationPollInfo.A00;
        this.A01 = inspirationPollInfo.A01;
        this.A02 = inspirationPollInfo.A02;
        this.A03 = inspirationPollInfo.A03;
        this.A0F = inspirationPollInfo.A0F;
        this.A04 = inspirationPollInfo.A04;
        this.A0G = inspirationPollInfo.A0G;
        this.A07 = inspirationPollInfo.A07;
        this.A06 = inspirationPollInfo.A06;
        this.A0H = C18N.A0y(inspirationPollInfo.A0H);
    }

    public void A00(String str) {
        this.A0F = str;
        C2N6.A07(str, "questionText");
    }

    public QZ5() {
        this.A0H = AnonymousClass001.A0x();
        this.A0A = "";
        this.A0B = "";
        this.A0C = "";
        this.A0D = "";
        this.A0E = "";
        this.A0F = "";
        this.A0G = "";
    }
}
