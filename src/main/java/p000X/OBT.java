package p000X;

/* loaded from: classes9.dex */
public final class OBT implements Runnable {
    public static final String __redex_internal_original_name = "MarkFolderSeenHelper$markFolderSeen$1";
    public final /* synthetic */ AnonymousClass651 A00;
    public final /* synthetic */ EnumC28011By A01;

    public OBT(AnonymousClass651 anonymousClass651, EnumC28011By enumC28011By) {
        this.A00 = anonymousClass651;
        this.A01 = enumC28011By;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass651 anonymousClass651 = this.A00;
        EnumC28011By enumC28011By = this.A01;
        ((InterfaceC88614Az) C273418w.A0D(anonymousClass651.A02)).DDo(C0RG.A0C, C0RG.A00, new OBU(anonymousClass651, enumC28011By), "markFolderSeen");
    }
}
