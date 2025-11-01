package p000X;

import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes5.dex */
public final class AEF implements InterfaceC22329Ajq {
    public final InstantGameInfoProperties A00;
    public final ThreadKey A01;
    public final C152537Bm A02;
    public final boolean A03;

    public AEF(InstantGameInfoProperties instantGameInfoProperties, ThreadKey threadKey, C152537Bm c152537Bm, boolean z) {
        this.A02 = c152537Bm;
        this.A00 = instantGameInfoProperties;
        this.A01 = threadKey;
        this.A03 = z;
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return AbstractC165607oQ.A06(this.A02);
    }

    @Override // p000X.InterfaceC163767kz
    public Message B38() {
        return ((InterfaceC163767kz) C18N.A0p(this.A02.A00)).B38();
    }

    @Override // p000X.InterfaceC163767kz
    public Integer BBN() {
        return C0RG.A0C;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A05;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return equals(interfaceC22329Ajq) && this.A03 == ((AEF) interfaceC22329Ajq).A03;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A05 == interfaceC22329Ajq.BBO() && AbstractC165607oQ.A06(this.A02) == interfaceC22329Ajq.Auf();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C152537Bm c152537Bm = this.A02;
                C152537Bm c152537Bm2 = ((AEF) obj).A02;
                if (!C24750yX.areEqual(c152537Bm, c152537Bm2) || AbstractC165607oQ.A06(c152537Bm) != AbstractC165607oQ.A06(c152537Bm2)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A02, Boolean.valueOf(this.A03));
    }
}
