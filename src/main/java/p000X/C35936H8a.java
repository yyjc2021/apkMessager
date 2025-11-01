package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.H8a, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35936H8a implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ InterfaceC36417HRx A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ Long A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ C03R A06;

    public C35936H8a(InterfaceC36417HRx interfaceC36417HRx, ThreadKey threadKey, Long l, String str, C03R c03r, long j, long j2) {
        this.A02 = interfaceC36417HRx;
        this.A01 = j;
        this.A05 = str;
        this.A04 = l;
        this.A00 = j2;
        this.A06 = c03r;
        this.A03 = threadKey;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        this.A02.onError(th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4;
        HT4 ht4A0J;
        String strA0m;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C31059EgO.class, -608594666, 376647506)) == null || (strA0m = ht4A0J.A0m()) == null) {
            this.A02.onError(AnonymousClass001.A0T("Failed to start session"));
            return;
        }
        InterfaceC36417HRx interfaceC36417HRx = this.A02;
        long j = this.A01;
        String str = this.A05;
        C2N6.A07(str, "groupishId");
        String string = this.A04.toString();
        long j2 = this.A00;
        C03R c03r = this.A06;
        interfaceC36417HRx.onSuccess(new LiveLocationSession((String) c03r.second, (String) c03r.first, str, null, string, strA0m, "", this.A03.A1F() ? -1 : -2, j, j2, false));
    }
}
