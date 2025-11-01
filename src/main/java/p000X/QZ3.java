package p000X;

import com.facebook.inspiration.capture.multicapture.remix.model.InspirationRemixData;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QZ3 {
    public int A00;
    public int A01;
    public Pg8 A02;
    public MediaData A03;
    public PersistableRect A04;
    public PersistableRect A05;
    public PersistableRect A06;
    public PersistableRect A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public Set A0E;
    public boolean A0F;
    public boolean A0G;

    public QZ3(InspirationRemixData inspirationRemixData) {
        this.A0E = AnonymousClass001.A0x();
        C2N6.A06(inspirationRemixData);
        this.A08 = inspirationRemixData.A08;
        this.A0F = inspirationRemixData.A0F;
        this.A0G = inspirationRemixData.A0G;
        this.A09 = inspirationRemixData.A09;
        this.A04 = inspirationRemixData.A04;
        this.A0A = inspirationRemixData.A0A;
        this.A00 = inspirationRemixData.A00;
        this.A0B = inspirationRemixData.A0B;
        this.A03 = inspirationRemixData.A03;
        this.A0C = inspirationRemixData.A0C;
        this.A05 = inspirationRemixData.A05;
        this.A01 = inspirationRemixData.A01;
        this.A06 = inspirationRemixData.A06;
        this.A07 = inspirationRemixData.A07;
        this.A0D = inspirationRemixData.A0D;
        this.A02 = inspirationRemixData.A02;
        this.A0E = C18N.A0y(inspirationRemixData.A0E);
    }

    public void A00(Pg8 pg8) {
        this.A02 = pg8;
        C2N6.A07(pg8, "selectedLayoutConfiguration");
        if (this.A0E.contains("selectedLayoutConfiguration")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A0E);
        this.A0E = hashSetA0y;
        hashSetA0y.add("selectedLayoutConfiguration");
    }

    public QZ3() {
        this.A0E = AnonymousClass001.A0x();
        this.A0A = "";
        this.A0B = "";
        this.A0D = "REMIX_SIDE_BY_SIDE_LAYOUT";
    }
}
