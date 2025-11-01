package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;

/* renamed from: X.574 */
/* loaded from: classes4.dex */
public final class AnonymousClass574 implements InterfaceC163557ke {
    public final long A00;
    public final InterfaceC162287iU A01;
    public final InterfaceC162297iV A02;
    public final E7D A03;
    public final EnumC1083756x A04;
    public final MigColorScheme A05;
    public final ImmutableList A06;
    public final CharSequence A07;
    public final Integer A08;
    public final boolean A09;

    public AnonymousClass574(InterfaceC162287iU interfaceC162287iU, InterfaceC162297iV interfaceC162297iV, E7D e7d, EnumC1083756x enumC1083756x, MigColorScheme migColorScheme, ImmutableList immutableList, CharSequence charSequence, Integer num, long j, boolean z) {
        this.A00 = j;
        this.A03 = e7d;
        this.A01 = interfaceC162287iU;
        this.A02 = interfaceC162297iV;
        this.A06 = immutableList;
        this.A04 = enumC1083756x;
        this.A05 = migColorScheme;
        this.A09 = z;
        this.A07 = charSequence;
        this.A08 = num;
    }

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke == null || interfaceC163557ke.getClass() != AnonymousClass574.class) {
            return false;
        }
        AnonymousClass574 anonymousClass574 = (AnonymousClass574) interfaceC163557ke;
        return this.A00 == anonymousClass574.A00 && AbstractC22967Aue.A00(this.A03, anonymousClass574.A03) && C7Bt.A00(this.A01, anonymousClass574.A01) && AbstractC152587Bu.A00(this.A02, anonymousClass574.A02) && this.A07 == anonymousClass574.A07 && AbstractC152607Bw.A00(this.A06, anonymousClass574.A06) && this.A04 == anonymousClass574.A04 && Objects.equal(this.A05, anonymousClass574.A05) && this.A09 == anonymousClass574.A09 && AbstractC57752iI.A00(this.A08, anonymousClass574.A08);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A00;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("id", this.A00);
        stringHelper.add("tile", this.A03);
        stringHelper.add("title", this.A01);
        stringHelper.add("subtitle", this.A02);
        stringHelper.add("accessories", this.A06);
        stringHelper.add("titleStyle", this.A04);
        stringHelper.add("colorScheme", AnonymousClass001.A0X(this.A05));
        stringHelper.add("isEnabled", this.A09);
        stringHelper.add("accessorySpacing", this.A08);
        return stringHelper.toString();
    }
}
