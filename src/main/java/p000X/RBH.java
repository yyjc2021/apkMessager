package p000X;

/* loaded from: classes10.dex */
public final class RBH implements InterfaceC55727RnS {
    public int A00;
    public int A01;
    public String A02;

    @Override // p000X.InterfaceC55727RnS
    public boolean BX3(InterfaceC55727RnS interfaceC55727RnS) {
        if (!(interfaceC55727RnS instanceof RBH)) {
            return false;
        }
        RBH rbh = (RBH) interfaceC55727RnS;
        return this.A00 == rbh.A00 && this.A01 == rbh.A01 && C24750yX.areEqual(this.A02, rbh.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioMediaFormatMetadata{channelCount=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC165597oP.A00(255));
        sbA0k.append(this.A01);
        sbA0k.append(", mime=");
        sbA0k.append(this.A02);
        return AnonymousClass001.A0f(sbA0k);
    }
}
