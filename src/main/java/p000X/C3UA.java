package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.collect.ImmutableList;

/* renamed from: X.3UA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3UA implements InterfaceC78183kB {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C51332Ox A03;
    public InterfaceC76023eN A04;

    @Override // p000X.C4Lg
    public String AkC() {
        return this.A03.AkC();
    }

    @Override // p000X.C4Lg
    public ImmutableList AkD() {
        return this.A03.A04;
    }

    @Override // p000X.InterfaceC78183kB
    public Uri Anu(int i, int i2, int i3) {
        return this.A03.Anu(i, i2, i3);
    }

    @Override // p000X.C4Lg
    public int B2h() {
        return this.A03.B2h();
    }

    @Override // p000X.C4Lg
    public PicSquare B5X() {
        return null;
    }

    @Override // p000X.C4Lg
    public InterfaceC76023eN B7i() {
        return this.A04;
    }

    @Override // p000X.InterfaceC78183kB
    public /* synthetic */ String B90() {
        return null;
    }

    @Override // p000X.C4Lg
    public EnumC51172Oe BJY() {
        return this.A03.A03;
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
        return this.A03.BMH(i, i2);
    }

    @Override // p000X.C4Lg
    public ImmutableList BMX() {
        return this.A03.A06;
    }

    @Override // p000X.C4Lg
    public boolean Bbr() {
        return this.A03.Bbr();
    }

    @Override // p000X.C4Lg
    public boolean D9G() {
        return this.A03.A0A;
    }
}
