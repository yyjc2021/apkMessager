package p000X;

/* renamed from: X.RQg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54855RQg implements Runnable {
    public static final String __redex_internal_original_name = "PlacesSearchResultsFragment$6";
    public final /* synthetic */ AbstractC51642Owp A00;
    public final /* synthetic */ String A01;

    public RunnableC54855RQg(AbstractC51642Owp abstractC51642Owp, String str) {
        this.A00 = abstractC51642Owp;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC51642Owp abstractC51642Owp = this.A00;
        abstractC51642Owp.A07 = null;
        abstractC51642Owp.A05.A00(this.A01, abstractC51642Owp.A08);
    }
}
