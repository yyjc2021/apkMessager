package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SHT extends C0JW {
    public static final SHT A02;
    public EnumC53342Zk A00;
    public String A01;

    static {
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        SHT sht = new SHT();
        sht.A00 = enumC53342Zk;
        sht.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = sht;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SHT) {
                SHT sht = (SHT) obj;
                if (this.A00 != sht.A00 || !C24750yX.areEqual(this.A01, sht.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + C18P.A05(this.A01);
    }
}
