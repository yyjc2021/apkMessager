package p000X;

import android.media.AudioAttributes;
import android.util.SparseIntArray;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioAttributesImplApi26;

/* renamed from: X.Oi5 */
/* loaded from: classes10.dex */
public final class RunnableC50985Oi5 implements Runnable {
    public static final String __redex_internal_original_name = "AudioFocusManager$maybeRequestAudioFocusRunnable$1";
    public final /* synthetic */ C50984Oi4 A00;

    public RunnableC50985Oi5(C50984Oi4 c50984Oi4) {
        this.A00 = c50984Oi4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C50984Oi4 c50984Oi4 = this.A00;
        if (c50984Oi4.A01 || c50984Oi4.A0C >= 3) {
            return;
        }
        SparseIntArray sparseIntArray = AudioAttributesCompat.A01;
        C5v9 c5v9 = new C5v9();
        AudioAttributes.Builder builder = c5v9.A00;
        builder.setLegacyStreamType(3);
        builder.setContentType(2);
        builder.setUsage(1);
        AudioAttributesImplApi26 audioAttributesImplApi26A00 = c5v9.A00();
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.A00 = audioAttributesImplApi26A00;
        C125345vD c125345vD = new C125345vD(c50984Oi4.A05.get());
        c125345vD.A01(c50984Oi4.A03);
        c125345vD.A03 = audioAttributesCompat;
        C125335vC c125335vCA00 = c125345vD.A00();
        c50984Oi4.A00 = c125335vCA00;
        C82513sD c82513sD = c50984Oi4.A02;
        C24750yX.A0F(c125335vCA00);
        int iA01 = c82513sD.A01(c125335vCA00);
        if (iA01 == 1) {
            c50984Oi4.A01 = true;
            c50984Oi4.A0C = 0;
            c50984Oi4.A06.set(EnumC51010OiU.A02);
        } else {
            AbstractC103564sq.A02("AudioFocusManager", AbstractC10760Rg.A0Z(iA01 == 2 ? "Delayed" : "Failed", AbstractC165597oP.A00(236)), new Object[0]);
            c50984Oi4.A04.C4L(iA01);
            c50984Oi4.A06.set(iA01 == 2 ? EnumC51010OiU.A03 : EnumC51010OiU.A04);
            c50984Oi4.A0C++;
        }
    }
}
