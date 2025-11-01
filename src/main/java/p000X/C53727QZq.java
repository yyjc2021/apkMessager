package p000X;

import com.facebook.ipc.inspiration.model.InspirationMediaState;
import com.facebook.ipc.inspiration.model.SmartTrimTrimmerBackupData;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QZq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53727QZq {
    public int A00;
    public int A01;
    public int A02;
    public PhT A03;
    public PeS A04;
    public SmartTrimTrimmerBackupData A05;
    public String A06;
    public String A07;
    public Set A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public C53727QZq(InspirationMediaState inspirationMediaState) {
        this.A08 = AnonymousClass001.A0x();
        C2N6.A06(inspirationMediaState);
        this.A00 = inspirationMediaState.A00;
        this.A01 = inspirationMediaState.A01;
        this.A09 = inspirationMediaState.A09;
        this.A0A = inspirationMediaState.A0A;
        this.A0B = inspirationMediaState.A0B;
        this.A0C = inspirationMediaState.A0C;
        this.A0D = inspirationMediaState.A0D;
        this.A0E = inspirationMediaState.A0E;
        this.A06 = inspirationMediaState.A06;
        this.A04 = inspirationMediaState.A04;
        this.A07 = inspirationMediaState.A07;
        this.A03 = inspirationMediaState.A03;
        this.A05 = inspirationMediaState.A05;
        this.A02 = inspirationMediaState.A02;
        this.A08 = C18N.A0y(inspirationMediaState.A08);
    }

    public void A00(PhT phT) {
        this.A03 = phT;
        C2N6.A07(phT, "mediaSource");
        if (this.A08.contains("mediaSource")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A08);
        this.A08 = hashSetA0y;
        hashSetA0y.add("mediaSource");
    }

    public void A01(String str) {
        this.A06 = str;
        C2N6.A07(str, "mediaContentPath");
    }

    public C53727QZq() {
        this.A08 = AnonymousClass001.A0x();
        this.A00 = -11184811;
        this.A06 = "";
        this.A02 = -11184811;
    }
}
