package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.8u8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8u8 extends AbstractC36470HUl {
    public C188658uq A00;
    public Long A01;
    public String A02;
    public final Integer A03;

    public C8u8(Integer num) {
        this.A03 = num;
    }

    @Override // p000X.AbstractC36470HUl
    public C1GB A00(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        C167327sI c167327sIA04;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, c167227rv, c6j9, c6ic, anonymousClass899);
        C18O.A1P(c6ix, 6, playerOrigin);
        C24750yX.A0G(c6i3, 9);
        C24750yX.A0B(c6j9.A01);
        if (C18N.A1X(C1CO.A08(), 36322997986021049L)) {
            return new C8uC(null, playerOrigin, c167227rv, c6ix, c6j9, c6ic, this.A00, this.A03, this.A01, "CoverImageParamsKey", this.A02);
        }
        boolean z = false;
        if (c6ix == C6IX.A06 && (c167327sIA04 = c167227rv.A04()) != null && C18O.A1Y(c167327sIA04.A0L, true)) {
            z = true;
        }
        if (c6ix != C6IX.A0C && c6ix != C6IX.A07 && !z) {
            return null;
        }
        return new C8uC(null, playerOrigin, null, null, c6j9, null, this.A00, this.A03, this.A01, "CoverImageParamsKey", this.A02);
    }

    @Override // p000X.AbstractC36470HUl
    public void A01(C188658uq c188658uq, String str) {
        this.A00 = c188658uq;
        this.A02 = str;
    }

    @Override // p000X.AbstractC36470HUl
    public void A02(Long l) {
        this.A01 = l;
    }

    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A00;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "CoverImagePluginDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        C24750yX.A0G(c6j9, 0);
        ImmutableMap immutableMap = c6j9.A04;
        return (immutableMap == null || !C18O.A1Y(immutableMap.get("HideVideoCoverImage"), true)) && c6j9.A02("CoverImageParamsKey") != null;
    }

    public C8u8() {
        this(-16777216);
    }
}
