package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.provider.Settings;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.QzB */
/* loaded from: classes10.dex */
public final class C54257QzB implements InterfaceC55598RlL {
    public Context A00;
    public C6KZ A01;

    @Override // p000X.InterfaceC55598RlL
    public InterfaceC56110RwA[] ALb(Handler handler, InterfaceC164977n4 interfaceC164977n4) {
        Context context = this.A00;
        C6K7 c6k7 = C6K7.A0S;
        C6KE c6ke = new C6KE(null, false);
        C6KA c6ka = C6KA.A00;
        ImmutableMap immutableMap = C6KY.A04;
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        int i = Util.A00;
        String str = Util.A03;
        C6KY c6ky = (("Amazon".equals(str) || "Xiaomi".equals(str)) && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) ? C6KY.A03 : (i < 29 || !(Util.A0T(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) ? (intentRegisterReceiver == null || intentRegisterReceiver.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? C6KY.A02 : new C6KY(intentRegisterReceiver.getIntArrayExtra("android.media.extra.ENCODINGS"), intentRegisterReceiver.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8)) : new C6KY(AbstractC53816Qbr.A01(), 8);
        C6KZ[] c6kzArr = {this.A01};
        C6KY c6ky2 = C6KY.A02;
        InterfaceC56035Ruj interfaceC56035Ruj = InterfaceC56035Ruj.A00;
        C6KY c6ky3 = (C6KY) MoreObjects.firstNonNull(c6ky, c6ky2);
        if (c6ky3 != null) {
            return new InterfaceC56110RwA[]{new C51153Ol5(context, handler, interfaceC164977n4, new DefaultAudioSink(new C132226Ka(c6kzArr), c6ky3, interfaceC56035Ruj), null, c6ka, c6ke, c6k7, null, false, false, false)};
        }
        AbstractC116205dI.A01(c6ky3);
        throw C0RU.createAndThrow();
    }
}
