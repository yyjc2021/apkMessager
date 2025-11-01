package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.user.model.UserKey;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HYf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36552HYf implements CallerContextable {
    public static final String __redex_internal_original_name = "ProfilePaletteExtractor";
    public final CallerContext A01 = CallerContext.A0A(C36552HYf.class, "thread_tile_view", "thread_tile");
    public final Executor A03 = AbstractC93734aB.A1F(16440);
    public final C53962ak A02 = (C53962ak) C272118f.A01(65898);
    public final Map A00 = C18N.A10();

    public final void A00(Uri uri, FbUserSession fbUserSession, UserKey userKey, Function0 function0, Function1 function1) {
        boolean zA1a = AbstractC22361AkM.A1a(uri, userKey, fbUserSession);
        Object obj = this.A00.get(userKey);
        if (obj != null) {
            function1.invoke(obj);
            return;
        }
        C2CA c2ca = new C2CA();
        c2ca.A08 = zA1a;
        C2C8 c2c8 = new C2C8(c2ca);
        C2F8 c2f8A01 = C2F8.A01(uri);
        c2f8A01.A04 = c2c8;
        c2f8A01.A0A = EnumC49252Fb.SMALL;
        this.A02.A00(fbUserSession, this.A01, c2f8A01.A04(), userKey).DDv(new HZV(0, function1, userKey, function0, this), this.A03);
    }
}
