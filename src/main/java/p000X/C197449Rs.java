package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.MontageCard;
import com.google.common.base.MoreObjects;
import java.util.Arrays;

/* renamed from: X.9Rs */
/* loaded from: classes5.dex */
public final class C197449Rs extends C99J implements InterfaceC22329Ajq {
    public long A00;
    public Message A01;
    public MontageCard A02;
    public Integer A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A0H;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return equals(interfaceC22329Ajq);
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A0H == interfaceC22329Ajq.BBO() && C24750yX.areEqual(interfaceC22329Ajq.getClass(), C197449Rs.class) && this.A00 == ((C197449Rs) interfaceC22329Ajq).A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C197449Rs c197449Rs = (C197449Rs) obj;
                if (this.A06 != c197449Rs.A06 || !C24750yX.areEqual(this.A02, c197449Rs.A02) || !C24750yX.areEqual(this.A01, c197449Rs.A01) || !C24750yX.areEqual(this.A04, c197449Rs.A04) || this.A05 != c197449Rs.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A04, null, this.A02, this.A01.A1f, Boolean.valueOf(this.A05), Boolean.valueOf(this.A06)});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("displayName", this.A04);
        return C24750yX.A03(stringHelper);
    }
}
