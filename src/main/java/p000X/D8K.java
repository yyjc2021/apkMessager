package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes6.dex */
public final class D8K {
    public static final C28061Ce A01;
    public static final C28061Ce A02;
    public static final C28061Ce A03;
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public static final C28061Ce A06;
    public static final C28061Ce A07;
    public final C273418w A00 = C18N.A0L();

    static {
        C28061Ce c28061CeA06 = AbstractC28041Cc.A0B.A06("memories/");
        A07 = c28061CeA06;
        A03 = c28061CeA06.A06("nux_counter");
        A05 = c28061CeA06.A06("templates_messages_nux_counter");
        A06 = c28061CeA06.A06("templates_swipe_to_change_counter");
        A02 = c28061CeA06.A06("last_sent_memory_server_id");
        A01 = c28061CeA06.A06("e2ee_model_path");
        A04 = c28061CeA06.A06("previously_selected_template_mode");
    }

    public static final FbSharedPreferences A00(D8K d8k) {
        return C273418w.A0B(d8k.A00);
    }
}
