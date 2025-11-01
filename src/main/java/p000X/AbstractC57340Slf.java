package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Slf */
/* loaded from: classes11.dex */
public abstract class AbstractC57340Slf {
    public boolean A00;

    public Uri A01() {
        return null;
    }

    public String A02() {
        return null;
    }

    public void A03() {
    }

    public void A04() {
    }

    public void A05() {
    }

    public void A06(FbUserSession fbUserSession, boolean z) {
    }

    public void A07(ThreadKey threadKey) {
    }

    public void A08(Capabilities capabilities) {
    }

    public void A09(String str) {
    }

    public boolean A0A(FbUserSession fbUserSession, ThreadKey threadKey, Capabilities capabilities) {
        return true;
    }

    public abstract int A0B();

    public abstract View A0C(Context context, View view, FbUserSession fbUserSession);

    public EnumC34131dQ A0D() {
        return null;
    }

    public abstract String A0E();

    public abstract String A0F();

    public abstract void A0G();

    public abstract void A0H(C0X0 c0x0);

    public void A0I(LifecycleOwner lifecycleOwner) {
    }

    public abstract void A0J(FbUserSession fbUserSession);

    public abstract void A0K(FbUserSession fbUserSession, MigColorScheme migColorScheme);

    public abstract boolean A0L();
}
