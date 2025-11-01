package p000X;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;

/* renamed from: X.72O, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C72O extends C0JW {
    public final int A00;
    public final int A01;
    public final InterfaceC22040Aec A02;
    public final ComposerEvent A03;
    public final ComposerEvent A04;
    public final ComposerEvent A05;
    public final C4F8 A06;
    public final boolean A07;

    public C72O(InterfaceC22040Aec interfaceC22040Aec, ComposerEvent composerEvent, ComposerEvent composerEvent2, ComposerEvent composerEvent3, C4F8 c4f8, int i, int i2, boolean z) {
        this.A06 = c4f8;
        this.A00 = i;
        this.A04 = composerEvent;
        this.A03 = composerEvent2;
        this.A07 = z;
        this.A01 = i2;
        this.A02 = interfaceC22040Aec;
        this.A05 = composerEvent3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C72O) {
                C72O c72o = (C72O) obj;
                if (!C24750yX.areEqual(this.A06, c72o.A06) || this.A00 != c72o.A00 || !C24750yX.areEqual(this.A04, c72o.A04) || !C24750yX.areEqual(this.A03, c72o.A03) || this.A07 != c72o.A07 || this.A01 != c72o.A01 || !C24750yX.areEqual(this.A02, c72o.A02) || !C24750yX.areEqual(this.A05, c72o.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC56782gY.A01((AnonymousClass002.A03(this.A04, (C18N.A06(this.A06) + this.A00) * 31) + AnonymousClass001.A00(this.A03)) * 31, this.A07) + this.A01) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A05);
    }
}
