package p000X;

/* loaded from: classes10.dex */
public final class R9N implements InterfaceC162847jU {
    public static final R9N A00 = new R9N();

    @Override // p000X.InterfaceC162847jU
    public final void logWarning(String str) {
        C24750yX.A0G(str, 0);
        C132086Jm c132086Jm = C132796Mg.A0c;
        if (c132086Jm == null) {
            C24750yX.A0O("heroServicePlayerCallbackStatic");
            throw C0RU.createAndThrow();
        }
        c132086Jm.Cej("MEDIA_CODEC_RENDERER_UPGRADE", "MEDIA_CODEC_RENDERER_SUPPORT_FORMAT_CHANGE", str);
    }
}
