package p000X;

import java.util.Set;

/* renamed from: X.3No, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70813No implements InterfaceC76433fJ {
    public C0M4 A00;
    public Set A01;
    public Set A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public volatile boolean A07;

    @Override // p000X.InterfaceC76433fJ
    public void AOf() {
        if (this.A07) {
            this.A00.get();
        }
    }

    @Override // p000X.InterfaceC76433fJ
    public void BTo() {
        if (this.A04) {
            this.A00.get();
        }
    }

    @Override // p000X.InterfaceC76433fJ
    public boolean BX6(String str) {
        if (this.A03 && this.A07) {
            this.A00.get();
        }
        return !this.A01.contains(str) && this.A02.contains(str);
    }

    @Override // p000X.InterfaceC76433fJ
    public boolean BbD() {
        return true;
    }

    @Override // p000X.InterfaceC76433fJ
    public boolean BbY() {
        return this.A06;
    }

    @Override // p000X.InterfaceC76433fJ
    public void DDf() {
        this.A00.get();
        this.A07 = true;
    }
}
