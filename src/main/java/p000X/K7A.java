package p000X;

import com.facebook.dsp.core.ColorData;

/* loaded from: classes8.dex */
public final class K7A implements InterfaceC44605KzP {
    public static final K7A A00 = new K7A();

    @Override // p000X.InterfaceC44605KzP
    public Integer A8P(Integer num) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public C36995Hgk ACA(Integer num) {
        EnumC41571rt enumC41571rt;
        float f;
        int iA02 = C18P.A02(num);
        if (iA02 != 6) {
            f = 0.0f;
            if (iA02 == 7) {
                enumC41571rt = EnumC41571rt.A2K;
            } else if (iA02 == 8) {
                enumC41571rt = EnumC41571rt.A2N;
                f = 1.0f;
            } else {
                if (iA02 != 9) {
                    return null;
                }
                enumC41571rt = EnumC41571rt.A2O;
            }
        } else {
            enumC41571rt = EnumC41571rt.A2J;
            f = 2.0f;
        }
        return new C36995Hgk(enumC41571rt, f);
    }

    @Override // p000X.InterfaceC44605KzP
    public ColorData AGr(EnumC41571rt enumC41571rt) {
        int i = 0;
        switch (AbstractC36436HSr.A0D(enumC41571rt, 0)) {
            case 18:
            case 193:
            case 276:
                return new ColorData(-16751392, -16751392);
            case 195:
                i = -1697477;
                break;
            case 196:
            case 198:
            case 200:
            case 202:
            case 242:
            case 246:
                return new ColorData(-1, -1);
            case 203:
                break;
            case 204:
            case 205:
            case 240:
            case 244:
                return AbstractC36439HSu.A0K(-14931149, -1);
            case 209:
                return AbstractC36439HSu.A0K(-15787746, -1);
            case 235:
                return AbstractC36439HSu.A0K(-2169879, -12166551);
            case 239:
                i = 1795162112;
                break;
            case 250:
                return AbstractC36439HSu.A0K(-12166551, -1);
            case 264:
                return AbstractC36439HSu.A0K(-1, -14931149);
            case 283:
                i = -8022620;
                break;
            default:
                return null;
        }
        return new ColorData(i, i);
    }

    @Override // p000X.InterfaceC44605KzP
    public Integer AIh(EnumC40026Iyq enumC40026Iyq) {
        int iA03 = AbstractC22359AkK.A03(enumC40026Iyq);
        int i = 100;
        if (iA03 != 6 && iA03 != 7 && iA03 != 8) {
            if (iA03 != 47) {
                return null;
            }
            i = 12;
        }
        return Integer.valueOf(i);
    }

    @Override // p000X.InterfaceC44605KzP
    public EnumC84963xC B4X() {
        return EnumC84963xC.A0R;
    }

    @Override // p000X.InterfaceC44605KzP
    public IF3 D7B(Integer num) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public Float DAy(EnumC40027Iyr enumC40027Iyr) {
        float f;
        int iA03 = AbstractC22359AkK.A03(enumC40027Iyr);
        if (iA03 == 22) {
            f = 48.0f;
        } else if (iA03 == 24) {
            f = 40.0f;
        } else {
            if (iA03 != 26) {
                return null;
            }
            f = 36.0f;
        }
        return Float.valueOf(f);
    }

    @Override // p000X.InterfaceC44605KzP
    public Float DBX(EnumC40031Iyv enumC40031Iyv) {
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0043, code lost:
    
        if (r4 == null) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0085 A[PHI: r4
      0x0085: PHI (r4v3 float) = (r4v2 float), (r4v4 float), (r4v5 float) binds: [B:72:0x0069, B:79:0x0083, B:77:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x008a  */
    @Override // p000X.InterfaceC44605KzP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2I2 DGE(EnumC39850Ivv enumC39850Ivv) {
        EnumC40076Izq enumC40076Izq;
        Integer num;
        C49932Hw c49932HwA0L;
        float f;
        int iA03 = AbstractC22359AkK.A03(enumC39850Ivv);
        switch (iA03) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 20:
                enumC40076Izq = EnumC40076Izq.A06;
                break;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 21:
            case 22:
            case 24:
                enumC40076Izq = EnumC40076Izq.A03;
                break;
            case 19:
            case 23:
            default:
                enumC40076Izq = null;
                break;
        }
        if (enumC40076Izq == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Float fValueOf = Float.valueOf(32.0f);
        Float fValueOf2 = Float.valueOf(24.0f);
        Float fValueOf3 = Float.valueOf(16.0f);
        Float fValueOf4 = Float.valueOf(12.0f);
        Float fValueOf5 = Float.valueOf(14.0f);
        switch (iA03) {
            case 0:
            case 1:
            case 18:
                fValueOf = fValueOf3;
                float fFloatValue = fValueOf.floatValue();
                switch (iA03) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 20:
                        num = C0RG.A00;
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 17:
                    case 18:
                    case 21:
                    case 22:
                    case 24:
                        num = C0RG.A0N;
                        break;
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                        num = C0RG.A0C;
                        break;
                    case 19:
                    case 23:
                    default:
                        throw AnonymousClass001.A0P("Required value was null.");
                }
                float f2 = 40.0f;
                switch (iA03) {
                    case 0:
                    case 1:
                    case 18:
                        c49932HwA0L = AbstractC36439HSu.A0L(24.0f);
                        return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, fFloatValue);
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        c49932HwA0L = AbstractC36439HSu.A0L(20.0f);
                        return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, fFloatValue);
                    case 11:
                    case 12:
                        c49932HwA0L = AbstractC36439HSu.A0L(f2);
                        return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, fFloatValue);
                    case 13:
                        f2 = 36.0f;
                        c49932HwA0L = AbstractC36439HSu.A0L(f2);
                        return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, fFloatValue);
                    case 14:
                    case 15:
                    case 16:
                        c49932HwA0L = AbstractC36439HSu.A0L(32.0f);
                        return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, fFloatValue);
                    case 17:
                        f2 = 28.0f;
                        c49932HwA0L = AbstractC36439HSu.A0L(f2);
                        return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, fFloatValue);
                    case 19:
                    case 23:
                    default:
                        throw AnonymousClass001.A0P("Required value was null.");
                    case 20:
                    case 21:
                    case 22:
                    case 24:
                        c49932HwA0L = AbstractC36439HSu.A0L(16.0f);
                        return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, fFloatValue);
                }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                fValueOf = fValueOf5;
                float fFloatValue2 = fValueOf.floatValue();
                switch (iA03) {
                }
                float f22 = 40.0f;
                switch (iA03) {
                }
            case 11:
            case 12:
                float fFloatValue22 = fValueOf.floatValue();
                switch (iA03) {
                }
                float f222 = 40.0f;
                switch (iA03) {
                }
            case 13:
                f = 28.0f;
                fValueOf = Float.valueOf(f);
                break;
            case 14:
            case 15:
            case 16:
                fValueOf = fValueOf2;
                float fFloatValue222 = fValueOf.floatValue();
                switch (iA03) {
                }
                float f2222 = 40.0f;
                switch (iA03) {
                }
            case 17:
                f = 22.0f;
                fValueOf = Float.valueOf(f);
                break;
            case 19:
            case 23:
            default:
                throw AnonymousClass001.A0P("Required value was null.");
            case 20:
            case 21:
            case 22:
            case 24:
                fValueOf = fValueOf4;
                float fFloatValue2222 = fValueOf.floatValue();
                switch (iA03) {
                }
                float f22222 = 40.0f;
                switch (iA03) {
                }
        }
    }
}
