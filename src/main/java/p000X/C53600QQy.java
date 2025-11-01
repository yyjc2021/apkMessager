package p000X;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import com.facebook.inspiration.audiosharing.model.AudioTranscriptionTokenParam;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QQy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53600QQy {
    public int A00;
    public C52439PnP A02;
    public final AccelerateDecelerateInterpolator A03 = new AccelerateDecelerateInterpolator();
    public final AccelerateInterpolator A04 = new AccelerateInterpolator();
    public List A01 = C17700kr.A00;

    public final C52439PnP A00() {
        int iMin;
        C52439PnP c52439PnP;
        C52439PnP c52439PnP2 = this.A02;
        if (c52439PnP2 != null) {
            return c52439PnP2;
        }
        if (this.A01.isEmpty()) {
            c52439PnP = null;
        } else {
            List list = this.A01;
            int i = this.A00;
            AudioTranscriptionTokenParam audioTranscriptionTokenParam = new AudioTranscriptionTokenParam();
            audioTranscriptionTokenParam.A00 = 0;
            audioTranscriptionTokenParam.A03 = false;
            audioTranscriptionTokenParam.A01 = i;
            audioTranscriptionTokenParam.A02 = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C55013RWz c55013RWz = C55013RWz.A00;
            int size = list.size();
            int i2 = 0;
            C24750yX.A0G(c55013RWz, 2);
            AbstractC16250gj.A1M(list.size(), size);
            int i3 = size - 1;
            while (true) {
                if (i2 > i3) {
                    iMin = -(i2 + 1);
                    break;
                }
                iMin = (i2 + i3) >>> 1;
                int iCompare = c55013RWz.compare(list.get(iMin), audioTranscriptionTokenParam);
                if (iCompare >= 0) {
                    if (iCompare <= 0) {
                        break;
                    }
                    i3 = iMin - 1;
                } else {
                    i2 = iMin + 1;
                }
            }
            if (iMin < 0) {
                iMin = Math.min(Math.max(0, ((-iMin) - 1) - 1), AnonymousClass001.A05(list));
            }
            AudioTranscriptionTokenParam audioTranscriptionTokenParam2 = (AudioTranscriptionTokenParam) this.A01.get(iMin);
            int i4 = this.A00;
            int i5 = audioTranscriptionTokenParam2.A01;
            float f = i4 - i5;
            AccelerateInterpolator accelerateInterpolator = this.A04;
            float f2 = audioTranscriptionTokenParam2.A00 - i5;
            float f3 = 500.0f - 0.0f;
            float f4 = 1.0f - 0.0f;
            float fA01 = (AbstractC066207a.A01(accelerateInterpolator.getInterpolation((AbstractC50863Ofy.A02(f2, 0.0f, f3, (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1))) * f4) + 0.0f), 0.0f, 1.0f) * 400.0f) - 0.0f;
            float interpolation = this.A03.getInterpolation(AbstractC066207a.A01((AbstractC50863Ofy.A02(f, 0.0f, fA01, (fA01 > 0.0f ? 1 : (fA01 == 0.0f ? 0 : -1))) * f4) + 0.0f, 0.0f, 1.0f));
            c52439PnP = new C52439PnP();
            c52439PnP.A01 = iMin;
            c52439PnP.A00 = interpolation;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A02 = c52439PnP;
        return c52439PnP;
    }

    public final void A01(int i) {
        if (this.A00 != i) {
            this.A00 = i;
            this.A02 = null;
        }
    }

    public final void A02(List list) {
        C24750yX.A0G(list, 0);
        if (C24750yX.areEqual(this.A01, list)) {
            return;
        }
        this.A01 = list;
        this.A02 = null;
    }
}
