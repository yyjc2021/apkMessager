package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.C0424R;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SOG extends SN3 {
    public long A00;
    public long A01;
    public Sfh A02;
    public String A03;
    public String A04;
    public C56661SNs A05;
    public C56662SNt A06;
    public C56663SNu A07;
    public C56665SNw A08;
    public C57261Sjt A09;
    public C57261Sjt A0A;
    public TLR A0B;
    public TLR A0C;
    public C30441Nv A0D;
    public C1O1 A0E;
    public C1O1 A0F;
    public C1O1 A0G;
    public C1O1 A0H;
    public C1O1 A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public static final U8X A0R = new C1068750f();
    public static final U8X A0Q = new C59303Tlr();

    @Override // p000X.AbstractC59279TlO
    public void A06() {
        String strA04;
        int i;
        Object c59328TmL;
        int i2;
        strA04 = "fallback";
        String strA042 = "";
        switch (super.A00) {
            case 0:
                long j = this.A00;
                if (j > 0) {
                    SOJ soj = new SOJ();
                    soj.A00 = j;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A08(1, new C59329TmM(soj, C56656SNn.class));
                    break;
                } else {
                    i = 2;
                    A07(i);
                    break;
                }
            case 1:
            case 2:
                c59328TmL = new C59328TmL(new C59304Tls());
                i2 = 3;
                A08(i2, c59328TmL);
                break;
            case 3:
                TLR tlr = (TLR) super.A01;
                this.A0C = tlr;
                this.A0J = "";
                this.A0P = true;
                C30441Nv c30441Nv = tlr.A07;
                if (c30441Nv != null) {
                    if (c30441Nv.A00.contains(this.A03) && this.A01 - tlr.A05 < tlr.A04 * 1000) {
                        TLR tlr2 = this.A0C;
                        this.A0M = tlr2.A0F;
                        this.A0J = tlr2.A0D;
                        this.A0K = tlr2.A0E;
                        c59328TmL = new C59331TmP(new C56651SNi());
                        i2 = 10;
                        A08(i2, c59328TmL);
                        break;
                    }
                }
                i = 11;
                A07(i);
                break;
            case 10:
                i = 58;
                A07(i);
                break;
            case 11:
                c59328TmL = A0B(this.A02, "start_config_fetch");
                i2 = 12;
                A08(i2, c59328TmL);
                break;
            case 12:
                String str = this.A0C.A0C;
                C30441Nv c30441Nv2 = T86.A00;
                String str2 = this.A03;
                SOP sop = new SOP();
                sop.A01 = str;
                sop.A00 = c30441Nv2;
                sop.A02 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c59328TmL = new C59329TmM(sop, C56661SNs.class);
                i2 = 13;
                A08(i2, c59328TmL);
                break;
            case 13:
                this.A05 = (C56661SNs) super.A01;
                c59328TmL = A0B(this.A02, "config_fetch_complete");
                i2 = 15;
                A08(i2, c59328TmL);
                break;
            case 15:
                String str3 = this.A05.A01;
                if (str3 != null) {
                    C1O1 c1o1 = new C1O1();
                    this.A0E = c1o1;
                    AbstractC56224RyX.A1F(c1o1, "error_message", str3);
                    c59328TmL = A0A(this.A02, this.A0E, "config_fetch_error");
                    i2 = 18;
                    A08(i2, c59328TmL);
                    break;
                } else {
                    i = 19;
                    A07(i);
                    break;
                }
            case 18:
            case 19:
                if (this.A05.A00 == null) {
                    c59328TmL = SN3.A00(this.A04);
                    i2 = 20;
                    A08(i2, c59328TmL);
                    break;
                } else {
                    i = 23;
                    A07(i);
                    break;
                }
            case 20:
                c59328TmL = A0C(this.A02, "empty_config");
                i2 = 21;
                A08(i2, c59328TmL);
                break;
            case 23:
                this.A0D = null;
                try {
                    this.A0D = C3KT.A00(this.A05.A00, "defer_ping_till_triggers");
                } catch (IOException unused) {
                    C1O1 c1o12 = new C1O1();
                    this.A0F = c1o12;
                    AbstractC56224RyX.A1F(c1o12, "error_message", this.A05.A01);
                }
                C30441Nv c30441Nv3 = this.A0D;
                if (c30441Nv3 != null && !c30441Nv3.A00.isEmpty()) {
                    c59328TmL = A09(this.A02);
                    i2 = 35;
                    A08(i2, c59328TmL);
                    break;
                } else {
                    i = 37;
                    A07(i);
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                String strA043 = "";
                try {
                    strA043 = this.A05.A00.A04(TraceFieldType.Uri);
                } catch (IOException unused2) {
                }
                this.A0M = strA043;
                if (this.A0C.A0M) {
                    try {
                        strA042 = this.A05.A00.A04("headwind_program");
                    } catch (IOException unused3) {
                    }
                    this.A0J = strA042;
                    String strA044 = "ping";
                    try {
                        strA044 = this.A05.A00.A04("headwind_action");
                    } catch (IOException unused4) {
                    }
                    this.A0P = strA044.equals("ping");
                }
                try {
                    strA04 = this.A05.A00.A04("headwind_storage");
                } catch (IOException unused5) {
                }
                this.A0K = strA04;
            case 58:
                if (!AbstractC57703Std.A00(this.A0M) || !AbstractC57703Std.A00(this.A0J)) {
                    i = 63;
                    A07(i);
                    break;
                } else {
                    c59328TmL = A0B(this.A02, "empty_ping_url");
                    i2 = 59;
                    A08(i2, c59328TmL);
                    break;
                }
                break;
            case 59:
                c59328TmL = SN3.A00(this.A04);
                i2 = 60;
                A08(i2, c59328TmL);
                break;
            case 60:
                c59328TmL = A09(this.A02);
                i2 = 61;
                A08(i2, c59328TmL);
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                c59328TmL = new C59328TmL(AbstractC58315T9c.A04);
                i2 = 64;
                A08(i2, c59328TmL);
                break;
            case 64:
                boolean zA1U = AnonymousClass001.A1U(super.A01);
                if (!this.A0P || !zA1U) {
                    i = 72;
                    A07(i);
                    break;
                } else {
                    c59328TmL = new C59328TmL(new C59301Tlp());
                    i2 = 66;
                    A08(i2, c59328TmL);
                    break;
                }
            case 66:
                if (!AnonymousClass001.A1U(super.A01)) {
                    i = 71;
                    A07(i);
                    break;
                } else {
                    c59328TmL = SN3.A00(this.A04);
                    i2 = 68;
                    A08(i2, c59328TmL);
                    break;
                }
            case 68:
                c59328TmL = A0C(this.A02, "not_pinging_on_wifi");
                i2 = 69;
                A08(i2, c59328TmL);
                break;
            case 71:
            case 72:
                c59328TmL = new C59328TmL(new C59304Tls());
                i2 = 73;
                A08(i2, c59328TmL);
                break;
            case 73:
                TLR tlr3 = (TLR) super.A01;
                this.A0B = tlr3;
                String str4 = this.A0M;
                SON son = new SON();
                son.A01 = str4;
                son.A00 = tlr3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c59328TmL = new C59329TmM(son, C56662SNt.class);
                i2 = 75;
                A08(i2, c59328TmL);
                break;
            case 75:
                C56662SNt c56662SNt = (C56662SNt) super.A01;
                this.A06 = c56662SNt;
                if (this.A0P && !c56662SNt.A01) {
                    c59328TmL = SN3.A00(this.A04);
                    i2 = 77;
                    A08(i2, c59328TmL);
                    break;
                } else {
                    i = 80;
                    A07(i);
                    break;
                }
                break;
            case 77:
                c59328TmL = A0C(this.A02, "ping_not_allowed");
                i2 = 78;
                A08(i2, c59328TmL);
                break;
            case 80:
                if (AbstractC57703Std.A00(this.A0M) && !AbstractC57703Std.A00(this.A0J)) {
                    c59328TmL = A0B(this.A02, "start_headwind_program");
                    i2 = 81;
                    A08(i2, c59328TmL);
                    break;
                } else {
                    i = 106;
                    A07(i);
                    break;
                }
                break;
            case 81:
                String str5 = this.A0J;
                String str6 = this.A0K;
                strA04 = str6 != null ? str6 : "fallback";
                SOO soo = new SOO();
                soo.A00 = str5;
                soo.A01 = strA04;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c59328TmL = new C59329TmM(soo, C56665SNw.class);
                i2 = 82;
                A08(i2, c59328TmL);
                break;
            case 82:
                C56665SNw c56665SNw = (C56665SNw) super.A01;
                this.A08 = c56665SNw;
                boolean z = c56665SNw.A00 == 0;
                this.A0N = z;
                SNG sng = new SNG();
                sng.A00 = z;
                c59328TmL = C59331TmP.A00(sng);
                i2 = 85;
                A08(i2, c59328TmL);
                break;
            case 85:
                String strA00 = C18M.A00(88);
                C59293Tlh c59293Tlh = new C59293Tlh();
                c59293Tlh.A00 = strA00;
                c59328TmL = new C59328TmL(c59293Tlh);
                i2 = 86;
                A08(i2, c59328TmL);
                break;
            case 86:
                boolean zA1U2 = AnonymousClass001.A1U(super.A01);
                this.A0O = zA1U2;
                if (!this.A0N || !zA1U2) {
                    i = 90;
                    A07(i);
                    break;
                } else {
                    c59328TmL = A0B(this.A02, "start_headers_side_effects");
                    i2 = 88;
                    A08(i2, c59328TmL);
                    break;
                }
            case 88:
                c59328TmL = new C59331TmP(new SOV());
                i2 = 89;
                A08(i2, c59328TmL);
                break;
            case 89:
                i = 95;
                A07(i);
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                C1O1 c1o13 = new C1O1();
                this.A0I = c1o13;
                AbstractC56224RyX.A1F(c1o13, TraceFieldType.ErrorCode, Integer.valueOf(this.A08.A00));
                AbstractC56224RyX.A1F(this.A0I, ECE.A00(189), Boolean.valueOf(this.A0O));
                c59328TmL = A0A(this.A02, this.A0I, "not_start_headers_side_effects");
                i2 = 94;
                A08(i2, c59328TmL);
                break;
            case 94:
            case 95:
                C1O1 c1o14 = new C1O1();
                this.A0G = c1o14;
                AbstractC56224RyX.A1F(c1o14, TraceFieldType.ErrorCode, Integer.valueOf(this.A08.A00));
                AbstractC56224RyX.A1F(this.A0G, "error_message", this.A08.A02);
                c59328TmL = A0A(this.A02, this.A0G, "headwind_program_end");
                i2 = 99;
                A08(i2, c59328TmL);
                break;
            case 99:
                if (!this.A0N) {
                    i = 101;
                    A07(i);
                    break;
                } else {
                    c59328TmL = A09(this.A02);
                    i2 = 100;
                    A08(i2, c59328TmL);
                    break;
                }
            case 100:
                i = 103;
                A07(i);
                break;
            case 101:
                c59328TmL = A0C(this.A02, "headwind_program_error");
                i2 = 102;
                A08(i2, c59328TmL);
                break;
            case 102:
            case 103:
                c59328TmL = SN3.A00(this.A04);
                i2 = EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1;
                A08(i2, c59328TmL);
                break;
            case 106:
                String str7 = this.A06.A00;
                this.A0L = str7;
                if (!AbstractC57703Std.A00(str7)) {
                    i = 111;
                    A07(i);
                    break;
                } else {
                    c59328TmL = A0C(this.A02, "empty_compliant_uri");
                    i2 = MinidumpReader.MODULE_FULL_SIZE;
                    A08(i2, c59328TmL);
                    break;
                }
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                c59328TmL = SN3.A00(this.A04);
                i2 = 109;
                A08(i2, c59328TmL);
                break;
            case 111:
                c59328TmL = new C59328TmL(new C59302Tlq());
                i2 = 112;
                A08(i2, c59328TmL);
                break;
            case 112:
                String str8 = (String) super.A01;
                String str9 = this.A0L;
                this.A0L = AbstractC10760Rg.A12(str9, str9.indexOf("?") >= 0 ? "&" : "?", "ni", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str8);
                c59328TmL = A0B(this.A02, "start_h_ping");
                i2 = 115;
                A08(i2, c59328TmL);
                break;
            case 115:
                String str10 = this.A0L;
                SOL sol = new SOL();
                sol.A00 = str10;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c59328TmL = new C59329TmM(sol, C56663SNu.class);
                i2 = 116;
                A08(i2, c59328TmL);
                break;
            case 116:
                this.A07 = (C56663SNu) super.A01;
                c59328TmL = new C59328TmL(A0R);
                i2 = 118;
                A08(i2, c59328TmL);
                break;
            case 118:
                this.A0A = (C57261Sjt) super.A01;
                c59328TmL = new C59328TmL(A0Q);
                i2 = HucClient.BODY_UPLOAD_TIMEOUT_SECONDS;
                A08(i2, c59328TmL);
                break;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                this.A09 = (C57261Sjt) super.A01;
                C1O1 c1o15 = new C1O1();
                this.A0H = c1o15;
                AbstractC56224RyX.A1F(c1o15, "has_fos_entry", Boolean.valueOf(AnonymousClass001.A1S(this.A0A)));
                AbstractC56224RyX.A1F(this.A0H, "has_account_access_entry", Boolean.valueOf(this.A09 != null));
                String str11 = this.A07.A01;
                if (str11 != null) {
                    AbstractC56224RyX.A1F(this.A0H, "failure_message", str11);
                }
                c59328TmL = A0A(this.A02, this.A0H, "h_ping_complete");
                i2 = 128;
                A08(i2, c59328TmL);
                break;
            case 128:
                if (this.A07.A01 == null) {
                    c59328TmL = A09(this.A02);
                    i2 = 129;
                    A08(i2, c59328TmL);
                    break;
                } else {
                    i = 130;
                    A07(i);
                    break;
                }
            case 129:
                i = 132;
                A07(i);
                break;
            case 130:
                c59328TmL = A0C(this.A02, "h_ping_failed");
                i2 = 131;
                A08(i2, c59328TmL);
                break;
            case 131:
            case 132:
                c59328TmL = SN3.A00(this.A04);
                i2 = 133;
                A08(i2, c59328TmL);
                break;
            case 133:
                if (!this.A03.equals("mobile_center_ping")) {
                    i = 135;
                    A07(i);
                    break;
                } else {
                    c59328TmL = new C59331TmP(new SOU());
                    i2 = 134;
                    A08(i2, c59328TmL);
                    break;
                }
        }
    }
}
