package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.reactions.model.Reaction;

/* renamed from: X.KHo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42696KHo implements InterfaceC22130AgG {
    public C273418w A00;

    @Override // p000X.InterfaceC22130AgG
    public void A7R(Capabilities capabilities, Reaction reaction, Long l, Long l2, String str) throws NumberFormatException {
        C24750yX.A0G(str, 0);
        ((C37781kC) C273418w.A0D(this.A00)).A0Q(l, reaction.A01, Long.parseLong(str));
    }

    @Override // p000X.InterfaceC22130AgG
    public void CpV(Capabilities capabilities, Long l, String str, String str2) {
        C24750yX.A0G(str, 0);
        ((C37781kC) C273418w.A0D(this.A00)).A0Q(null, null, Long.parseLong(str));
    }
}
