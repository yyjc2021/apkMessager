package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.GcD */
/* loaded from: classes7.dex */
public final class C34601GcD implements C44B {
    public final GA1 A01 = new GA1();
    public final GA1 A03 = new GA1();
    public final C17980lP A02 = (C17980lP) C272118f.A01(65752);
    public C3JW A00 = new C3JW(C0RG.A0C, null, null, false);

    public synchronized void A00(C3JW c3jw) {
        this.A00 = c3jw;
    }

    @Override // p000X.C44B
    public synchronized Map Ail() {
        ImmutableMap.Builder builderA15;
        builderA15 = ECF.A15();
        ECG.A1Q(builderA15, this.A01, "latestInboxFromPush");
        ECG.A1Q(builderA15, this.A03, "latestInboxFromFetch");
        ECG.A1Q(builderA15, this.A00, "latestMarkFolderSeenResult");
        return builderA15.build();
    }
}
