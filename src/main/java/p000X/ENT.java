package p000X;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import com.facebook.rsys.wearabledevicestate.gen.WearableDeviceStateApi;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class ENT {
    public static final Set A02 = ECG.A18(new String[]{"RB Meta", "Meta RB Display", "Oakley Meta"});
    public String A00;
    public final Context A01;

    @NeverInline
    public ENT(Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
    }

    public final void A00(String str) {
        String strA0V;
        CharSequence productName;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            Object systemService = this.A01.getSystemService("audio");
            if (systemService == null) {
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                throw C0RU.createAndThrow();
            }
            AudioDeviceInfo communicationDevice = ((AudioManager) systemService).getCommunicationDevice();
            String string = (communicationDevice == null || (productName = communicationDevice.getProductName()) == null) ? null : productName.toString();
            if (C24750yX.areEqual(string, this.A00)) {
                return;
            }
            this.A00 = string;
            InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(str);
            if (interfaceC186928qq != null) {
                InterfaceC881448s interfaceC881448s = WearableDeviceStateApi.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                WearableDeviceStateApi wearableDeviceStateApi = (WearableDeviceStateApi) interfaceC186928qq.AZE(interfaceC881448s);
                if (wearableDeviceStateApi != null) {
                    Set set = A02;
                    boolean z = false;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        Iterator it = set.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            String str2 = (String) it.next();
                            String str3 = this.A00;
                            if (str3 != null && AbstractC18130li.A0V(str3, str2, false)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    wearableDeviceStateApi.setWearableAudioState(z);
                    return;
                }
            }
            strA0V = "Call or wearable device state api is null when setting audio state";
        } else {
            strA0V = AbstractC10760Rg.A0V("maybeUpdateWearableAudioState: not supported on this API version, min API needed is 31, current API is ", i);
        }
        C18960nH.A0E("WearableRsysLogger", strA0V);
    }
}
