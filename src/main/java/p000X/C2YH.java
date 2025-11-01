package p000X;

/* renamed from: X.2YH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2YH implements InterfaceC90074Ie {
    public final InterfaceC78183kB A00;

    public /* synthetic */ C2YH(InterfaceC78183kB interfaceC78183kB) {
        this.A00 = interfaceC78183kB;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2YH) && C24750yX.areEqual(this.A00, ((C2YH) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        InterfaceC78183kB interfaceC78183kB = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ChannelProfileThreadImage(threadTileViewData=");
        return AnonymousClass001.A0a(interfaceC78183kB, sbA0k);
    }
}
