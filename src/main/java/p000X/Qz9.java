package p000X;

import android.content.Context;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class Qz9 implements InterfaceC55898Rs0 {
    public Context A00;
    public InterfaceC56025RuW A01;
    public C6N3 A02;
    public C6KA A03;
    public boolean A04;

    private Ot0 A00(C132756Mc c132756Mc, Throwable th) {
        int iDED;
        if (c132756Mc == null || this.A04) {
            iDED = 4;
        } else {
            this.A04 = true;
            try {
                iDED = DED(c132756Mc) & 7;
            } catch (Ot0 unused) {
            } finally {
                this.A04 = false;
            }
        }
        return Ot0.A00(c132756Mc, "AudioRendererCapabilities", th, 1, iDED, 4002, false);
    }

    @Override // p000X.InterfaceC55898Rs0
    public int BKj() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    @Override // p000X.InterfaceC55898Rs0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int DED(C132756Mc c132756Mc) throws Ot0 {
        boolean z;
        C116975eZ c116975eZA01;
        try {
            C6KA c6ka = this.A03;
            String str = c132756Mc.A0b;
            if (!AbstractC116985ea.A05(str)) {
                return 128;
            }
            int i = c132756Mc.A07;
            if (i != 0) {
                z = i == 2;
            }
            int i2 = 4;
            int i3 = 8;
            if (z && !"audio/raw".equals(str) && ((DefaultAudioSink) this.A01).Apa(c132756Mc) != 0 && C116805eG.A01("audio/raw") != null) {
                return 44;
            }
            boolean zEquals = "audio/raw".equals(str);
            if (zEquals && !this.A01.DEJ(c132756Mc.A06, c132756Mc.A0H)) {
                return 129;
            }
            InterfaceC56025RuW interfaceC56025RuW = this.A01;
            int i4 = c132756Mc.A06;
            if (!interfaceC56025RuW.DEJ(i4, 2)) {
                return 129;
            }
            List listEmptyList = str == null ? Collections.emptyList() : (zEquals || ((DefaultAudioSink) this.A01).Apa(c132756Mc) == 0 || (c116975eZA01 = C116805eG.A01("audio/raw")) == null) ? Collections.unmodifiableList(c6ka.Ais(str, false, false)) : Collections.singletonList(c116975eZA01);
            if (listEmptyList.isEmpty()) {
                return 129;
            }
            if (!z) {
                return 130;
            }
            C116975eZ c116975eZ = (C116975eZ) listEmptyList.get(0);
            int i5 = c132756Mc.A0L;
            if ((i5 != -1 && !c116975eZ.A08(i5)) || (i4 != -1 && !c116975eZ.A07(i4))) {
                i2 = 3;
            } else if (c116975eZ.A0B(c132756Mc)) {
                i3 = 16;
            }
            return i3 | 32 | i2;
        } catch (C52280Pjn e) {
            throw A00(c132756Mc, e);
        }
    }

    @Override // p000X.InterfaceC55898Rs0
    public int DEI() {
        return 0;
    }

    @Override // p000X.InterfaceC55898Rs0
    public String getName() {
        return "AudioRendererCapabilities";
    }
}
