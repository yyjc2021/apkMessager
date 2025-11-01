package p000X;

import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;

/* renamed from: X.58l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1086458l implements InterfaceC163557ke {
    public final long A00;
    public final InterfaceC162287iU A01;
    public final InterfaceC162297iV A02;
    public final E7D A03;
    public final C5CF A04;
    public final ImmutableList A05;
    public final CharSequence A06;

    public C1086458l(InterfaceC162287iU interfaceC162287iU, InterfaceC162297iV interfaceC162297iV, E7D e7d, C5CF c5cf, ImmutableList immutableList, CharSequence charSequence, long j) {
        C24750yX.A0G(c5cf, 6);
        this.A03 = e7d;
        this.A01 = interfaceC162287iU;
        this.A02 = interfaceC162297iV;
        this.A05 = immutableList;
        this.A04 = c5cf;
        this.A06 = charSequence;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(interfaceC163557ke != null ? interfaceC163557ke.getClass() : null, C1086458l.class)) {
            return false;
        }
        if (interfaceC163557ke == null) {
            C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.ui.list.item.twoline.TwoLineListItem");
            throw C0RU.createAndThrow();
        }
        C1086458l c1086458l = (C1086458l) interfaceC163557ke;
        return this.A00 == c1086458l.A00 && AbstractC22967Aue.A00(this.A03, c1086458l.A03) && C7Bt.A00(this.A01, c1086458l.A01) && AbstractC152587Bu.A00(this.A02, c1086458l.A02) && AbstractC152607Bw.A00(this.A05, c1086458l.A05);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A00;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("id", this.A00);
        stringHelper.add("tile", this.A03);
        stringHelper.add("name", this.A01);
        stringHelper.add("snippet", this.A02);
        stringHelper.add("accessories", this.A05);
        return C24750yX.A03(stringHelper);
    }
}
