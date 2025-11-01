package p000X;

import android.content.ComponentName;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.JSv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40796JSv {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public static final Intent A00(C40796JSv c40796JSv) {
        Intent intent = new Intent();
        intent.setComponent(C18N.A1X(C1CO.A03(), 72341710422416921L) ? new ComponentName(FbInjector.A00(), "com.facebook.katana.immersiveactivity.ImmersivePortraitActivity") : (ComponentName) C273418w.A0D(c40796JSv.A01));
        intent.putExtra("target_fragment", 8);
        intent.putExtra("inflate_fragment_before_animation", true);
        intent.putExtra("title_bar_search_button_visible", false);
        return intent;
    }
}
