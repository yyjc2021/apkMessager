package p000X;

import android.content.Context;

/* renamed from: X.AsV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22837AsV extends AbstractC89014Dc implements C4E5 {
    public static final InterfaceC89214Ea A01 = new C22838AsW();
    public long A00;

    public C22837AsV(long j) {
        super(C0RG.A01);
        A0I(new C49452Fw(A01, this));
        this.A00 = j;
    }

    @Override // p000X.AbstractC89014Dc
    public boolean A0J() {
        return true;
    }

    @Override // p000X.AbstractC89014Dc
    public long A0M() {
        return this.A00;
    }

    @Override // p000X.AbstractC89014Dc
    public C4E5 A0N() {
        return this;
    }

    @Override // p000X.C4E5
    public /* synthetic */ boolean ADZ() {
        return false;
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        return AbstractC22356AkH.A0N(context);
    }

    @Override // p000X.C4E5
    public /* synthetic */ Object B6a() {
        return getClass();
    }

    @Override // p000X.C4E5
    public /* synthetic */ AbstractC63052tF B6b() {
        return C49382Fo.A00;
    }

    @Override // p000X.C4E5
    public /* synthetic */ C2K3 Byd(int i) {
        return C2K4.A00(this, i);
    }

    @Override // p000X.C4E5
    public /* synthetic */ int Chd() {
        return 3;
    }
}
