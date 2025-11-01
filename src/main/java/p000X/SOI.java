package p000X;

import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.C0424R;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SOI extends SN3 {
    public C56658SNp A00;
    public int A01 = 0;
    public long A02;
    public Sfg A03;
    public SND A04;
    public C58412TDu A05;
    public SNM A06;
    public C72403Ug A07;
    public C1O0 A08;
    public C1O1 A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public static TmO A01(Sfh sfh, C1O2 c1o2, String str, boolean z) {
        SO4 so4;
        TmO tmO = new TmO();
        if (z) {
            tmO.A00(new C59331TmP(new SO4(sfh, C1O2.NORMAL, str)));
            so4 = new SO4(sfh, C1O2.DIALTONE, str);
        } else {
            so4 = new SO4(sfh, c1o2, str);
        }
        tmO.A00(new C59331TmP(so4));
        return tmO;
    }

    public static C59331TmP A02(SOI soi) {
        return soi.A09(soi.A00.A00);
    }

    public static String A03(C58412TDu c58412TDu, C72403Ug c72403Ug, long j) {
        C59345Tmh c59345TmhA00 = C59309Tlx.A00(null, c58412TDu.A04);
        if (c72403Ug.equals(C72403Ug.A0K) || c59345TmhA00.equals(C59345Tmh.A04)) {
            return "missing_token";
        }
        int i = c72403Ug.A02;
        int i2 = ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS;
        if (i != 0) {
            i2 = i;
        }
        if (j - c59345TmhA00.A02 > i2 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) {
            return "ttl_expired";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f5  */
    @Override // p000X.AbstractC59279TlO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06() {
        Object objA02;
        int i;
        String str;
        Object c59328TmL;
        int i2 = 6;
        int i3 = 3;
        switch (super.A00) {
            case 0:
                AbstractC59279TlO.A04(this, AbstractC58315T9c.A05, 1);
                break;
            case 1:
                this.A0D = AnonymousClass001.A1U(super.A01);
                C59330TmN c59330TmN = new C59330TmN();
                AbstractC59279TlO.A05(c59330TmN, C5Ha.class, 0);
                AbstractC59279TlO.A05(c59330TmN, C56646SNd.class, 1);
                AbstractC59279TlO.A05(c59330TmN, SNR.class, 2);
                AbstractC59279TlO.A05(c59330TmN, C56652SNj.class, 3);
                AbstractC59279TlO.A05(c59330TmN, SNM.class, 4);
                AbstractC59279TlO.A05(c59330TmN, C56654SNl.class, 5);
                AbstractC59279TlO.A05(c59330TmN, C56655SNm.class, 6);
                AbstractC59279TlO.A05(c59330TmN, SND.class, 7);
                A08(4, c59330TmN);
                break;
            case 3:
                C59330TmN c59330TmN2 = new C59330TmN();
                AbstractC59279TlO.A05(c59330TmN2, C5Ha.class, 0);
                AbstractC59279TlO.A05(c59330TmN2, C56646SNd.class, 1);
                AbstractC59279TlO.A05(c59330TmN2, SNR.class, 2);
                AbstractC59279TlO.A05(c59330TmN2, C56652SNj.class, 3);
                AbstractC59279TlO.A05(c59330TmN2, SNM.class, 4);
                AbstractC59279TlO.A05(c59330TmN2, C56654SNl.class, 5);
                AbstractC59279TlO.A05(c59330TmN2, C56655SNm.class, 6);
                AbstractC59279TlO.A05(c59330TmN2, SND.class, 7);
                A08(4, c59330TmN2);
                break;
            case 4:
                this.A03 = (Sfg) super.A01;
                Integer num = C0RG.A01;
                SOK sok = new SOK();
                sok.A00 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c59328TmL = new C59329TmM(sok, C56658SNp.class);
                A08(i2, c59328TmL);
                break;
            case 6:
                this.A00 = (C56658SNp) super.A01;
                C1O1 c1o1 = new C1O1();
                this.A09 = c1o1;
                AbstractC56224RyX.A1F(c1o1, "trigger", ((AbstractC57240SjS) this.A03.A01).A00());
                objA02 = A0A(this.A00.A00, this.A09, "flow_triggered");
                i = 10;
                A08(i, objA02);
                break;
            case 10:
                i2 = 11;
                c59328TmL = new C59328TmL(new C59295Tlj());
                A08(i2, c59328TmL);
                break;
            case 11:
                C58412TDu c58412TDu = (C58412TDu) super.A01;
                this.A05 = c58412TDu;
                String str2 = c58412TDu.A01.A05;
                this.A0A = str2;
                if (!str2.equals("none")) {
                    i3 = 17;
                    A07(i3);
                    break;
                } else {
                    objA02 = A0B(this.A00.A00, "not_fetching_no_network");
                    i = 14;
                    A08(i, objA02);
                    break;
                }
            case 14:
                objA02 = A02(this);
                i = 15;
                A08(i, objA02);
                break;
            case 15:
            case 20:
            case 24:
            case 79:
            case 88:
            case 89:
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
            case 91:
            case 92:
            case 93:
            case 94:
                A07(i3);
                break;
            case 17:
                if (!this.A05.A01.A00.A09) {
                    this.A0D = false;
                    objA02 = A0B(this.A00.A00, "not_fetching_zero_rating_not_enabled");
                    i = 19;
                    A08(i, objA02);
                    break;
                } else {
                    i3 = 22;
                    A07(i3);
                    break;
                }
            case 19:
                objA02 = A02(this);
                i = 20;
                A08(i, objA02);
                break;
            case 22:
                if (this.A0A.equals("wifi") && !this.A05.A01.A00.A0A) {
                    objA02 = A0B(this.A00.A00, "not_fetching_on_wifi");
                    i = 23;
                    A08(i, objA02);
                    break;
                } else {
                    i3 = 26;
                    A07(i3);
                    break;
                }
                break;
            case 23:
                objA02 = A02(this);
                i = 24;
                A08(i, objA02);
                break;
            case 26:
                this.A08 = this.A05.A04;
                objA02 = new C59328TmL(new C59308Tlw());
                i = 28;
                A08(i, objA02);
                break;
            case 28:
                this.A07 = (C72403Ug) super.A01;
                this.A0B = this.A05.A01.A00.A08;
                Sfg sfg = this.A03;
                this.A02 = ((AbstractC57240SjS) sfg.A01).A00;
                if (sfg.A00 == 2) {
                    Sfh sfh = this.A00.A00;
                    C56668SNz c56668SNz = new C56668SNz();
                    c56668SNz.A00 = sfh;
                    objA02 = C59331TmP.A00(c56668SNz);
                    i = 32;
                    A08(i, objA02);
                    break;
                } else {
                    i3 = 46;
                    A07(i3);
                    break;
                }
            case 32:
                String strA03 = A03(this.A05, this.A07, this.A02);
                this.A0C = false;
                if (strA03 != null) {
                    objA02 = A01(this.A00.A00, this.A08.A01, strA03, this.A0B);
                    i = 35;
                    A08(i, objA02);
                    break;
                } else {
                    i3 = 37;
                    A07(i3);
                    break;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                this.A0C = true;
                i3 = 39;
                A07(i3);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C1O2 c1o2 = this.A08.A01;
                SNS sns = new SNS();
                sns.A01 = "enabled";
                sns.A00 = c1o2;
                objA02 = new C59331TmP(sns);
                i = 38;
                A08(i, objA02);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                SNR snr = (SNR) this.A03.A01;
                C72403Ug c72403Ug = this.A07;
                if (!snr.A01 || ((str = c72403Ug.A08) != null && !str.isEmpty() && !str.equals(ConstantsKt.CAMERA_ID_FRONT) && !str.equals("-1"))) {
                    i3 = 42;
                    A07(i3);
                    break;
                } else {
                    objA02 = A01(this.A00.A00, C1O2.NORMAL, "prefetch", this.A0B);
                    i = 40;
                    A08(i, objA02);
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                this.A0C = true;
                if (!this.A0C) {
                    i3 = 45;
                    A07(i3);
                    break;
                } else {
                    objA02 = A0B(this.A00.A00, "not_fetching_set_active_token_type");
                    i = 43;
                    A08(i, objA02);
                    break;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (!this.A0C) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                objA02 = A02(this);
                i = 44;
                A08(i, objA02);
                break;
            case 44:
            case 45:
                i3 = 94;
                A07(i3);
                break;
            case 46:
                if (this.A03.A00 == 6) {
                    objA02 = A01(this.A00.A00, this.A08.A01, "optin", this.A0B);
                    i = 47;
                    A08(i, objA02);
                    break;
                } else {
                    i3 = 48;
                    A07(i3);
                    break;
                }
            case 47:
                i3 = 93;
                A07(i3);
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (this.A03.A00 == 4) {
                    this.A01 = 0;
                    SNN snn = new SNN();
                    snn.A00 = false;
                    objA02 = C59331TmP.A00(snn);
                    i = 50;
                    A08(i, objA02);
                    break;
                } else {
                    i3 = 58;
                    A07(i3);
                    break;
                }
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                SNM snm = (SNM) this.A03.A01;
                this.A06 = snm;
                String strA00 = AbstractC57706Stg.A00(this.A07, snm.A00);
                if (strA00 != null) {
                    objA02 = A01(this.A00.A00, this.A08.A01, strA00, this.A0B);
                    i = 53;
                    A08(i, objA02);
                    break;
                } else {
                    i3 = 54;
                    A07(i3);
                    break;
                }
            case 53:
                i3 = 57;
                A07(i3);
                break;
            case 54:
                objA02 = A0B(this.A00.A00, "not_fetching_http_headers_valid");
                i = 55;
                A08(i, objA02);
                break;
            case 55:
                objA02 = A02(this);
                i = 56;
                A08(i, objA02);
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 57:
                i3 = 92;
                A07(i3);
                break;
            case 58:
                if (this.A03.A00 == 5) {
                    int i4 = this.A01 + 1;
                    this.A01 = i4;
                    if (i4 >= this.A08.A00) {
                        this.A01 = 0;
                        SNN snn2 = new SNN();
                        snn2.A00 = true;
                        objA02 = C59331TmP.A00(snn2);
                        i = 60;
                        A08(i, objA02);
                        break;
                    } else {
                        i3 = 62;
                    }
                } else {
                    i3 = 66;
                }
                A07(i3);
                break;
            case 60:
                objA02 = A01(this.A00.A00, this.A08.A01, AbstractC76793hO.A00(513), this.A0B);
                i = 61;
                A08(i, objA02);
                break;
            case 61:
                i3 = 65;
                A07(i3);
                break;
            case 62:
                objA02 = A0B(this.A00.A00, "not_fetching_headers_error_count_limit_reached");
                i = 63;
                A08(i, objA02);
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                objA02 = A02(this);
                i = 64;
                A08(i, objA02);
                break;
            case 64:
            case 65:
                i3 = 91;
                A07(i3);
                break;
            case 66:
                Sfg sfg2 = this.A03;
                if (sfg2.A00 == 7) {
                    SND snd = (SND) sfg2.A01;
                    this.A04 = snd;
                    boolean z = snd.A00.A09;
                    if (z != this.A0D) {
                        this.A0D = z;
                        String strA032 = A03(this.A05, this.A07, this.A02);
                        if (strA032 != null) {
                            objA02 = A01(this.A00.A00, this.A08.A01, strA032, this.A0B);
                            i = 71;
                            A08(i, objA02);
                            break;
                        } else {
                            i3 = 72;
                        }
                    } else {
                        i3 = 76;
                    }
                } else {
                    i3 = 77;
                }
                A07(i3);
                break;
            case 71:
                i3 = 75;
                A07(i3);
                break;
            case 72:
                objA02 = A0B(this.A00.A00, "not_fetching_token_valid");
                i = 73;
                A08(i, objA02);
                break;
            case 73:
                objA02 = A02(this);
                i = 74;
                A08(i, objA02);
                break;
            case 74:
            case 75:
            case 76:
                i3 = 90;
                A07(i3);
                break;
            case 77:
                if (this.A03.A00 == 0) {
                    if (!this.A05.A01.A06 && this.A08.A02.A01) {
                        objA02 = A0B(this.A00.A00, "not_fetching_in_background");
                        i = 78;
                        A08(i, objA02);
                        break;
                    } else {
                        i3 = 81;
                    }
                } else {
                    i3 = 82;
                }
                A07(i3);
                break;
            case 78:
                objA02 = A02(this);
                i = 79;
                A08(i, objA02);
                break;
            case 81:
            case 82:
                String strA033 = A03(this.A05, this.A07, this.A02);
                if (strA033 != null) {
                    objA02 = A01(this.A00.A00, this.A08.A01, strA033, this.A0B);
                    i = 84;
                    A08(i, objA02);
                    break;
                } else {
                    i3 = 85;
                    A07(i3);
                    break;
                }
            case 84:
                i3 = 89;
                A07(i3);
                break;
            case 85:
                C1O2 c1o22 = this.A08.A01;
                SNS sns2 = new SNS();
                sns2.A01 = "enabled";
                sns2.A00 = c1o22;
                objA02 = new C59331TmP(sns2);
                i = 86;
                A08(i, objA02);
                break;
            case 86:
                objA02 = A0B(this.A00.A00, "not_fetching_zero_rating_status_enabled");
                i = 87;
                A08(i, objA02);
                break;
            case 87:
                objA02 = A02(this);
                i = 88;
                A08(i, objA02);
                break;
        }
    }
}
