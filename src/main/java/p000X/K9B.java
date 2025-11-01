package p000X;

/* loaded from: classes8.dex */
public final class K9B implements OWN {
    public final /* synthetic */ Runnable A00;
    public final /* synthetic */ Runnable A01;
    public final /* synthetic */ String A02;

    public K9B(Runnable runnable, Runnable runnable2, String str) {
        this.A02 = str;
        this.A00 = runnable;
        this.A01 = runnable2;
    }

    @Override // p000X.OWN
    public void CCL() {
        String str = this.A02;
        Runnable runnable = this.A01;
        C3KW.A00(str, "MontageFbStoriesEditorLauncherImpl", "msgr_unification_editor_load_fail", null, null);
        runnable.run();
    }

    @Override // p000X.OWN
    public void CCn() {
        String str = this.A02;
        Runnable runnable = this.A00;
        C3KW.A00(str, "MontageFbStoriesEditorLauncherImpl", "msgr_unification_editor_load_success", null, null);
        runnable.run();
    }
}
