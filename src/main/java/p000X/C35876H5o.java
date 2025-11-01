package p000X;

import android.net.Uri;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: X.H5o, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35876H5o implements InterfaceC78183kB {
    public Uri A00;
    public C51182Of A01;
    public ImmutableList A02;

    @Override // p000X.C4Lg
    public String AkC() {
        return null;
    }

    @Override // p000X.C4Lg
    public ImmutableList AkD() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC78183kB
    public Uri Anu(int i, int i2, int i3) {
        if (i >= 0) {
            ImmutableList immutableList = this.A02;
            if (i < immutableList.size() && this.A01 != null) {
                immutableList.get(i);
            }
        }
        return null;
    }

    @Override // p000X.C4Lg
    public int B2h() {
        if (this.A00 != null) {
            return 1;
        }
        return this.A02.size();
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
        return EnumC51172Oe.A0T;
    }

    @Override // p000X.C4Lg
    public Integer BJa() {
        return C0RG.A00;
    }

    @Override // p000X.C4Lg
    public int BJu() {
        return 0;
    }

    @Override // p000X.InterfaceC78183kB
    public ImmutableList BMH(int i, int i2) {
        ImmutableList immutableListCopyOf;
        Uri uri = this.A00;
        if (uri != null) {
            immutableListCopyOf = ImmutableList.m411of((Object) uri);
        } else {
            immutableListCopyOf = ImmutableList.copyOf((Collection) new C36721iF(new RE0(this, i2, i, 1), this.A02));
        }
        C24750yX.A0F(immutableListCopyOf);
        return immutableListCopyOf;
    }

    @Override // p000X.C4Lg
    public ImmutableList BMX() {
        return this.A02;
    }

    @Override // p000X.C4Lg
    public boolean Bbr() {
        return this.A00 != null;
    }

    @Override // p000X.C4Lg
    public boolean D9G() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C35876H5o c35876H5o = (C35876H5o) obj;
                if (!C24750yX.areEqual(this.A01, c35876H5o.A01) || !C24750yX.areEqual(this.A02, c35876H5o.A02) || !C24750yX.areEqual(this.A00, c35876H5o.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A02, this.A00});
    }
}
