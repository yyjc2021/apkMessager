package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.8C6 */
/* loaded from: classes5.dex */
public final class C8C6 {
    public final Context A01;
    public final AudioManager A02;
    public final C174318By A04;
    public final InterfaceC22218Ahv A06;
    public final ExecutorService A07;
    public final Handler A03 = new Handler(Looper.getMainLooper());
    public final Runnable A05 = new Runnable() { // from class: X.8C7
        public static final String __redex_internal_original_name = "AudioRecordMonitor$runnable$1";

        @Override // java.lang.Runnable
        public final void run() {
            C8C6.A03(this.A00, "recording_configs_5s_in_call", null);
        }
    };
    public AudioManager.AudioRecordingCallback A00 = new AudioManager.AudioRecordingCallback() { // from class: X.8C8
        @Override // android.media.AudioManager.AudioRecordingCallback
        public void onRecordingConfigChanged(List list) {
            C24750yX.A0G(list, 0);
            super.onRecordingConfigChanged(list);
            C8C6.A03(this.A00, "recording_configs_changed", list);
        }
    };

    public C8C6(Context context, AudioManager audioManager, InterfaceC22175Ah3 interfaceC22175Ah3, InterfaceC22218Ahv interfaceC22218Ahv, ExecutorService executorService) {
        this.A01 = context;
        this.A07 = executorService;
        this.A02 = audioManager;
        this.A06 = interfaceC22218Ahv;
        this.A04 = new C174318By(interfaceC22175Ah3);
    }

    public static final JSONObject A00() throws JSONException {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("importance", runningAppProcessInfo.importance);
            jSONObject.put("lastTrimLevel", runningAppProcessInfo.lastTrimLevel);
            return jSONObject;
        } catch (JSONException e) {
            AbstractC19000nL.A05("AudioRecordMonitor", e, "Failed to add process info to JSON object");
            return jSONObject;
        }
    }

    public static final void A01(C8C6 c8c6, String str) throws JSONException {
        try {
            JSONObject jSONObjectA00 = A00();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("process", jSONObjectA00);
            jSONObject.put("mic_permission", C8M4.A00(c8c6.A01, "android.permission.RECORD_AUDIO") == 0);
            c8c6.A04.Bin(str, jSONObject.toString());
        } catch (JSONException e) {
            c8c6.A06.AS7("AudioRecordMonitor", "Failed to create system info config json", e, C18N.A1Z());
        }
    }

    public static final void A02(C8C6 c8c6, String str, List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioRecordingConfiguration audioRecordingConfiguration = (AudioRecordingConfiguration) it.next();
            JSONObject jSONObject = new JSONObject();
            AudioFormat format = audioRecordingConfiguration.getFormat();
            AudioFormat clientFormat = audioRecordingConfiguration.getClientFormat();
            AudioDeviceInfo audioDevice = audioRecordingConfiguration.getAudioDevice();
            int i = Build.VERSION.SDK_INT;
            try {
                jSONObject.put(Property.SYMBOL_Z_ORDER_SOURCE, audioRecordingConfiguration.getClientAudioSource()).put("session_id", audioRecordingConfiguration.getClientAudioSessionId()).put("is_silenced", i >= 29 ? String.valueOf(audioRecordingConfiguration.isClientSilenced()) : XplatRemoteAsset.UNKNOWN);
                if (format != null) {
                    jSONObject.put("sample_rate", format.getSampleRate());
                }
                if (clientFormat != null) {
                    jSONObject.put("client_sample_rate", clientFormat.getSampleRate());
                }
                if (audioDevice != null) {
                    jSONObject.put("product_name", audioDevice.getProductName()).put("device_type", audioDevice.getType()).put("device_id", audioDevice.getId());
                }
                if (i >= 29 && audioRecordingConfiguration.isClientSilenced()) {
                    jSONObject.put("process", A00());
                    jSONObject.put("mic_permission", AnonymousClass001.A1O(C8M4.A00(c8c6.A01, "android.permission.RECORD_AUDIO")));
                }
            } catch (JSONException e) {
                c8c6.A06.AS7("AudioRecordMonitor", "Failed to create record config json", e, C18N.A1Z());
            }
            jSONArray.put(jSONObject);
        }
        c8c6.A04.Bin(str, jSONArray.toString());
    }

    public static final void A03(final C8C6 c8c6, final String str, final List list) {
        ExecutorService executorService;
        if (c8c6.A04.A00 == null || (executorService = c8c6.A07) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: X.8M7
            public static final String __redex_internal_original_name = "AudioRecordMonitor$logRecordingConfigsAsync$1";

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C8C6 c8c62 = this.A00;
                String str2 = str;
                List<AudioRecordingConfiguration> activeRecordingConfigurations = list;
                if (activeRecordingConfigurations == null) {
                    activeRecordingConfigurations = c8c62.A02.getActiveRecordingConfigurations();
                    C24750yX.A0C(activeRecordingConfigurations);
                }
                C8C6.A02(c8c62, str2, activeRecordingConfigurations);
            }
        });
    }
}
