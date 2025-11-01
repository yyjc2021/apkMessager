package p000X;

import android.net.Uri;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.EGi */
/* loaded from: classes7.dex */
public final class C30280EGi {
    public InterfaceC140006gt A00;
    public String A02;
    public final C273418w A05 = C273518x.A00(66252);
    public final C273418w A04 = AbstractC165607oQ.A0P();
    public final C273418w A03 = C273518x.A00(66303);
    public Integer A01 = C0RG.A00;
    public final AtomicReference A06 = new AtomicReference(EnumC32450FKs.A02);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 X.EGi) */
    public static final synchronized void A00(EnumC476227t enumC476227t, C30280EGi c30280EGi, String str, String str2, String str3, String str4, int i) {
        synchronized (c30280EGi) {
            if (c30280EGi.A00 != null) {
                c30280EGi.A0B(c30280EGi.A02, str3, str4);
            }
            c30280EGi.A02 = str;
            C125245uy c125245uyA00 = C125205uu.A00((C125205uu) C273418w.A0D(c30280EGi.A05), null, i, C273418w.A01(c30280EGi.A04), true);
            c30280EGi.A00 = c125245uyA00;
            C24750yX.A0F(c125245uyA00);
            c125245uyA00.A6m("main_media");
            InterfaceC140006gt interfaceC140006gt = c30280EGi.A00;
            C24750yX.A0F(interfaceC140006gt);
            interfaceC140006gt.Bia("launch_source", str2);
            InterfaceC140006gt interfaceC140006gt2 = c30280EGi.A00;
            C24750yX.A0F(interfaceC140006gt2);
            interfaceC140006gt2.Bia("is_bucket_id_null", String.valueOf(AnonymousClass001.A1T(str)));
            InterfaceC140006gt interfaceC140006gt3 = c30280EGi.A00;
            C24750yX.A0F(interfaceC140006gt3);
            interfaceC140006gt3.Bia("session_id", ((C1MV) C273418w.A0D(c30280EGi.A03)).A06());
            InterfaceC140006gt interfaceC140006gt4 = c30280EGi.A00;
            C24750yX.A0F(interfaceC140006gt4);
            interfaceC140006gt4.Bia("source_navigation_type", str3);
            if (str4 != null) {
                InterfaceC140006gt interfaceC140006gt5 = c30280EGi.A00;
                C24750yX.A0F(interfaceC140006gt5);
                interfaceC140006gt5.Bia("source_gesture_type", str4);
            }
            if (enumC476227t != null) {
                InterfaceC140006gt interfaceC140006gt6 = c30280EGi.A00;
                C24750yX.A0F(interfaceC140006gt6);
                interfaceC140006gt6.Bia("media_prefetch_mode", enumC476227t.name());
            }
            c30280EGi.A01 = C0RG.A01;
            EnumC32450FKs enumC32450FKs = (EnumC32450FKs) c30280EGi.A06.get();
            if (enumC32450FKs != null) {
                InterfaceC140006gt interfaceC140006gt7 = c30280EGi.A00;
                C24750yX.A0F(interfaceC140006gt7);
                interfaceC140006gt7.Bia("preload_state", enumC32450FKs.name());
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.EGi) */
    public static final synchronized void A01(C30280EGi c30280EGi, Integer num, String str, String str2, String str3, int i, int i2, int i3) {
        synchronized (c30280EGi) {
            String str4 = null;
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                str4 = "auto_jump";
            } else if (iIntValue == 2 || iIntValue == 1) {
                str4 = "tap";
            } else if (iIntValue == 4 || iIntValue == 5) {
                str4 = "swipe";
            }
            if (c30280EGi.A00 != null) {
                c30280EGi.A0B(c30280EGi.A02, str2, str4);
            }
            A00(null, c30280EGi, str, str3, str2, str4, i);
            InterfaceC140006gt interfaceC140006gt = c30280EGi.A00;
            C24750yX.A0F(interfaceC140006gt);
            interfaceC140006gt.BiY(AbstractC93724aA.A00(1011), i2);
            InterfaceC140006gt interfaceC140006gt2 = c30280EGi.A00;
            C24750yX.A0F(interfaceC140006gt2);
            interfaceC140006gt2.BiY("bucket_index", i3);
        }
    }

    public static final boolean A02(C30280EGi c30280EGi, String str) {
        String str2 = c30280EGi.A02;
        if (str2 != null) {
            if (!str2.equals(str)) {
                return true;
            }
        } else if (str != null) {
            return true;
        }
        return c30280EGi.A00 == null || c30280EGi.A01 != C0RG.A01;
    }

    public final synchronized void A03(Uri uri, VideoPlayerParams videoPlayerParams) {
        String str;
        String host;
        InterfaceC140006gt interfaceC140006gt;
        String str2;
        String host2;
        InterfaceC140006gt interfaceC140006gt2;
        String str3;
        String host3;
        InterfaceC140006gt interfaceC140006gt3 = this.A00;
        if (interfaceC140006gt3 != null) {
            if (uri != null) {
                str = "video_thumbnail_host";
                host = uri.getHost();
                if (host == null) {
                    host = "host_uri_null";
                }
            } else {
                str = "video_thumbnail_host";
                host = StrictModeDI.empty;
            }
            interfaceC140006gt3.Bia(str, host);
            InterfaceC140006gt interfaceC140006gt4 = this.A00;
            if (interfaceC140006gt4 == null) {
                C24750yX.A0F(interfaceC140006gt4);
            }
            interfaceC140006gt4.Bia(TraceFieldType.VideoId, videoPlayerParams.A0u);
            VideoDataSource videoDataSource = videoPlayerParams.A0a;
            if (videoDataSource != null) {
                InterfaceC140006gt interfaceC140006gt5 = this.A00;
                if (interfaceC140006gt5 == null) {
                    C24750yX.A0F(interfaceC140006gt5);
                }
                interfaceC140006gt5.Bib("has_dash_manifest", AnonymousClass001.A1S(videoDataSource.A0B));
                Uri uri2 = videoDataSource.A07;
                if (uri2 != null) {
                    interfaceC140006gt = this.A00;
                    if (interfaceC140006gt == null) {
                        C24750yX.A0F(interfaceC140006gt);
                    }
                    str2 = "video_uri_host";
                    host2 = uri2.getHost();
                    if (host2 == null) {
                        host2 = "host_uri_null";
                    }
                } else {
                    interfaceC140006gt = this.A00;
                    C24750yX.A0F(interfaceC140006gt);
                    str2 = "video_uri_host";
                    host2 = StrictModeDI.empty;
                }
                interfaceC140006gt.Bia(str2, host2);
                Uri uri3 = videoDataSource.A06;
                if (uri3 != null) {
                    interfaceC140006gt2 = this.A00;
                    C24750yX.A0F(interfaceC140006gt2);
                    str3 = "video_hg_uri_host";
                    host3 = uri3.getHost();
                    if (host3 == null) {
                        host3 = "host_uri_null";
                    }
                } else {
                    interfaceC140006gt2 = this.A00;
                    if (interfaceC140006gt2 == null) {
                        C24750yX.A0F(interfaceC140006gt2);
                    }
                    str3 = "video_hg_uri_host";
                    host3 = StrictModeDI.empty;
                }
                interfaceC140006gt2.Bia(str3, host3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x006d A[Catch: all -> 0x0096, TRY_LEAVE, TryCatch #0 {, blocks: (B:50:0x0003, B:52:0x000d, B:85:0x0091, B:55:0x001a, B:57:0x001e, B:59:0x0022, B:60:0x0025, B:61:0x002a, B:63:0x002e, B:65:0x0032, B:66:0x0035, B:67:0x003e, B:69:0x0042, B:70:0x0045, B:72:0x0052, B:73:0x0055, B:75:0x005c, B:77:0x0060, B:78:0x0063, B:79:0x006d, B:81:0x007f, B:84:0x008a), top: B:91:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A04(MontageBucket montageBucket, EIZ eiz) {
        String str;
        String string;
        if (montageBucket != null) {
            if (A02(this, ECH.A0x(montageBucket))) {
                str = "MontageViewerLoadTTRCTracker";
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("markerAnnotateMontage is called with invalid data ");
                AbstractC30340EIw.A00(this, sbA0k, AnonymousClass001.A1T(this.A00));
                sbA0k.append(" Montage Bucket is null ");
                sbA0k.append(montageBucket == null);
                string = sbA0k.toString();
            } else {
                int i = montageBucket.A00;
                MontageCard montageCardA02 = montageBucket.A02(i);
                if (montageCardA02 == null) {
                    str = "MontageViewerLoadTTRCTracker";
                    string = "Montage card is null";
                } else {
                    String str2 = montageCardA02.A0G;
                    if (str2 != null) {
                        InterfaceC140006gt interfaceC140006gt = this.A00;
                        if (interfaceC140006gt == null) {
                            C24750yX.A0F(interfaceC140006gt);
                        }
                        interfaceC140006gt.Bia("media_id", str2);
                    }
                    EnumC54922cc enumC54922cc = montageCardA02.A07;
                    if (enumC54922cc != null) {
                        InterfaceC140006gt interfaceC140006gt2 = this.A00;
                        if (interfaceC140006gt2 == null) {
                            C24750yX.A0F(interfaceC140006gt2);
                        }
                        interfaceC140006gt2.Bia("media_type", enumC54922cc.name());
                    }
                    InterfaceC140006gt interfaceC140006gt3 = this.A00;
                    if (interfaceC140006gt3 == null) {
                        C24750yX.A0F(interfaceC140006gt3);
                    }
                    interfaceC140006gt3.BiY("card_count", montageBucket.A00());
                    InterfaceC140006gt interfaceC140006gt4 = this.A00;
                    if (interfaceC140006gt4 == null) {
                        C24750yX.A0F(interfaceC140006gt4);
                    }
                    interfaceC140006gt4.BiY("card_index", i);
                    if (eiz != null) {
                        InterfaceC140006gt interfaceC140006gt5 = this.A00;
                        if (interfaceC140006gt5 == null) {
                            C24750yX.A0F(interfaceC140006gt5);
                        }
                        interfaceC140006gt5.Bia("display_mode", eiz.toString());
                    }
                }
            }
            C18960nH.A0F(str, string);
        }
    }

    public final synchronized void A05(String str) {
        if (A02(this, str)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("markerPoint is called with invalid data ");
            AbstractC30340EIw.A00(this, sbA0k, AnonymousClass001.A1T(this.A00));
            C18960nH.A0F("MontageViewerLoadTTRCTracker", AnonymousClass001.A0e("step=story_load_start", sbA0k));
        } else {
            A0C(str, "story_load_start", DGWRegionHintManager.SERVICE_KEY_MSYS);
        }
    }

    public final synchronized void A06(String str, int i, int i2) {
        if (A02(this, str)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("markerPoint is called with invalid data ");
            AbstractC30340EIw.A00(this, sbA0k, AnonymousClass001.A1T(this.A00));
            C18960nH.A0F("MontageViewerLoadTTRCTracker", AnonymousClass001.A0e("step=story_load_finished", sbA0k));
        } else {
            A0C(str, "story_load_finished", AbstractC10760Rg.A0C(i, i2, "buckets_requested=", ", buckets_filtered="));
        }
    }

    public final synchronized void A07(String str, Integer num) {
        C24750yX.A0G(num, 1);
        if (A02(this, str)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("endTrace is called with invalid data ");
            AbstractC30340EIw.A00(this, sbA0k, this.A00 == null);
            C18960nH.A0F("MontageViewerLoadTTRCTracker", sbA0k.toString());
        } else {
            InterfaceC140006gt interfaceC140006gt = this.A00;
            C24750yX.A0F(interfaceC140006gt);
            interfaceC140006gt.BlB("main_media", true);
            this.A01 = C0RG.A0C;
            this.A00 = null;
            this.A06.set(EnumC32450FKs.A05);
        }
    }

    public final synchronized void A08(String str, String str2) {
        if (A02(this, str)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("fail is called with invalid data ");
            AbstractC30340EIw.A00(this, sbA0k, AnonymousClass001.A1T(this.A00));
            C18960nH.A0F("MontageViewerLoadTTRCTracker", sbA0k.toString());
        } else {
            InterfaceC140006gt interfaceC140006gt = this.A00;
            C24750yX.A0F(interfaceC140006gt);
            interfaceC140006gt.ATA(str2);
            this.A01 = C0RG.A00;
            this.A00 = null;
        }
    }

    public final synchronized void A09(String str, String str2) {
        if (A02(this, str)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("markerPoint is called with invalid data ");
            AbstractC30340EIw.A00(this, sbA0k, AnonymousClass001.A1T(this.A00));
            C18960nH.A0F("MontageViewerLoadTTRCTracker", C18P.A0n("step=ensure_story_window_loadedentry_point=", str2, sbA0k));
        } else {
            A0C(str, "ensure_story_window_loaded", str2);
        }
    }

    public final synchronized void A0A(String str, String str2) {
        String str3;
        if (A02(this, str)) {
            StringBuilder sb = new StringBuilder();
            sb.append("markerPoint is called with invalid data ");
            sb.append(this.A00 == null);
            sb.append(',');
            switch (this.A01.intValue()) {
                case 0:
                    str3 = "NOT_STARTED";
                    break;
                case 1:
                    str3 = "STARTED";
                    break;
                default:
                    str3 = "NETWORK_CONTENT_DISPLAYED";
                    break;
            }
            sb.append(str3);
            C18960nH.A0F("MontageViewerLoadTTRCTracker", sb.toString());
        } else {
            InterfaceC140006gt interfaceC140006gt = this.A00;
            if (interfaceC140006gt == null) {
                C24750yX.A0F(interfaceC140006gt);
            }
            interfaceC140006gt.markerPoint(str2);
        }
    }

    public final synchronized void A0B(String str, String str2, String str3) {
        if (A02(this, str)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("markerAnnotateCancel is called with invalid data ");
            AbstractC30340EIw.A00(this, sbA0k, AnonymousClass001.A1T(this.A00));
            C18960nH.A0F("MontageViewerLoadTTRCTracker", sbA0k.toString());
        } else {
            InterfaceC140006gt interfaceC140006gt = this.A00;
            C24750yX.A0F(interfaceC140006gt);
            interfaceC140006gt.Bia("cancellation_navigation_type", str2);
            if (str3 != null) {
                InterfaceC140006gt interfaceC140006gt2 = this.A00;
                C24750yX.A0F(interfaceC140006gt2);
                interfaceC140006gt2.Bia("cancellation_gesture_type", str3);
            }
            InterfaceC140006gt interfaceC140006gt3 = this.A00;
            C24750yX.A0F(interfaceC140006gt3);
            interfaceC140006gt3.Bdi();
            this.A01 = C0RG.A00;
            this.A00 = null;
        }
    }

    public final synchronized void A0C(String str, String str2, String str3) {
        if (A02(this, str)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("markerPoint is called with invalid data ");
            AbstractC30340EIw.A00(this, sbA0k, AnonymousClass001.A1T(this.A00));
            C18960nH.A0F("MontageViewerLoadTTRCTracker", sbA0k.toString());
        } else if (str3 != null) {
            InterfaceC140006gt interfaceC140006gt = this.A00;
            if (interfaceC140006gt == null) {
                C24750yX.A0F(interfaceC140006gt);
            }
            interfaceC140006gt.Bin(str2, str3);
        } else {
            InterfaceC140006gt interfaceC140006gt2 = this.A00;
            C24750yX.A0F(interfaceC140006gt2);
            interfaceC140006gt2.markerPoint(str2);
        }
    }
}
