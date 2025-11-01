package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Av6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22995Av6 extends C0JW implements InterfaceC30085E7w {
    public int A00;
    public int A01;
    public C42271tO A02;
    public C42271tO A03;
    public EnumC53342Zk A04;
    public InterfaceC78183kB A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public Function1 A0A;
    public Function1 A0B;
    public boolean A0C;

    @Override // p000X.InterfaceC30085E7w
    public boolean BbU() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22995Av6) {
                C22995Av6 c22995Av6 = (C22995Av6) obj;
                if (!C24750yX.areEqual(this.A09, c22995Av6.A09) || !C24750yX.areEqual(this.A08, c22995Av6.A08) || !C24750yX.areEqual(this.A05, c22995Av6.A05) || !C24750yX.areEqual(this.A03, c22995Av6.A03) || this.A01 != c22995Av6.A01 || this.A00 != c22995Av6.A00 || !C24750yX.areEqual(this.A0B, c22995Av6.A0B) || !C24750yX.areEqual(this.A02, c22995Av6.A02) || !C24750yX.areEqual(this.A07, c22995Av6.A07) || !C24750yX.areEqual(this.A0A, c22995Av6.A0A) || !C24750yX.areEqual(this.A06, c22995Av6.A06) || this.A04 != c22995Av6.A04 || this.A0C != c22995Av6.A0C) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A04, AnonymousClass001.A04(this.A06, AnonymousClass002.A03(this.A0A, AnonymousClass001.A04(this.A07, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A0B, (((AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A05, (AbstractC93734aB.A03(this.A09) + C18P.A05(this.A08)) * 31)) + this.A01) * 31) + this.A00) * 31)))))), this.A0C);
    }
}
