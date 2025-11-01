package p000X;

import com.facebook.messaging.presence.unifiedpresence.UnifiedPresenceViewLoggerItem;

/* loaded from: classes7.dex */
public final class EJ2 implements InterfaceC88884Cl {
    public Long A00;
    public Long A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final EnumC32461FLd A05;
    public final UnifiedPresenceViewLoggerItem A06;
    public final String A07;
    public final String A08;
    public final String A09;

    public EJ2(EnumC32461FLd enumC32461FLd, UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItem, Long l, Long l2, String str, String str2, String str3, int i, int i2, long j) {
        this.A05 = enumC32461FLd;
        this.A04 = j;
        this.A02 = i;
        this.A03 = i2;
        this.A09 = str;
        this.A06 = unifiedPresenceViewLoggerItem;
        this.A00 = l;
        this.A01 = l2;
        this.A08 = str2;
        this.A07 = str3;
    }

    @Override // p000X.InterfaceC88884Cl
    public long Auf() {
        return this.A04;
    }
}
