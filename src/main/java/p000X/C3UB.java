package p000X;

import android.net.Uri;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.collect.ImmutableList;

/* renamed from: X.3UB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3UB implements InterfaceC78183kB {
    public Uri A00;
    public InterfaceC78183kB A01;

    @Override // p000X.C4Lg
    public String AkC() {
        return this.A01.AkC();
    }

    @Override // p000X.C4Lg
    public ImmutableList AkD() {
        ImmutableList immutableListAkD = this.A01.AkD();
        C24750yX.A0C(immutableListAkD);
        return immutableListAkD;
    }

    @Override // p000X.InterfaceC78183kB
    public Uri Anu(int i, int i2, int i3) {
        return this.A01.Anu(i, i2, i3);
    }

    @Override // p000X.C4Lg
    public int B2h() {
        return this.A01.B2h();
    }

    @Override // p000X.C4Lg
    public PicSquare B5X() {
        return null;
    }

    @Override // p000X.C4Lg
    public InterfaceC76023eN B7i() {
        return null;
    }

    @Override // p000X.InterfaceC78183kB
    public /* synthetic */ String B90() {
        return null;
    }

    @Override // p000X.C4Lg
    public EnumC51172Oe BJY() {
        EnumC51172Oe enumC51172OeBJY = this.A01.BJY();
        C24750yX.A0C(enumC51172OeBJY);
        return enumC51172OeBJY;
    }

    @Override // p000X.C4Lg
    public Integer BJa() {
        Integer numBJa = this.A01.BJa();
        C24750yX.A0C(numBJa);
        return numBJa;
    }

    @Override // p000X.C4Lg
    public int BJu() {
        return this.A01.BJu();
    }

    @Override // p000X.InterfaceC78183kB
    public ImmutableList BMH(int i, int i2) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Uri uri = this.A00;
        if (uri != null) {
            builder.add((Object) uri);
        }
        builder.addAll(this.A01.BMH(i, i2));
        return C1C4.A01(builder);
    }

    @Override // p000X.C4Lg
    public ImmutableList BMX() {
        return C18N.A0c();
    }

    @Override // p000X.C4Lg
    public boolean Bbr() {
        return false;
    }

    @Override // p000X.C4Lg
    public boolean D9G() {
        return this.A01.D9G();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3UB) {
                C3UB c3ub = (C3UB) obj;
                if (!C24750yX.areEqual(this.A01, c3ub.A01) || !C24750yX.areEqual(this.A00, c3ub.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C0CV.A00(this.A01, this.A00);
    }
}
