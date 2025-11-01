package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.KCb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42555KCb implements InterfaceC22104Afm {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ KD5 A02;
    public final /* synthetic */ boolean A03;

    public C42555KCb(FbUserSession fbUserSession, KD5 kd5, int i, boolean z) {
        this.A02 = kd5;
        this.A03 = z;
        this.A00 = i;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC22104Afm
    public void C2X(String str) {
    }

    @Override // p000X.InterfaceC22104Afm
    public void C2Z(EffectItem effectItem, C209529xi c209529xi) {
        KD5 kd5 = this.A02;
        Handler handlerA0I = AbstractC93754aD.A0I(kd5.A07);
        boolean z = this.A03;
        handlerA0I.post(new KZS(this.A01, kd5, effectItem, c209529xi, this.A00, z));
    }
}
