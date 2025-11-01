package p000X;

/* loaded from: classes9.dex */
public final class OEW implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteFragment$4";
    public final /* synthetic */ LLK A00;
    public final /* synthetic */ LVK A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public OEW(LLK llk, LVK lvk, String str, String str2) {
        this.A00 = llk;
        this.A03 = str;
        this.A01 = lvk;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.A03;
        LVK lvk = this.A01;
        if (str.equals(lvk.A0H())) {
            String str2 = this.A02;
            C24750yX.A0G(str2, 0);
            LVK.A02(null, lvk, str2);
        }
    }
}
