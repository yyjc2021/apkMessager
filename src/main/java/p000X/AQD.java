package p000X;

/* loaded from: classes5.dex */
public final class AQD implements Runnable {
    public static final String __redex_internal_original_name = "ModeratorControlsStateSyncTopicManager$handleIssuedActions$1";
    public final /* synthetic */ C8MN A00;

    public AQD(C8MN c8mn) {
        this.A00 = c8mn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8MN c8mn = this.A00;
        AbstractC165627oS.A0v(c8mn.A04).A07.A02(true);
        ((C191188zH) AbstractC165627oS.A0m(c8mn.A09)).BhY("TOGGLE_MUTE", null, true);
    }
}
