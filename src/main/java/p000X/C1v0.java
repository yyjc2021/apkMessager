package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.view.View;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1v0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1v0 {
    public final Context A00;
    public final Vibrator A01;

    public C1v0(Context context) {
        Object systemService;
        String str;
        Vibrator defaultVibrator;
        C24750yX.A0G(context, 1);
        this.A00 = context;
        if (Build.VERSION.SDK_INT >= 31) {
            systemService = context.getSystemService("vibrator_manager");
            str = "null cannot be cast to non-null type android.os.VibratorManager";
            if (systemService != null) {
                defaultVibrator = ((VibratorManager) systemService).getDefaultVibrator();
                if (defaultVibrator == null) {
                    C24750yX.A08();
                }
                this.A01 = defaultVibrator;
                return;
            }
            C24750yX.A0K(systemService, str);
        } else {
            systemService = context.getSystemService("vibrator");
            str = "null cannot be cast to non-null type android.os.Vibrator";
            if (systemService != null) {
                defaultVibrator = (Vibrator) systemService;
                this.A01 = defaultVibrator;
                return;
            }
            C24750yX.A0K(systemService, str);
        }
        throw C0RU.createAndThrow();
    }

    public final void A00() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.A01.vibrate(VibrationEffect.createPredefined(0));
        }
    }

    public final void A01() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.A01.vibrate(VibrationEffect.createPredefined(2));
        }
    }

    public final void A02(View view, Integer num) throws JSONException, Resources.NotFoundException, IOException {
        int i;
        C24750yX.A0G(num, 1);
        if (num == C0RG.A00) {
            if (view != null) {
                view.performHapticFeedback(1);
                return;
            }
            return;
        }
        Context context = this.A00;
        switch (num.intValue()) {
            case 0:
                return;
            case 1:
                i = R.raw.MetaAI_Open_1;
                break;
            default:
                i = R.raw.MetaAI_Close_1;
                break;
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i);
        C24750yX.A0C(inputStreamOpenRawResource);
        Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, AnonymousClass062.A05);
        if (!(inputStreamReader instanceof BufferedReader)) {
            inputStreamReader = new BufferedReader(inputStreamReader, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        }
        try {
            String strA00 = AnonymousClass063.A00(inputStreamReader);
            inputStreamReader.close();
            JSONObject jSONObjectA18 = C18N.A18(strA00);
            JSONArray jSONArray = jSONObjectA18.getJSONArray("timings");
            int length = jSONArray.length();
            long[] jArr = new long[length];
            for (int i2 = 0; i2 < length; i2++) {
                jArr[i2] = jSONArray.getLong(i2);
            }
            JSONArray jSONArray2 = jSONObjectA18.getJSONArray("amplitudes");
            int length2 = jSONArray2.length();
            int[] iArr = new int[length2];
            for (int i3 = 0; i3 < length2; i3++) {
                iArr[i3] = jSONArray2.getInt(i3);
            }
            VibrationEffect vibrationEffectCreateWaveform = VibrationEffect.createWaveform(jArr, iArr, -1);
            if (vibrationEffectCreateWaveform != null) {
                this.A01.vibrate(vibrationEffectCreateWaveform);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(inputStreamReader, th);
                throw th2;
            }
        }
    }
}
