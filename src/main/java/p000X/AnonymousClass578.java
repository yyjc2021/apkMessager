package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.MoreObjects;
import java.util.Arrays;

/* renamed from: X.578, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass578 implements InterfaceC163557ke {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public U9Q A04;
    public C29T A05;
    public MigColorScheme A06;
    public CharSequence A07;
    public boolean A08;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof AnonymousClass578)) {
            return false;
        }
        AnonymousClass578 anonymousClass578 = (AnonymousClass578) interfaceC163557ke;
        return C24750yX.areEqual(this.A07, anonymousClass578.A07) && this.A05 == anonymousClass578.A05 && C24750yX.areEqual(this.A04, anonymousClass578.A04) && this.A01 == anonymousClass578.A01 && this.A02 == anonymousClass578.A02 && this.A00 == anonymousClass578.A00 && C24750yX.areEqual(this.A06, anonymousClass578.A06) && this.A08 == anonymousClass578.A08;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        long j = this.A03;
        return j == -1 ? Arrays.hashCode(new Object[]{this.A07, this.A05, this.A04, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A00), this.A06, null}) : j;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("text", this.A07);
        stringHelper.add("textStyle", this.A05);
        stringHelper.add("textColor", this.A04);
        stringHelper.add("horizontalPaddingDp", this.A01);
        stringHelper.add("topPaddingDp", this.A02);
        stringHelper.add("bottomPaddingDp", this.A00);
        stringHelper.add("colorScheme", AnonymousClass001.A0X(this.A06));
        stringHelper.add("accessibleClickableSpans", this.A08);
        stringHelper.add("textAlignment", (Object) null);
        return C24750yX.A03(stringHelper);
    }
}
