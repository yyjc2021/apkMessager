package p000X;

import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import java.util.List;

/* renamed from: X.Hfb */
/* loaded from: classes8.dex */
public final class C36925Hfb extends AbstractC36927Hfd {
    public final C36924Hfa A00;
    public final BloksComponentQueryResources A01;
    public final List A02;
    public final long A03;
    public final LEF A04;
    public final Runnable A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36925Hfb(C36924Hfa c36924Hfa, LEF lef, BloksComponentQueryResources bloksComponentQueryResources, Runnable runnable, List list, long j, boolean z) {
        super(lef, runnable, j, z);
        C24750yX.A0G(lef, 5);
        this.A00 = c36924Hfa;
        this.A01 = bloksComponentQueryResources;
        this.A02 = list;
        this.A03 = j;
        this.A04 = lef;
        this.A05 = runnable;
        this.A06 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36925Hfb) {
                C36925Hfb c36925Hfb = (C36925Hfb) obj;
                if (!C24750yX.areEqual(this.A00, c36925Hfb.A00) || !C24750yX.areEqual(this.A01, c36925Hfb.A01) || !C24750yX.areEqual(this.A02, c36925Hfb.A02) || this.A03 != c36925Hfb.A03 || this.A04 != c36925Hfb.A04 || !C24750yX.areEqual(this.A05, c36925Hfb.A05) || this.A06 != c36925Hfb.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass002.A03(this.A04, AbstractC22364AkP.A00(this.A03, (((C18N.A06(this.A00) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31)) + AbstractC93734aB.A02(this.A05)) * 31, this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CachedComponentQueryResponse(initialResponse=");
        sbA0k.append(this.A00);
        sbA0k.append(", resources=");
        sbA0k.append(this.A01);
        sbA0k.append(", extensions=");
        sbA0k.append(this.A02);
        sbA0k.append(", responseTimestampMs=");
        sbA0k.append(this.A03);
        sbA0k.append(", queryPurpose=");
        sbA0k.append(this.A04);
        sbA0k.append(", cleanup=");
        sbA0k.append(this.A05);
        sbA0k.append(", isComplete=");
        return AbstractC36440HSv.A0i(sbA0k, this.A06);
    }
}
