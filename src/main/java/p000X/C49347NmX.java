package p000X;

/* renamed from: X.NmX */
/* loaded from: classes9.dex */
public final class C49347NmX implements InterfaceC30159EAt {
    public C1288265b A00;
    public final C273418w A01 = C273518x.A00(132605);

    private final C1288265b A00(String str, int i) {
        C0M4 c0m4 = this.A01.A00;
        M1N m1n = (M1N) c0m4.get();
        if (!C18N.A0Q(m1n.A01).Ac7(AbstractC105044wJ.A00, true) || m1n.A00.getStreamVolume(1) <= 0) {
            return null;
        }
        return ((L8G) c0m4.get()).A08(str, 1.0f, i);
    }

    @Override // p000X.InterfaceC30159EAt
    public void ChN() {
        A00("meta_ai_voice_inactive_v2", 3);
    }

    @Override // p000X.InterfaceC30159EAt
    public void ChR() {
        A00("meta_ai_voice_mute_v2", 3);
    }

    @Override // p000X.InterfaceC30159EAt
    public void ChS() {
        this.A00 = A00("meta_ai_voice_processing_v2", 0);
    }

    @Override // p000X.InterfaceC30159EAt
    public void ChT() {
        A00("meta_ai_voice_show_banner_v2", 3);
    }

    @Override // p000X.InterfaceC30159EAt
    public void ChX() {
        A00("meta_ai_voice_unmute_v2", 3);
    }

    @Override // p000X.InterfaceC30159EAt
    public void Cha() {
        A00("meta_ai_voice_wake_v2", 3);
    }

    @Override // p000X.InterfaceC30159EAt
    public void DDL() {
        C1288265b c1288265b = this.A00;
        if (c1288265b != null) {
            c1288265b.A06();
        }
        this.A00 = null;
    }
}
