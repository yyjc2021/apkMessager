package p000X;

/* renamed from: X.Oow, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51264Oow implements InterfaceC55780RpG {
    public final /* synthetic */ InterfaceC55780RpG A00;
    public final /* synthetic */ InterfaceC55780RpG A01;

    public C51264Oow(InterfaceC55780RpG interfaceC55780RpG, InterfaceC55780RpG interfaceC55780RpG2) {
        this.A00 = interfaceC55780RpG;
        this.A01 = interfaceC55780RpG2;
    }

    @Override // p000X.InterfaceC55780RpG
    public boolean test(Object obj) {
        return this.A00.test(obj) && this.A01.test(obj);
    }
}
