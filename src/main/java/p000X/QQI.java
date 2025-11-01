package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QQI {
    public QSS A00;
    public InterfaceC55545RkE A01;
    public QSV A02;
    public InterfaceC56004Ru8 A03;
    public InterfaceC55740Rnf A04;
    public final int A05;
    public final long A06;
    public final long A07;
    public final C174378Ce A08;
    public final C174378Ce A09;
    public final C51316OqH A0A;
    public final InterfaceC55860RrE A0B;
    public final C104044tm A0C;
    public final InterfaceC55716RnH A0D;
    public final InterfaceC55718RnJ A0E;
    public final InterfaceC55719RnK A0F;
    public final InterfaceC56008RuC A0G;
    public final InterfaceC55957RtD A0H;
    public final InterfaceC56070RvK A0I;
    public final InterfaceC55958RtE A0J;
    public final InterfaceC55823RqJ A0K;
    public final InterfaceC55722RnN A0L;
    public final C53917Qif A0M;
    public final C52682Pra A0N;
    public final InterfaceC55723RnO A0O;
    public final C53446QHs A0P;
    public final InterfaceC56077RvR A0Q;
    public final InterfaceC56077RvR A0R;
    public final C53734QZx A0S;
    public final InterfaceC55875RrU A0T;
    public final InterfaceC55877RrW A0U;
    public final InterfaceC55736Rnb A0V;
    public final EnumC52195Pfc A0W;
    public final C52401Pmh A0X;
    public final C52778PtE A0Y;
    public final InterfaceC55738Rnd A0Z;
    public final InterfaceC55878RrX A0a;
    public final InterfaceC55878RrX A0b;
    public final InterfaceC55919RsN A0c;
    public final C52780PtG A0d;
    public final String A0e;
    public final Map A0f;
    public final boolean A0g;
    public final boolean A0h;
    public final boolean A0i;
    public final boolean A0j;
    public final boolean A0k;
    public final boolean A0l;
    public final boolean A0m;

    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public QQI(C53575QOt c53575QOt) {
        boolean z;
        this.A0g = c53575QOt.A0f;
        long j = c53575QOt.A02;
        this.A07 = j;
        long j2 = c53575QOt.A01;
        this.A06 = j2;
        this.A0e = c53575QOt.A0l;
        C53734QZx c53734QZx = c53575QOt.A0O;
        this.A0S = c53734QZx;
        boolean z2 = c53575QOt.A0h;
        this.A0i = z2;
        boolean z3 = c53575QOt.A0i;
        this.A0j = z3;
        this.A0V = c53575QOt.A0R;
        this.A0A = c53575QOt.A05;
        this.A0C = c53575QOt.A07;
        this.A0Z = c53575QOt.A0W;
        this.A0b = c53575QOt.A0Y;
        this.A0a = c53575QOt.A0X;
        this.A0R = c53575QOt.A0N;
        this.A0Q = c53575QOt.A0M;
        this.A0h = c53575QOt.A0g;
        this.A0B = c53575QOt.A06;
        this.A0J = c53575QOt.A0E;
        this.A0L = c53575QOt.A0G;
        this.A0K = c53575QOt.A0F;
        this.A0E = c53575QOt.A09;
        this.A0F = c53575QOt.A0A;
        this.A0W = c53575QOt.A0S;
        C53917Qif c53917Qif = c53575QOt.A0H;
        this.A0M = c53917Qif == null ? new C53917Qif() : c53917Qif;
        this.A0X = c53575QOt.A0T;
        this.A0G = c53575QOt.A0B;
        this.A0l = c53575QOt.A0k;
        this.A0P = c53575QOt.A0K;
        this.A0k = c53575QOt.A0j;
        this.A04 = c53575QOt.A0d;
        this.A0N = c53575QOt.A0I;
        this.A05 = c53575QOt.A00;
        InterfaceC56004Ru8 interfaceC56004Ru8 = c53575QOt.A0b;
        this.A03 = interfaceC56004Ru8 == null ? new RCM() : interfaceC56004Ru8;
        this.A0H = c53575QOt.A0C;
        this.A0O = c53575QOt.A0J;
        if (z2 && (c53734QZx != null || A00() || z3)) {
            throw AnonymousClass001.A0P("The current settings require transcoding and cannot force Raw upload");
        }
        if (j == -1 || j2 == -1) {
            z = true;
        } else {
            z = false;
            if (j < j2) {
            }
        }
        Object[] objArrA1a = AbstractC93754aD.A1a(j, j2);
        if (!z) {
            throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("Illegal trim time, TrimStartMs: %d, TrimEndMs: %d", objArrA1a));
        }
        QSV qsv = c53575QOt.A0a;
        this.A02 = qsv == null ? new QSV() : qsv;
        QSS qss = c53575QOt.A0L;
        this.A00 = qss == null ? new QSS() : qss;
        this.A0d = c53575QOt.A0c;
        this.A0f = c53575QOt.A0m;
        this.A0I = c53575QOt.A0D;
        this.A08 = c53575QOt.A03;
        this.A09 = c53575QOt.A04;
        InterfaceC55545RkE interfaceC55545RkE = c53575QOt.A0U;
        this.A01 = interfaceC55545RkE == null ? new RC3() : interfaceC55545RkE;
        this.A0T = c53575QOt.A0P;
        this.A0U = c53575QOt.A0Q;
        this.A0m = c53575QOt.A0e;
        this.A0Y = c53575QOt.A0V;
        this.A0D = c53575QOt.A08;
        this.A0c = c53575QOt.A0Z;
    }

    public final boolean A00() {
        return this.A07 >= 0 || this.A06 >= 0;
    }

    public String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("trimStartMs", Long.valueOf(this.A07));
        mapA0w.put("trimEndMs", Long.valueOf(this.A06));
        mapA0w.put("filePath", this.A0e);
        mapA0w.put("outputFilePath", null);
        mapA0w.put("mediaTranscodeParams", this.A0S);
        mapA0w.put("isForceOriginalFileUpload", Boolean.valueOf(this.A0i));
        mapA0w.put("isMuteAudio", Boolean.valueOf(this.A0j));
        return AbstractC54086QoK.A03(QQI.class, mapA0w);
    }
}
