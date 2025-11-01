package p000X;

/* loaded from: classes8.dex */
public final class JAA {
    public long A00;
    public Boolean A01;
    public Integer A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAA) {
                JAA jaa = (JAA) obj;
                if (!C24750yX.areEqual(this.A03, jaa.A03) || this.A00 != jaa.A00 || !C24750yX.areEqual(this.A01, jaa.A01) || !C24750yX.areEqual(this.A02, jaa.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0C(AbstractC22364AkP.A00(this.A00, AbstractC93734aB.A03(this.A03)), AnonymousClass001.A00(this.A01)) + AbstractC93734aB.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Point(name=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC22351AkC.A00(9));
        sbA0k.append(this.A00);
        sbA0k.append(", isStart=");
        sbA0k.append(this.A01);
        AbstractC36440HSv.A1S(sbA0k, ", pointData=");
        sbA0k.append(", instanceKey=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
