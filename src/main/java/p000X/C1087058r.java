package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.58r */
/* loaded from: classes4.dex */
public final class C1087058r implements InterfaceC163557ke {
    public final long A00;
    public final InterfaceC162287iU A01;
    public final InterfaceC162297iV A02;
    public final InterfaceC162297iV A03;
    public final E7D A04;
    public final CKD A05;
    public final MigColorScheme A06;
    public final ImmutableList A07;
    public final CharSequence A08;

    public C1087058r(C27650CzL c27650CzL) {
        this.A00 = c27650CzL.A00;
        this.A04 = c27650CzL.A04;
        InterfaceC162287iU interfaceC162287iU = c27650CzL.A01;
        Preconditions.checkNotNull(interfaceC162287iU);
        this.A01 = interfaceC162287iU;
        this.A03 = c27650CzL.A03;
        this.A02 = c27650CzL.A02;
        this.A07 = c27650CzL.A09;
        this.A05 = c27650CzL.A07;
        MigColorScheme migColorScheme = c27650CzL.A08;
        Preconditions.checkNotNull(migColorScheme);
        this.A06 = migColorScheme;
        this.A08 = c27650CzL.A0A;
    }

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke == null || interfaceC163557ke.getClass() != C1087058r.class) {
            return false;
        }
        C1087058r c1087058r = (C1087058r) interfaceC163557ke;
        return this.A00 == c1087058r.A00 && C7Bt.A00(this.A01, c1087058r.A01) && AbstractC152587Bu.A00(this.A03, c1087058r.A03) && AbstractC152587Bu.A00(this.A02, c1087058r.A02) && AbstractC152607Bw.A00(this.A07, c1087058r.A07) && AbstractC22967Aue.A00(this.A04, c1087058r.A04) && Objects.equal(this.A06, c1087058r.A06) && this.A05 == c1087058r.A05;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A00;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("id", this.A00);
        stringHelper.add("tile", this.A04);
        stringHelper.add("title", this.A01);
        stringHelper.add("subtitle", this.A03);
        stringHelper.add("metatext", this.A02);
        stringHelper.add("accessories", this.A07);
        stringHelper.add("subtitlestyle", this.A05);
        stringHelper.add("colorScheme", AnonymousClass001.A0X(this.A06));
        return stringHelper.toString();
    }
}
