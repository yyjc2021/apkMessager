package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.locationsharing.core.models.LiveLocationSharer;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;

/* renamed from: X.8sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187878sj implements HRT, InterfaceC36417HRx {

    /* renamed from: $t */
    public final int f538$t;
    public final Object A00;
    public final Object A01;

    public C187878sj(Object obj, Object obj2, int i) {
        this.f538$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        Object obj;
        if (this.f538$t != 0) {
            C24750yX.A0G(th, 0);
            obj = this.A00;
        } else {
            obj = this.A01;
        }
        ((HRT) obj).onError(th);
    }

    @Override // p000X.InterfaceC36417HRx
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ImmutableCollection immutableCollection = (ImmutableCollection) obj;
        if (this.f538$t == 0) {
            InterfaceC36417HRx interfaceC36417HRx = (InterfaceC36417HRx) this.A01;
            C119525kH c119525kH = (C119525kH) this.A00;
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG it = immutableCollection.iterator();
            while (it.hasNext()) {
                LiveLocationSession liveLocationSession = (LiveLocationSession) it.next();
                if (c119525kH.A00.ATz(liveLocationSession)) {
                    builder.add((Object) liveLocationSession);
                }
            }
            interfaceC36417HRx.onSuccess(builder.build());
            return;
        }
        C24750yX.A0G(immutableCollection, 0);
        ((InterfaceC36417HRx) this.A00).onSuccess(immutableCollection);
        C4GG c4ggA0e = C18N.A0e(immutableCollection);
        while (c4ggA0e.hasNext()) {
            LiveLocationSharer liveLocationSharer = (LiveLocationSharer) c4ggA0e.next();
            C89Y c89y = (C89Y) this.A01;
            C142996mO c142996mO = c89y.A00;
            String str = ((EUE) c89y).A00;
            C24750yX.A0C(str);
            String str2 = liveLocationSharer.A04;
            C24750yX.A0C(str2);
            c142996mO.A01(str, str2, liveLocationSharer.A00);
        }
    }
}
