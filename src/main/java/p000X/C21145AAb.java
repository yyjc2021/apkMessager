package p000X;

import android.content.Context;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.AAb, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21145AAb implements InterfaceC44421KwP {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C8HY A01;
    public final /* synthetic */ C8HU A02;

    public C21145AAb(Context context, C8HY c8hy, C8HU c8hu) {
        this.A02 = c8hu;
        this.A01 = c8hy;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC44421KwP
    public void CCN(String str, Throwable th) {
        C133746Pz c133746Pz = (C133746Pz) AbstractC165627oS.A12(this.A00, 49494);
        C152387Av c152387Av = new C152387Av(2132032469);
        c152387Av.A00 = 48;
        c133746Pz.A01(c152387Av);
    }

    @Override // p000X.InterfaceC44421KwP
    public void CCq(EffectItem effectItem) {
        C24750yX.A0G(effectItem, 0);
        C8HU c8hu = this.A02;
        AbstractC203109kD.A00(this.A00, this.A01, c8hu, effectItem);
    }
}
