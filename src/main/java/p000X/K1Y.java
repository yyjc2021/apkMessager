package p000X;

import android.media.AudioManager;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.preference.SeekBarPreference;
import com.facebook.inspiration.slider.widget.InspirationScaleBar;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K1Y implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: $t */
    public final int f2336$t;
    public final Object A00;

    public K1Y(Object obj, int i) {
        this.f2336$t = i;
        this.A00 = obj;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        switch (this.f2336$t) {
            case 0:
                if (z) {
                    SeekBarPreference seekBarPreference = (SeekBarPreference) this.A00;
                    if (seekBarPreference.A09 || !seekBarPreference.A08) {
                        int progress = seekBarPreference.A01 + seekBar.getProgress();
                        if (progress != seekBarPreference.A03) {
                            SeekBarPreference.A00(seekBarPreference, progress, false);
                            break;
                        }
                    }
                }
                SeekBarPreference seekBarPreference2 = (SeekBarPreference) this.A00;
                int i2 = i + seekBarPreference2.A01;
                TextView textView = seekBarPreference2.A05;
                if (textView != null) {
                    textView.setText(String.valueOf(i2));
                    break;
                }
                break;
            case 1:
                InterfaceC44509Kxr interfaceC44509Kxr = ((InspirationScaleBar) this.A00).A00;
                if (interfaceC44509Kxr != null) {
                    interfaceC44509Kxr.CdF(i / 100.0f);
                    break;
                }
                break;
            case 2:
                if (z) {
                    C37807Hxp c37807Hxp = (C37807Hxp) this.A00;
                    if (c37807Hxp.A0F != null || c37807Hxp.A0E != null) {
                        c37807Hxp.A0C.A00();
                        ((AudioManager) c37807Hxp.A08.get()).setStreamVolume(3, i, 0);
                        break;
                    }
                }
                break;
            default:
                if (seekBar != null) {
                    seekBar.setProgress(i);
                }
                if (z) {
                    C39144IhK.A01((C39144IhK) this.A00, i);
                    break;
                }
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        switch (this.f2336$t) {
            case 0:
                ((SeekBarPreference) this.A00).A08 = true;
                break;
            case 1:
                break;
            case 2:
                C37807Hxp c37807Hxp = (C37807Hxp) this.A00;
                ((C118295hQ) c37807Hxp.A07.get()).A04(c37807Hxp.A04, "slider");
                C6IC c6ic = c37807Hxp.A0D;
                if (c6ic != null) {
                    C39121Igt c39121Igt = new C39121Igt();
                    c39121Igt.A00 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c6ic.A0A(c39121Igt);
                }
                ScheduledFuture scheduledFuture = c37807Hxp.A0I;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    c37807Hxp.A0I = null;
                    break;
                }
                break;
            default:
                C54054QnB c54054QnBA00 = C54054QnB.A00();
                J27 j27 = new J27();
                j27.A00 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c54054QnBA00.A05(j27);
                AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) this.A00;
                EnumC105054wK enumC105054wK = EnumC105054wK.A2M;
                C6IC c6ic2 = abstractC36482HUz.A06;
                if (c6ic2 == null) {
                    L6R l6r = abstractC36482HUz.A07;
                    if (l6r != null) {
                        l6r.Cgd(enumC105054wK);
                        break;
                    }
                } else {
                    AbstractC36448HTg.A02(enumC105054wK, c6ic2);
                    break;
                }
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        int progress;
        switch (this.f2336$t) {
            case 0:
                SeekBarPreference seekBarPreference = (SeekBarPreference) this.A00;
                seekBarPreference.A08 = false;
                int progress2 = seekBar.getProgress();
                int i = seekBarPreference.A01;
                if (progress2 + i != seekBarPreference.A03 && (progress = i + seekBar.getProgress()) != seekBarPreference.A03) {
                    SeekBarPreference.A00(seekBarPreference, progress, false);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                C37807Hxp c37807Hxp = (C37807Hxp) this.A00;
                C6IC c6ic = c37807Hxp.A0D;
                if (c6ic != null) {
                    C39121Igt c39121Igt = new C39121Igt();
                    c39121Igt.A00 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c6ic.A0A(c39121Igt);
                }
                c37807Hxp.A0I = ((ScheduledExecutorService) c37807Hxp.A0B.get()).schedule(new KRP(c37807Hxp), 5L, TimeUnit.SECONDS);
                break;
            default:
                C54054QnB c54054QnBA00 = C54054QnB.A00();
                J27 j27 = new J27();
                j27.A00 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c54054QnBA00.A05(j27);
                AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) this.A00;
                EnumC105054wK enumC105054wK = EnumC105054wK.A2M;
                C6IC c6ic2 = abstractC36482HUz.A06;
                if (c6ic2 == null) {
                    L6R l6r = abstractC36482HUz.A07;
                    if (l6r != null) {
                        l6r.ChJ(enumC105054wK);
                        break;
                    }
                } else {
                    AbstractC36448HTg.A03(enumC105054wK, c6ic2, -1);
                    break;
                }
                break;
        }
    }
}
