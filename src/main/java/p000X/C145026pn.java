package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145026pn implements InterfaceC30531Og {
    public LiveData A00;
    public final Context A01;
    public final LifecycleOwner A02;
    public final Observer A03;
    public final FbUserSession A04;
    public final ThreadKey A05;

    public C145026pn(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        this.A01 = context;
        this.A04 = fbUserSession;
        this.A05 = threadKey;
        this.A02 = lifecycleOwner;
        this.A03 = new C188438uU(this, 6);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode != -2099842703) {
            if (iHashCode != -1027586847) {
                if (iHashCode == -609719278 && str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
                    LiveData liveData = this.A00;
                    if (liveData != null) {
                        liveData.observe(this.A02, this.A03);
                        return;
                    }
                    return;
                }
            } else if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                this.A00 = Transformations.distinctUntilChanged(((C43421vW) C272118f.A01(81961)).A01(this.A04, this.A05));
                return;
            }
        } else if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
            LiveData liveData2 = this.A00;
            if (liveData2 != null) {
                liveData2.removeObserver(this.A03);
                return;
            }
            return;
        }
        throw C18P.A0c(str);
    }
}
