package p000X;

/* renamed from: X.AIw, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21366AIw implements InterfaceC30100E8m {
    public final /* synthetic */ C146096ru A00;
    public final /* synthetic */ InterfaceC22129AgF A01;
    public final /* synthetic */ String A02;

    public C21366AIw(C146096ru c146096ru, InterfaceC22129AgF interfaceC22129AgF, String str) {
        this.A00 = c146096ru;
        this.A01 = interfaceC22129AgF;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC30100E8m
    public final void Bqf(BWS bws, String str, boolean z) {
        if (bws == null) {
            if (!z) {
                this.A00.A08.remove(str);
            }
            this.A01.CWZ();
        } else {
            C146096ru c146096ru = this.A00;
            c146096ru.A08.put(str, bws);
            c146096ru.A00(this.A01, this.A02);
        }
    }
}
