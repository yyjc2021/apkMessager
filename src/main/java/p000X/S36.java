package p000X;

import android.net.NetworkInfo;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.util.Pair;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.network.FbNetworkManager;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class S36 extends PhoneStateListener {
    public final /* synthetic */ C59202lr A00;

    public S36(C59202lr c59202lr) {
        this.A00 = c59202lr;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c4  */
    @Override // android.telephony.PhoneStateListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSignalStrengthsChanged(SignalStrength signalStrength) {
        FbNetworkManager fbNetworkManager;
        NetworkInfo networkInfoA0B;
        String str;
        int iA06;
        C59202lr c59202lr = this.A00;
        ImmutableSet immutableSet = C59202lr.A0M;
        c59202lr.A03 = signalStrength;
        Iterator itA0v = C18O.A0v(c59202lr.A0A);
        while (itA0v.hasNext()) {
            TsI tsI = (TsI) itA0v.next();
            if (tsI.A01 && (fbNetworkManager = tsI.A04) != null && (networkInfoA0B = fbNetworkManager.A0B(null, false)) != null && AbstractC57452SnY.A00(networkInfoA0B) == C0RG.A0C) {
                networkInfoA0B.getSubtype();
                int cdmaDbm = signalStrength.getCdmaDbm();
                int evdoDbm = signalStrength.getEvdoDbm();
                if (cdmaDbm != Integer.MIN_VALUE) {
                    int i = evdoDbm + AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS;
                    if (evdoDbm > -50) {
                        i = (-50) - evdoDbm;
                    }
                    int i2 = cdmaDbm + AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS;
                    if (cdmaDbm > -50) {
                        i2 = (-50) - cdmaDbm;
                    }
                    if (i < i2) {
                        str = "cdma";
                    } else {
                        cdmaDbm = signalStrength.getEvdoDbm();
                        str = "evdo";
                    }
                    int gsmSignalStrength = signalStrength.getGsmSignalStrength();
                    int i3 = (gsmSignalStrength < 0 || gsmSignalStrength > 31) ? Integer.MIN_VALUE : (gsmSignalStrength * 2) - 113;
                    if (cdmaDbm != Integer.MIN_VALUE) {
                        int i4 = i3 + AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS;
                        if (i3 > -50) {
                            i4 = (-50) - i3;
                        }
                        int i5 = cdmaDbm + AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS;
                        if (cdmaDbm > -50) {
                            i5 = (-50) - cdmaDbm;
                        }
                        if (i4 >= i5) {
                            str = "gsm";
                            cdmaDbm = i3;
                            if (i3 == Integer.MIN_VALUE) {
                            }
                        }
                        Pair pairCreate = Pair.create(str, Integer.valueOf(cdmaDbm));
                        if (pairCreate != null && ((iA06 = AbstractC50864Ofz.A06(pairCreate) - tsI.A00) < -1 || iA06 > 1)) {
                            long jNow = tsI.A05.now();
                            if (tsI.A06) {
                                SAE sae = tsI.A02;
                                Long lValueOf = Long.valueOf(jNow);
                                String str2 = (String) pairCreate.first;
                                Float fValueOf = Float.valueOf(AbstractC50864Ofz.A06(pairCreate));
                                C58440TFn c58440TFn = new C58440TFn();
                                c58440TFn.A01 = lValueOf;
                                c58440TFn.A02 = str2;
                                c58440TFn.A00 = fValueOf;
                                sae.A06(c58440TFn);
                            }
                            tsI.A00 = AbstractC50864Ofz.A06(pairCreate);
                        }
                    }
                }
            }
        }
    }
}
