package p000X;

import android.os.Handler;
import android.os.IBinder;

/* renamed from: X.4ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95164ct extends AbstractC23570vN implements IBinder.DeathRecipient {
    public boolean A00;
    public final Handler A01;
    public final boolean A02;
    public final boolean A03;
    public final C0N1 A04;
    public final boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95164ct(C0LY c0ly) {
        boolean z;
        boolean z2;
        super(c0ly);
        boolean zA1Z = false;
        this.A00 = false;
        this.A04 = new C50886OgN(this, 0);
        C0LY c0lyA0T = AbstractC93734aB.A0T(this);
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            z = C18N.A1X(C1CO.A08(), 36316787461205609L);
        }
        this.A03 = z;
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            z2 = C18N.A1X(C1CO.A08(), 2342159796675685999L);
        }
        this.A05 = z2;
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            zA1Z = AbstractC93754aD.A1Z(C1CO.A08(), 36316787464154749L);
        }
        this.A02 = zA1Z;
        this.A01 = c0ly.Aav();
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        this.A00 = true;
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "ActivityThreadProtector";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        boolean z = this.A05;
        if (z || this.A03 || this.A02) {
            AbstractC057302p.A01(this.A04);
            AbstractC09950Nn.A00();
            if (z) {
                C96074eg.A01.A00(this);
            }
        }
    }
}
