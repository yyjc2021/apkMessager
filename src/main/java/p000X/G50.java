package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.extensions.ExtensionNotificationView;
import com.facebook.messaging.model.messages.Message;
import java.util.concurrent.ExecutorService;

/* loaded from: classes7.dex */
public final class G50 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public Fv6 A02;
    public Message A03;
    public C43961wV A04;
    public Runnable A05;
    public ExecutorService A06;

    public static final void A00(G50 g50) {
        C43961wV c43961wV = g50.A04;
        c43961wV.A01().removeCallbacks(g50.A05);
        c43961wV.A01().setOnClickListener(null);
        C113475Ty c113475Ty = ((ExtensionNotificationView) c43961wV.A01()).A03;
        if (c113475Ty == null) {
            C24750yX.A0O("hideShowSpring");
            throw C0RU.createAndThrow();
        }
        c113475Ty.A07(0.0d);
        g50.A03 = null;
    }
}
