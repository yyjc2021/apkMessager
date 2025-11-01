package p000X;

import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* renamed from: X.9I2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9I2 extends C0JW implements InterfaceC36379HQe {
    public EnumC174368Cd A00;
    public BTN A01;
    public boolean A02;
    public boolean A03;

    public /* synthetic */ C9I2(EnumC174368Cd enumC174368Cd, BTN btn, DefaultConstructorMarker defaultConstructorMarker, int i, boolean z, boolean z2) {
        BTN btn2 = new BTN(16, (Object) null, false);
        this.A02 = false;
        this.A03 = true;
        this.A00 = null;
        this.A01 = btn2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(EnumC174368Cd enumC174368Cd, BTN btn, C9RT c9rt, boolean z, boolean z2) {
        C9I2 c9i2 = new C9I2();
        c9i2.A02 = z;
        c9i2.A03 = z2;
        c9i2.A00 = enumC174368Cd;
        c9i2.A01 = btn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9rt.A00 = c9i2;
        c9rt.A02.postValue(c9i2);
    }

    @Override // p000X.InterfaceC36379HQe
    public BTN Aai() {
        return this.A01;
    }

    @Override // p000X.InterfaceC36379HQe
    public EnumC174368Cd Adb() {
        return this.A00;
    }

    @Override // p000X.InterfaceC36379HQe
    public boolean BE9() {
        return this.A03;
    }

    @Override // p000X.InterfaceC36379HQe
    public boolean BYq() {
        return this.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9I2) {
                C9I2 c9i2 = (C9I2) obj;
                if (this.A02 != c9i2.A02 || this.A03 != c9i2.A03 || this.A00 != c9i2.A00 || !C24750yX.areEqual(this.A01, c9i2.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, (AbstractC56782gY.A01(AbstractC93734aB.A06(this.A02), this.A03) + AnonymousClass001.A00(this.A00)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoSettingsDataViewModelImpl(isLocalVideoOn=");
        sbA0k.append(this.A02);
        sbA0k.append(", showVideoControls=");
        sbA0k.append(this.A03);
        sbA0k.append(", cameraFacing=");
        sbA0k.append(this.A00);
        sbA0k.append(", avatarInformation=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C9I2() {
        boolean z = false;
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 15, z, z);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
