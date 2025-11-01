package p000X;

/* renamed from: X.11z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC256311z implements InterfaceC256211y {
    A04("sc", 0),
    A03("ca", 1),
    A02("ce", 2),
    A01("tr", 3),
    A05("fr", 4),
    A06("dr", 5);

    public final String mJsonKey;
    public final Class mType;

    @Override // p000X.InterfaceC256211y
    public String Av1() {
        return this.mJsonKey;
    }

    @Override // p000X.InterfaceC256211y
    public Class BMp() {
        return this.mType;
    }

    EnumC256311z(String str, int i) {
        this.mJsonKey = str;
        this.mType = cls;
    }
}
