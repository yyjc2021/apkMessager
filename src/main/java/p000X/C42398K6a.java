package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.dsp.core.ColorData;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.K6a, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42398K6a implements InterfaceC44605KzP {
    public static final C42398K6a A00 = new C42398K6a();

    @Override // p000X.InterfaceC44605KzP
    public Integer A8P(Integer num) {
        int i = 100;
        switch (C18P.A02(num)) {
            case 0:
                i = 500;
                break;
            case 1:
            case 3:
                i = 350;
                break;
            case 2:
                i = 400;
                break;
            case 4:
            case 5:
                i = 0;
                break;
            case 6:
                i = 280;
                break;
            case 7:
            case 10:
                i = 200;
                break;
            case 8:
            case 9:
                i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                break;
            case 11:
                i = MapboxConstants.ANIMATION_DURATION_SHORT;
                break;
            case 12:
            case 13:
                break;
            default:
                throw C18N.A16();
        }
        return Integer.valueOf(i);
    }

    @Override // p000X.InterfaceC44605KzP
    public C36995Hgk ACA(Integer num) {
        EnumC41571rt enumC41571rt;
        EnumC41571rt enumC41571rt2;
        switch (C18P.A02(num)) {
            case 0:
            case 1:
            case 2:
                enumC41571rt = EnumC41571rt.A0E;
                return new C36995Hgk(enumC41571rt, 1.0f);
            case 3:
            case 5:
                return new C36995Hgk(EnumC41571rt.A0E, 0.0f);
            case 4:
                enumC41571rt = EnumC41571rt.A0u;
                return new C36995Hgk(enumC41571rt, 1.0f);
            case 6:
                enumC41571rt = EnumC41571rt.A2J;
                return new C36995Hgk(enumC41571rt, 1.0f);
            case 7:
                enumC41571rt2 = EnumC41571rt.A2K;
                return new C36995Hgk(enumC41571rt2, 2.0f);
            case 8:
                enumC41571rt = EnumC41571rt.A2N;
                return new C36995Hgk(enumC41571rt, 1.0f);
            case 9:
                enumC41571rt2 = EnumC41571rt.A2O;
                return new C36995Hgk(enumC41571rt2, 2.0f);
            case 10:
                enumC41571rt = EnumC41571rt.A0D;
                return new C36995Hgk(enumC41571rt, 1.0f);
            default:
                throw C18N.A16();
        }
    }

    @Override // p000X.InterfaceC44605KzP
    public ColorData AGr(EnumC41571rt enumC41571rt) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public Integer AIh(EnumC40026Iyq enumC40026Iyq) {
        int i = 0;
        switch (AbstractC22359AkK.A03(enumC40026Iyq)) {
            case 0:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                i = 6;
                break;
            case 1:
            case 10:
            case 11:
            case 17:
            case 26:
            case 27:
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                i = 16;
                break;
            case 2:
            case 16:
            case 19:
            case 20:
            case 24:
            case 34:
            case 36:
            case 45:
                i = 9999;
                break;
            case 3:
            case 4:
                i = 20;
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 21:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                i = 8;
                break;
            case 9:
            case 12:
            case 13:
            case 14:
            case 18:
            case 25:
            case 28:
            case 30:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                i = 12;
                break;
            case 15:
            case 22:
            case 23:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case 44:
                i = 4;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                i = 24;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                i = 2;
                break;
            case 46:
            case 49:
                break;
            default:
                throw C18N.A16();
        }
        return Integer.valueOf(i);
    }

    @Override // p000X.InterfaceC44605KzP
    public EnumC84963xC B4X() {
        return EnumC84963xC.A0R;
    }

    @Override // p000X.InterfaceC44605KzP
    public IF3 D7B(Integer num) {
        EnumC41571rt enumC41571rt;
        EnumC41571rt enumC41571rt2;
        EnumC41571rt enumC41571rt3;
        switch (C18P.A02(num)) {
            case 0:
            case 1:
            case 3:
                enumC41571rt = EnumC41571rt.A24;
                return new IF3(enumC41571rt, enumC41571rt, 4.0f);
            case 2:
                enumC41571rt = EnumC41571rt.A27;
                return new IF3(enumC41571rt, enumC41571rt, 4.0f);
            case 4:
                enumC41571rt2 = EnumC41571rt.A23;
                return new IF3(enumC41571rt2, enumC41571rt2, 6.0f);
            case 5:
                enumC41571rt3 = EnumC41571rt.A25;
                return new IF3(enumC41571rt3, enumC41571rt3, 1.0f);
            case 6:
                enumC41571rt3 = EnumC41571rt.A26;
                return new IF3(enumC41571rt3, enumC41571rt3, 1.0f);
            case 7:
                enumC41571rt2 = EnumC41571rt.A24;
                return new IF3(enumC41571rt2, enumC41571rt2, 6.0f);
            default:
                throw C18N.A16();
        }
    }

    @Override // p000X.InterfaceC44605KzP
    public Float DAy(EnumC40027Iyr enumC40027Iyr) {
        float f = 4.0f;
        switch (AbstractC22359AkK.A03(enumC40027Iyr)) {
            case 0:
            case 8:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 47:
            case 49:
                f = 24.0f;
                break;
            case 1:
            case 21:
            case 24:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                f = 36.0f;
                break;
            case 2:
            case 10:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 45:
            case 51:
            case 54:
                f = 16.0f;
                break;
            case 3:
            case 13:
            case 22:
            case 23:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                f = 40.0f;
                break;
            case 4:
            case 25:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                f = 48.0f;
                break;
            case 5:
            case 26:
            case 32:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                f = 32.0f;
                break;
            case 6:
            case 28:
            case 30:
                f = 44.0f;
                break;
            case 7:
            case 11:
            case 44:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 52:
            case 53:
            case 64:
                f = 20.0f;
                break;
            case 9:
            case 17:
            case 58:
            case 62:
                f = 2.0f;
                break;
            case 12:
            case 46:
                f = 12.0f;
                break;
            case 14:
            case 15:
            case 16:
            case 29:
            case 31:
            case 55:
            case 59:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                f = 1.0f;
                break;
            case 18:
            case 61:
                break;
            case 19:
                f = 6.0f;
                break;
            case 20:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 60:
                f = 8.0f;
                break;
            case 27:
                f = 28.0f;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                f = 100.0f;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                f = 60.0f;
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                f = 62.0f;
                break;
            case 57:
                f = 82.0f;
                break;
            case 65:
                f = 300.0f;
                break;
            default:
                throw C18N.A16();
        }
        return Float.valueOf(f);
    }

    @Override // p000X.InterfaceC44605KzP
    public Float DBX(EnumC40031Iyv enumC40031Iyv) {
        float f = 10.0f;
        switch (AbstractC22359AkK.A03(enumC40031Iyv)) {
            case 0:
            case 6:
            case 10:
            case 34:
                f = 6.0f;
                break;
            case 1:
            case 3:
            case 9:
            case 11:
            case 14:
            case 16:
            case 18:
            case 19:
            case 20:
            case 22:
            case 25:
            case 26:
            case 29:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 44:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 54:
            case 55:
            case 57:
            case 59:
            case 61:
            case 72:
            case 73:
            case 75:
            case 77:
            case 80:
            case 85:
            case 86:
            case 89:
            case 92:
            case 95:
            case 98:
            case 101:
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                f = 12.0f;
                break;
            case 2:
            case 7:
            case 8:
            case 12:
            case 13:
            case 15:
            case 24:
            case 27:
            case 28:
            case 30:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 45:
            case 49:
            case 53:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 60:
            case 64:
            case 74:
            case 78:
            case 79:
            case 84:
            case 87:
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
            case 97:
            case 99:
            case 105:
                f = 8.0f;
                break;
            case 4:
            case 5:
            case 32:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case 46:
            case 51:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 82:
            case 83:
            case 88:
            case 91:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case 112:
                f = 4.0f;
                break;
            case 17:
            case 21:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case 47:
            case 58:
            case 62:
            case 81:
            case 96:
            case 106:
            case 110:
                f = 16.0f;
                break;
            case 23:
            case 52:
                f = 0.0f;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 94:
                f = -4.0f;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 71:
            case 76:
            case 114:
                f = 2.0f;
                break;
            case 93:
                f = -8.0f;
                break;
            case 100:
                f = 14.0f;
                break;
            case 102:
            case 103:
                break;
            case 107:
            case 109:
            case 111:
                f = 20.0f;
                break;
            case 113:
                f = 24.0f;
                break;
            case 115:
                f = 32.0f;
                break;
            case 116:
                f = 48.0f;
                break;
            default:
                throw C18N.A16();
        }
        return Float.valueOf(f);
    }

    @Override // p000X.InterfaceC44605KzP
    public C2I2 DGE(EnumC39850Ivv enumC39850Ivv) {
        EnumC40076Izq enumC40076Izq;
        Integer num;
        C49932Hw c49932HwA0L;
        float f;
        switch (AbstractC22359AkK.A03(enumC39850Ivv)) {
            case 0:
                EnumC40076Izq enumC40076Izq2 = EnumC40076Izq.A07;
                return AbstractC36439HSu.A0M(AbstractC36439HSu.A0L(24.0f), C0RG.A00, enumC40076Izq2, 20.0f);
            case 1:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A01;
                c49932HwA0L = AbstractC36439HSu.A0L(24.0f);
                f = 20.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 2:
            case 15:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A00;
                c49932HwA0L = AbstractC36439HSu.A0L(20.0f);
                f = 17.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 3:
            case 8:
            case 14:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A01;
                c49932HwA0L = AbstractC36439HSu.A0L(20.0f);
                f = 17.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 4:
            case 18:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A00;
                c49932HwA0L = AbstractC36439HSu.A0L(20.0f);
                f = 15.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 5:
            case 9:
            case 17:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A01;
                c49932HwA0L = AbstractC36439HSu.A0L(20.0f);
                f = 15.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 6:
            case 22:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A00;
                c49932HwA0L = AbstractC36439HSu.A0L(16.0f);
                f = 13.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 7:
            case 10:
            case 20:
            case 21:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A01;
                c49932HwA0L = AbstractC36439HSu.A0L(16.0f);
                f = 13.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 11:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A0N;
                c49932HwA0L = AbstractC36439HSu.A0L(32.0f);
                f = 28.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 12:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A0N;
                c49932HwA0L = AbstractC36439HSu.A0L(28.0f);
                f = 24.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 13:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A0N;
                c49932HwA0L = AbstractC36439HSu.A0L(24.0f);
                f = 20.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 16:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A0N;
                c49932HwA0L = AbstractC36439HSu.A0L(20.0f);
                f = 17.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 19:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A0N;
                c49932HwA0L = AbstractC36439HSu.A0L(20.0f);
                f = 15.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 23:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A0N;
                c49932HwA0L = AbstractC36439HSu.A0L(16.0f);
                f = 13.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 24:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A00;
                c49932HwA0L = AbstractC36439HSu.A0L(16.0f);
                f = 12.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            case 25:
                enumC40076Izq = EnumC40076Izq.A07;
                num = C0RG.A0N;
                c49932HwA0L = AbstractC36439HSu.A0L(16.0f);
                f = 12.0f;
                return AbstractC36439HSu.A0M(c49932HwA0L, num, enumC40076Izq, f);
            default:
                throw C18N.A16();
        }
    }
}
