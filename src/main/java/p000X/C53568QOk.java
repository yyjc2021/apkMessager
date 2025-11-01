package p000X;

import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.QOk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53568QOk {
    public float A00;
    public final View A01;
    public final EnumC52168Pdy A02;
    public final PeY A03;
    public final PeZ A04;
    public final EnumC52181Pem A05;
    public final Boolean A06;
    public final Boolean A07;
    public final Float A08;
    public final Integer A09;
    public final Integer A0A;
    public final HashMap A0B;
    public final Map A0C;
    public final boolean A0D;
    public final boolean A0E;

    public C53568QOk(View view, EnumC52168Pdy enumC52168Pdy, PeY peY, PeZ peZ, EnumC52181Pem enumC52181Pem, Boolean bool, Boolean bool2, Float f, Integer num, Integer num2, HashMap map, Map map2, float f2, boolean z, boolean z2) {
        this.A03 = peY;
        this.A04 = peZ;
        this.A08 = f;
        this.A01 = view;
        this.A0E = z2;
        this.A0A = num2;
        this.A09 = num;
        this.A0D = z;
        this.A00 = f2;
        this.A07 = bool2;
        this.A06 = bool;
        this.A0B = map;
        this.A05 = enumC52181Pem;
        this.A02 = enumC52168Pdy;
        this.A0C = map2;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("CaptureSettings(");
        PeZ peZ = this.A04;
        if (peZ != null) {
            stringBuffer.append(" focusMode:");
            stringBuffer.append(peZ);
        }
        PeY peY = this.A03;
        if (peY != null) {
            stringBuffer.append(" flashMode:");
            stringBuffer.append(peY);
        }
        Float f = this.A08;
        if (f != null) {
            stringBuffer.append(" exposureCompensation:");
            stringBuffer.append(f);
        }
        Integer num = this.A0A;
        if (num != null) {
            stringBuffer.append(" targetPreviewFps:");
            stringBuffer.append(num);
        }
        Integer num2 = this.A09;
        if (num2 != null) {
            stringBuffer.append(" maxPreviewFps:");
            stringBuffer.append(num2);
        }
        stringBuffer.append(" preferStableFps:");
        stringBuffer.append(this.A0D);
        Boolean bool = this.A07;
        if (bool != null) {
            stringBuffer.append(" frameMetaDataEnabled:");
            stringBuffer.append(bool);
        }
        Boolean bool2 = this.A06;
        if (bool2 != null) {
            stringBuffer.append(" arCoreEnabled:");
            stringBuffer.append(bool2);
        }
        EnumC52181Pem enumC52181Pem = this.A05;
        if (enumC52181Pem != null) {
            stringBuffer.append(" whiteBalanceMode:");
            stringBuffer.append(enumC52181Pem);
        }
        EnumC52168Pdy enumC52168Pdy = this.A02;
        if (enumC52168Pdy != null) {
            stringBuffer.append(" antibandingMode:");
            stringBuffer.append(enumC52168Pdy);
        }
        stringBuffer.append(")");
        return stringBuffer.toString();
    }
}
