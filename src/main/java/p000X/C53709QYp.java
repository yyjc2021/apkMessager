package p000X;

import com.facebook.inspiration.model.InspirationNavigationState;
import com.google.common.collect.ImmutableList;

/* renamed from: X.QYp */
/* loaded from: classes10.dex */
public final class C53709QYp {
    public ImmutableList A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public C53709QYp(InspirationNavigationState inspirationNavigationState) {
        C2N6.A06(inspirationNavigationState);
        if (inspirationNavigationState == null) {
            throw AnonymousClass001.A0R("mBackStack");
        }
        this.A00 = inspirationNavigationState.A00;
        this.A01 = inspirationNavigationState.A01;
        this.A02 = inspirationNavigationState.A02;
        this.A03 = inspirationNavigationState.A03;
        this.A04 = inspirationNavigationState.A04;
        this.A05 = inspirationNavigationState.A05;
        this.A06 = inspirationNavigationState.A06;
        this.A07 = inspirationNavigationState.A07;
    }

    public void A00(ImmutableList immutableList) {
        this.A00 = immutableList;
        C2N6.A07(immutableList, "backStack");
    }

    public C53709QYp() {
        this.A00 = ImmutableList.m410of();
    }
}
