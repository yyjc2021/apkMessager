package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* renamed from: X.A9q, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21134A9q implements InterfaceC55859RrC {
    public final /* synthetic */ C174528Cw A00;
    public final /* synthetic */ EffectItem A01;

    public C21134A9q(C174528Cw c174528Cw, EffectItem effectItem) {
        this.A00 = c174528Cw;
        this.A01 = effectItem;
    }

    @Override // p000X.InterfaceC55859RrC
    public String B5I() {
        return this.A01.A0Y;
    }

    @Override // p000X.InterfaceC55859RrC
    public void CCR() {
        AnonymousClass001.A09().post(new APJ(this.A00));
    }

    @Override // p000X.InterfaceC55859RrC
    public void CCu() {
        int iIntValue;
        for (AbstractC200789fr abstractC200789fr : C174528Cw.A01(this.A00).A0Q) {
            if (abstractC200789fr instanceof C9RF) {
                C8IB.A05(((C9RF) abstractC200789fr).A00);
            }
        }
        AbstractC21063A0r abstractC21063A0r = (AbstractC21063A0r) C272118f.A01(67449);
        Integer num = abstractC21063A0r.A01;
        if (num == null || (iIntValue = num.intValue()) >= 101) {
            return;
        }
        abstractC21063A0r.A03 = true;
        AbstractC21063A0r.A00(abstractC21063A0r, iIntValue, ((101 - iIntValue) * EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1) / 5);
    }
}
