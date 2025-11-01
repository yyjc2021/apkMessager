package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.location.Location;
import android.net.Uri;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.spherical.video.model.SphericalVideoParams;
import com.facebook.traffic.nts.TasosInterface;
import com.facebook.traffic.nts.tasos.bwemanager.BWEManagerV2;
import com.facebook.traffic.nts.tasos.bwemanager.FbFeedEstimateSnapshot;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: X.6JY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6JY implements InterfaceC55968RtR {
    public final C0M4 A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final Context A0K;
    public final C1Uu A0L;
    public final C6JJ A0M;
    public final C6JT A0N;
    public final String A0O;
    public final WeakReference A0P;
    public volatile String A0Q;
    public volatile String A0R;
    public volatile String A0S;

    public C6JY(C0M4 c0m4, C6JJ c6jj, C6JT c6jt, InterfaceC165417nv interfaceC165417nv, String str) {
        String strA03;
        String strA02;
        C24750yX.A0G(interfaceC165417nv, 1);
        this.A0O = str;
        this.A0N = c6jt;
        this.A00 = c0m4;
        this.A0M = c6jj;
        this.A0P = new WeakReference(interfaceC165417nv);
        this.A0F = C273518x.A00(49512);
        this.A0A = C273518x.A00(65824);
        this.A0H = C273518x.A00(49511);
        this.A04 = C273518x.A00(16831);
        this.A0D = C273518x.A00(16904);
        this.A09 = C273518x.A00(66693);
        this.A0G = C273518x.A00(49505);
        this.A0C = C273518x.A00(148116);
        this.A0E = C273518x.A00(114772);
        this.A0I = C273518x.A00(66678);
        this.A06 = C273518x.A00(131271);
        this.A02 = C273518x.A00(115534);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0K = contextA00;
        this.A0J = C273318u.A01(contextA00, 65552);
        this.A07 = C27791Ba.A00(contextA00, 49502);
        this.A0L = C1Uu.A06.A00(contextA00);
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A08 = c273418wA00;
        boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c273418wA00.A00.get())).Ac4(36322632912948447L);
        if (zAc4) {
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06((InterfaceC90234Iy) this.A0J.A00.get());
            strA03 = A03();
        } else {
            strA03 = null;
        }
        this.A0S = strA03;
        if (zAc4) {
            FbUserSession fbUserSession2 = C19p.A07;
            C1BN.A06((InterfaceC90234Iy) this.A0J.A00.get());
            strA02 = A02();
        } else {
            strA02 = null;
        }
        this.A0R = strA02;
        this.A0Q = zAc4 ? A01() : null;
        this.A05 = C273518x.A00(132558);
        this.A01 = C273518x.A00(132559);
        this.A03 = C273518x.A00(131160);
        this.A0B = C273518x.A00(98421);
    }

    private final int A00(EnumC105054wK enumC105054wK, EnumC105054wK enumC105054wK2) {
        if (enumC105054wK2 != null) {
            C7AO c7ao = C7AO.$redex_init_class;
            int iOrdinal = enumC105054wK2.ordinal();
            if (iOrdinal == 6) {
                return 1;
            }
            if (iOrdinal == 1) {
                return 2;
            }
        }
        if (enumC105054wK != null) {
            C7AO c7ao2 = C7AO.$redex_init_class;
            int iOrdinal2 = enumC105054wK.ordinal();
            if (iOrdinal2 == 6) {
                return 1;
            }
            if (iOrdinal2 == 1) {
                return 2;
            }
        }
        return Integer.MIN_VALUE;
    }

    private final String A01() {
        C61642qt c61642qt = this.A0L.A04;
        FbNetworkManager fbNetworkManager = (FbNetworkManager) C273418w.A0D(this.A0A);
        Context context = this.A0K;
        Boolean bool = (Boolean) c61642qt.A07;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Boolean bool2 = (Boolean) c61642qt.A00;
        return fbNetworkManager.A0M(context, zBooleanValue, bool2 != null ? bool2.booleanValue() : false);
    }

    private final String A02() {
        if (!C18N.A1X(AbstractC93744aC.A0L(this.A08), 36322632912686299L)) {
            return ((FbNetworkManager) C273418w.A0D(this.A0A)).A0I();
        }
        C61642qt c61642qt = this.A0L.A04;
        FbNetworkManager fbNetworkManager = (FbNetworkManager) C273418w.A0D(this.A0A);
        Context context = this.A0K;
        Boolean bool = (Boolean) c61642qt.A07;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Boolean bool2 = (Boolean) c61642qt.A00;
        return fbNetworkManager.A0N(context, zBooleanValue, bool2 != null ? bool2.booleanValue() : false);
    }

    private final String A03() {
        if (!C18N.A1X(AbstractC93744aC.A0L(this.A08), 36322632912620762L)) {
            return ((FbNetworkManager) C273418w.A0D(this.A0A)).A0J();
        }
        C61642qt c61642qt = this.A0L.A04;
        Object obj = c61642qt.A07;
        Boolean boolA0K = AnonymousClass001.A0K();
        return C24750yX.areEqual(obj, boolA0K) ? "WIFI" : C24750yX.areEqual(c61642qt.A00, boolA0K) ? "MOBILE" : OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
    @Override // p000X.InterfaceC55968RtR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6Jh Aau() {
        String strA0e;
        HashMap mapA00;
        C48673NGf c48673NGfA04;
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A0P.get();
        C6Jh c6Jh = null;
        if (interfaceC165417nv != null) {
            C115415bo c115415boAx4 = interfaceC165417nv.Ax4();
            String strBNI = interfaceC165417nv.BNI();
            if (strBNI != null) {
                c6Jh = new C6Jh();
                C190958yt c190958yt = (C190958yt) C273418w.A0D(this.A09);
                if (C190958yt.A02(c190958yt, strBNI) && C190958yt.A01(c190958yt)) {
                    if (strBNI.length() == 0) {
                        strA0e = "";
                    } else {
                        LruCache lruCache = c190958yt.A01;
                        strA0e = (String) lruCache.get(strBNI);
                        if (strA0e == null) {
                            strA0e = C18O.A0e();
                            lruCache.put(strBNI, strA0e);
                            if (strA0e != null) {
                            }
                            c6Jh.A06("video_insight_sample_weight", C18N.A0l(c190958yt.A00));
                            mapA00 = C190958yt.A00(c190958yt);
                            if (!mapA00.isEmpty()) {
                                String strA00 = AbstractC76793hO.A00(509);
                                String strA17 = AbstractC93734aB.A17(strA00, mapA00);
                                if (strA17 != null) {
                                    c6Jh.A07(strA00, strA17);
                                }
                                String strA002 = C18M.A00(1901);
                                String strA172 = AbstractC93734aB.A17(strA002, mapA00);
                                if (strA172 != null) {
                                    c6Jh.A07(strA002, strA172);
                                }
                                String strA003 = C18M.A00(1899);
                                String strA173 = AbstractC93734aB.A17(strA003, mapA00);
                                if (strA173 != null) {
                                    c6Jh.A07(strA003, strA173);
                                }
                                String strA004 = C18M.A00(1900);
                                String strA174 = AbstractC93734aB.A17(strA004, mapA00);
                                if (strA174 != null) {
                                    c6Jh.A07(strA004, strA174);
                                }
                                String strA175 = AbstractC93734aB.A17("is_network_roaming", mapA00);
                                if (strA175 != null) {
                                    c6Jh.A03("is_network_roaming", Boolean.valueOf(Boolean.parseBoolean(strA175)));
                                }
                            }
                            c48673NGfA04 = ((NNS) C273418w.A0D(c190958yt.A04)).A04("VideoPlayerLoggerNetworkInsightsHelper", MJh.A1B, 600000L);
                            if (c48673NGfA04 != null) {
                                Location location = c48673NGfA04.A00;
                                Double dValueOf = Double.valueOf(location.getLatitude());
                                if (dValueOf != null) {
                                    c6Jh.A04("device_lat", dValueOf);
                                }
                                Double dValueOf2 = Double.valueOf(location.getLongitude());
                                if (dValueOf2 != null) {
                                    c6Jh.A04("device_long", dValueOf2);
                                }
                            }
                        }
                    }
                    c6Jh.A07("random_session_id", strA0e);
                    c6Jh.A06("video_insight_sample_weight", C18N.A0l(c190958yt.A00));
                    mapA00 = C190958yt.A00(c190958yt);
                    if (!mapA00.isEmpty()) {
                    }
                    c48673NGfA04 = ((NNS) C273418w.A0D(c190958yt.A04)).A04("VideoPlayerLoggerNetworkInsightsHelper", MJh.A1B, 600000L);
                    if (c48673NGfA04 != null) {
                    }
                }
                C0M4 c0m4 = this.A0D.A00;
                String str = (String) ((C60252oL) c0m4.get()).mServerCluster.get();
                if (str != null) {
                    c6Jh.A07(TraceFieldType.ServerCluster, str);
                }
                String str2 = (String) ((C60252oL) c0m4.get()).mClientPublicAddress.get();
                if (str2 != null) {
                    c6Jh.A07(TraceFieldType.ClientPublicAddr, str2);
                }
                if (c115415boAx4 != null && c115415boAx4.mEnableBackgroundConnectionType) {
                    FbUserSession fbUserSession = C19p.A07;
                    AbstractC93754aD.A1E(this.A0J);
                    this.A0S = A03();
                    this.A0R = A02();
                    String str3 = this.A0S;
                    if (str3 != null) {
                        c6Jh.A07("connection", str3);
                        c6Jh.A07("connection_type", str3);
                    }
                    String str4 = this.A0R;
                    if (str4 != null) {
                        c6Jh.A07("connection_subtype", str4);
                    }
                    if (C18N.A1X(AbstractC93744aC.A0L(this.A08), 36322632912751836L)) {
                        this.A0Q = A01();
                        String str5 = this.A0Q;
                        if (str5 != null) {
                            c6Jh.A07("connection_generation", str5);
                        }
                    }
                    C61642qt c61642qt = this.A0L.A04;
                    c6Jh.A03("is_vpn", (Boolean) c61642qt.A06);
                    c6Jh.A03("is_network_metered", (Boolean) c61642qt.A03);
                    Boolean bool = (Boolean) c61642qt.A05;
                    c6Jh.A03("is_network_roaming", Boolean.valueOf(bool != null ? bool.booleanValue() : false));
                }
            }
        }
        return c6Jh;
    }

    @Override // p000X.InterfaceC55968RtR
    public C6Jh At4() {
        return BHn();
    }

    @Override // p000X.InterfaceC55968RtR
    public C6JT Ax6() {
        return this.A0N;
    }

    @Override // p000X.InterfaceC55968RtR
    public Integer B0J() {
        return C0RG.A04;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053 A[PHI: r13
      0x0053: PHI (r13v2 boolean) = (r13v0 boolean), (r13v3 boolean) binds: [B:9:0x001d, B:7:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0274 A[Catch: ConcurrentModificationException -> 0x028c, TryCatch #0 {ConcurrentModificationException -> 0x028c, blocks: (B:94:0x0262, B:95:0x026e, B:97:0x0274, B:99:0x0284, B:100:0x0288), top: B:107:0x0262 }] */
    /* JADX WARN: Type inference failed for: r1v41, types: [X.4xM] */
    @Override // p000X.InterfaceC55968RtR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C51611OwH BAY() {
        C77173i9 c77173i9;
        String str;
        ArrayList arrayList;
        Iterator it;
        C115425bp c115425bp;
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A0P.get();
        C51611OwH c51611OwH = null;
        if (interfaceC165417nv != null) {
            VideoPlayerParams videoPlayerParamsBNR = interfaceC165417nv.BNR();
            PlayerOrigin playerOriginB6J = interfaceC165417nv.B6J();
            if (videoPlayerParamsBNR != null) {
                boolean z = true;
                if (!videoPlayerParamsBNR.A1i) {
                    z = false;
                    if (videoPlayerParamsBNR == null) {
                        c77173i9 = null;
                        str = null;
                    } else {
                        c77173i9 = videoPlayerParamsBNR.A0d;
                        str = videoPlayerParamsBNR.A0j;
                    }
                    C115415bo c115415boAx4 = interfaceC165417nv.Ax4();
                    if (c115415boAx4 != null && (c115425bp = c115415boAx4.gen) != null && c115425bp.enable_miniplayer_ad_id_tracking) {
                        String str2 = videoPlayerParamsBNR != null ? videoPlayerParamsBNR.A0u : null;
                        if (c77173i9 != null) {
                            if (c77173i9._children.size() != 0 && str != null) {
                                AbstractC38141kx abstractC38141kxA0E = c77173i9.A0E(0);
                                if (abstractC38141kxA0E.A0c()) {
                                    String strA0L = abstractC38141kxA0E.A0L();
                                    try {
                                        C47P c47p = new C47P();
                                        AbstractC38141kx abstractC38141kxA0F = c47p.A0F(strA0L);
                                        C24750yX.A0K(abstractC38141kxA0F, "null cannot be cast to non-null type com.fasterxml.jackson.databind.node.ObjectNode");
                                        C2L6 c2l6 = (C2L6) abstractC38141kxA0F;
                                        if (!c2l6.A0d("adid")) {
                                            c2l6.A0r("adid", str);
                                            String strA0T = c47p.A0T(c2l6);
                                            C2R9 c2r9A00 = strA0T == null ? C105504xM.A00 : C2R9.A00(strA0T);
                                            if (0 >= c77173i9._children.size()) {
                                                throw new IndexOutOfBoundsException(AbstractC10760Rg.A0C(0, c77173i9._children.size(), AbstractC76793hO.A00(302), ", array size "));
                                            }
                                            c77173i9._children.set(0, c2r9A00);
                                        }
                                    } catch (Exception e) {
                                        C18960nH.A0H("FbPlayerMetadataProvider", "Error parsing adId from tracking codes JSON", e);
                                        C48608NCa c48608NCa = (C48608NCa) AbstractC93744aC.A0a(131339);
                                        String message = e.getMessage();
                                        String strA0L2 = abstractC38141kxA0E.A0L();
                                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c48608NCa.A00), "live_shopping");
                                        if (c62112rgA0A.isSampled()) {
                                            c62112rgA0A.A7f("event", "featured_product_cue_parse_ad_id_failure");
                                            c62112rgA0A.A7f("surface", "full_screen_video");
                                            c62112rgA0A.A7f(AbstractC165597oP.A00(43), "product_feature_cue");
                                            c62112rgA0A.A6X(TraceFieldType.VideoId, str2 != null ? C18O.A0c(str2) : null);
                                            c62112rgA0A.A6Z("extra_data", AbstractC93754aD.A0y("reason", message, C18N.A17("trackingCodes", strA0L2)));
                                            c62112rgA0A.Beo();
                                        }
                                    }
                                }
                            }
                            int i = 0;
                            loop0: while (true) {
                                arrayList = new ArrayList();
                                it = c77173i9.iterator();
                                C24750yX.A0C(it);
                                while (it.hasNext()) {
                                }
                                break loop0;
                                break loop0;
                            }
                        }
                        arrayList = null;
                    } else if (c77173i9 == null) {
                        arrayList = null;
                    } else {
                        int i2 = 0;
                        loop0: while (true) {
                            try {
                                arrayList = new ArrayList();
                                it = c77173i9.iterator();
                                C24750yX.A0C(it);
                                while (it.hasNext()) {
                                    AbstractC38141kx abstractC38141kx = (AbstractC38141kx) it.next();
                                    String strA0L3 = abstractC38141kx.A0L();
                                    if (strA0L3.length() == 0) {
                                        strA0L3 = abstractC38141kx.toString();
                                    }
                                    arrayList.add(strA0L3);
                                }
                                break loop0;
                            } catch (ConcurrentModificationException e2) {
                                int i3 = i2 + 1;
                                if (i2 >= 10) {
                                    throw e2;
                                }
                                i2 = i3;
                            }
                        }
                    }
                    boolean z2 = videoPlayerParamsBNR != null ? videoPlayerParamsBNR.A1a : false;
                    C51611OwH c51611OwH2 = new C51611OwH();
                    c51611OwH2.A07("current_watching_module", "video");
                    c51611OwH2.A06("media_id", Long.valueOf(C7AL.A00(interfaceC165417nv.BNI(), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A08.A00.get())).Ac4(36323131131187152L))));
                    c51611OwH2.A01(z ? EnumC50964Ohk.PAID : EnumC50964Ohk.ORGANIC, "tracking_type");
                    c51611OwH2.A08("trackings", arrayList);
                    c51611OwH2.A07("player_origin", playerOriginB6J != null ? playerOriginB6J.A00 : null);
                    c51611OwH2.A07("player_suborigin", playerOriginB6J != null ? playerOriginB6J.A01 : null);
                    c51611OwH = c51611OwH2;
                    c51611OwH2.A07("pre_processing_media_id", interfaceC165417nv.BNI());
                    c51611OwH2.A07("player_version", this.A0O);
                    Set set = C115545c3.A1B;
                    Object obj = this.A00.get();
                    C24750yX.A0C(obj);
                    c51611OwH2.A07("sessionizer_nav_chain", AbstractC50963Ohj.A01((C55592e6) obj));
                    c51611OwH2.A07("player_format", C7AL.A01(interfaceC165417nv.B6N().value));
                    c51611OwH2.A03("is_live_streaming", Boolean.valueOf(z2));
                    c51611OwH2.A07("persistent_id", interfaceC165417nv.B32());
                    if (C24750yX.areEqual(playerOriginB6J, PlayerOrigin.A0J) || C24750yX.areEqual(playerOriginB6J, PlayerOrigin.A0a) || C24750yX.areEqual(playerOriginB6J, PlayerOrigin.A0Z) || C24750yX.areEqual(playerOriginB6J, PlayerOrigin.A0X) || C24750yX.areEqual(playerOriginB6J, PlayerOrigin.A0Y) || C24750yX.areEqual(playerOriginB6J, PlayerOrigin.A0R) || C24750yX.areEqual(playerOriginB6J, PlayerOrigin.A0V) || C24750yX.areEqual(playerOriginB6J, PlayerOrigin.A0T) || C24750yX.areEqual(playerOriginB6J, PlayerOrigin.A0S) || C24750yX.areEqual(playerOriginB6J, PlayerOrigin.A0W) || C24750yX.areEqual(playerOriginB6J, PlayerOrigin.A0U)) {
                        c51611OwH2.A07("encrypted_logging_policy", "encrypted_only");
                    }
                    int iA00 = A00(interfaceC165417nv.B5w(), interfaceC165417nv.B3f());
                    if (iA00 != Integer.MIN_VALUE) {
                        c51611OwH2.A05("video_play_reason", Integer.valueOf(iA00));
                    }
                    String str3 = (String) ((C132036Jg) this.A0I.A00.get()).A00.get();
                    if (str3 != null) {
                        c51611OwH2.A07("nav_chain", str3);
                        return c51611OwH2;
                    }
                }
            }
        }
        return c51611OwH;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c9  */
    @Override // p000X.InterfaceC55968RtR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6Jh BHn() {
        int i;
        String strA0J;
        EnumC131996Jc enumC131996JcBNi;
        String str;
        EnumC132026Jf enumC132026JfBKy;
        String strBIt;
        Boolean boolBZL;
        Boolean boolBZM;
        Integer numAyk;
        C127125yt c127125yt;
        String str2;
        C6I4 c6i4AeN;
        Boolean boolBbf;
        int iIntValue;
        EnumC64912wo enumC64912wo;
        C44877L9r c44877L9rB8z;
        String strBNJ;
        String strAkh;
        C115425bp c115425bp;
        TasosInterface tasosInterface;
        BWEManagerV2 bWEManager;
        FbFeedEstimateSnapshot fbFeedEstimateSnapshot;
        Long bandwidthEstimate;
        long j;
        Long lValueOf;
        String strA00;
        AbstractC38141kx abstractC38141kxA0F;
        C77173i9 c77173i9;
        VideoDataSource videoDataSource;
        Uri uri;
        String host;
        String str3;
        String str4;
        String str5;
        C6JJ c6jj;
        Object obj;
        String string;
        int iA00;
        Integer num;
        String str6;
        boolean z;
        EnumC51013OiX enumC51013OiXA00;
        SphericalVideoParams sphericalVideoParams;
        ImmutableMap immutableMap;
        Integer num2;
        Integer num3;
        PhL phL;
        Pis pis;
        String string2;
        VideoDataSource videoDataSource2;
        VideoDataSource videoDataSource3;
        VideoDataSource videoDataSource4;
        Integer num4;
        VideoDataSource videoDataSource5;
        Integer num5;
        VideoDataSource videoDataSource6;
        String str7;
        Resources resources;
        Configuration configuration;
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A0P.get();
        if (interfaceC165417nv == null) {
            return null;
        }
        C115415bo c115415boAx4 = interfaceC165417nv.Ax4();
        C6Jh c6Jh = new C6Jh();
        Context context = interfaceC165417nv.getContext();
        if (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            i = 0;
        } else {
            int i2 = configuration.orientation;
            i = 2;
            if (Integer.valueOf(i2) != null) {
                if (i2 != 1) {
                    i = 1;
                    if (i2 != 2) {
                    }
                }
            }
        }
        c6Jh.A05("device_orientation", Integer.valueOf(i));
        c6Jh.A07("player_version", this.A0O);
        VideoPlayerParams videoPlayerParamsBNR = interfaceC165417nv.BNR();
        if (videoPlayerParamsBNR != null) {
            boolean z2 = videoPlayerParamsBNR.A1a;
            c6Jh.A03("is_live_streaming", Boolean.valueOf(z2));
            if (z2) {
                num = C0RG.A0C;
            } else {
                VideoDataSource videoDataSource7 = videoPlayerParamsBNR.A0a;
                num = (videoDataSource7 == null || (str6 = videoDataSource7.A0B) == null || str6.length() == 0) ? C0RG.A0N : C0RG.A01;
            }
            c6Jh.A07("streaming_format", AbstractC132046Ji.A01(num));
            c6Jh.A03("is_spherical_fallback", Boolean.valueOf(videoPlayerParamsBNR.A1h));
            VideoPlayerParams videoPlayerParamsBNR2 = interfaceC165417nv.BNR();
            if (videoPlayerParamsBNR2 != null && (videoDataSource6 = videoPlayerParamsBNR2.A0a) != null && (str7 = videoDataSource6.A03) != null) {
                c6Jh.A07("progressive_encoding", str7);
            }
            VideoPlayerParams videoPlayerParamsBNR3 = interfaceC165417nv.BNR();
            if (videoPlayerParamsBNR3 != null && (videoDataSource5 = videoPlayerParamsBNR3.A0a) != null && (num5 = videoDataSource5.A01) != null) {
                c6Jh.A06("sd_uri_bitrate", Long.valueOf(num5.intValue()));
            }
            VideoPlayerParams videoPlayerParamsBNR4 = interfaceC165417nv.BNR();
            if (videoPlayerParamsBNR4 != null && (videoDataSource4 = videoPlayerParamsBNR4.A0a) != null && (num4 = videoDataSource4.A00) != null) {
                c6Jh.A06("hd_uri_bitrate", Long.valueOf(num4.intValue()));
            }
            VideoPlayerParams videoPlayerParamsBNR5 = interfaceC165417nv.BNR();
            if (videoPlayerParamsBNR5 == null || (videoDataSource3 = videoPlayerParamsBNR5.A0a) == null) {
                z = false;
                c6Jh.A03("is_hd_url_sent_from_product", Boolean.valueOf(z));
                VideoPlayerParams videoPlayerParamsBNR6 = interfaceC165417nv.BNR();
                c6Jh.A07("pq_selection", (videoPlayerParamsBNR6 != null || (videoDataSource2 = videoPlayerParamsBNR6.A0a) == null) ? null : videoDataSource2.A02);
                enumC51013OiXA00 = videoPlayerParamsBNR.A00();
                if (enumC51013OiXA00 != null && (string2 = enumC51013OiXA00.toString()) != null) {
                    c6Jh.A07("audio_ch_conf", string2);
                }
                sphericalVideoParams = videoPlayerParamsBNR.A0Z;
                if (sphericalVideoParams != null && (phL = sphericalVideoParams.A06) != null) {
                    C7AO c7ao = C7AO.$redex_init_class;
                    switch (phL.ordinal()) {
                        case 6:
                            pis = Pis.EQUIRECTANGULAR;
                            break;
                        case 7:
                            pis = Pis.CUBEMAP;
                            break;
                        case 8:
                            pis = Pis.ROTATED_CUBEMAP;
                            break;
                        case 9:
                            pis = Pis.BARREL;
                            break;
                        case 11:
                            pis = Pis.HALF_EQUIRECTANGULAR;
                            break;
                        case 12:
                            pis = Pis.FLAT;
                            break;
                    }
                    c6Jh.A01(pis, "video_projection");
                }
                immutableMap = videoPlayerParamsBNR.A0e;
                if (immutableMap != null) {
                    String str8 = (String) immutableMap.get("position_in_unit");
                    if (str8 != null) {
                        c6Jh.A06("position_in_unit", Long.valueOf(Long.parseLong(str8)));
                    }
                    String str9 = (String) immutableMap.get("upstream_player_source");
                    if (str9 != null) {
                        c6Jh.A07("upstream_player_source", str9);
                    }
                    String str10 = (String) immutableMap.get("notification_id");
                    if (str10 != null) {
                        c6Jh.A07("notification_id", str10);
                    }
                    String str11 = (String) immutableMap.get("notification_medium");
                    if (str11 != null) {
                        c6Jh.A07("notification_medium", str11);
                    }
                    String str12 = (String) immutableMap.get("permalink_share_id");
                    if (str12 != null) {
                        c6Jh.A07("permalink_share_id", str12);
                    }
                    String str13 = (String) immutableMap.get("unit_position");
                    if (str13 != null) {
                        c6Jh.A06("unit_position", Long.valueOf(Long.parseLong(str13)));
                    }
                    String str14 = (String) immutableMap.get("external_log_id");
                    String str15 = (String) immutableMap.get("external_log_type");
                    if (str15 != null && (C24750yX.areEqual(C7V5.A00(C0RG.A00), str15) || C24750yX.areEqual(C7V5.A00(C0RG.A0N), str15) || C24750yX.areEqual(C7V5.A00(C0RG.A0j), str15))) {
                        c6Jh.A07("external_log_type", str15);
                        if (str14 != null) {
                            c6Jh.A07("external_log_id", str14);
                            if (str14.length() == 0) {
                            }
                            if (str15 != null) {
                            }
                            if (str14 != null) {
                                c6Jh.A07("external_log_id", str14);
                                num3 = C0RG.A01;
                                if (num2 != num3) {
                                }
                                c6Jh.A07("external_log_type", C7V5.A00(num3));
                            }
                        }
                        this.A0C.A00.get();
                        str14 = null;
                        if (str15 != null) {
                        }
                        if (str14 != null) {
                        }
                    } else if (str14 != null) {
                        if (str14.length() == 0) {
                            this.A0C.A00.get();
                            str14 = null;
                        }
                        if (str15 != null) {
                            num2 = C0RG.A01;
                            if (!C24750yX.areEqual(C7V5.A00(num2), str15)) {
                                num2 = C0RG.A00;
                            }
                        } else {
                            this.A0C.A00.get();
                            num2 = null;
                        }
                        if (str14 != null && str14.length() != 0 && num2 != null) {
                            c6Jh.A07("external_log_id", str14);
                            num3 = C0RG.A01;
                            if (num2 != num3) {
                                num3 = C0RG.A0C;
                            }
                            c6Jh.A07("external_log_type", C7V5.A00(num3));
                        }
                    }
                }
            } else {
                Uri uri2 = videoDataSource3.A06;
                z = true;
                if (uri2 == null) {
                }
                c6Jh.A03("is_hd_url_sent_from_product", Boolean.valueOf(z));
                VideoPlayerParams videoPlayerParamsBNR62 = interfaceC165417nv.BNR();
                if (videoPlayerParamsBNR62 != null) {
                    c6Jh.A07("pq_selection", (videoPlayerParamsBNR62 != null || (videoDataSource2 = videoPlayerParamsBNR62.A0a) == null) ? null : videoDataSource2.A02);
                    enumC51013OiXA00 = videoPlayerParamsBNR.A00();
                    if (enumC51013OiXA00 != null) {
                        c6Jh.A07("audio_ch_conf", string2);
                    }
                    sphericalVideoParams = videoPlayerParamsBNR.A0Z;
                    if (sphericalVideoParams != null) {
                        C7AO c7ao2 = C7AO.$redex_init_class;
                        switch (phL.ordinal()) {
                        }
                        c6Jh.A01(pis, "video_projection");
                    }
                    immutableMap = videoPlayerParamsBNR.A0e;
                    if (immutableMap != null) {
                    }
                }
            }
        }
        c6Jh.A07("player_format", C7AL.A01(interfaceC165417nv.B6N().value));
        Set set = C115545c3.A1B;
        Object obj2 = this.A00.get();
        C24750yX.A0C(obj2);
        c6Jh.A07("attribution_id_v2_root", AbstractC50963Ohj.A01((C55592e6) obj2));
        String str16 = (String) ((C132036Jg) this.A0I.A00.get()).A00.get();
        if (str16 != null) {
            c6Jh.A07("attribution_id_v2", str16);
        }
        if (interfaceC165417nv.Ba2() && (iA00 = A00(interfaceC165417nv.B5w(), interfaceC165417nv.B3f())) != Integer.MIN_VALUE) {
            c6Jh.A05("video_play_reason", Integer.valueOf(iA00));
        }
        c6Jh.A04("playback_speed", Double.valueOf(interfaceC165417nv.B65()));
        String strBNI = interfaceC165417nv.BNI();
        if (strBNI != null) {
            if (videoPlayerParamsBNR != null && videoPlayerParamsBNR.A1c && (c6jj = this.A0M) != null) {
                String strA002 = c6jj.A00(strBNI);
                if (strA002 != null) {
                    c6Jh.A06("live_trace_stream_id", Long.valueOf(Long.parseLong(strA002)));
                }
                Map map = (Map) c6jj.A00.A03(strBNI);
                if (map != null && (obj = map.get(TraceFieldType.StreamType)) != null && (string = Integer.toString(AnonymousClass001.A01(obj))) != null) {
                    c6Jh.A06("live_trace_stream_type", Long.valueOf(Long.parseLong(string)));
                }
                String str17 = C116525do.A08.A02;
                if (str17 != null) {
                    c6Jh.A07("live_trace_source_id", str17);
                }
            }
            ImmutableMap immutableMapA00 = ((C188788v4) this.A0G.A00.get()).A00(strBNI);
            if (immutableMapA00 != null) {
                String str18 = (String) immutableMapA00.get("player_interface_type");
                if (str18 != null) {
                    c6Jh.A07("player_interface_type", str18);
                }
                String str19 = (String) immutableMapA00.get("instream_video_ad_break_index");
                if (str19 != null) {
                    c6Jh.A07("instream_video_ad_break_index", str19);
                }
            }
            C50962Ohi c50962Ohi = (C50962Ohi) this.A0F.A00.get();
            C6I4 c6i4AeN2 = interfaceC165417nv.AeN();
            Boolean boolValueOf = videoPlayerParamsBNR != null ? Boolean.valueOf(videoPlayerParamsBNR.A1i) : null;
            synchronized (c50962Ohi) {
                C119065j5 c119065j5 = (C119065j5) c50962Ohi.A00.A00.get();
                if (!c119065j5.A00) {
                    ((MobileConfigUnsafeContext) c119065j5.A02).AcD(C1DO.A09, 36314949216969925L);
                    c119065j5.A00 = true;
                }
                C50976Ohw c50976OhwA00 = C50962Ohi.A00(c50962Ohi);
                if (c50976OhwA00.A04.contains(strBNI)) {
                    if (!c50976OhwA00.A03.containsKey(strBNI)) {
                        c50976OhwA00.A01(strBNI);
                    }
                } else if (c6i4AeN2 != null && c6i4AeN2 == C6I4.A04) {
                    c50976OhwA00.A02(strBNI);
                } else if (!C24750yX.areEqual(boolValueOf, true)) {
                    C50976Ohw c50976OhwA002 = C50962Ohi.A00(c50962Ohi);
                    c50976OhwA002.A04.clear();
                    c50976OhwA002.A03.clear();
                    c50976OhwA002.A01 = null;
                    c50976OhwA002.A00 = null;
                }
                if (C50962Ohi.A01(c50962Ohi, strBNI)) {
                    int iA02 = c50962Ohi.A02(strBNI);
                    if (iA02 != -1) {
                        c6Jh.A06("video_chaining_depth_level", C18N.A0l(iA02));
                    }
                    String str20 = C50962Ohi.A00(c50962Ohi).A01;
                    if (str20 != null) {
                        c6Jh.A07("video_chaining_session_id", str20);
                    }
                    String str21 = C50962Ohi.A00(c50962Ohi).A00;
                    if (str21 != null) {
                        c6Jh.A07("video_chaining_parent_video_id", str21);
                    }
                }
            }
        }
        C0M4 c0m4 = this.A08.A00;
        if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac4(36322632912817373L)) {
            if (c115415boAx4 != null && c115415boAx4.mEnableBackgroundConnectionType) {
                String str22 = this.A0S;
                if (str22 != null) {
                    c6Jh.A07("connection", str22);
                    c6Jh.A07("connection_type", str22);
                }
                String str23 = this.A0R;
                if (str23 != null) {
                    c6Jh.A07("connection_subtype", str23);
                }
                str5 = (((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac4(36322632912751836L) && (strA0J = this.A0Q) != null) ? "connection_generation" : "connection_type";
            }
            C0M4 c0m42 = this.A04.A00;
            EnumC57652i8 enumC57652i8A06 = ((FbDataConnectionManager) c0m42.get()).A06();
            C24750yX.A0C(enumC57652i8A06);
            C7AO c7ao3 = C7AO.$redex_init_class;
            int iOrdinal = enumC57652i8A06.ordinal();
            c6Jh.A07("data_connection_quality", iOrdinal == 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? XplatRemoteAsset.UNKNOWN : "excellent" : "good" : "moderate" : "poor" : "degraded");
            enumC131996JcBNi = interfaceC165417nv.BNi();
            if (enumC131996JcBNi == null) {
                str = null;
            } else {
                int iOrdinal2 = enumC131996JcBNi.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                    str = "dash";
                } else if (iOrdinal2 == 2) {
                    str = "progressive";
                }
            }
            c6Jh.A07("video_format", str);
            c6Jh.A04("video_bandwidth", Double.valueOf(((C111265Jo) this.A0H.A00.get()).A0E.A00.A01()));
            c6Jh.A04("fb_bandwidth", Double.valueOf(((FbDataConnectionManager) c0m42.get()).A02() * 1000.0d));
            enumC132026JfBKy = interfaceC165417nv.BKy();
            strBIt = interfaceC165417nv.BIt();
            boolBZL = interfaceC165417nv.BZL();
            boolBZM = interfaceC165417nv.BZM();
            numAyk = interfaceC165417nv.Ayk();
            C7D3 c7d3 = new C7D3();
            if (enumC132026JfBKy != null) {
                int iOrdinal3 = enumC132026JfBKy.ordinal();
                if (iOrdinal3 != 1) {
                    str4 = iOrdinal3 == 0 ? "open" : "advanced_crypto_transport";
                }
                c7d3.A07(TraceFieldType.TransportType, str4);
            }
            if (strBIt != null) {
                c7d3.A07("thread_id", strBIt);
            }
            if (boolBZL != null) {
                c7d3.A03("is_msg_self_sent", boolBZL);
            }
            if (boolBZM != null) {
                c7d3.A03("is_msg_sent_by_device", boolBZM);
            }
            if (numAyk != null) {
                c7d3.A06(AbstractC165597oP.A00(206), C18O.A0b(numAyk));
            }
            c6Jh.A02(c7d3, "msgr_tag_metadata");
            C0M4 c0m43 = this.A0D.A00;
            c127125yt = (C127125yt) ((C60252oL) c0m43.get()).mAppNetSessionIdInfo.get();
            if (c127125yt != null) {
                c6Jh.A07("app_net_session_id", c127125yt.A00());
            }
            str2 = (String) ((C60252oL) c0m43.get()).mServerHostEnc.get();
            if (str2 != null) {
                c6Jh.A07(TraceFieldType.ServerHostEnc, str2);
            }
            if (videoPlayerParamsBNR != null && (videoDataSource = videoPlayerParamsBNR.A0a) != null && (uri = videoDataSource.A07) != null && (host = uri.getHost()) != null && (str3 = (String) ((C60252oL) c0m43.get()).A09.get(host)) != null) {
                c6Jh.A07("server_ip_address", str3);
            }
            c6Jh.A07("device_type", (!((Boolean) this.A07.A00.get()).booleanValue() ? EnumC51011OiV.A03 : EnumC51011OiV.A02).value);
            int iBG5 = interfaceC165417nv.BG5();
            c6Jh.A07("stream_latency_toggle", iBG5 == 1 ? iBG5 != 2 ? "UNSELECTED" : "NORMAL" : "LOW");
            c6i4AeN = interfaceC165417nv.AeN();
            if (c6i4AeN != null) {
                c6Jh.A07("channel_eligibility", c6i4AeN.value);
            }
            String lowerCase = String.valueOf(((C36481HUy) this.A0E.A00.get()).A00()).toLowerCase(Locale.ROOT);
            C24750yX.A0C(lowerCase);
            c6Jh.A07("autoplay_setting", lowerCase);
            boolBbf = interfaceC165417nv.Bbf();
            if (boolBbf != null) {
                c6Jh.A03("is_surface_view", boolBbf);
            }
            c6Jh.A03("latency_sensitive_broadcast", Boolean.valueOf(interfaceC165417nv.AuT()));
            Integer numA00 = ((C44876L9q) this.A06.A00.get()).A00();
            C24750yX.A0C(numA00);
            iIntValue = numA00.intValue();
            if (iIntValue == 2) {
                if (iIntValue == 1) {
                    enumC64912wo = EnumC64912wo.DISCONNECTED;
                }
                if (c115415boAx4 != null) {
                    if (c115415boAx4.mEnableIsRenderedAsDelayedSkipAdMetadata && videoPlayerParamsBNR != null && (c77173i9 = videoPlayerParamsBNR.A0d) != null && c77173i9._children.size() != 0 && c77173i9.A0E(0) != null) {
                        C47646Mlp c47646Mlp = (C47646Mlp) this.A05.A00.get();
                        String strA0L = c77173i9.A0E(0).A0L();
                        C24750yX.A0C(strA0L);
                        if (c47646Mlp.A00.containsKey(Integer.valueOf(strA0L.hashCode()))) {
                            c6Jh.A03("is_rendered_as_delayed_skip_ad", true);
                        }
                    }
                    if (c115415boAx4.mEnableAdImpressionClientTsMetadata && videoPlayerParamsBNR != null && videoPlayerParamsBNR.A1i) {
                        C77173i9 c77173i92 = videoPlayerParamsBNR.A0d;
                        synchronized (this) {
                            if (c77173i92 != null) {
                                try {
                                    C0M4 c0m44 = this.A0B.A00;
                                    abstractC38141kxA0F = ((C47P) c0m44.get()).A0F(((C47P) c0m44.get()).A0T(c77173i92));
                                } catch (IOException e) {
                                    C18960nH.A0H("FbPlayerMetadataProvider", "fail to copy jsonNode, exception:%s", e);
                                }
                            } else {
                                abstractC38141kxA0F = null;
                            }
                        }
                        if (abstractC38141kxA0F != null) {
                            C48246Mxr c48246Mxr = (C48246Mxr) this.A01.A00.get();
                            String string3 = abstractC38141kxA0F.toString();
                            C24750yX.A0C(string3);
                            if (c48246Mxr.A00(string3) != null) {
                                c6Jh.A06("ad_impression_client_ts", Long.valueOf(r0.intValue()));
                                c6Jh.A06("action_client_ts", Long.valueOf(((InterfaceC17960lN) this.A03.A00.get()).now() / 1000));
                            }
                        }
                    }
                }
                c44877L9rB8z = interfaceC165417nv.B8z();
                if (c44877L9rB8z != null && (strA00 = c44877L9rB8z.A00()) != null) {
                    c6Jh.A07("downstream_share_navigation_events_count_string", strA00);
                }
                if (c115415boAx4 != null) {
                    if (c115415boAx4.mEnableAppHealthMetadata) {
                        c6Jh.A06("battery_level", Long.valueOf((long) (((C99234kL) this.A02.A00.get()).A01() * 100.0f)));
                        c6Jh.A07("thermal_state", String.valueOf(AbstractC116675e3.A0I.get()));
                        c6Jh.A04("memory_usage_percentage", Double.valueOf(AbstractC116675e3.A00()));
                    }
                    if (c115415boAx4.mEnableClientPositionGlobalMetaData && videoPlayerParamsBNR != null && (lValueOf = Long.valueOf(videoPlayerParamsBNR.A0N)) != null && j >= 0) {
                        c6Jh.A06("client_position_global", lValueOf);
                    }
                }
                strBNJ = interfaceC165417nv.BNJ();
                if (strBNJ != null) {
                    c6Jh.A07("video_infra_product_key", strBNJ);
                }
                if (c115415boAx4 != null && (c115425bp = c115415boAx4.gen) != null && c115425bp.enable_tasos_video_bwe_metadata && (tasosInterface = TasosInterface.Companion._instance) != null && (bWEManager = tasosInterface.getBWEManager()) != null && (fbFeedEstimateSnapshot = bWEManager.getFbFeedEstimateSnapshot()) != null && (bandwidthEstimate = fbFeedEstimateSnapshot.getBandwidthEstimate()) != null) {
                    c6Jh.A06("tasos_video_transport_bwe_bits_per_sec", bandwidthEstimate);
                }
                if (videoPlayerParamsBNR != null) {
                    Float f = videoPlayerParamsBNR.A0h;
                    Float f2 = videoPlayerParamsBNR.A0g;
                    if (f != null && f2 != null) {
                        c6Jh.A04("viewport_width", Double.valueOf(f.floatValue()));
                        c6Jh.A04("viewport_height", Double.valueOf(f2.floatValue()));
                    }
                }
                strAkh = interfaceC165417nv.Akh();
                if (strAkh != null) {
                    c6Jh.A07("dropped_frame_bucketized", strAkh);
                }
                return c6Jh;
            }
            enumC64912wo = EnumC64912wo.CONNECTED;
            c6Jh.A01(enumC64912wo, "headset_state");
            if (c115415boAx4 != null) {
            }
            c44877L9rB8z = interfaceC165417nv.B8z();
            if (c44877L9rB8z != null) {
                c6Jh.A07("downstream_share_navigation_events_count_string", strA00);
            }
            if (c115415boAx4 != null) {
            }
            strBNJ = interfaceC165417nv.BNJ();
            if (strBNJ != null) {
            }
            if (c115415boAx4 != null) {
                c6Jh.A06("tasos_video_transport_bwe_bits_per_sec", bandwidthEstimate);
            }
            if (videoPlayerParamsBNR != null) {
            }
            strAkh = interfaceC165417nv.Akh();
            if (strAkh != null) {
            }
            return c6Jh;
        }
        strA0J = ((FbNetworkManager) this.A0A.A00.get()).A0J();
        c6Jh.A07("connection", strA0J);
        c6Jh.A07(str5, strA0J);
        C0M4 c0m422 = this.A04.A00;
        EnumC57652i8 enumC57652i8A062 = ((FbDataConnectionManager) c0m422.get()).A06();
        C24750yX.A0C(enumC57652i8A062);
        C7AO c7ao32 = C7AO.$redex_init_class;
        int iOrdinal4 = enumC57652i8A062.ordinal();
        c6Jh.A07("data_connection_quality", iOrdinal4 == 0 ? iOrdinal4 != 1 ? iOrdinal4 != 2 ? iOrdinal4 != 3 ? iOrdinal4 != 4 ? XplatRemoteAsset.UNKNOWN : "excellent" : "good" : "moderate" : "poor" : "degraded");
        enumC131996JcBNi = interfaceC165417nv.BNi();
        if (enumC131996JcBNi == null) {
        }
        c6Jh.A07("video_format", str);
        c6Jh.A04("video_bandwidth", Double.valueOf(((C111265Jo) this.A0H.A00.get()).A0E.A00.A01()));
        c6Jh.A04("fb_bandwidth", Double.valueOf(((FbDataConnectionManager) c0m422.get()).A02() * 1000.0d));
        enumC132026JfBKy = interfaceC165417nv.BKy();
        strBIt = interfaceC165417nv.BIt();
        boolBZL = interfaceC165417nv.BZL();
        boolBZM = interfaceC165417nv.BZM();
        numAyk = interfaceC165417nv.Ayk();
        C7D3 c7d32 = new C7D3();
        if (enumC132026JfBKy != null) {
        }
        if (strBIt != null) {
        }
        if (boolBZL != null) {
        }
        if (boolBZM != null) {
        }
        if (numAyk != null) {
        }
        c6Jh.A02(c7d32, "msgr_tag_metadata");
        C0M4 c0m432 = this.A0D.A00;
        c127125yt = (C127125yt) ((C60252oL) c0m432.get()).mAppNetSessionIdInfo.get();
        if (c127125yt != null) {
        }
        str2 = (String) ((C60252oL) c0m432.get()).mServerHostEnc.get();
        if (str2 != null) {
        }
        if (videoPlayerParamsBNR != null) {
            c6Jh.A07("server_ip_address", str3);
        }
        c6Jh.A07("device_type", (!((Boolean) this.A07.A00.get()).booleanValue() ? EnumC51011OiV.A03 : EnumC51011OiV.A02).value);
        int iBG52 = interfaceC165417nv.BG5();
        c6Jh.A07("stream_latency_toggle", iBG52 == 1 ? iBG52 != 2 ? "UNSELECTED" : "NORMAL" : "LOW");
        c6i4AeN = interfaceC165417nv.AeN();
        if (c6i4AeN != null) {
        }
        String lowerCase2 = String.valueOf(((C36481HUy) this.A0E.A00.get()).A00()).toLowerCase(Locale.ROOT);
        C24750yX.A0C(lowerCase2);
        c6Jh.A07("autoplay_setting", lowerCase2);
        boolBbf = interfaceC165417nv.Bbf();
        if (boolBbf != null) {
        }
        c6Jh.A03("latency_sensitive_broadcast", Boolean.valueOf(interfaceC165417nv.AuT()));
        Integer numA002 = ((C44876L9q) this.A06.A00.get()).A00();
        C24750yX.A0C(numA002);
        iIntValue = numA002.intValue();
        if (iIntValue == 2) {
        }
        c6Jh.A01(enumC64912wo, "headset_state");
        if (c115415boAx4 != null) {
        }
        c44877L9rB8z = interfaceC165417nv.B8z();
        if (c44877L9rB8z != null) {
        }
        if (c115415boAx4 != null) {
        }
        strBNJ = interfaceC165417nv.BNJ();
        if (strBNJ != null) {
        }
        if (c115415boAx4 != null) {
        }
        if (videoPlayerParamsBNR != null) {
        }
        strAkh = interfaceC165417nv.Akh();
        if (strAkh != null) {
        }
        return c6Jh;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    @Override // p000X.InterfaceC55968RtR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String BNV(String str) {
        Boolean boolBNW;
        Uri uriA04;
        Integer num;
        String host;
        VideoDataSource videoDataSource;
        InterfaceC165417nv interfaceC165417nv = (InterfaceC165417nv) this.A0P.get();
        if (interfaceC165417nv != null && (boolBNW = interfaceC165417nv.BNW()) != null) {
            boolean zBooleanValue = boolBNW.booleanValue();
            Boolean boolBNX = interfaceC165417nv.BNX();
            if (boolBNX != null) {
                boolean zBooleanValue2 = boolBNX.booleanValue();
                VideoPlayerParams videoPlayerParamsBNR = interfaceC165417nv.BNR();
                if (!zBooleanValue && !zBooleanValue2) {
                    uriA04 = null;
                    host = null;
                } else if (videoPlayerParamsBNR != null) {
                    try {
                        if (videoPlayerParamsBNR.A1a) {
                            num = C0RG.A0C;
                        } else {
                            String str2 = (videoPlayerParamsBNR == null || (videoDataSource = videoPlayerParamsBNR.A0a) == null) ? null : videoDataSource.A0B;
                            num = (str2 == null || str2.length() == 0) ? C0RG.A0N : C0RG.A01;
                        }
                        if (num == C0RG.A01) {
                            uriA04 = C0C4.A04(str);
                        } else {
                            VideoDataSource videoDataSource2 = videoPlayerParamsBNR != null ? videoPlayerParamsBNR.A0a : null;
                            uriA04 = videoDataSource2 != null ? videoDataSource2.A07 : null;
                        }
                    } catch (Exception unused) {
                        uriA04 = null;
                    }
                    if (uriA04 != null) {
                        try {
                            host = uriA04.getHost();
                        } catch (Exception unused2) {
                        }
                    } else {
                        host = null;
                    }
                }
                if (!zBooleanValue2) {
                    return host;
                }
                if (uriA04 != null) {
                    return uriA04.toString();
                }
            }
        }
        return null;
    }
}
