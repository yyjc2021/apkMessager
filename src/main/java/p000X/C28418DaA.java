package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.DaA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28418DaA implements InterfaceC30531Og {
    public Context A00;
    public LifecycleOwner A01;
    public LiveData A02;
    public Observer A03;
    public FbUserSession A04;
    public ThreadKey A05;
    public HeterogeneousMap A06;
    public Integer A07;

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        int iHashCode = str.hashCode();
        if (iHashCode != -2099842703) {
            if (iHashCode != -1027586847) {
                if (iHashCode == -609719278 && str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
                    LiveData liveData = this.A02;
                    if (liveData != null) {
                        liveData.observe(this.A01, this.A03);
                        return;
                    }
                    return;
                }
            } else if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                this.A02 = Transformations.distinctUntilChanged(((C43421vW) C272118f.A01(81961)).A01(this.A04, this.A05));
                return;
            }
        } else if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
            LiveData liveData2 = this.A02;
            if (liveData2 != null) {
                liveData2.removeObserver(this.A03);
                return;
            }
            return;
        }
        throw C18P.A0c(str);
    }
}
