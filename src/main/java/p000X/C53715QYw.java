package p000X;

import com.facebook.inspiration.model.movableoverlay.InspirationPollInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationTextState;
import com.facebook.inspiration.model.movableoverlay.TextToolActiveState;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QYw */
/* loaded from: classes10.dex */
public final class C53715QYw {
    public InspirationPollInfo A00;
    public TextToolActiveState A01;
    public EnumC52159Pdm A02;
    public ImmutableList A03;
    public Set A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public C53715QYw(InspirationTextState inspirationTextState) {
        this.A04 = AnonymousClass001.A0x();
        C2N6.A06(inspirationTextState);
        this.A03 = inspirationTextState.A03;
        this.A05 = inspirationTextState.A05;
        this.A06 = inspirationTextState.A06;
        this.A07 = inspirationTextState.A07;
        this.A00 = inspirationTextState.A00;
        this.A08 = inspirationTextState.A08;
        this.A09 = inspirationTextState.A09;
        this.A02 = inspirationTextState.A02;
        this.A01 = inspirationTextState.A01;
        this.A04 = C18N.A0y(inspirationTextState.A04);
    }

    public void A00(EnumC52159Pdm enumC52159Pdm) {
        this.A02 = enumC52159Pdm;
        C2N6.A07(enumC52159Pdm, "openReason");
        if (this.A04.contains("openReason")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A04);
        this.A04 = hashSetA0y;
        hashSetA0y.add("openReason");
    }

    public C53715QYw() {
        this.A04 = AnonymousClass001.A0x();
    }
}
