package p000X;

import com.facebook.crossposting.contentcompatibility.model.CrossPostingMetadata;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QZ2 {
    public EnumC56808SWq A00;
    public EnumC52223Pgm A01;
    public PgE A02;
    public PhS A03;
    public ImmutableList A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public QZ2(CrossPostingMetadata crossPostingMetadata) {
        this.A09 = AnonymousClass001.A0x();
        this.A01 = crossPostingMetadata.A01;
        this.A03 = crossPostingMetadata.A03;
        this.A05 = crossPostingMetadata.A05;
        this.A00 = crossPostingMetadata.A00;
        this.A0A = crossPostingMetadata.A0A;
        this.A0B = crossPostingMetadata.A0B;
        this.A0C = crossPostingMetadata.A0C;
        this.A0D = crossPostingMetadata.A0D;
        this.A0E = crossPostingMetadata.A0E;
        this.A0F = crossPostingMetadata.A0F;
        this.A06 = crossPostingMetadata.A06;
        this.A02 = crossPostingMetadata.A02;
        this.A04 = crossPostingMetadata.A04;
        this.A0G = crossPostingMetadata.A0G;
        this.A07 = crossPostingMetadata.A07;
        this.A08 = crossPostingMetadata.A08;
        this.A09 = C18N.A0y(crossPostingMetadata.A09);
    }

    public void A00(PhS phS) {
        this.A03 = phS;
        C2N6.A07(phS, "contentIneligibility");
        if (this.A09.contains("contentIneligibility")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A09);
        this.A09 = hashSetA0y;
        hashSetA0y.add("contentIneligibility");
    }

    public QZ2() {
        this.A09 = AnonymousClass001.A0x();
        this.A05 = AbstractC93734aB.A10();
    }
}
