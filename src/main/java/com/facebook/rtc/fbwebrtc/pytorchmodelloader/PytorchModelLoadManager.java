package com.facebook.rtc.fbwebrtc.pytorchmodelloader;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.List;
import p000X.AbstractC114915ar;
import p000X.AbstractC114935at;
import p000X.AbstractC16250gj;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C114925as;
import p000X.C186638qM;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4A5;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public final class PytorchModelLoadManager {
    public final C114925as A03;
    public final C114925as A04;
    public final C114925as A05;
    public final C114925as A06;
    public final C114925as A07;
    public final C114925as A08;
    public final C114925as A09;
    public final C114925as A0A;
    public final C114925as A0B;
    public final List A0C;
    public final C114925as A0F;
    public final C114925as A0G;
    public final C114925as A0H;
    public final C114925as A0I;
    public final C273418w A01 = C273318u.A00(65552);
    public final C273418w A00 = C273318u.A00(67569);
    public final C273418w A02 = C273518x.A00(67570);
    public final C0K4 A0E = AnonymousClass016.A01(new C186638qM(this, 36));
    public final C0K4 A0D = AnonymousClass016.A01(new C186638qM(this, 35));

    public PytorchModelLoadManager() {
        C114925as c114925as = new C114925as(AbstractC114915ar.A0T, "tx_nr_rp_mobile", "tx_nr_model", null, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36602024829327409L), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).Ac4(36320549852561937L), false);
        this.A0A = c114925as;
        long jAxI = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36602123613444215L);
        C114925as c114925as2 = new C114925as(AbstractC114915ar.A08, "biqa_cnn_mobile", "biqa_cnn_model", null, jAxI == 0 ? -1L : jAxI, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).Ac4(36320648636678777L), false);
        this.A0G = c114925as2;
        C114925as c114925as3 = new C114925as(AbstractC114915ar.A06, "rtc_automos_ns", "rtc_automos_ns", null, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36601522318087971L), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).Ac4(36320047341256635L), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).Ac4(36320047341518781L));
        this.A03 = c114925as3;
        C114925as c114925as4 = new C114925as(AbstractC114935at.A00, "rtc_automos_ns", "rtc_automos_ns", null, 19L, ((MobileConfigUnsafeContext) ((C4A5) this.A0D.getValue())).Ac4(72341109125356059L), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).Ac4(36320047341518781L));
        this.A0H = c114925as4;
        C114925as c114925as5 = new C114925as(AbstractC114915ar.A07, "rtc_automos_plc", "rtc_automos_plc", null, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36601522318153508L), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).Ac4(36320047341322172L), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).Ac4(36320047341584318L));
        this.A04 = c114925as5;
        C114925as c114925as6 = new C114925as(AbstractC114915ar.A09, "bwe_mobile_congestion_characterization", "bwe_mobile_congestion_characterization_model", null, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36601938929784809L), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36601938929850346L) > 0, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).Ac4(36320463953215886L));
        this.A05 = c114925as6;
        C114925as c114925as7 = new C114925as(AbstractC114915ar.A0N, "ns_model", "ns_model_for_android", null, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36603115750890115L), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).Ac4(36321640774584051L), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).Ac4(36321640774649588L));
        this.A06 = c114925as7;
        C114925as c114925as8 = new C114925as(AbstractC114935at.A01, "vm_ns_model", "vm_ns_model_for_android", null, ((MobileConfigUnsafeContext) ((C4A5) this.A0D.getValue())).AxI(72622584101667939L), ((MobileConfigUnsafeContext) ((C4A5) this.A0D.getValue())).Ac4(72341109124897303L), false);
        this.A0I = c114925as8;
        C114925as c114925as9 = new C114925as(AbstractC114915ar.A0R, "bwe_mobile_stable_bitrate_prediction", "bwe_mobile_stable_bitrate_prediction_model", null, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36607384948318420L), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36607384948449493L) > 0, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).Ac4(36325909971688267L));
        this.A09 = c114925as9;
        C114925as c114925as10 = new C114925as(AbstractC114915ar.A0W, "video_flow_quality", "videoflow_model", null, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36606246781984671L), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36606246782050208L) > 0, false);
        this.A0B = c114925as10;
        C114925as c114925as11 = new C114925as(AbstractC114915ar.A0Q, "rtc_mlow", "rtc_mlow", null, 2L, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).Ac4(36326537036848271L), false);
        this.A08 = c114925as11;
        C114925as c114925as12 = new C114925as(AbstractC114915ar.A00, "msgr_adaptive_img_transcoder", "adaptive_image_transcoder_mobile_model", "msys_ait_model_path", ((MobileConfigUnsafeContext) ((C4A5) this.A0D.getValue())).AxI(72623348605060459L), ((MobileConfigUnsafeContext) ((C4A5) this.A0D.getValue())).Ac4(72341873628290895L), ((MobileConfigUnsafeContext) ((C4A5) this.A0D.getValue())).Ac4(72341873628421968L));
        this.A0F = c114925as12;
        C114925as c114925as13 = new C114925as(AbstractC114915ar.A0O, "bwe_mobile_initial_network_targeting", "bwe_mobile_initial_network_targeting_model", null, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36607290459496619L), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36607290459431082L) > 0, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0E.getValue())).AxI(36607290459037861L) > 0);
        this.A07 = c114925as13;
        this.A0C = AbstractC16250gj.A1H(c114925as2, c114925as3, c114925as5, c114925as6, c114925as, c114925as7, c114925as9, c114925as10, c114925as12, c114925as13, c114925as8, c114925as11, c114925as4);
    }
}
