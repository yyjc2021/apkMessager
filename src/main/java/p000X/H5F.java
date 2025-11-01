package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H5F implements InterfaceC36431HSl, Serializable, Cloneable {
    public H3L attributionInfo;
    public C35800H2q audioMetadata;
    public String blobGraphQL;
    public EnumC32570FPu clientAttachmentType;
    public Map data;
    public String encryptionKey;
    public Long fbid;
    public Long fileSize;
    public String filename;
    public C35823H3n genericDataMap;
    public Map genericMetadata;
    public String hash;
    public String haystackHandle;

    /* renamed from: id */
    public String f2011id;
    public H3X imageMetadata;
    public String mercuryJSON;
    public String mimeType;
    public Long nodeMediaFbid;
    public Set otherUserFbIds;
    public H3U ravenMetadata;
    public H2B ravenPollInfo;
    public Integer titanType;
    public Boolean useRefCounting;
    public H36 videoMetadata;
    public String xmaGraphQL;
    public static final C58942lE A0D = ECF.A0z("id", (byte) 11, 1);
    public static final C58942lE A0G = ECF.A0z("mimeType", (byte) 11, 2);
    public static final C58942lE A07 = ECK.A0w("filename", (byte) 11);
    public static final C58942lE A06 = ECF.A0z("fbid", (byte) 10, 4);
    public static final C58942lE A08 = ECH.A0Y("fileSize", (byte) 10);
    public static final C58942lE A00 = ECF.A0z("attributionInfo", (byte) 12, 6);
    public static final C58942lE A0O = ECH.A0a("xmaGraphQL", (byte) 11);
    public static final C58942lE A02 = ECF.A0z("blobGraphQL", (byte) 11, 8);
    public static final C58942lE A0E = ECF.A0z("imageMetadata", (byte) 12, 10);
    public static final C58942lE A0N = ECF.A0z("videoMetadata", (byte) 12, 11);
    public static final C58942lE A01 = new C58942lE("audioMetadata", (byte) 12, 12);
    public static final C58942lE A04 = new C58942lE("data", DalvikInternals.IOPRIO_CLASS_SHIFT, 13);
    public static final C58942lE A0H = ECF.A0z("nodeMediaFbid", (byte) 10, 14);
    public static final C58942lE A0J = ECF.A0z("ravenMetadata", (byte) 12, 15);
    public static final C58942lE A03 = ECK.A0z("clientAttachmentType", (byte) 8);
    public static final C58942lE A0K = ECK.A10("ravenPollInfo", (byte) 12);
    public static final C58942lE A09 = ECF.A0z("genericDataMap", (byte) 12, 18);
    public static final C58942lE A0C = ECF.A0z("haystackHandle", (byte) 11, 1000);
    public static final C58942lE A0A = ECF.A0z("genericMetadata", DalvikInternals.IOPRIO_CLASS_SHIFT, 1001);
    public static final C58942lE A0B = ECF.A0z("hash", (byte) 11, 1002);
    public static final C58942lE A05 = ECF.A0z("encryptionKey", (byte) 11, 1003);
    public static final C58942lE A0L = ECF.A0z("titanType", (byte) 8, 1004);
    public static final C58942lE A0I = ECF.A0z("otherUserFbIds", (byte) 14, 1005);
    public static final C58942lE A0F = ECF.A0z("mercuryJSON", (byte) 11, 1006);
    public static final C58942lE A0M = ECF.A0z("useRefCounting", (byte) 2, 1007);

    /* JADX WARN: Code restructure failed: missing block: B:1064:0x03b1, code lost:
    
        p000X.AbstractC30253EFc.A0D();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H5F A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        Boolean boolA09 = null;
        String strA0l = null;
        String strA0l2 = null;
        String strA0l3 = null;
        Long lA0C = null;
        Long lA0C2 = null;
        H3L h3l = null;
        String strA0l4 = null;
        String strA0l5 = null;
        H3X h3x = null;
        H36 h36 = null;
        C35800H2q c35800H2q = null;
        HashMap map = null;
        Long lA0C3 = null;
        H3U h3u = null;
        EnumC32570FPu enumC32570FPu = null;
        H2B h2b = null;
        C35823H3n c35823H3nA00 = null;
        String strA0l6 = null;
        HashMap map2 = null;
        String strA0l7 = null;
        String strA0l8 = null;
        Integer numA0B = null;
        HashSet hashSet = null;
        String strA0l9 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                H5F h5f = new H5F();
                h5f.f2011id = strA0l;
                h5f.mimeType = strA0l2;
                h5f.filename = strA0l3;
                h5f.fbid = lA0C;
                h5f.fileSize = lA0C2;
                h5f.attributionInfo = h3l;
                h5f.xmaGraphQL = strA0l4;
                h5f.blobGraphQL = strA0l5;
                h5f.imageMetadata = h3x;
                h5f.videoMetadata = h36;
                h5f.audioMetadata = c35800H2q;
                h5f.data = map;
                h5f.nodeMediaFbid = lA0C3;
                h5f.ravenMetadata = h3u;
                h5f.clientAttachmentType = enumC32570FPu;
                h5f.ravenPollInfo = h2b;
                h5f.genericDataMap = c35823H3nA00;
                h5f.haystackHandle = strA0l6;
                h5f.genericMetadata = map2;
                h5f.hash = strA0l7;
                h5f.encryptionKey = strA0l8;
                h5f.titanType = numA0B;
                h5f.otherUserFbIds = hashSet;
                h5f.mercuryJSON = strA0l9;
                h5f.useRefCounting = boolA09;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return h5f;
            }
            short s = c58942lEA0h.A03;
            switch (s) {
                case 1:
                    if (b == 11) {
                        strA0l = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 2:
                    if (b == 11) {
                        strA0l2 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 3:
                    if (b == 11) {
                        strA0l3 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 4:
                    if (b == 10) {
                        lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 5:
                    if (b == 10) {
                        lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 6:
                    if (b == 12) {
                        abstractC30253EFc.A0o();
                        Long lA0C4 = null;
                        Long lA0C5 = null;
                        String strA0l10 = null;
                        String strA0l11 = null;
                        String strA0l12 = null;
                        String strA0l13 = null;
                        Long lA0C6 = null;
                        HashMap mapA1H = null;
                        C35788H2e c35788H2e = null;
                        EnumC32556FPg enumC32556FPg = null;
                        String strA0l14 = null;
                        while (true) {
                            C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                            byte b2 = c58942lEA0h2.A00;
                            if (b2 == 0) {
                                abstractC30253EFc.A0p();
                                h3l = new H3L();
                                h3l.attributionAppId = lA0C5;
                                h3l.attributionMetadata = strA0l10;
                                h3l.attributionAppName = strA0l11;
                                h3l.attributionAppIconURI = strA0l12;
                                h3l.androidPackageName = strA0l13;
                                h3l.iOSStoreId = lA0C6;
                                h3l.otherUserAppScopedFbIds = mapA1H;
                                h3l.visibility = c35788H2e;
                                h3l.replyActionType = enumC32556FPg;
                                h3l.customReplyAction = strA0l14;
                                h3l.attributionType = lA0C4;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (lA0C5 == null) {
                                    throw FEj.A01(h3l, "Required field 'attributionAppId' was not present! Struct: ");
                                }
                            } else {
                                switch (c58942lEA0h2.A03) {
                                    case 1:
                                        if (b2 == 10) {
                                            lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    case 2:
                                        if (b2 == 11) {
                                            strA0l10 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    case 3:
                                        if (b2 == 11) {
                                            strA0l11 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    case 4:
                                        if (b2 == 11) {
                                            strA0l12 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    case 5:
                                        if (b2 == 11) {
                                            strA0l13 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    case 6:
                                        if (b2 == 10) {
                                            lA0C6 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    case 7:
                                        if (b2 == 13) {
                                            int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                                            mapA1H = ECK.A1H(iA06 * 2);
                                            if (iA06 < 0) {
                                                break;
                                            } else {
                                                for (int i = 0; i < iA06; i++) {
                                                    mapA1H.put(AbstractC30253EFc.A0C(abstractC30253EFc), AbstractC30253EFc.A0C(abstractC30253EFc));
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    case 8:
                                        if (b2 == 12) {
                                            abstractC30253EFc.A0o();
                                            Boolean boolA092 = null;
                                            Boolean boolA093 = null;
                                            Boolean boolA094 = null;
                                            Boolean boolA095 = null;
                                            Boolean boolA096 = null;
                                            while (true) {
                                                C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                                                byte b3 = c58942lEA0h3.A00;
                                                if (b3 == 0) {
                                                    abstractC30253EFc.A0p();
                                                    c35788H2e = new C35788H2e();
                                                    c35788H2e.hideAttribution = boolA093;
                                                    c35788H2e.hideInstallButton = boolA094;
                                                    c35788H2e.hideReplyButton = boolA095;
                                                    c35788H2e.disableBroadcasting = boolA096;
                                                    c35788H2e.hideAppIcon = boolA092;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                } else {
                                                    short s2 = c58942lEA0h3.A03;
                                                    if (s2 != 1) {
                                                        if (s2 != 2) {
                                                            if (s2 != 3) {
                                                                if (s2 != 4) {
                                                                    if (s2 == 5 && b3 == 2) {
                                                                        boolA092 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b3);
                                                                    }
                                                                } else if (b3 == 2) {
                                                                    boolA096 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b3);
                                                                }
                                                            } else if (b3 == 2) {
                                                                boolA095 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b3);
                                                            }
                                                        } else if (b3 == 2) {
                                                            boolA094 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b3);
                                                        }
                                                    } else if (b3 == 2) {
                                                        boolA093 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b3);
                                                    }
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                        break;
                                    case 9:
                                        if (b2 == 8) {
                                            int iA0f = abstractC30253EFc.A0f();
                                            enumC32556FPg = iA0f != 1 ? iA0f != 2 ? iA0f != 3 ? iA0f != 4 ? null : EnumC32556FPg.CUSTOM : EnumC32556FPg.PLAY : EnumC32556FPg.OPEN : EnumC32556FPg.DEFAULT_REPLY;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    case 10:
                                        if (b2 == 11) {
                                            strA0l14 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    case 11:
                                        if (b2 == 10) {
                                            lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    default:
                                        TIF.A00(abstractC30253EFc, b2);
                                }
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                    break;
                case 7:
                    if (b == 11) {
                        strA0l4 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 8:
                    if (b == 11) {
                        strA0l5 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                default:
                    switch (s) {
                        case 10:
                            if (b == 12) {
                                abstractC30253EFc.A0o();
                                String strA0l15 = null;
                                Integer numA0B2 = null;
                                Integer numA0B3 = null;
                                HashMap mapA1H2 = null;
                                FPV fpv = null;
                                String strA0l16 = null;
                                String strA0l17 = null;
                                HashMap mapA1H3 = null;
                                String strA0l18 = null;
                                String strA0l19 = null;
                                Boolean boolA097 = null;
                                byte[] bArrA17 = null;
                                while (true) {
                                    C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                                    byte b4 = c58942lEA0h4.A00;
                                    if (b4 == 0) {
                                        abstractC30253EFc.A0p();
                                        h3x = new H3X();
                                        h3x.width = numA0B2;
                                        h3x.height = numA0B3;
                                        h3x.imageURIMap = mapA1H2;
                                        h3x.imageSource = fpv;
                                        h3x.rawImageURI = strA0l16;
                                        h3x.rawImageURIFormat = strA0l17;
                                        h3x.animatedImageURIMap = mapA1H3;
                                        h3x.imageURIMapFormat = strA0l18;
                                        h3x.animatedImageURIMapFormat = strA0l19;
                                        h3x.renderAsSticker = boolA097;
                                        h3x.miniPreview = bArrA17;
                                        h3x.blurredImageURI = strA0l15;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    } else {
                                        switch (c58942lEA0h4.A03) {
                                            case 1:
                                                if (b4 == 8) {
                                                    numA0B2 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                }
                                            case 2:
                                                if (b4 == 8) {
                                                    numA0B3 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                }
                                            case 3:
                                                if (b4 == 13) {
                                                    int iA062 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                    mapA1H2 = ECK.A1H(iA062 * 2);
                                                    if (iA062 < 0) {
                                                        break;
                                                    } else {
                                                        for (int i2 = 0; i2 < iA062; i2++) {
                                                            AbstractC30253EFc.A0N(abstractC30253EFc, mapA1H2);
                                                        }
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                }
                                            case 4:
                                                if (b4 == 8) {
                                                    int iA0f2 = abstractC30253EFc.A0f();
                                                    fpv = iA0f2 != 1 ? iA0f2 != 2 ? iA0f2 != 3 ? null : FPV.QUICKCAM_BACK : FPV.QUICKCAM_FRONT : FPV.FILE;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                }
                                            case 5:
                                                if (b4 == 11) {
                                                    strA0l16 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                }
                                            case 6:
                                                if (b4 == 11) {
                                                    strA0l17 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                }
                                            case 7:
                                                if (b4 == 13) {
                                                    int iA063 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                    mapA1H3 = ECK.A1H(iA063 * 2);
                                                    if (iA063 < 0) {
                                                        break;
                                                    } else {
                                                        for (int i3 = 0; i3 < iA063; i3++) {
                                                            AbstractC30253EFc.A0N(abstractC30253EFc, mapA1H3);
                                                        }
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                }
                                            case 8:
                                                if (b4 == 11) {
                                                    strA0l18 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                }
                                            case 9:
                                                if (b4 == 11) {
                                                    strA0l19 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                }
                                            case 10:
                                                if (b4 == 2) {
                                                    boolA097 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                }
                                            case 11:
                                                if (b4 == 11) {
                                                    bArrA17 = abstractC30253EFc.A17();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                }
                                            case 12:
                                                if (b4 == 11) {
                                                    strA0l15 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                }
                                            default:
                                                TIF.A00(abstractC30253EFc, b4);
                                        }
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        case 11:
                            if (b == 12) {
                                abstractC30253EFc.A0o();
                                Integer numA0B4 = null;
                                Integer numA0B5 = null;
                                Integer numA0B6 = null;
                                Integer numA0B7 = null;
                                String strA0l20 = null;
                                String strA0l21 = null;
                                EnumC32571FPv enumC32571FPvA00 = null;
                                Integer numA0B8 = null;
                                while (true) {
                                    C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                                    byte b5 = c58942lEA0h5.A00;
                                    if (b5 != 0) {
                                        switch (c58942lEA0h5.A03) {
                                            case 1:
                                                if (b5 == 8) {
                                                    numA0B5 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 2:
                                                if (b5 == 8) {
                                                    numA0B6 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 3:
                                                if (b5 == 8) {
                                                    numA0B7 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 4:
                                                if (b5 == 11) {
                                                    strA0l20 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 5:
                                                if (b5 == 11) {
                                                    strA0l21 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 6:
                                                if (b5 == 8) {
                                                    enumC32571FPvA00 = EnumC32571FPv.A00(abstractC30253EFc.A0f());
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 7:
                                                if (b5 == 8) {
                                                    numA0B8 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 8:
                                                if (b5 == 8) {
                                                    numA0B4 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            default:
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                        }
                                    } else {
                                        abstractC30253EFc.A0p();
                                        h36 = new H36();
                                        h36.width = numA0B5;
                                        h36.height = numA0B6;
                                        h36.durationMs = numA0B7;
                                        h36.thumbnailUri = strA0l20;
                                        h36.videoUri = strA0l21;
                                        h36.source = enumC32571FPvA00;
                                        h36.rotation = numA0B8;
                                        h36.loopCount = numA0B4;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        case 12:
                            if (b == 12) {
                                abstractC30253EFc.A0o();
                                H5G h5gA00 = null;
                                Boolean boolA098 = null;
                                String strA0l22 = null;
                                String strA0l23 = null;
                                Integer numA0B9 = null;
                                Integer numA0B10 = null;
                                ArrayList arrayListA1F = null;
                                while (true) {
                                    C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
                                    byte b6 = c58942lEA0h6.A00;
                                    if (b6 == 0) {
                                        abstractC30253EFc.A0p();
                                        c35800H2q = new C35800H2q();
                                        c35800H2q.isVoicemail = boolA098;
                                        c35800H2q.callId = strA0l22;
                                        c35800H2q.url = strA0l23;
                                        c35800H2q.durationMs = numA0B9;
                                        c35800H2q.samplingFrequencyHz = numA0B10;
                                        c35800H2q.waveformData = arrayListA1F;
                                        c35800H2q.messageVoiceTranscription = h5gA00;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    } else {
                                        switch (c58942lEA0h6.A03) {
                                            case 1:
                                                if (b6 == 2) {
                                                    boolA098 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b6);
                                                }
                                            case 2:
                                                if (b6 == 11) {
                                                    strA0l22 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b6);
                                                }
                                            case 3:
                                                if (b6 == 11) {
                                                    strA0l23 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b6);
                                                }
                                            case 4:
                                                if (b6 == 8) {
                                                    numA0B9 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b6);
                                                }
                                            case 5:
                                                if (b6 == 8) {
                                                    numA0B10 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b6);
                                                }
                                            case 6:
                                                if (b6 == 15) {
                                                    int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                    arrayListA1F = ECK.A1F(iA07);
                                                    if (iA07 < 0) {
                                                        break;
                                                    } else {
                                                        for (int i4 = 0; i4 < iA07; i4++) {
                                                            arrayListA1F.add(AbstractC30253EFc.A0A(abstractC30253EFc));
                                                        }
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b6);
                                                }
                                            case 7:
                                                if (b6 == 12) {
                                                    h5gA00 = H5G.A00(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b6);
                                                }
                                            default:
                                                TIF.A00(abstractC30253EFc, b6);
                                        }
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        case 13:
                            if (b == 13) {
                                int i5 = abstractC30253EFc.A0j().A02;
                                map = new HashMap(ECJ.A00(i5 * 2));
                                if (i5 < 0) {
                                    break;
                                } else {
                                    for (int i6 = 0; i6 < i5; i6++) {
                                        AbstractC30253EFc.A0M(abstractC30253EFc, map);
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        case 14:
                            if (b == 10) {
                                lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        case 15:
                            if (b == 12) {
                                abstractC30253EFc.A0o();
                                String strA0l24 = null;
                                Integer numA0B11 = null;
                                Integer numA0B12 = null;
                                EnumC32551FPb enumC32551FPb = null;
                                HashMap mapA1H4 = null;
                                FPV fpv2 = null;
                                String strA0l25 = null;
                                Integer numA0B13 = null;
                                String strA0l26 = null;
                                String strA0l27 = null;
                                EnumC32571FPv enumC32571FPvA002 = null;
                                while (true) {
                                    C58942lE c58942lEA0h7 = abstractC30253EFc.A0h();
                                    byte b7 = c58942lEA0h7.A00;
                                    if (b7 == 0) {
                                        abstractC30253EFc.A0p();
                                        h3u = new H3U();
                                        h3u.width = numA0B11;
                                        h3u.height = numA0B12;
                                        h3u.viewMode = enumC32551FPb;
                                        h3u.imageURIMap = mapA1H4;
                                        h3u.imageSource = fpv2;
                                        h3u.imageURIMapFormat = strA0l25;
                                        h3u.durationMs = numA0B13;
                                        h3u.videoThumbnailUri = strA0l26;
                                        h3u.videoUri = strA0l27;
                                        h3u.videoSource = enumC32571FPvA002;
                                        h3u.videoUriFallback = strA0l24;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    } else {
                                        switch (c58942lEA0h7.A03) {
                                            case 1:
                                                if (b7 == 8) {
                                                    numA0B11 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            case 2:
                                                if (b7 == 8) {
                                                    numA0B12 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            case 3:
                                                if (b7 == 8) {
                                                    int iA0f3 = abstractC30253EFc.A0f();
                                                    enumC32551FPb = iA0f3 != 0 ? iA0f3 != 1 ? iA0f3 != 2 ? null : EnumC32551FPb.PERMANENT : EnumC32551FPb.REPLAYABLE : EnumC32551FPb.READ_ONCE;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            case 4:
                                                if (b7 == 13) {
                                                    int iA064 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                    mapA1H4 = ECK.A1H(iA064 * 2);
                                                    if (iA064 < 0) {
                                                        break;
                                                    } else {
                                                        for (int i7 = 0; i7 < iA064; i7++) {
                                                            AbstractC30253EFc.A0N(abstractC30253EFc, mapA1H4);
                                                        }
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            case 5:
                                                if (b7 == 8) {
                                                    int iA0f4 = abstractC30253EFc.A0f();
                                                    fpv2 = iA0f4 != 1 ? iA0f4 != 2 ? iA0f4 != 3 ? null : FPV.QUICKCAM_BACK : FPV.QUICKCAM_FRONT : FPV.FILE;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            case 6:
                                                if (b7 == 11) {
                                                    strA0l25 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            case 7:
                                                if (b7 == 8) {
                                                    numA0B13 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            case 8:
                                                if (b7 == 11) {
                                                    strA0l26 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            case 9:
                                                if (b7 == 11) {
                                                    strA0l27 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            case 10:
                                                if (b7 == 8) {
                                                    enumC32571FPvA002 = EnumC32571FPv.A00(abstractC30253EFc.A0f());
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            case 11:
                                                if (b7 == 11) {
                                                    strA0l24 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            default:
                                                TIF.A00(abstractC30253EFc, b7);
                                        }
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        case 16:
                            if (b == 8) {
                                switch (abstractC30253EFc.A0f()) {
                                    case 0:
                                        enumC32570FPu = EnumC32570FPu.NONE;
                                        break;
                                    case 1:
                                        enumC32570FPu = EnumC32570FPu.STICKER;
                                        break;
                                    case 2:
                                        enumC32570FPu = EnumC32570FPu.IMAGE;
                                        break;
                                    case 3:
                                        enumC32570FPu = EnumC32570FPu.ANIMATED_IMAGE;
                                        break;
                                    case 4:
                                        enumC32570FPu = EnumC32570FPu.VIDEO;
                                        break;
                                    case 5:
                                        enumC32570FPu = EnumC32570FPu.AUDIO;
                                        break;
                                    case 6:
                                        enumC32570FPu = EnumC32570FPu.FILE;
                                        break;
                                    case 7:
                                        enumC32570FPu = EnumC32570FPu.XMA;
                                        break;
                                    case 8:
                                        enumC32570FPu = EnumC32570FPu.EPHEMERAL_IMAGE;
                                        break;
                                    case 9:
                                        enumC32570FPu = EnumC32570FPu.EPHEMERAL_VIDEO;
                                        break;
                                    case 10:
                                        enumC32570FPu = EnumC32570FPu.SELFIE_STICKER;
                                        break;
                                    default:
                                        enumC32570FPu = null;
                                        break;
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        case 17:
                            if (b == 12) {
                                abstractC30253EFc.A0o();
                                String strA0l28 = null;
                                ArrayList arrayListA1F2 = null;
                                C35805H2v c35805H2v = null;
                                while (true) {
                                    C58942lE c58942lEA0h8 = abstractC30253EFc.A0h();
                                    byte b8 = c58942lEA0h8.A00;
                                    if (b8 == 0) {
                                        abstractC30253EFc.A0p();
                                        h2b = new H2B();
                                        h2b.question = strA0l28;
                                        h2b.options = arrayListA1F2;
                                        h2b.tappableObject = c35805H2v;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    } else {
                                        short s3 = c58942lEA0h8.A03;
                                        if (s3 != 1) {
                                            if (s3 != 2) {
                                                if (s3 == 3 && b8 == 12) {
                                                    abstractC30253EFc.A0o();
                                                    Boolean boolA099 = null;
                                                    Float fA0A = null;
                                                    Float fA0A2 = null;
                                                    Float fA0A3 = null;
                                                    Float fA0A4 = null;
                                                    Float fA0A5 = null;
                                                    Float fA0A6 = null;
                                                    while (true) {
                                                        C58942lE c58942lEA0h9 = abstractC30253EFc.A0h();
                                                        byte b9 = c58942lEA0h9.A00;
                                                        if (b9 != 0) {
                                                            switch (c58942lEA0h9.A03) {
                                                                case 1:
                                                                    if (b9 == 19) {
                                                                        fA0A = AbstractC30253EFc.A0A(abstractC30253EFc);
                                                                        break;
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b9);
                                                                        break;
                                                                    }
                                                                case 2:
                                                                    if (b9 == 19) {
                                                                        fA0A2 = AbstractC30253EFc.A0A(abstractC30253EFc);
                                                                        break;
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b9);
                                                                        break;
                                                                    }
                                                                case 3:
                                                                    if (b9 == 19) {
                                                                        fA0A3 = AbstractC30253EFc.A0A(abstractC30253EFc);
                                                                        break;
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b9);
                                                                        break;
                                                                    }
                                                                case 4:
                                                                    if (b9 == 19) {
                                                                        fA0A4 = AbstractC30253EFc.A0A(abstractC30253EFc);
                                                                        break;
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b9);
                                                                        break;
                                                                    }
                                                                case 5:
                                                                    if (b9 == 19) {
                                                                        fA0A5 = AbstractC30253EFc.A0A(abstractC30253EFc);
                                                                        break;
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b9);
                                                                        break;
                                                                    }
                                                                case 6:
                                                                    if (b9 == 19) {
                                                                        fA0A6 = AbstractC30253EFc.A0A(abstractC30253EFc);
                                                                        break;
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b9);
                                                                        break;
                                                                    }
                                                                case 7:
                                                                    if (b9 == 2) {
                                                                        boolA099 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                                        break;
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b9);
                                                                        break;
                                                                    }
                                                                default:
                                                                    TIF.A00(abstractC30253EFc, b9);
                                                                    break;
                                                            }
                                                        } else {
                                                            abstractC30253EFc.A0p();
                                                            c35805H2v = new C35805H2v();
                                                            c35805H2v.f2004x = fA0A;
                                                            c35805H2v.f2005y = fA0A2;
                                                            c35805H2v.f2006z = fA0A3;
                                                            c35805H2v.height = fA0A4;
                                                            c35805H2v.width = fA0A5;
                                                            c35805H2v.rotation = fA0A6;
                                                            c35805H2v.isPinned = boolA099;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        }
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b8);
                                                }
                                            } else if (b8 == 15) {
                                                int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                int iA09 = 0;
                                                arrayListA1F2 = ECK.A1F(iA072);
                                                if (iA072 < 0) {
                                                    break;
                                                } else {
                                                    while (iA09 < iA072) {
                                                        abstractC30253EFc.A0o();
                                                        String strA0l29 = null;
                                                        Float fA0A7 = null;
                                                        while (true) {
                                                            C58942lE c58942lEA0h10 = abstractC30253EFc.A0h();
                                                            byte b10 = c58942lEA0h10.A00;
                                                            if (b10 == 0) {
                                                                break;
                                                            }
                                                            short s4 = c58942lEA0h10.A03;
                                                            if (s4 != 1) {
                                                                if (s4 == 2 && b10 == 19) {
                                                                    fA0A7 = AbstractC30253EFc.A0A(abstractC30253EFc);
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b10);
                                                                }
                                                            } else if (b10 == 11) {
                                                                strA0l29 = abstractC30253EFc.A0l();
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b10);
                                                            }
                                                        }
                                                        abstractC30253EFc.A0p();
                                                        C35767H1j c35767H1j = new C35767H1j();
                                                        c35767H1j.text = strA0l29;
                                                        c35767H1j.fontSize = fA0A7;
                                                        iA09 = ECK.A09(c35767H1j, arrayListA1F2, iA09);
                                                    }
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b8);
                                            }
                                        } else if (b8 == 11) {
                                            strA0l28 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b8);
                                        }
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                            break;
                        case 18:
                            if (b == 12) {
                                c35823H3nA00 = C35823H3n.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        default:
                            switch (s) {
                                case SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE /* 1000 */:
                                    if (b == 11) {
                                        strA0l6 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b);
                                    }
                                case 1001:
                                    if (b == 13) {
                                        int i8 = abstractC30253EFc.A0j().A02;
                                        map2 = new HashMap(ECJ.A00(i8 * 2));
                                        if (i8 < 0) {
                                            break;
                                        } else {
                                            for (int i9 = 0; i9 < i8; i9++) {
                                                AbstractC30253EFc.A0M(abstractC30253EFc, map2);
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b);
                                    }
                                case 1002:
                                    if (b == 11) {
                                        strA0l7 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b);
                                    }
                                case 1003:
                                    if (b == 11) {
                                        strA0l8 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b);
                                    }
                                case 1004:
                                    if (b == 8) {
                                        numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b);
                                    }
                                case 1005:
                                    if (b == 14) {
                                        int i10 = abstractC30253EFc.A0k().A01;
                                        hashSet = new HashSet(ECJ.A00(i10 * 2));
                                        if (i10 < 0) {
                                            AbstractC30253EFc.A0F();
                                            break;
                                        } else {
                                            for (int i11 = 0; i11 < i10; i11++) {
                                                AbstractC30253EFc.A0K(abstractC30253EFc, hashSet);
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b);
                                    }
                                case 1006:
                                    if (b == 11) {
                                        strA0l9 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b);
                                    }
                                case 1007:
                                    if (b == 2) {
                                        boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b);
                                    }
                                default:
                                    TIF.A00(abstractC30253EFc, b);
                            }
                    }
                    break;
            }
        }
        AbstractC30253EFc.A0E();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.f2011id != null) {
            abstractC30253EFc.A0y(A0D);
            abstractC30253EFc.A12(this.f2011id);
        }
        if (this.mimeType != null) {
            abstractC30253EFc.A0y(A0G);
            abstractC30253EFc.A12(this.mimeType);
        }
        if (this.filename != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.filename);
        }
        if (this.fbid != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.fbid);
        }
        if (this.fileSize != null) {
            abstractC30253EFc.A0y(A08);
            C18Q.A0T(abstractC30253EFc, this.fileSize);
        }
        if (this.attributionInfo != null) {
            abstractC30253EFc.A0y(A00);
            this.attributionInfo.DM3(abstractC30253EFc);
        }
        if (this.xmaGraphQL != null) {
            abstractC30253EFc.A0y(A0O);
            abstractC30253EFc.A12(this.xmaGraphQL);
        }
        if (this.blobGraphQL != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.blobGraphQL);
        }
        if (this.imageMetadata != null) {
            abstractC30253EFc.A0y(A0E);
            this.imageMetadata.DM3(abstractC30253EFc);
        }
        if (this.videoMetadata != null) {
            abstractC30253EFc.A0y(A0N);
            this.videoMetadata.DM3(abstractC30253EFc);
        }
        if (this.audioMetadata != null) {
            abstractC30253EFc.A0y(A01);
            this.audioMetadata.DM3(abstractC30253EFc);
        }
        if (this.data != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.data);
            Iterator itA12 = AnonymousClass001.A12(this.data);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0P(abstractC30253EFc, itA12);
            }
        }
        if (this.nodeMediaFbid != null) {
            abstractC30253EFc.A0y(A0H);
            C18Q.A0T(abstractC30253EFc, this.nodeMediaFbid);
        }
        if (this.ravenMetadata != null) {
            abstractC30253EFc.A0y(A0J);
            this.ravenMetadata.DM3(abstractC30253EFc);
        }
        if (this.clientAttachmentType != null) {
            abstractC30253EFc.A0y(A03);
            EnumC32570FPu enumC32570FPu = this.clientAttachmentType;
            abstractC30253EFc.A0w(enumC32570FPu == null ? 0 : enumC32570FPu.value);
        }
        if (this.ravenPollInfo != null) {
            abstractC30253EFc.A0y(A0K);
            this.ravenPollInfo.DM3(abstractC30253EFc);
        }
        if (this.genericDataMap != null) {
            abstractC30253EFc.A0y(A09);
            this.genericDataMap.DM3(abstractC30253EFc);
        }
        if (this.haystackHandle != null) {
            abstractC30253EFc.A0y(A0C);
            abstractC30253EFc.A12(this.haystackHandle);
        }
        if (this.genericMetadata != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.genericMetadata);
            Iterator itA122 = AnonymousClass001.A12(this.genericMetadata);
            while (itA122.hasNext()) {
                AbstractC30253EFc.A0P(abstractC30253EFc, itA122);
            }
        }
        if (this.hash != null) {
            abstractC30253EFc.A0y(A0B);
            abstractC30253EFc.A12(this.hash);
        }
        if (this.encryptionKey != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.encryptionKey);
        }
        if (this.titanType != null) {
            abstractC30253EFc.A0y(A0L);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.titanType);
        }
        if (this.otherUserFbIds != null) {
            abstractC30253EFc.A0y(A0I);
            abstractC30253EFc.A11(new C8NL(this.otherUserFbIds.size(), (byte) 10));
            Iterator it = this.otherUserFbIds.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.mercuryJSON != null) {
            abstractC30253EFc.A0y(A0F);
            abstractC30253EFc.A12(this.mercuryJSON);
        }
        if (this.useRefCounting != null) {
            abstractC30253EFc.A0y(A0M);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.useRefCounting);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H5F) {
                    H5F h5f = (H5F) obj;
                    String str = this.f2011id;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h5f.f2011id;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.mimeType;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = h5f.mimeType;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            String str5 = this.filename;
                            boolean zA1S3 = AnonymousClass001.A1S(str5);
                            String str6 = h5f.filename;
                            if (GTE.A0D(str5, str6, zA1S3, AnonymousClass001.A1S(str6))) {
                                Long l = this.fbid;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = h5f.fbid;
                                if (GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
                                    Long l3 = this.fileSize;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = h5f.fileSize;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        H3L h3l = this.attributionInfo;
                                        boolean zA1S6 = AnonymousClass001.A1S(h3l);
                                        H3L h3l2 = h5f.attributionInfo;
                                        if (GTE.A05(h3l, h3l2, zA1S6, AnonymousClass001.A1S(h3l2))) {
                                            String str7 = this.xmaGraphQL;
                                            boolean zA1S7 = AnonymousClass001.A1S(str7);
                                            String str8 = h5f.xmaGraphQL;
                                            if (GTE.A0D(str7, str8, zA1S7, AnonymousClass001.A1S(str8))) {
                                                String str9 = this.blobGraphQL;
                                                boolean zA1S8 = AnonymousClass001.A1S(str9);
                                                String str10 = h5f.blobGraphQL;
                                                if (GTE.A0D(str9, str10, zA1S8, AnonymousClass001.A1S(str10))) {
                                                    H3X h3x = this.imageMetadata;
                                                    boolean zA1S9 = AnonymousClass001.A1S(h3x);
                                                    H3X h3x2 = h5f.imageMetadata;
                                                    if (GTE.A05(h3x, h3x2, zA1S9, AnonymousClass001.A1S(h3x2))) {
                                                        H36 h36 = this.videoMetadata;
                                                        boolean zA1S10 = AnonymousClass001.A1S(h36);
                                                        H36 h362 = h5f.videoMetadata;
                                                        if (GTE.A05(h36, h362, zA1S10, AnonymousClass001.A1S(h362))) {
                                                            C35800H2q c35800H2q = this.audioMetadata;
                                                            boolean zA1S11 = AnonymousClass001.A1S(c35800H2q);
                                                            C35800H2q c35800H2q2 = h5f.audioMetadata;
                                                            if (GTE.A05(c35800H2q, c35800H2q2, zA1S11, AnonymousClass001.A1S(c35800H2q2))) {
                                                                Map map = this.data;
                                                                boolean zA1S12 = AnonymousClass001.A1S(map);
                                                                Map map2 = h5f.data;
                                                                if (GTE.A0F(map, map2, zA1S12, AnonymousClass001.A1S(map2))) {
                                                                    Long l5 = this.nodeMediaFbid;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(l5);
                                                                    Long l6 = h5f.nodeMediaFbid;
                                                                    if (GTE.A0B(l5, l6, zA1S13, AnonymousClass001.A1S(l6))) {
                                                                        H3U h3u = this.ravenMetadata;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(h3u);
                                                                        H3U h3u2 = h5f.ravenMetadata;
                                                                        if (GTE.A05(h3u, h3u2, zA1S14, AnonymousClass001.A1S(h3u2))) {
                                                                            EnumC32570FPu enumC32570FPu = this.clientAttachmentType;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(enumC32570FPu);
                                                                            EnumC32570FPu enumC32570FPu2 = h5f.clientAttachmentType;
                                                                            if (GTE.A06(enumC32570FPu, enumC32570FPu2, zA1S15, AnonymousClass001.A1S(enumC32570FPu2))) {
                                                                                H2B h2b = this.ravenPollInfo;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(h2b);
                                                                                H2B h2b2 = h5f.ravenPollInfo;
                                                                                if (GTE.A05(h2b, h2b2, zA1S16, AnonymousClass001.A1S(h2b2))) {
                                                                                    C35823H3n c35823H3n = this.genericDataMap;
                                                                                    boolean zA1S17 = AnonymousClass001.A1S(c35823H3n);
                                                                                    C35823H3n c35823H3n2 = h5f.genericDataMap;
                                                                                    if (GTE.A05(c35823H3n, c35823H3n2, zA1S17, AnonymousClass001.A1S(c35823H3n2))) {
                                                                                        String str11 = this.haystackHandle;
                                                                                        boolean zA1S18 = AnonymousClass001.A1S(str11);
                                                                                        String str12 = h5f.haystackHandle;
                                                                                        if (GTE.A0D(str11, str12, zA1S18, AnonymousClass001.A1S(str12))) {
                                                                                            Map map3 = this.genericMetadata;
                                                                                            boolean zA1S19 = AnonymousClass001.A1S(map3);
                                                                                            Map map4 = h5f.genericMetadata;
                                                                                            if (GTE.A0F(map3, map4, zA1S19, AnonymousClass001.A1S(map4))) {
                                                                                                String str13 = this.hash;
                                                                                                boolean zA1S20 = AnonymousClass001.A1S(str13);
                                                                                                String str14 = h5f.hash;
                                                                                                if (GTE.A0D(str13, str14, zA1S20, AnonymousClass001.A1S(str14))) {
                                                                                                    String str15 = this.encryptionKey;
                                                                                                    boolean zA1S21 = AnonymousClass001.A1S(str15);
                                                                                                    String str16 = h5f.encryptionKey;
                                                                                                    if (GTE.A0D(str15, str16, zA1S21, AnonymousClass001.A1S(str16))) {
                                                                                                        Integer num = this.titanType;
                                                                                                        boolean zA1S22 = AnonymousClass001.A1S(num);
                                                                                                        Integer num2 = h5f.titanType;
                                                                                                        if (GTE.A0A(num, num2, zA1S22, AnonymousClass001.A1S(num2))) {
                                                                                                            Set set = this.otherUserFbIds;
                                                                                                            boolean zA1S23 = AnonymousClass001.A1S(set);
                                                                                                            Set set2 = h5f.otherUserFbIds;
                                                                                                            if (GTE.A0H(set, set2, zA1S23, AnonymousClass001.A1S(set2))) {
                                                                                                                String str17 = this.mercuryJSON;
                                                                                                                boolean zA1S24 = AnonymousClass001.A1S(str17);
                                                                                                                String str18 = h5f.mercuryJSON;
                                                                                                                if (GTE.A0D(str17, str18, zA1S24, AnonymousClass001.A1S(str18))) {
                                                                                                                    Boolean bool = this.useRefCounting;
                                                                                                                    boolean zA1S25 = AnonymousClass001.A1S(bool);
                                                                                                                    Boolean bool2 = h5f.useRefCounting;
                                                                                                                    if (!GTE.A07(bool, bool2, zA1S25, AnonymousClass001.A1S(bool2))) {
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.f2011id, this.mimeType, this.filename, this.fbid, this.fileSize, this.attributionInfo, this.xmaGraphQL, this.blobGraphQL, this.imageMetadata, this.videoMetadata, this.audioMetadata, this.data, this.nodeMediaFbid, this.ravenMetadata, this.clientAttachmentType, this.ravenPollInfo, this.genericDataMap, this.haystackHandle, this.genericMetadata, this.hash, this.encryptionKey, this.titanType, this.otherUserFbIds, this.mercuryJSON, this.useRefCounting});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
