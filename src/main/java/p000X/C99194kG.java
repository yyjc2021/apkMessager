package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Messenger;
import android.os.PowerManager;
import com.facebook.common.build.BuildConstants;
import java.util.Collections;
import java.util.List;

/* renamed from: X.4kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C99194kG {
    public static List A09;
    public PowerManager.WakeLock A00;
    public C4Z6 A01;
    public final int A02;
    public final Context A03;
    public final Bundle A04;
    public final Messenger A05;
    public final AnonymousClass405 A06;
    public final C99184kF A07;
    public final String A08;

    public C99194kG(Context context, Bundle bundle, Messenger messenger, AnonymousClass405 anonymousClass405, C99184kF c99184kF, String str, int i) {
        this.A05 = messenger;
        this.A04 = bundle;
        this.A08 = str;
        this.A06 = anonymousClass405;
        this.A02 = i;
        this.A03 = context;
        this.A07 = c99184kF;
    }

    public static C99194kG A00(Context context, Bundle bundle) {
        Messenger messenger = (Messenger) bundle.getParcelable("_messenger");
        Bundle bundle2 = bundle.getBundle("_extras");
        String string = bundle.getString("_hack_action");
        int i = bundle.getInt("_job_id", -1);
        if (i != -1) {
            Bundle bundle3 = bundle.getBundle("_fallback_config");
            return new C99194kG(context, bundle2, messenger, new AnonymousClass405(bundle.getBundle("_upload_job_config")), bundle3 != null ? new C99184kF(bundle3.getLong("min_delay_ms", -1L), bundle3.getLong("max_delay_ms", -1L), bundle3.getString("action")) : null, string, i);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("_job_id is ");
        throw new MLR(AnonymousClass001.A0b(bundle.get("_job_id"), sbA0k));
    }

    public static List A01() {
        List listSynchronizedList;
        synchronized (C99194kG.class) {
            listSynchronizedList = A09;
            if (listSynchronizedList == null) {
                listSynchronizedList = Collections.synchronizedList(AnonymousClass001.A0u(1));
                A09 = listSynchronizedList;
            }
        }
        return listSynchronizedList;
    }

    public Bundle A02() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("_messenger", this.A05);
        bundle.putBundle("_extras", this.A04);
        bundle.putString("_hack_action", this.A08);
        bundle.putBundle("_upload_job_config", new Bundle(this.A06.A00(new AnonymousClass406(new Bundle()))));
        bundle.putInt("_job_id", this.A02);
        C99184kF c99184kF = this.A07;
        if (c99184kF != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("min_delay_ms", c99184kF.A01);
            bundle2.putLong("max_delay_ms", c99184kF.A00);
            bundle2.putString("action", c99184kF.A02);
            bundle2.putInt("__VERSION_CODE", BuildConstants.A01());
            bundle.putBundle("_fallback_config", bundle2);
        }
        return bundle;
    }
}
