package p000X;

import android.os.Handler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.6XO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6XO {
    public ThreadKey A00;
    public InterfaceC165367nq A01;
    public final InterfaceC162647j4 A04 = new C8s9(this, 1);
    public final C6XP A03 = new C6XP(this);
    public final Runnable A05 = new Runnable() { // from class: X.6XQ
        public static final String __redex_internal_original_name = "GameAdminMessageImpressionTracker$updateRunnable$1";

        @Override // java.lang.Runnable
        public final void run() {
        }
    };
    public final List A06 = Collections.synchronizedList(new ArrayList());
    public final Handler A02 = new Handler();
}
