package p000X;

/* renamed from: X.RNc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54784RNc implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$logReleaseAfterPlay$1";
    public final /* synthetic */ C51073Oja A00;

    public RunnableC54784RNc(C51073Oja c51073Oja) {
        this.A00 = c51073Oja;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51073Oja c51073Oja = this.A00;
        C115545c3 c115545c3 = c51073Oja.A0c;
        String str = c51073Oja.A0b.A0u;
        EnumC51121OkR enumC51121OkR = EnumC51121OkR.A0W;
        EnumC51000OiK enumC51000OiK = EnumC51000OiK.A15;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Video was released while playing. playerOrigin=");
        c115545c3.A0r(enumC51000OiK, enumC51121OkR, str, AnonymousClass001.A0b(c51073Oja.A0F, sbA0k));
        c51073Oja.A0e.A03(enumC51000OiK, enumC51121OkR, str, AnonymousClass001.A0b(c51073Oja.A0F, AnonymousClass001.A0n("Video was released while playing. playerOrigin=")));
    }
}
