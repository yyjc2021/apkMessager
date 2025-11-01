package p000X;

import android.app.Activity;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.HTr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36456HTr extends HTe implements C49N {
    @Override // p000X.C49N
    public void AUc(Activity activity) {
    }

    @Override // p000X.C49N
    public void Bni() {
    }

    @Override // p000X.C49N
    public void BpU() {
    }

    @Override // p000X.C49N
    public void Bph(Activity activity, Fragment fragment) {
    }

    public boolean Bqs(Activity activity) {
        return false;
    }

    public void BrL(Activity activity) {
    }

    @Override // p000X.C49N
    public void Brd(Activity activity, Bundle bundle) {
    }

    @Override // p000X.C49N
    public void BxB() {
    }

    @Override // p000X.C49N
    public void Bxt() {
    }

    @Override // p000X.C49N
    public void Byb() {
    }

    @Override // p000X.C49N
    public void Bye(Menu menu) {
    }

    public Boolean CAm(Activity activity, KeyEvent keyEvent, int i) {
        AudioManager audioManager;
        int i2;
        if (!(this instanceof C37807Hxp)) {
            if (!(this instanceof C36747Hcb)) {
                return null;
            }
            C36747Hcb c36747Hcb = (C36747Hcb) this;
            if (1 - c36747Hcb.f2172$t != 0) {
                return null;
            }
            ((Function2) c36747Hcb.A01).invoke(Integer.valueOf(i), keyEvent);
            return null;
        }
        C37807Hxp c37807Hxp = (C37807Hxp) this;
        if (i != 24 && i != 25 && i != 164) {
            return null;
        }
        FbUserSession fbUserSession = c37807Hxp.A04;
        if (!((C8Q7) C1C7.A02(c37807Hxp.A00, fbUserSession, 66476)).A00) {
            return null;
        }
        if (i == 25) {
            C0M4 c0m4 = c37807Hxp.A08;
            if (((AudioManager) c0m4.get()).getStreamVolume(3) > 0) {
                ((C118295hQ) c37807Hxp.A07.get()).A04(fbUserSession, "hardware");
            }
            audioManager = (AudioManager) c0m4.get();
            i2 = -1;
        } else {
            if (i != 24) {
                return null;
            }
            C0M4 c0m42 = c37807Hxp.A08;
            if (((AudioManager) c0m42.get()).getStreamVolume(3) < ((AudioManager) c0m42.get()).getStreamMaxVolume(3)) {
                ((C118295hQ) c37807Hxp.A07.get()).A04(fbUserSession, "hardware");
            }
            audioManager = (AudioManager) c0m42.get();
            i2 = 1;
        }
        audioManager.adjustStreamVolume(3, i2, 0);
        ScheduledFuture scheduledFuture = c37807Hxp.A0I;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            c37807Hxp.A0I = null;
        }
        C37807Hxp.A02(c37807Hxp);
        c37807Hxp.A0I = ((ScheduledExecutorService) c37807Hxp.A0B.get()).schedule(new KRP(c37807Hxp), 5L, TimeUnit.SECONDS);
        return null;
    }

    @Override // p000X.C49N
    public void CAr() {
    }

    @Override // p000X.C49N
    public Boolean CAs(Activity activity, KeyEvent keyEvent, int i) {
        return null;
    }

    @Override // p000X.C49N
    public void CHE(Activity activity, Intent intent) {
    }

    @Override // p000X.C49N
    public boolean CIi(MenuItem menuItem) {
        return false;
    }

    public void CK5(Activity activity, boolean z) {
    }

    @Override // p000X.C49N
    public void CLN(Bundle bundle) {
    }

    @Override // p000X.C49N
    public void CLm() {
    }

    @Override // p000X.C49N
    public void CLv() {
    }

    @Override // p000X.C49N
    public void CQf() {
    }

    @Override // p000X.C49N
    public void CSI() {
    }

    @Override // p000X.C49N
    public boolean CTb(Activity activity, Throwable th) {
        return false;
    }

    @Override // p000X.C49N
    public void CaI() {
    }

    @Override // p000X.C49N
    public void Cbm() {
    }

    @Override // p000X.C49N
    public void Cd0(Activity activity) {
    }

    public void Cd3(Activity activity) {
    }

    @Override // p000X.C49N
    public void Ceu() {
    }

    @Override // p000X.C49N
    public void onSaveInstanceState(Bundle bundle) {
    }
}
