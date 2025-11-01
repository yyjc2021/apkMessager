package p000X;

import com.facebook.litho.LithoView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.HDe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36062HDe implements Runnable {
    public static final String __redex_internal_original_name = "OmnipickerRealtimeMemberSearchFragment$updateContentListener$1$onSearchResultsReceived$1$1";
    public final /* synthetic */ EW3 A00;
    public final /* synthetic */ ImmutableList A01;
    public final /* synthetic */ boolean A02;

    public RunnableC36062HDe(EW3 ew3, ImmutableList immutableList, boolean z) {
        this.A00 = ew3;
        this.A01 = immutableList;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EW3 ew3 = this.A00;
        LithoView lithoView = ew3.A02;
        if (lithoView == null) {
            C24750yX.A0O("contentView");
            throw C0RU.createAndThrow();
        }
        ImmutableList immutableList = this.A01;
        boolean z = this.A02;
        ew3.A0F = false;
        C41681s6 c41681s6 = lithoView.A0A;
        C24750yX.A0C(c41681s6);
        lithoView.A10(EW3.A01(c41681s6, ew3, immutableList, z));
        EW3.A02(lithoView, ew3);
    }
}
