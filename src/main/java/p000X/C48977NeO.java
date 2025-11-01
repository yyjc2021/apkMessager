package p000X;

/* renamed from: X.NeO */
/* loaded from: classes9.dex */
public final class C48977NeO implements InterfaceC161947hw {
    public final C48403N2z A00 = (C48403N2z) AbstractC272018e.A05(98685);

    @Override // p000X.InterfaceC161947hw
    public C2R7 AVk(String str, long j) {
        if (str == null) {
            return null;
        }
        C2R7 c2r7A0H = ECF.A0H(C18M.A00(1188));
        c2r7A0H.A0E("pigeon_reserved_keyword_module", "contacts_upload");
        c2r7A0H.A0C("continuous_upload_state", this.A00.A00().getDbValue());
        return c2r7A0H;
    }
}
