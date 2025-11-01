package p000X;

/* loaded from: classes7.dex */
public final class EHE implements InterfaceC162097iB {
    public final /* synthetic */ EHD A00;

    public EHE(EHD ehd) {
        this.A00 = ehd;
    }

    @Override // p000X.InterfaceC162097iB
    public final C49182Eu AgY(String str) {
        int i;
        if ("bucket_position_offset".equals(str)) {
            i = this.A00.A00;
        } else if ("session_length".equals(str)) {
            i = this.A00.A02;
        } else {
            if (!"session_depth".equals(str)) {
                return null;
            }
            i = this.A00.A01;
        }
        C49182Eu c49182Eu = new C49182Eu();
        c49182Eu.A01 = "INT";
        c49182Eu.A00 = i;
        return c49182Eu;
    }
}
