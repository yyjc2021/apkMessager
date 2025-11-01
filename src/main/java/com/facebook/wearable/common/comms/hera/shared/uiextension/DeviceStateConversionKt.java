package com.facebook.wearable.common.comms.hera.shared.uiextension;

import com.meta.wearable.warp.core.utils.logging.WarpLog;
import p000X.AbstractC22359AkK;
import p000X.AbstractC52479Po3;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.EnumC52264PjW;
import p000X.EnumC52265PjX;
import p000X.EnumC52266PjY;
import p000X.EnumC52271Pjd;
import p000X.EnumC52272Pje;
import p000X.EnumC52273Pjf;
import p000X.EnumC52274Pjg;
import p000X.P7I;
import p000X.P7L;
import p000X.P7M;
import p000X.P7N;
import p000X.P7O;
import p000X.P7P;
import p000X.P7T;
import p000X.P7U;
import p000X.P7V;
import p000X.P7W;
import p000X.P7X;
import p000X.P7Y;
import p000X.P7Z;
import p000X.P7a;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class DeviceStateConversionKt {

    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;

        static {
            int[] iArr = new int[EnumC52271Pjd.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[4] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EnumC52274Pjg.values().length];
            try {
                iArr2[2] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[3] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[4] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[5] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[EnumC52266PjY.values().length];
            try {
                iArr3[2] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[1] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[EnumC52272Pje.values().length];
            try {
                iArr4[3] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[4] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[EnumC52265PjX.values().length];
            try {
                iArr5[1] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr5[2] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[EnumC52264PjW.values().length];
            try {
                iArr6[2] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr6[1] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[EnumC52273Pjf.values().length];
            try {
                iArr7[1] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr7[2] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr7[3] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr7[4] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr7[5] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$6 = iArr7;
        }
    }

    public static final AbstractC52479Po3 toStatusIndicatorState(EnumC52273Pjf enumC52273Pjf) {
        int iA03 = AbstractC22359AkK.A03(enumC52273Pjf);
        P7V p7v = null;
        if (iA03 != 1 && iA03 != 2 && iA03 != 3 && (iA03 == 4 || iA03 == 5)) {
            p7v = P7V.A00;
        }
        WarpLog.Companion companion = WarpLog.Companion;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DevicePeakPowerState ");
        sbA0k.append(enumC52273Pjf);
        companion.m483i("DeviceStateConversion", AnonymousClass001.A0Z(p7v, " converted to StatusIndicatorState: ", sbA0k));
        return p7v;
    }

    public static /* synthetic */ AbstractC52479Po3 toStatusIndicatorState$default(EnumC52271Pjd enumC52271Pjd, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            l = null;
        }
        return toStatusIndicatorState(enumC52271Pjd, l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final AbstractC52479Po3 toStatusIndicatorState(EnumC52271Pjd enumC52271Pjd, Long l) {
        long jLongValue;
        long jLongValue2;
        P7W p7w;
        long jLongValue3;
        int iA03 = AbstractC22359AkK.A03(enumC52271Pjd);
        if (iA03 != 1) {
            if (iA03 != 2) {
                if (iA03 != 3) {
                    if (iA03 != 4) {
                        return null;
                    }
                    return P7V.A00;
                }
                if (l == null) {
                    jLongValue3 = 20;
                } else {
                    jLongValue3 = l.longValue();
                }
                P7I p7i = new P7I(C0RG.A01, 1);
                p7i.A00 = jLongValue3;
                p7w = p7i;
            } else {
                if (l == null) {
                    jLongValue2 = 60;
                } else {
                    jLongValue2 = l.longValue();
                }
                P7W p7w2 = new P7W(C0RG.A00, 1);
                p7w2.A00 = jLongValue2;
                p7w = p7w2;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return p7w;
        }
        if (l == null) {
            jLongValue = 100;
        } else {
            jLongValue = l.longValue();
        }
        return new P7a(jLongValue);
    }

    public static final AbstractC52479Po3 toStatusIndicatorState(EnumC52264PjW enumC52264PjW) {
        int iA03 = AbstractC22359AkK.A03(enumC52264PjW);
        if (iA03 != 2) {
            if (iA03 != 1) {
                return null;
            }
            return P7Y.A00;
        }
        return P7T.A00;
    }

    public static final AbstractC52479Po3 toStatusIndicatorState(EnumC52272Pje enumC52272Pje) {
        int iA03 = AbstractC22359AkK.A03(enumC52272Pje);
        if (iA03 != 3 && iA03 != 4) {
            return null;
        }
        return P7U.A00;
    }

    public static final AbstractC52479Po3 toStatusIndicatorState(EnumC52265PjX enumC52265PjX) {
        int iA03 = AbstractC22359AkK.A03(enumC52265PjX);
        if (iA03 != 1) {
            if (iA03 != 2) {
                return null;
            }
            return P7O.A00;
        }
        return P7P.A00;
    }

    public static final AbstractC52479Po3 toStatusIndicatorState(EnumC52274Pjg enumC52274Pjg) {
        int iA03 = AbstractC22359AkK.A03(enumC52274Pjg);
        if (iA03 == 2 || iA03 == 1 || iA03 == 3) {
            return P7Z.A00;
        }
        if (iA03 == 4) {
            return P7N.A00;
        }
        if (iA03 != 5) {
            return null;
        }
        return P7M.A00;
    }

    public static final AbstractC52479Po3 toStatusIndicatorState(EnumC52266PjY enumC52266PjY) {
        int iA03 = AbstractC22359AkK.A03(enumC52266PjY);
        if (iA03 == 2) {
            return P7L.A00;
        }
        if (iA03 != 1) {
            return null;
        }
        return P7X.A00;
    }
}
