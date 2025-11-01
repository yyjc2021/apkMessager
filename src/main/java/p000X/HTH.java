package p000X;

/* loaded from: classes8.dex */
public abstract class HTH {
    public final EnumC49262Fc A00;
    public final EnumC49252Fb A01;
    public final String A02;

    public HTH(J4C j4c) {
        this.A00 = j4c.A00;
        EnumC49252Fb enumC49252Fb = j4c.A01;
        this.A01 = enumC49252Fb;
        String str = j4c.A02;
        this.A02 = str;
        if (enumC49252Fb == EnumC49252Fb.DYNAMIC) {
            if (str == null) {
                throw new AWQ("Disk cache id must be set for dynamic cache choice");
            }
        } else if (str != null && str.length() != 0) {
            throw new AWQ("Ensure that if you want to use a disk cache id, you set the CacheChoice to DYNAMIC");
        }
    }

    public int hashCode() {
        EnumC49262Fc enumC49262Fc = this.A00;
        int iHashCode = (enumC49262Fc != null ? enumC49262Fc.hashCode() : 0) * 31;
        EnumC49252Fb enumC49252Fb = this.A01;
        int iHashCode2 = (iHashCode + (enumC49252Fb != null ? enumC49252Fb.hashCode() : 0)) * 31;
        String str = this.A02;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }
}
