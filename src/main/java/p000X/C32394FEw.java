package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.FEw */
/* loaded from: classes7.dex */
public final class C32394FEw extends H08 {
    public static final C58942lE A0c = ECF.A0z("deltaNoOp", (byte) 12, 1);
    public static final C58942lE A0Y = ECK.A0v("deltaNewMessage", (byte) 12);
    public static final C58942lE A0X = ECK.A0w("deltaNewGroupThread", (byte) 12);
    public static final C58942lE A0S = ECH.A0X("deltaMarkRead", (byte) 12);
    public static final C58942lE A0T = ECH.A0Y("deltaMarkUnread", (byte) 12);
    public static final C58942lE A0U = ECH.A0Z("deltaMessageDelete", (byte) 12);
    public static final C58942lE A0s = ECH.A0a("deltaThreadDelete", (byte) 12);
    public static final C58942lE A0g = ECK.A0x("deltaParticipantsAddedToGroupThread", (byte) 12);
    public static final C58942lE A0h = ECH.A0b("deltaParticipantLeftGroupThread", (byte) 12);
    public static final C58942lE A0x = ECF.A0z("deltaThreadName", (byte) 12, 10);
    public static final C58942lE A0v = ECF.A0z("deltaThreadImage", (byte) 12, 11);
    public static final C58942lE A0w = new C58942lE("deltaThreadMuteSettings", (byte) 12, 12);
    public static final C58942lE A0r = ECH.A0c("deltaThreadAction", (byte) 12);
    public static final C58942lE A0t = ECK.A0y("deltaThreadFolder", (byte) 12);
    public static final C58942lE A0n = ECF.A0z("deltaRTCEventLog", (byte) 12, 15);
    public static final C58942lE A0y = ECK.A0z("deltaVideoCall", (byte) 12);
    public static final C58942lE A04 = ECK.A10("deltaAdminTextMessage", (byte) 12);
    public static final C58942lE A0J = ECF.A0z("deltaForcedFetch", (byte) 12, 18);
    public static final C58942lE A0k = ECF.A0z("deltaReadReceipt", (byte) 12, 19);
    public static final C58942lE A09 = ECF.A0z("deltaBroadcastMessage", (byte) 12, 20);
    public static final C58942lE A0R = ECF.A0z("deltaMarkFolderSeen", (byte) 12, 21);
    public static final C58942lE A0p = ECF.A0z("deltaSentMessage", (byte) 12, 22);
    public static final C58942lE A0i = ECF.A0z("deltaPinnedGroups", (byte) 12, 23);
    public static final C58942lE A0f = ECF.A0z("deltaPageAdminReply", (byte) 12, 24);
    public static final C58942lE A0G = ECF.A0z("deltaDeliveryReceipt", (byte) 12, 25);
    public static final C58942lE A0d = ECF.A0z("deltaP2PPaymentMessage", (byte) 12, 26);
    public static final C58942lE A0I = ECF.A0z("deltaFolderCount", (byte) 12, 27);
    public static final C58942lE A0e = ECF.A0z("deltaPagesManagerEvent", (byte) 12, 28);
    public static final C58942lE A0b = ECF.A0z("deltaNotificationSettings", (byte) 12, 29);
    public static final C58942lE A0m = ECF.A0z("deltaReplaceMessage", (byte) 12, 30);
    public static final C58942lE A0z = ECF.A0z("deltaZeroRating", (byte) 12, 31);
    public static final C58942lE A0V = ECF.A0z("deltaMontageMessage", (byte) 12, 32);
    public static final C58942lE A0L = ECF.A0z("deltaGenieMessage", (byte) 12, 33);
    public static final C58942lE A0K = ECF.A0z("deltaGenericMapMutation", (byte) 12, 34);
    public static final C58942lE A02 = ECF.A0z("deltaAdminAddedToGroupThread", (byte) 12, 35);
    public static final C58942lE A03 = ECF.A0z("deltaAdminRemovedFromGroupThread", (byte) 12, 36);
    public static final C58942lE A0o = ECF.A0z("deltaRtcCallData", (byte) 12, 37);
    public static final C58942lE A0Q = ECF.A0z("deltaJoinableMode", (byte) 12, 38);
    public static final C58942lE A07 = ECF.A0z("deltaApprovalMode", (byte) 12, 39);
    public static final C58942lE A08 = ECF.A0z("deltaApprovalQueue", (byte) 12, 40);
    public static final C58942lE A06 = ECF.A0z("deltaAmendMessage", (byte) 12, 41);
    public static final C58942lE A0B = ECF.A0z("deltaClientPayload", (byte) 12, 42);
    public static final C58942lE A0a = ECF.A0z("deltaNonPersistedPayload", (byte) 12, 43);
    public static final C58942lE A0N = ECF.A0z("deltaGroupThreadHistory", (byte) 12, 44);
    public static final C58942lE A0O = ECF.A0z("deltaGroupThreadSubscribeMetadataSync", (byte) 12, 45);
    public static final C58942lE A0C = ECF.A0z("deltaCreateNewUser", (byte) 12, 46);
    public static final C58942lE A0l = ECF.A0z("deltaRecallMessage", (byte) 12, 47);
    public static final C58942lE A0W = ECF.A0z("deltaMutateMessageTags", (byte) 12, 48);
    public static final C58942lE A0q = ECF.A0z("deltaSetThreadMetadata", (byte) 12, 49);
    public static final C58942lE A0u = ECF.A0z("deltaThreadHistoryDelete", (byte) 12, 50);
    public static final C58942lE A0Z = ECF.A0z("deltaNewRavenMessage", (byte) 12, 51);
    public static final C58942lE A0H = ECF.A0z("deltaDemoteInteropThread", (byte) 12, 52);
    public static final C58942lE A0P = ECF.A0z("deltaIGMarkThreadUnread", (byte) 12, 53);
    public static final C58942lE A05 = ECF.A0z("deltaAllParticipantsRemoved", (byte) 12, 54);
    public static final C58942lE A0E = ECF.A0z("deltaCreateReaction", (byte) 12, 55);
    public static final C58942lE A0F = ECF.A0z("deltaDeleteReaction", (byte) 12, 56);
    public static final C58942lE A01 = ECF.A0z("deltaAddPollVote", (byte) 12, 57);
    public static final C58942lE A0j = ECF.A0z("deltaRavenAction", (byte) 12, 58);
    public static final C58942lE A0D = ECF.A0z("deltaCreateOneOnOneThread", (byte) 12, 59);
    public static final C58942lE A0A = ECF.A0z("deltaChangeMailboxStatus", (byte) 12, 1001);
    public static final C58942lE A0M = ECF.A0z("deltaGlobalMessageDelete", (byte) 12, 1002);
    public static final Map A00 = AnonymousClass001.A0w();

    public static Object A00(C32394FEw c32394FEw, int i) {
        int i2 = c32394FEw.setField_;
        if (i2 == i) {
            return c32394FEw.value_;
        }
        throw AnonymousClass001.A0T(AbstractC10760Rg.A0x("Cannot get field '", c32394FEw.getFieldDesc(i).A01, "' because union is currently set to ", c32394FEw.getFieldDesc(i2).A01));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:3769:0x1389, code lost:
    
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3770:0x138c, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3939:0x1642, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc, short s) {
        C35804H2u c35804H2u;
        H30 h30;
        switch (s) {
            case 30:
                if (c58942lE.A00 == A0m.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F = null;
                    H5C h5cA00 = null;
                    String strA0l = null;
                    Long lA0C = null;
                    Long lA0C2 = null;
                    HashMap mapA1I = null;
                    Integer numA0B = null;
                    ArrayList arrayListA1F2 = null;
                    while (true) {
                        C58942lE c58942lEA0h = abstractC30253EFc.A0h();
                        byte b = c58942lEA0h.A00;
                        if (b == 0) {
                            abstractC30253EFc.A0p();
                            H33 h33 = new H33();
                            h33.newMessage = h5cA00;
                            h33.replacedMessageId = strA0l;
                            h33.irisSeqId = lA0C;
                            h33.tqSeqId = lA0C2;
                            h33.requestContext = mapA1I;
                            h33.randomNonce = numA0B;
                            h33.irisTags = arrayListA1F2;
                            h33.metaTags = arrayListA1F;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (h5cA00 == null) {
                                throw FEj.A02(h33, "Required field 'newMessage' was not present! Struct: ");
                            }
                            if (strA0l == null) {
                                throw FEj.A02(h33, "Required field 'replacedMessageId' was not present! Struct: ");
                            }
                            return h33;
                        }
                        short s2 = c58942lEA0h.A03;
                        if (s2 != 1) {
                            if (s2 != 2) {
                                if (s2 != 1000) {
                                    int i = 0;
                                    if (s2 != 1012) {
                                        if (s2 != 1013) {
                                            switch (s2) {
                                                case 1015:
                                                    if (b == 15) {
                                                        int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F2 = ECK.A1F(iA07);
                                                        if (iA07 < 0) {
                                                            break;
                                                        } else {
                                                            while (i < iA07) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F2);
                                                                i++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b == 15) {
                                                        int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F = ECK.A1F(iA072);
                                                        if (iA072 < 0) {
                                                            break;
                                                        } else {
                                                            while (i < iA072) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F);
                                                                i++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b == 10) {
                                                        lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b);
                                                    break;
                                            }
                                        } else if (b == 8) {
                                            numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b);
                                        }
                                    } else if (b == 13) {
                                        int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                                        mapA1I = ECK.A1I(iA06);
                                        if (iA06 < 0) {
                                            break;
                                        } else {
                                            while (i < iA06) {
                                                AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I);
                                                i++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b);
                                    }
                                } else if (b == 10) {
                                    lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b);
                                }
                            } else if (b == 11) {
                                strA0l = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        } else if (b == 12) {
                            h5cA00 = H5C.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 31:
                if (c58942lE.A00 == A0z.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F3 = null;
                    Integer numA0B2 = null;
                    Long lA0C3 = null;
                    Long lA0C4 = null;
                    HashMap mapA1I2 = null;
                    Integer numA0B3 = null;
                    ArrayList arrayListA1F4 = null;
                    while (true) {
                        C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                        byte b2 = c58942lEA0h2.A00;
                        if (b2 == 0) {
                            abstractC30253EFc.A0p();
                            C35804H2u c35804H2u2 = new C35804H2u();
                            c35804H2u2.numFreeMessagesRemaining = numA0B2;
                            c35804H2u2.irisSeqId = lA0C3;
                            c35804H2u2.tqSeqId = lA0C4;
                            c35804H2u2.requestContext = mapA1I2;
                            c35804H2u2.randomNonce = numA0B3;
                            c35804H2u2.irisTags = arrayListA1F4;
                            c35804H2u2.metaTags = arrayListA1F3;
                            c35804H2u = c35804H2u2;
                            break;
                        } else {
                            short s3 = c58942lEA0h2.A03;
                            if (s3 != 1) {
                                if (s3 != 1000) {
                                    int i2 = 0;
                                    if (s3 != 1012) {
                                        if (s3 != 1013) {
                                            switch (s3) {
                                                case 1015:
                                                    if (b2 == 15) {
                                                        int iA073 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F4 = ECK.A1F(iA073);
                                                        if (iA073 < 0) {
                                                            break;
                                                        } else {
                                                            while (i2 < iA073) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F4);
                                                                i2++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b2);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b2 == 15) {
                                                        int iA074 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F3 = ECK.A1F(iA074);
                                                        if (iA074 < 0) {
                                                            break;
                                                        } else {
                                                            while (i2 < iA074) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F3);
                                                                i2++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b2);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b2 == 10) {
                                                        lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b2);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b2);
                                                    break;
                                            }
                                        } else if (b2 == 8) {
                                            numA0B3 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    } else if (b2 == 13) {
                                        int iA062 = AbstractC30253EFc.A06(abstractC30253EFc);
                                        mapA1I2 = ECK.A1I(iA062);
                                        if (iA062 >= 0) {
                                            while (i2 < iA062) {
                                                AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I2);
                                                i2++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b2);
                                    }
                                } else if (b2 == 10) {
                                    lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b2);
                                }
                            } else if (b2 == 8) {
                                numA0B2 = AbstractC30253EFc.A0B(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 32:
                if (c58942lE.A00 == A0V.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F5 = null;
                    H5C h5cA002 = null;
                    String strA0l2 = null;
                    Long lA0C5 = null;
                    Long lA0C6 = null;
                    HashMap mapA1I3 = null;
                    Integer numA0B4 = null;
                    ArrayList arrayListA1F6 = null;
                    while (true) {
                        C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                        byte b3 = c58942lEA0h3.A00;
                        if (b3 == 0) {
                            abstractC30253EFc.A0p();
                            H30 h302 = new H30();
                            h302.newMessage = h5cA002;
                            h302.frameStyle = strA0l2;
                            h302.irisSeqId = lA0C5;
                            h302.tqSeqId = lA0C6;
                            h302.requestContext = mapA1I3;
                            h302.randomNonce = numA0B4;
                            h302.irisTags = arrayListA1F6;
                            h302.metaTags = arrayListA1F5;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            h30 = h302;
                            if (h5cA002 == null) {
                                throw FEj.A01(h302, "Required field 'newMessage' was not present! Struct: ");
                            }
                        } else {
                            short s4 = c58942lEA0h3.A03;
                            if (s4 != 1) {
                                if (s4 != 2) {
                                    if (s4 != 1000) {
                                        int i3 = 0;
                                        if (s4 != 1012) {
                                            if (s4 != 1013) {
                                                switch (s4) {
                                                    case 1015:
                                                        if (b3 == 15) {
                                                            int iA075 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F6 = ECK.A1F(iA075);
                                                            if (iA075 < 0) {
                                                                break;
                                                            } else {
                                                                while (i3 < iA075) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F6);
                                                                    i3++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b3);
                                                            break;
                                                        }
                                                    case 1016:
                                                        if (b3 == 15) {
                                                            int iA076 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F5 = ECK.A1F(iA076);
                                                            if (iA076 < 0) {
                                                                break;
                                                            } else {
                                                                while (i3 < iA076) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F5);
                                                                    i3++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b3);
                                                            break;
                                                        }
                                                    case 1017:
                                                        if (b3 == 10) {
                                                            lA0C6 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b3);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b3);
                                                        break;
                                                }
                                            } else if (b3 == 8) {
                                                numA0B4 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b3);
                                            }
                                        } else if (b3 == 13) {
                                            int iA063 = AbstractC30253EFc.A06(abstractC30253EFc);
                                            mapA1I3 = ECK.A1I(iA063);
                                            if (iA063 >= 0) {
                                                while (i3 < iA063) {
                                                    AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I3);
                                                    i3++;
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b3);
                                        }
                                    } else if (b3 == 10) {
                                        lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b3);
                                    }
                                } else if (b3 == 11) {
                                    strA0l2 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b3);
                                }
                            } else if (b3 == 12) {
                                h5cA002 = H5C.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b3);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                if (c58942lE.A00 == A0L.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F7 = null;
                    H5C h5cA003 = null;
                    Long lA0C7 = null;
                    Long lA0C8 = null;
                    Long lA0C9 = null;
                    HashMap mapA1I4 = null;
                    Integer numA0B5 = null;
                    ArrayList arrayListA1F8 = null;
                    while (true) {
                        C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                        byte b4 = c58942lEA0h4.A00;
                        if (b4 == 0) {
                            abstractC30253EFc.A0p();
                            C35809H2z c35809H2z = new C35809H2z();
                            c35809H2z.deltaNewMessage = h5cA003;
                            c35809H2z.genieFbId = lA0C7;
                            c35809H2z.irisSeqId = lA0C8;
                            c35809H2z.tqSeqId = lA0C9;
                            c35809H2z.requestContext = mapA1I4;
                            c35809H2z.randomNonce = numA0B5;
                            c35809H2z.irisTags = arrayListA1F8;
                            c35809H2z.metaTags = arrayListA1F7;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (h5cA003 == null) {
                                throw FEj.A02(c35809H2z, "Required field 'deltaNewMessage' was not present! Struct: ");
                            }
                            if (lA0C7 == null) {
                                throw FEj.A02(c35809H2z, "Required field 'genieFbId' was not present! Struct: ");
                            }
                            return c35809H2z;
                        }
                        short s5 = c58942lEA0h4.A03;
                        if (s5 != 1) {
                            if (s5 != 2) {
                                if (s5 != 1000) {
                                    int i4 = 0;
                                    if (s5 != 1012) {
                                        if (s5 != 1013) {
                                            switch (s5) {
                                                case 1015:
                                                    if (b4 == 15) {
                                                        int iA077 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F8 = ECK.A1F(iA077);
                                                        if (iA077 < 0) {
                                                            break;
                                                        } else {
                                                            while (i4 < iA077) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F8);
                                                                i4++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b4);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b4 == 15) {
                                                        int iA078 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F7 = ECK.A1F(iA078);
                                                        if (iA078 < 0) {
                                                            break;
                                                        } else {
                                                            while (i4 < iA078) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F7);
                                                                i4++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b4);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b4 == 10) {
                                                        lA0C9 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b4);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b4);
                                                    break;
                                            }
                                        } else if (b4 == 8) {
                                            numA0B5 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b4);
                                        }
                                    } else if (b4 == 13) {
                                        int iA064 = AbstractC30253EFc.A06(abstractC30253EFc);
                                        mapA1I4 = ECK.A1I(iA064);
                                        if (iA064 >= 0) {
                                            while (i4 < iA064) {
                                                AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I4);
                                                i4++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b4);
                                    }
                                } else if (b4 == 10) {
                                    lA0C8 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b4);
                                }
                            } else if (b4 == 10) {
                                lA0C7 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b4);
                            }
                        } else if (b4 == 12) {
                            h5cA003 = H5C.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b4);
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 34:
                if (c58942lE.A00 == A0K.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F9 = null;
                    H5E h5eA00 = null;
                    FEn fEnA04 = null;
                    FP0 fp0 = null;
                    Long lA0C10 = null;
                    Long lA0C11 = null;
                    HashMap mapA1I5 = null;
                    Integer numA0B6 = null;
                    ArrayList arrayListA1F10 = null;
                    ArrayList arrayListA1F11 = null;
                    while (true) {
                        C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                        byte b5 = c58942lEA0h5.A00;
                        if (b5 == 0) {
                            abstractC30253EFc.A0p();
                            H3F h3f = new H3F();
                            h3f.messageMetadata = h5eA00;
                            h3f.mutation = fEnA04;
                            h3f.type = fp0;
                            h3f.irisSeqId = lA0C10;
                            h3f.tqSeqId = lA0C11;
                            h3f.requestContext = mapA1I5;
                            h3f.randomNonce = numA0B6;
                            h3f.participants = arrayListA1F10;
                            h3f.irisTags = arrayListA1F11;
                            h3f.metaTags = arrayListA1F9;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (h5eA00 == null) {
                                throw FEj.A02(h3f, "Required field 'messageMetadata' was not present! Struct: ");
                            }
                            if (fEnA04 == null) {
                                throw FEj.A02(h3f, "Required field 'mutation' was not present! Struct: ");
                            }
                            return h3f;
                        }
                        short s6 = c58942lEA0h5.A03;
                        if (s6 != 1) {
                            if (s6 != 2) {
                                if (s6 != 3) {
                                    if (s6 != 1000) {
                                        int i5 = 0;
                                        switch (s6) {
                                            case 1012:
                                                if (b5 == 13) {
                                                    int iA065 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                    mapA1I5 = ECK.A1I(iA065);
                                                    if (iA065 < 0) {
                                                        break;
                                                    } else {
                                                        while (i5 < iA065) {
                                                            AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I5);
                                                            i5++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 1013:
                                                if (b5 == 8) {
                                                    numA0B6 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 1014:
                                                if (b5 == 15) {
                                                    int iA079 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                    arrayListA1F10 = ECK.A1F(iA079);
                                                    if (iA079 < 0) {
                                                        break;
                                                    } else {
                                                        while (i5 < iA079) {
                                                            AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F10);
                                                            i5++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 1015:
                                                if (b5 == 15) {
                                                    int iA0710 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                    arrayListA1F11 = ECK.A1F(iA0710);
                                                    if (iA0710 < 0) {
                                                        break;
                                                    } else {
                                                        while (i5 < iA0710) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F11);
                                                            i5++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 1016:
                                                if (b5 == 15) {
                                                    int iA0711 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                    arrayListA1F9 = ECK.A1F(iA0711);
                                                    if (iA0711 < 0) {
                                                        break;
                                                    } else {
                                                        while (i5 < iA0711) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F9);
                                                            i5++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 1017:
                                                if (b5 == 10) {
                                                    lA0C11 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            default:
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                        }
                                    } else if (b5 == 10) {
                                        lA0C10 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b5);
                                    }
                                } else if (b5 == 8) {
                                    int iA0f = abstractC30253EFc.A0f();
                                    fp0 = iA0f != 1 ? iA0f != 2 ? null : FP0.GLOBAL : FP0.MAILBOX;
                                } else {
                                    TIF.A00(abstractC30253EFc, b5);
                                }
                            } else if (b5 == 12) {
                                fEnA04 = H08.A04(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b5);
                            }
                        } else if (b5 == 12) {
                            h5eA00 = H5E.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b5);
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                if (c58942lE.A00 == A02.A00) {
                    return C35849H4n.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 36:
                if (c58942lE.A00 == A03.A00) {
                    return C35850H4o.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (c58942lE.A00 == A0o.A00) {
                    return H50.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                if (c58942lE.A00 == A0Q.A00) {
                    return C35857H4v.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                if (c58942lE.A00 == A07.A00) {
                    return C35851H4p.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (c58942lE.A00 == A08.A00) {
                    return H5K.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (c58942lE.A00 == A06.A00) {
                    abstractC30253EFc.A0o();
                    EnumC32539FOp enumC32539FOp = null;
                    C35827H3r c35827H3rA00 = null;
                    String strA0l3 = null;
                    Long lA0C12 = null;
                    Long lA0C13 = null;
                    FEn fEnA042 = null;
                    Long lA0C14 = null;
                    Long lA0C15 = null;
                    Long lA0C16 = null;
                    HashMap map = null;
                    Integer numA0B7 = null;
                    ArrayList arrayList = null;
                    ArrayList arrayList2 = null;
                    while (true) {
                        C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
                        byte b6 = c58942lEA0h6.A00;
                        if (b6 == 0) {
                            abstractC30253EFc.A0p();
                            H52 h52 = new H52();
                            h52.threadKey = c35827H3rA00;
                            h52.amendedMessageId = strA0l3;
                            h52.timestamp = lA0C12;
                            h52.actorFbId = lA0C13;
                            h52.mutation = fEnA042;
                            h52.amendedMessageSenderId = lA0C14;
                            h52.irisSeqId = lA0C15;
                            h52.tqSeqId = lA0C16;
                            h52.requestContext = map;
                            h52.randomNonce = numA0B7;
                            h52.irisTags = arrayList;
                            h52.metaTags = arrayList2;
                            h52.actionType = enumC32539FOp;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H52.A00(h52);
                            return h52;
                        }
                        short s7 = c58942lEA0h6.A03;
                        if (s7 != 1000) {
                            if (s7 != 1012) {
                                if (s7 != 1013) {
                                    switch (s7) {
                                        case 1:
                                            if (b6 == 12) {
                                                c35827H3rA00 = C35827H3r.A00(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b6);
                                                break;
                                            }
                                        case 2:
                                            if (b6 == 11) {
                                                strA0l3 = abstractC30253EFc.A0l();
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b6);
                                                break;
                                            }
                                        case 3:
                                            if (b6 == 10) {
                                                lA0C12 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b6);
                                                break;
                                            }
                                        case 4:
                                            if (b6 == 10) {
                                                lA0C13 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b6);
                                                break;
                                            }
                                        case 5:
                                            if (b6 == 12) {
                                                fEnA042 = H08.A04(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b6);
                                                break;
                                            }
                                        case 6:
                                            if (b6 == 10) {
                                                lA0C14 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b6);
                                                break;
                                            }
                                        default:
                                            switch (s7) {
                                                case 1015:
                                                    if (b6 == 15) {
                                                        int i6 = abstractC30253EFc.A0i().A01;
                                                        arrayList = new ArrayList(Math.max(0, i6));
                                                        if (i6 < 0) {
                                                            break;
                                                        } else {
                                                            for (int i7 = 0; i7 < i6; i7++) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList);
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b6);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b6 == 15) {
                                                        int i8 = abstractC30253EFc.A0i().A01;
                                                        arrayList2 = new ArrayList(Math.max(0, i8));
                                                        if (i8 < 0) {
                                                            break;
                                                        } else {
                                                            for (int i9 = 0; i9 < i8; i9++) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList2);
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b6);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b6 == 10) {
                                                        lA0C16 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b6);
                                                        break;
                                                    }
                                                case 1018:
                                                    if (b6 == 8) {
                                                        if (abstractC30253EFc.A0f() != 0) {
                                                            enumC32539FOp = null;
                                                            break;
                                                        } else {
                                                            enumC32539FOp = EnumC32539FOp.A01;
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b6);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b6);
                                                    break;
                                            }
                                    }
                                } else if (b6 == 8) {
                                    numA0B7 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b6);
                                }
                            } else if (b6 == 13) {
                                int i10 = abstractC30253EFc.A0j().A02;
                                map = new HashMap(Math.max(0, i10 * 2));
                                if (i10 >= 0) {
                                    for (int i11 = 0; i11 < i10; i11++) {
                                        AbstractC30253EFc.A0O(abstractC30253EFc, map);
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b6);
                            }
                        } else if (b6 == 10) {
                            lA0C15 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b6);
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (c58942lE.A00 == A0B.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F12 = null;
                    byte[] bArrA17 = null;
                    Long lA0C17 = null;
                    Long lA0C18 = null;
                    HashMap mapA1I6 = null;
                    Integer numA0B8 = null;
                    ArrayList arrayListA1F13 = null;
                    while (true) {
                        C58942lE c58942lEA0h7 = abstractC30253EFc.A0h();
                        byte b7 = c58942lEA0h7.A00;
                        if (b7 == 0) {
                            abstractC30253EFc.A0p();
                            C35801H2r c35801H2r = new C35801H2r();
                            c35801H2r.payload = bArrA17;
                            c35801H2r.irisSeqId = lA0C17;
                            c35801H2r.tqSeqId = lA0C18;
                            c35801H2r.requestContext = mapA1I6;
                            c35801H2r.randomNonce = numA0B8;
                            c35801H2r.irisTags = arrayListA1F13;
                            c35801H2r.metaTags = arrayListA1F12;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            h30 = c35801H2r;
                            if (bArrA17 == null) {
                                throw FEj.A01(c35801H2r, "Required field 'payload' was not present! Struct: ");
                            }
                        } else {
                            short s8 = c58942lEA0h7.A03;
                            if (s8 != 1) {
                                if (s8 != 1000) {
                                    int i12 = 0;
                                    if (s8 != 1012) {
                                        if (s8 != 1013) {
                                            switch (s8) {
                                                case 1015:
                                                    if (b7 == 15) {
                                                        int iA0712 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F13 = ECK.A1F(iA0712);
                                                        if (iA0712 < 0) {
                                                            break;
                                                        } else {
                                                            while (i12 < iA0712) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F13);
                                                                i12++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b7);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b7 == 15) {
                                                        int iA0713 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F12 = ECK.A1F(iA0713);
                                                        if (iA0713 < 0) {
                                                            break;
                                                        } else {
                                                            while (i12 < iA0713) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F12);
                                                                i12++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b7);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b7 == 10) {
                                                        lA0C18 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b7);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b7);
                                                    break;
                                            }
                                        } else if (b7 == 8) {
                                            numA0B8 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b7);
                                        }
                                    } else if (b7 == 13) {
                                        int iA066 = AbstractC30253EFc.A06(abstractC30253EFc);
                                        mapA1I6 = ECK.A1I(iA066);
                                        if (iA066 >= 0) {
                                            while (i12 < iA066) {
                                                AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I6);
                                                i12++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b7);
                                    }
                                } else if (b7 == 10) {
                                    lA0C17 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b7);
                                }
                            } else if (b7 == 11) {
                                bArrA17 = abstractC30253EFc.A17();
                            } else {
                                TIF.A00(abstractC30253EFc, b7);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                if (c58942lE.A00 == A0a.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F14 = null;
                    byte[] bArrA172 = null;
                    Long lA0C19 = null;
                    Integer numA0B9 = null;
                    FPY fpy = null;
                    Long lA0C20 = null;
                    Long lA0C21 = null;
                    Long lA0C22 = null;
                    HashMap mapA1I7 = null;
                    Integer numA0B10 = null;
                    ArrayList arrayListA1F15 = null;
                    while (true) {
                        C58942lE c58942lEA0h8 = abstractC30253EFc.A0h();
                        byte b8 = c58942lEA0h8.A00;
                        if (b8 == 0) {
                            abstractC30253EFc.A0p();
                            H3P h3p = new H3P();
                            h3p.payload = bArrA172;
                            h3p.timestamp = lA0C19;
                            h3p.type = numA0B9;
                            h3p.priority = fpy;
                            h3p.actorFbid = lA0C20;
                            h3p.irisSeqId = lA0C21;
                            h3p.tqSeqId = lA0C22;
                            h3p.requestContext = mapA1I7;
                            h3p.randomNonce = numA0B10;
                            h3p.irisTags = arrayListA1F15;
                            h3p.metaTags = arrayListA1F14;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (bArrA172 == null) {
                                throw FEj.A02(h3p, "Required field 'payload' was not present! Struct: ");
                            }
                            if (numA0B9 == null) {
                                throw FEj.A02(h3p, "Required field 'type' was not present! Struct: ");
                            }
                            return h3p;
                        }
                        short s9 = c58942lEA0h8.A03;
                        if (s9 != 1) {
                            if (s9 != 2) {
                                if (s9 != 3) {
                                    if (s9 != 4) {
                                        if (s9 != 5) {
                                            if (s9 != 1000) {
                                                int i13 = 0;
                                                if (s9 != 1012) {
                                                    if (s9 != 1013) {
                                                        switch (s9) {
                                                            case 1015:
                                                                if (b8 == 15) {
                                                                    int iA0714 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                    arrayListA1F15 = ECK.A1F(iA0714);
                                                                    if (iA0714 < 0) {
                                                                        break;
                                                                    } else {
                                                                        while (i13 < iA0714) {
                                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F15);
                                                                            i13++;
                                                                        }
                                                                        break;
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b8);
                                                                    break;
                                                                }
                                                            case 1016:
                                                                if (b8 == 15) {
                                                                    int iA0715 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                    arrayListA1F14 = ECK.A1F(iA0715);
                                                                    if (iA0715 < 0) {
                                                                        break;
                                                                    } else {
                                                                        while (i13 < iA0715) {
                                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F14);
                                                                            i13++;
                                                                        }
                                                                        break;
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b8);
                                                                    break;
                                                                }
                                                            case 1017:
                                                                if (b8 == 10) {
                                                                    lA0C22 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                    break;
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b8);
                                                                    break;
                                                                }
                                                            default:
                                                                TIF.A00(abstractC30253EFc, b8);
                                                                break;
                                                        }
                                                    } else if (b8 == 8) {
                                                        numA0B10 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b8);
                                                    }
                                                } else if (b8 == 13) {
                                                    int iA067 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                    mapA1I7 = ECK.A1I(iA067);
                                                    if (iA067 < 0) {
                                                        break;
                                                    } else {
                                                        while (i13 < iA067) {
                                                            AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I7);
                                                            i13++;
                                                        }
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b8);
                                                }
                                            } else if (b8 == 10) {
                                                lA0C21 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b8);
                                            }
                                        } else if (b8 == 10) {
                                            lA0C20 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b8);
                                        }
                                    } else if (b8 == 8) {
                                        int iA0f2 = abstractC30253EFc.A0f();
                                        fpy = iA0f2 != 0 ? iA0f2 != 1 ? iA0f2 != 2 ? null : FPY.HIGH : FPY.LOW : FPY.NORMAL;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b8);
                                    }
                                } else if (b8 == 8) {
                                    numA0B9 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                }
                            } else if (b8 == 10) {
                                lA0C19 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b8);
                            }
                        } else if (b8 == 11) {
                            bArrA172 = abstractC30253EFc.A17();
                        } else {
                            TIF.A00(abstractC30253EFc, b8);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 44:
                if (c58942lE.A00 == A0N.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList3 = null;
                    C35827H3r c35827H3rA002 = null;
                    ArrayList arrayList4 = null;
                    String strA0l4 = null;
                    C35861H4z c35861H4zA00 = null;
                    ArrayList arrayList5 = null;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    C35855H4t c35855H4tA00 = null;
                    Long lA0C23 = null;
                    Long lA0C24 = null;
                    HashMap map2 = null;
                    Integer numA0B11 = null;
                    ArrayList arrayList8 = null;
                    while (true) {
                        C58942lE c58942lEA0h9 = abstractC30253EFc.A0h();
                        byte b9 = c58942lEA0h9.A00;
                        if (b9 == 0) {
                            abstractC30253EFc.A0p();
                            C35811H3b c35811H3b = new C35811H3b();
                            c35811H3b.threadKey = c35827H3rA002;
                            c35811H3b.historyMessages = arrayList4;
                            c35811H3b.coreGraphFolder = strA0l4;
                            c35811H3b.metadataSync = c35861H4zA00;
                            c35811H3b.serializedMessagingEmails = arrayList5;
                            c35811H3b.serializedMessages = arrayList6;
                            c35811H3b.viewerFields = arrayList7;
                            c35811H3b.participantInfo = c35855H4tA00;
                            c35811H3b.irisSeqId = lA0C23;
                            c35811H3b.tqSeqId = lA0C24;
                            c35811H3b.requestContext = map2;
                            c35811H3b.randomNonce = numA0B11;
                            c35811H3b.irisTags = arrayList8;
                            c35811H3b.metaTags = arrayList3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            h30 = c35811H3b;
                            if (c35827H3rA002 == null) {
                                throw FEj.A01(c35811H3b, "Required field 'threadKey' was not present! Struct: ");
                            }
                        } else {
                            short s10 = c58942lEA0h9.A03;
                            if (s10 != 1000) {
                                int i14 = 0;
                                if (s10 != 1012) {
                                    if (s10 != 1013) {
                                        switch (s10) {
                                            case 1:
                                                if (b9 == 12) {
                                                    c35827H3rA002 = C35827H3r.A00(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b9);
                                                    break;
                                                }
                                            case 2:
                                                if (b9 == 15) {
                                                    int i15 = abstractC30253EFc.A0i().A01;
                                                    arrayList4 = new ArrayList(Math.max(0, i15));
                                                    if (i15 < 0) {
                                                        break;
                                                    } else {
                                                        while (i14 < i15) {
                                                            C32394FEw c32394FEw = new C32394FEw();
                                                            c32394FEw.A08(abstractC30253EFc);
                                                            arrayList4.add(c32394FEw);
                                                            i14++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b9);
                                                    break;
                                                }
                                            case 3:
                                                if (b9 == 11) {
                                                    strA0l4 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b9);
                                                    break;
                                                }
                                            case 4:
                                                if (b9 == 12) {
                                                    c35861H4zA00 = C35861H4z.A00(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b9);
                                                    break;
                                                }
                                            case 5:
                                                if (b9 == 15) {
                                                    int i16 = abstractC30253EFc.A0i().A01;
                                                    arrayList5 = new ArrayList(Math.max(0, i16));
                                                    if (i16 < 0) {
                                                        break;
                                                    } else {
                                                        while (i14 < i16) {
                                                            arrayList5.add(abstractC30253EFc.A17());
                                                            i14++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b9);
                                                    break;
                                                }
                                            case 6:
                                                if (b9 == 15) {
                                                    int i17 = abstractC30253EFc.A0i().A01;
                                                    arrayList6 = new ArrayList(Math.max(0, i17));
                                                    if (i17 < 0) {
                                                        break;
                                                    } else {
                                                        while (i14 < i17) {
                                                            arrayList6.add(abstractC30253EFc.A17());
                                                            i14++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b9);
                                                    break;
                                                }
                                            case 7:
                                                if (b9 == 15) {
                                                    int i18 = abstractC30253EFc.A0i().A01;
                                                    arrayList7 = new ArrayList(Math.max(0, i18));
                                                    if (i18 < 0) {
                                                        break;
                                                    } else {
                                                        while (i14 < i18) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayList7);
                                                            i14++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b9);
                                                    break;
                                                }
                                            case 8:
                                                if (b9 == 12) {
                                                    c35855H4tA00 = C35855H4t.A00(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b9);
                                                    break;
                                                }
                                            default:
                                                switch (s10) {
                                                    case 1015:
                                                        if (b9 == 15) {
                                                            int i19 = abstractC30253EFc.A0i().A01;
                                                            arrayList8 = new ArrayList(Math.max(0, i19));
                                                            if (i19 < 0) {
                                                                break;
                                                            } else {
                                                                while (i14 < i19) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayList8);
                                                                    i14++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                            break;
                                                        }
                                                    case 1016:
                                                        if (b9 == 15) {
                                                            int i20 = abstractC30253EFc.A0i().A01;
                                                            arrayList3 = new ArrayList(Math.max(0, i20));
                                                            if (i20 < 0) {
                                                                break;
                                                            } else {
                                                                while (i14 < i20) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayList3);
                                                                    i14++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                            break;
                                                        }
                                                    case 1017:
                                                        if (b9 == 10) {
                                                            lA0C24 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b9);
                                                        break;
                                                }
                                        }
                                    } else if (b9 == 8) {
                                        numA0B11 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b9);
                                    }
                                } else if (b9 == 13) {
                                    int i21 = abstractC30253EFc.A0j().A02;
                                    map2 = new HashMap(Math.max(0, i21 * 2));
                                    if (i21 >= 0) {
                                        while (i14 < i21) {
                                            AbstractC30253EFc.A0O(abstractC30253EFc, map2);
                                            i14++;
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b9);
                                }
                            } else if (b9 == 10) {
                                lA0C23 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b9);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 45:
                if (c58942lE.A00 == A0O.A00) {
                    return C35861H4z.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 46:
                if (c58942lE.A00 == A0C.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F16 = null;
                    Integer numA0B12 = null;
                    Boolean boolA09 = null;
                    String strA0l5 = null;
                    String strA0l6 = null;
                    Integer numA0B13 = null;
                    Long lA0C25 = null;
                    Long lA0C26 = null;
                    HashMap mapA1I8 = null;
                    Integer numA0B14 = null;
                    ArrayList arrayListA1F17 = null;
                    while (true) {
                        C58942lE c58942lEA0h10 = abstractC30253EFc.A0h();
                        byte b10 = c58942lEA0h10.A00;
                        if (b10 == 0) {
                            abstractC30253EFc.A0p();
                            H3N h3n = new H3N();
                            h3n.fbType = numA0B12;
                            h3n.onTemporaryTestUDB = boolA09;
                            h3n.logicalGroup = strA0l5;
                            h3n.ownershipToken = strA0l6;
                            h3n.accountStatusUserType = numA0B13;
                            h3n.irisSeqId = lA0C25;
                            h3n.tqSeqId = lA0C26;
                            h3n.requestContext = mapA1I8;
                            h3n.randomNonce = numA0B14;
                            h3n.irisTags = arrayListA1F17;
                            h3n.metaTags = arrayListA1F16;
                            c35804H2u = h3n;
                            break;
                        } else {
                            short s11 = c58942lEA0h10.A03;
                            if (s11 != 1) {
                                if (s11 != 2) {
                                    if (s11 != 3) {
                                        if (s11 != 4) {
                                            if (s11 != 5) {
                                                if (s11 != 1000) {
                                                    int i22 = 0;
                                                    if (s11 != 1012) {
                                                        if (s11 != 1013) {
                                                            switch (s11) {
                                                                case 1015:
                                                                    if (b10 == 15) {
                                                                        int iA0716 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                        arrayListA1F17 = ECK.A1F(iA0716);
                                                                        if (iA0716 < 0) {
                                                                            break;
                                                                        } else {
                                                                            while (i22 < iA0716) {
                                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F17);
                                                                                i22++;
                                                                            }
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b10);
                                                                        break;
                                                                    }
                                                                case 1016:
                                                                    if (b10 == 15) {
                                                                        int iA0717 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                        arrayListA1F16 = ECK.A1F(iA0717);
                                                                        if (iA0717 < 0) {
                                                                            break;
                                                                        } else {
                                                                            while (i22 < iA0717) {
                                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F16);
                                                                                i22++;
                                                                            }
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b10);
                                                                        break;
                                                                    }
                                                                case 1017:
                                                                    if (b10 == 10) {
                                                                        lA0C26 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                        break;
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b10);
                                                                        break;
                                                                    }
                                                                default:
                                                                    TIF.A00(abstractC30253EFc, b10);
                                                                    break;
                                                            }
                                                        } else if (b10 == 8) {
                                                            numA0B14 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b10);
                                                        }
                                                    } else if (b10 == 13) {
                                                        int iA068 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                        mapA1I8 = ECK.A1I(iA068);
                                                        if (iA068 >= 0) {
                                                            while (i22 < iA068) {
                                                                AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I8);
                                                                i22++;
                                                            }
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b10);
                                                    }
                                                } else if (b10 == 10) {
                                                    lA0C25 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b10);
                                                }
                                            } else if (b10 == 8) {
                                                numA0B13 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b10);
                                            }
                                        } else if (b10 == 11) {
                                            strA0l6 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                        }
                                    } else if (b10 == 11) {
                                        strA0l5 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b10);
                                    }
                                } else if (b10 == 2) {
                                    boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b10);
                                }
                            } else if (b10 == 8) {
                                numA0B12 = AbstractC30253EFc.A0B(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b10);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 47:
                if (c58942lE.A00 == A0l.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList9 = null;
                    C35827H3r c35827H3rA003 = null;
                    String strA0l7 = null;
                    FEn fEnA043 = null;
                    Long lA0C27 = null;
                    Long lA0C28 = null;
                    String strA0l8 = null;
                    C56612SLn c56612SLnA05 = null;
                    Long lA0C29 = null;
                    Long lA0C30 = null;
                    HashMap map3 = null;
                    Integer numA0B15 = null;
                    ArrayList arrayList10 = null;
                    ArrayList arrayList11 = null;
                    while (true) {
                        C58942lE c58942lEA0h11 = abstractC30253EFc.A0h();
                        byte b11 = c58942lEA0h11.A00;
                        if (b11 == 0) {
                            abstractC30253EFc.A0p();
                            H57 h57 = new H57();
                            h57.threadKey = c35827H3rA003;
                            h57.messageId = strA0l7;
                            h57.mutation = fEnA043;
                            h57.actorFbId = lA0C27;
                            h57.actionTimestamp = lA0C28;
                            h57.offlineThreadingId = strA0l8;
                            h57.folderId = c56612SLnA05;
                            h57.irisSeqId = lA0C29;
                            h57.tqSeqId = lA0C30;
                            h57.requestContext = map3;
                            h57.randomNonce = numA0B15;
                            h57.irisTags = arrayList10;
                            h57.metaTags = arrayList11;
                            h57.attachments = arrayList9;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H57.A00(h57);
                            return h57;
                        }
                        short s12 = c58942lEA0h11.A03;
                        if (s12 != 1000) {
                            int i23 = 0;
                            if (s12 != 1012) {
                                if (s12 != 1013) {
                                    switch (s12) {
                                        case 1:
                                            if (b11 == 12) {
                                                c35827H3rA003 = C35827H3r.A00(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b11);
                                                break;
                                            }
                                        case 2:
                                            if (b11 == 11) {
                                                strA0l7 = abstractC30253EFc.A0l();
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b11);
                                                break;
                                            }
                                        case 3:
                                            if (b11 == 12) {
                                                fEnA043 = H08.A04(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b11);
                                                break;
                                            }
                                        case 4:
                                            if (b11 == 10) {
                                                lA0C27 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b11);
                                                break;
                                            }
                                        case 5:
                                            if (b11 == 10) {
                                                lA0C28 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b11);
                                                break;
                                            }
                                        case 6:
                                            if (b11 == 11) {
                                                strA0l8 = abstractC30253EFc.A0l();
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b11);
                                                break;
                                            }
                                        case 7:
                                            if (b11 == 12) {
                                                c56612SLnA05 = H08.A05(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b11);
                                                break;
                                            }
                                        default:
                                            switch (s12) {
                                                case 1015:
                                                    if (b11 == 15) {
                                                        int i24 = abstractC30253EFc.A0i().A01;
                                                        arrayList10 = new ArrayList(Math.max(0, i24));
                                                        if (i24 < 0) {
                                                            break;
                                                        } else {
                                                            while (i23 < i24) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList10);
                                                                i23++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b11);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b11 == 15) {
                                                        int i25 = abstractC30253EFc.A0i().A01;
                                                        arrayList11 = new ArrayList(Math.max(0, i25));
                                                        if (i25 < 0) {
                                                            break;
                                                        } else {
                                                            while (i23 < i25) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList11);
                                                                i23++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b11);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b11 == 10) {
                                                        lA0C30 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b11);
                                                        break;
                                                    }
                                                case 1018:
                                                    if (b11 == 15) {
                                                        int i26 = abstractC30253EFc.A0i().A01;
                                                        arrayList9 = new ArrayList(Math.max(0, i26));
                                                        if (i26 < 0) {
                                                            break;
                                                        } else {
                                                            while (i23 < i26) {
                                                                arrayList9.add(H5F.A00(abstractC30253EFc));
                                                                i23++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b11);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                            }
                                    }
                                } else if (b11 == 8) {
                                    numA0B15 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b11);
                                }
                            } else if (b11 == 13) {
                                int i27 = abstractC30253EFc.A0j().A02;
                                map3 = new HashMap(Math.max(0, i27 * 2));
                                if (i27 >= 0) {
                                    while (i23 < i27) {
                                        AbstractC30253EFc.A0O(abstractC30253EFc, map3);
                                        i23++;
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b11);
                            }
                        } else if (b11 == 10) {
                            lA0C29 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b11);
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (c58942lE.A00 == A0W.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList12 = null;
                    Boolean boolA092 = null;
                    C35827H3r c35827H3rA004 = null;
                    String strA0l9 = null;
                    Long lA0C31 = null;
                    Long lA0C32 = null;
                    ArrayList arrayList13 = null;
                    ArrayList arrayList14 = null;
                    Long lA0C33 = null;
                    Long lA0C34 = null;
                    HashMap mapA1I9 = null;
                    Integer numA0B16 = null;
                    ArrayList arrayList15 = null;
                    while (true) {
                        C58942lE c58942lEA0h12 = abstractC30253EFc.A0h();
                        byte b12 = c58942lEA0h12.A00;
                        if (b12 == 0) {
                            abstractC30253EFc.A0p();
                            H54 h54 = new H54();
                            h54.requiresFanout = boolA092;
                            h54.threadKey = c35827H3rA004;
                            h54.messageID = strA0l9;
                            h54.actorFbid = lA0C31;
                            h54.actionTimestamp = lA0C32;
                            h54.tagsToAdd = arrayList13;
                            h54.tagsToDelete = arrayList14;
                            h54.irisSeqId = lA0C33;
                            h54.tqSeqId = lA0C34;
                            h54.requestContext = mapA1I9;
                            h54.randomNonce = numA0B16;
                            h54.irisTags = arrayList15;
                            h54.metaTags = arrayList12;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H54.A00(h54);
                            return h54;
                        }
                        short s13 = c58942lEA0h12.A03;
                        if (s13 != 1000) {
                            int i28 = 0;
                            if (s13 != 1012) {
                                if (s13 != 1013) {
                                    switch (s13) {
                                        case 1:
                                            if (b12 == 2) {
                                                boolA092 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b12);
                                                break;
                                            }
                                        case 2:
                                            if (b12 == 12) {
                                                c35827H3rA004 = C35827H3r.A00(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b12);
                                                break;
                                            }
                                        case 3:
                                            if (b12 == 11) {
                                                strA0l9 = abstractC30253EFc.A0l();
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b12);
                                                break;
                                            }
                                        case 4:
                                            if (b12 == 10) {
                                                lA0C31 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b12);
                                                break;
                                            }
                                        case 5:
                                            if (b12 == 10) {
                                                lA0C32 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b12);
                                                break;
                                            }
                                        case 6:
                                            if (b12 == 15) {
                                                int i29 = abstractC30253EFc.A0i().A01;
                                                arrayList13 = new ArrayList(Math.max(0, i29));
                                                if (i29 < 0) {
                                                    break;
                                                } else {
                                                    while (i28 < i29) {
                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList13);
                                                        i28++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b12);
                                                break;
                                            }
                                        case 7:
                                            if (b12 == 15) {
                                                int i30 = abstractC30253EFc.A0i().A01;
                                                arrayList14 = new ArrayList(Math.max(0, i30));
                                                if (i30 < 0) {
                                                    break;
                                                } else {
                                                    while (i28 < i30) {
                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList14);
                                                        i28++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b12);
                                                break;
                                            }
                                        default:
                                            switch (s13) {
                                                case 1015:
                                                    if (b12 == 15) {
                                                        int i31 = abstractC30253EFc.A0i().A01;
                                                        arrayList15 = new ArrayList(Math.max(0, i31));
                                                        if (i31 < 0) {
                                                            break;
                                                        } else {
                                                            while (i28 < i31) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList15);
                                                                i28++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b12 == 15) {
                                                        int i32 = abstractC30253EFc.A0i().A01;
                                                        arrayList12 = new ArrayList(Math.max(0, i32));
                                                        if (i32 < 0) {
                                                            break;
                                                        } else {
                                                            while (i28 < i32) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList12);
                                                                i28++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b12 == 10) {
                                                        lA0C34 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b12);
                                                    break;
                                            }
                                    }
                                } else if (b12 == 8) {
                                    numA0B16 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b12);
                                }
                            } else if (b12 == 13) {
                                int iA069 = AbstractC30253EFc.A06(abstractC30253EFc);
                                mapA1I9 = ECK.A1I(iA069);
                                if (iA069 >= 0) {
                                    while (i28 < iA069) {
                                        AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I9);
                                        i28++;
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b12);
                            }
                        } else if (b12 == 10) {
                            lA0C33 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b12);
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 49:
                if (c58942lE.A00 == A0q.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F18 = null;
                    C35827H3r c35827H3rA005 = null;
                    Long lA0C35 = null;
                    byte[] bArrA173 = null;
                    H4S h4s = null;
                    Long lA0C36 = null;
                    Long lA0C37 = null;
                    HashMap mapA1I10 = null;
                    Integer numA0B17 = null;
                    ArrayList arrayListA1F19 = null;
                    while (true) {
                        C58942lE c58942lEA0h13 = abstractC30253EFc.A0h();
                        byte b13 = c58942lEA0h13.A00;
                        if (b13 == 0) {
                            abstractC30253EFc.A0p();
                            H3I h3i = new H3I();
                            h3i.threadKey = c35827H3rA005;
                            h3i.checkpointSeqId = lA0C35;
                            h3i.threadMetadataBlob = bArrA173;
                            h3i.botThreadInfo = h4s;
                            h3i.irisSeqId = lA0C36;
                            h3i.tqSeqId = lA0C37;
                            h3i.requestContext = mapA1I10;
                            h3i.randomNonce = numA0B17;
                            h3i.irisTags = arrayListA1F19;
                            h3i.metaTags = arrayListA1F18;
                            c35804H2u = h3i;
                            break;
                        } else {
                            short s14 = c58942lEA0h13.A03;
                            if (s14 != 1) {
                                if (s14 != 2) {
                                    if (s14 != 3) {
                                        if (s14 != 4) {
                                            if (s14 != 1000) {
                                                int i33 = 0;
                                                if (s14 != 1012) {
                                                    if (s14 != 1013) {
                                                        switch (s14) {
                                                            case 1015:
                                                                if (b13 == 15) {
                                                                    int iA0718 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                    arrayListA1F19 = ECK.A1F(iA0718);
                                                                    if (iA0718 < 0) {
                                                                        break;
                                                                    } else {
                                                                        while (i33 < iA0718) {
                                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F19);
                                                                            i33++;
                                                                        }
                                                                        break;
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b13);
                                                                    break;
                                                                }
                                                            case 1016:
                                                                if (b13 == 15) {
                                                                    int iA0719 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                    arrayListA1F18 = ECK.A1F(iA0719);
                                                                    if (iA0719 < 0) {
                                                                        break;
                                                                    } else {
                                                                        while (i33 < iA0719) {
                                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F18);
                                                                            i33++;
                                                                        }
                                                                        break;
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b13);
                                                                    break;
                                                                }
                                                            case 1017:
                                                                if (b13 == 10) {
                                                                    lA0C37 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                    break;
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b13);
                                                                    break;
                                                                }
                                                            default:
                                                                TIF.A00(abstractC30253EFc, b13);
                                                                break;
                                                        }
                                                    } else if (b13 == 8) {
                                                        numA0B17 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b13);
                                                    }
                                                } else if (b13 == 13) {
                                                    int iA0610 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                    mapA1I10 = ECK.A1I(iA0610);
                                                    if (iA0610 >= 0) {
                                                        while (i33 < iA0610) {
                                                            AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I10);
                                                            i33++;
                                                        }
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b13);
                                                }
                                            } else if (b13 == 10) {
                                                lA0C36 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b13);
                                            }
                                        } else if (b13 == 12) {
                                            abstractC30253EFc.A0o();
                                            Boolean boolA093 = null;
                                            Long lA0C38 = null;
                                            Boolean boolA094 = null;
                                            Long lA0C39 = null;
                                            while (true) {
                                                C58942lE c58942lEA0h14 = abstractC30253EFc.A0h();
                                                byte b14 = c58942lEA0h14.A00;
                                                if (b14 == 0) {
                                                    abstractC30253EFc.A0p();
                                                    h4s = new H4S();
                                                    h4s.savingMessages = boolA093;
                                                    h4s.transitionTimestamp = lA0C38;
                                                    h4s.isHumanMode = boolA094;
                                                    h4s.lastSeqIdOnHmpsRevert = lA0C39;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    H4S.A00(h4s);
                                                } else {
                                                    short s15 = c58942lEA0h14.A03;
                                                    if (s15 != 1) {
                                                        if (s15 != 2) {
                                                            if (s15 != 3) {
                                                                if (s15 == 4 && b14 == 10) {
                                                                    lA0C39 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b14);
                                                                }
                                                            } else if (b14 == 2) {
                                                                boolA094 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b14);
                                                            }
                                                        } else if (b14 == 10) {
                                                            lA0C38 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b14);
                                                        }
                                                    } else if (b14 == 2) {
                                                        boolA093 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b14);
                                                    }
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b13);
                                        }
                                    } else if (b13 == 11) {
                                        bArrA173 = abstractC30253EFc.A17();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                    }
                                } else if (b13 == 10) {
                                    lA0C35 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b13);
                                }
                            } else if (b13 == 12) {
                                c35827H3rA005 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b13);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                if (c58942lE.A00 == A0u.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F20 = null;
                    C35827H3r c35827H3rA006 = null;
                    Long lA0C40 = null;
                    Long lA0C41 = null;
                    Long lA0C42 = null;
                    HashMap mapA1I11 = null;
                    Integer numA0B18 = null;
                    ArrayList arrayListA1F21 = null;
                    while (true) {
                        C58942lE c58942lEA0h15 = abstractC30253EFc.A0h();
                        byte b15 = c58942lEA0h15.A00;
                        if (b15 == 0) {
                            abstractC30253EFc.A0p();
                            H35 h35 = new H35();
                            h35.threadKey = c35827H3rA006;
                            h35.watermarkMs = lA0C40;
                            h35.irisSeqId = lA0C41;
                            h35.tqSeqId = lA0C42;
                            h35.requestContext = mapA1I11;
                            h35.randomNonce = numA0B18;
                            h35.irisTags = arrayListA1F21;
                            h35.metaTags = arrayListA1F20;
                            c35804H2u = h35;
                            break;
                        } else {
                            short s16 = c58942lEA0h15.A03;
                            if (s16 != 1) {
                                if (s16 != 2) {
                                    if (s16 != 1000) {
                                        int i34 = 0;
                                        if (s16 != 1012) {
                                            if (s16 != 1013) {
                                                switch (s16) {
                                                    case 1015:
                                                        if (b15 == 15) {
                                                            int iA0720 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F21 = ECK.A1F(iA0720);
                                                            if (iA0720 < 0) {
                                                                break;
                                                            } else {
                                                                while (i34 < iA0720) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F21);
                                                                    i34++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b15);
                                                            break;
                                                        }
                                                    case 1016:
                                                        if (b15 == 15) {
                                                            int iA0721 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F20 = ECK.A1F(iA0721);
                                                            if (iA0721 < 0) {
                                                                break;
                                                            } else {
                                                                while (i34 < iA0721) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F20);
                                                                    i34++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b15);
                                                            break;
                                                        }
                                                    case 1017:
                                                        if (b15 == 10) {
                                                            lA0C42 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b15);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b15);
                                                        break;
                                                }
                                            } else if (b15 == 8) {
                                                numA0B18 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b15);
                                            }
                                        } else if (b15 == 13) {
                                            int iA0611 = AbstractC30253EFc.A06(abstractC30253EFc);
                                            mapA1I11 = ECK.A1I(iA0611);
                                            if (iA0611 >= 0) {
                                                while (i34 < iA0611) {
                                                    AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I11);
                                                    i34++;
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b15);
                                        }
                                    } else if (b15 == 10) {
                                        lA0C41 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b15);
                                    }
                                } else if (b15 == 10) {
                                    lA0C40 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b15);
                                }
                            } else if (b15 == 12) {
                                c35827H3rA006 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b15);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 51:
                if (c58942lE.A00 == A0Z.A00) {
                    return H5J.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 52:
                if (c58942lE.A00 == A0H.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F22 = null;
                    C35827H3r c35827H3rA007 = null;
                    Long lA0C43 = null;
                    Long lA0C44 = null;
                    HashMap mapA1I12 = null;
                    Integer numA0B19 = null;
                    ArrayList arrayListA1F23 = null;
                    while (true) {
                        C58942lE c58942lEA0h16 = abstractC30253EFc.A0h();
                        byte b16 = c58942lEA0h16.A00;
                        if (b16 == 0) {
                            abstractC30253EFc.A0p();
                            C35802H2s c35802H2s = new C35802H2s();
                            c35802H2s.threadKey = c35827H3rA007;
                            c35802H2s.irisSeqId = lA0C43;
                            c35802H2s.tqSeqId = lA0C44;
                            c35802H2s.requestContext = mapA1I12;
                            c35802H2s.randomNonce = numA0B19;
                            c35802H2s.irisTags = arrayListA1F23;
                            c35802H2s.metaTags = arrayListA1F22;
                            c35804H2u = c35802H2s;
                            break;
                        } else {
                            short s17 = c58942lEA0h16.A03;
                            if (s17 != 1) {
                                if (s17 != 1000) {
                                    int i35 = 0;
                                    if (s17 != 1012) {
                                        if (s17 != 1013) {
                                            switch (s17) {
                                                case 1015:
                                                    if (b16 == 15) {
                                                        int iA0722 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F23 = ECK.A1F(iA0722);
                                                        if (iA0722 < 0) {
                                                            break;
                                                        } else {
                                                            while (i35 < iA0722) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F23);
                                                                i35++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b16);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b16 == 15) {
                                                        int iA0723 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F22 = ECK.A1F(iA0723);
                                                        if (iA0723 < 0) {
                                                            break;
                                                        } else {
                                                            while (i35 < iA0723) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F22);
                                                                i35++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b16);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b16 == 10) {
                                                        lA0C44 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b16);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b16);
                                                    break;
                                            }
                                        } else if (b16 == 8) {
                                            numA0B19 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b16);
                                        }
                                    } else if (b16 == 13) {
                                        int iA0612 = AbstractC30253EFc.A06(abstractC30253EFc);
                                        mapA1I12 = ECK.A1I(iA0612);
                                        if (iA0612 >= 0) {
                                            while (i35 < iA0612) {
                                                AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I12);
                                                i35++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b16);
                                    }
                                } else if (b16 == 10) {
                                    lA0C43 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b16);
                                }
                            } else if (b16 == 12) {
                                c35827H3rA007 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b16);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 53:
                if (c58942lE.A00 == A0P.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F24 = null;
                    C35827H3r c35827H3rA008 = null;
                    Boolean boolA095 = null;
                    Long lA0C45 = null;
                    Long lA0C46 = null;
                    Long lA0C47 = null;
                    HashMap mapA1I13 = null;
                    Integer numA0B20 = null;
                    ArrayList arrayListA1F25 = null;
                    while (true) {
                        C58942lE c58942lEA0h17 = abstractC30253EFc.A0h();
                        byte b17 = c58942lEA0h17.A00;
                        if (b17 == 0) {
                            abstractC30253EFc.A0p();
                            H38 h38 = new H38();
                            h38.threadKey = c35827H3rA008;
                            h38.marked = boolA095;
                            h38.actorFbId = lA0C45;
                            h38.irisSeqId = lA0C46;
                            h38.tqSeqId = lA0C47;
                            h38.requestContext = mapA1I13;
                            h38.randomNonce = numA0B20;
                            h38.irisTags = arrayListA1F25;
                            h38.metaTags = arrayListA1F24;
                            c35804H2u = h38;
                            break;
                        } else {
                            short s18 = c58942lEA0h17.A03;
                            if (s18 != 1) {
                                if (s18 != 2) {
                                    if (s18 != 3) {
                                        if (s18 != 1000) {
                                            int i36 = 0;
                                            if (s18 != 1012) {
                                                if (s18 != 1013) {
                                                    switch (s18) {
                                                        case 1015:
                                                            if (b17 == 15) {
                                                                int iA0724 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1F25 = ECK.A1F(iA0724);
                                                                if (iA0724 < 0) {
                                                                    break;
                                                                } else {
                                                                    while (i36 < iA0724) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F25);
                                                                        i36++;
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b17);
                                                                break;
                                                            }
                                                        case 1016:
                                                            if (b17 == 15) {
                                                                int iA0725 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1F24 = ECK.A1F(iA0725);
                                                                if (iA0725 < 0) {
                                                                    break;
                                                                } else {
                                                                    while (i36 < iA0725) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F24);
                                                                        i36++;
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b17);
                                                                break;
                                                            }
                                                        case 1017:
                                                            if (b17 == 10) {
                                                                lA0C47 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b17);
                                                                break;
                                                            }
                                                        default:
                                                            TIF.A00(abstractC30253EFc, b17);
                                                            break;
                                                    }
                                                } else if (b17 == 8) {
                                                    numA0B20 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b17);
                                                }
                                            } else if (b17 == 13) {
                                                int iA0613 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                mapA1I13 = ECK.A1I(iA0613);
                                                if (iA0613 >= 0) {
                                                    while (i36 < iA0613) {
                                                        AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I13);
                                                        i36++;
                                                    }
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b17);
                                            }
                                        } else if (b17 == 10) {
                                            lA0C46 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b17);
                                        }
                                    } else if (b17 == 10) {
                                        lA0C45 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b17);
                                    }
                                } else if (b17 == 2) {
                                    boolA095 = AbstractC30253EFc.A09(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b17);
                                }
                            } else if (b17 == 12) {
                                c35827H3rA008 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b17);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 54:
                if (c58942lE.A00 == A05.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F26 = null;
                    H5E h5eA002 = null;
                    ArrayList arrayListA1F27 = null;
                    FEn fEnA044 = null;
                    Long lA0C48 = null;
                    Long lA0C49 = null;
                    HashMap mapA1I14 = null;
                    Integer numA0B21 = null;
                    ArrayList arrayListA1F28 = null;
                    while (true) {
                        C58942lE c58942lEA0h18 = abstractC30253EFc.A0h();
                        byte b18 = c58942lEA0h18.A00;
                        if (b18 == 0) {
                            abstractC30253EFc.A0p();
                            H37 h37 = new H37();
                            h37.messageMetadata = h5eA002;
                            h37.leftParticipantFbIds = arrayListA1F27;
                            h37.mutation = fEnA044;
                            h37.irisSeqId = lA0C48;
                            h37.tqSeqId = lA0C49;
                            h37.requestContext = mapA1I14;
                            h37.randomNonce = numA0B21;
                            h37.irisTags = arrayListA1F28;
                            h37.metaTags = arrayListA1F26;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (h5eA002 == null) {
                                throw FEj.A02(h37, "Required field 'messageMetadata' was not present! Struct: ");
                            }
                            if (arrayListA1F27 == null) {
                                throw FEj.A02(h37, "Required field 'leftParticipantFbIds' was not present! Struct: ");
                            }
                            return h37;
                        }
                        short s19 = c58942lEA0h18.A03;
                        if (s19 != 1) {
                            int i37 = 0;
                            if (s19 != 2) {
                                if (s19 != 3) {
                                    if (s19 != 1000) {
                                        if (s19 != 1012) {
                                            if (s19 != 1013) {
                                                switch (s19) {
                                                    case 1015:
                                                        if (b18 == 15) {
                                                            int iA0726 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F28 = ECK.A1F(iA0726);
                                                            if (iA0726 < 0) {
                                                                break;
                                                            } else {
                                                                while (i37 < iA0726) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F28);
                                                                    i37++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b18);
                                                            break;
                                                        }
                                                    case 1016:
                                                        if (b18 == 15) {
                                                            int iA0727 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F26 = ECK.A1F(iA0727);
                                                            if (iA0727 < 0) {
                                                                break;
                                                            } else {
                                                                while (i37 < iA0727) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F26);
                                                                    i37++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b18);
                                                            break;
                                                        }
                                                    case 1017:
                                                        if (b18 == 10) {
                                                            lA0C49 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b18);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b18);
                                                        break;
                                                }
                                            } else if (b18 == 8) {
                                                numA0B21 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b18);
                                            }
                                        } else if (b18 == 13) {
                                            int iA0614 = AbstractC30253EFc.A06(abstractC30253EFc);
                                            mapA1I14 = ECK.A1I(iA0614);
                                            if (iA0614 < 0) {
                                                break;
                                            } else {
                                                while (i37 < iA0614) {
                                                    AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I14);
                                                    i37++;
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b18);
                                        }
                                    } else if (b18 == 10) {
                                        lA0C48 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b18);
                                    }
                                } else if (b18 == 12) {
                                    fEnA044 = H08.A04(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b18);
                                }
                            } else if (b18 == 15) {
                                int iA0728 = AbstractC30253EFc.A07(abstractC30253EFc);
                                arrayListA1F27 = ECK.A1F(iA0728);
                                if (iA0728 >= 0) {
                                    while (i37 < iA0728) {
                                        AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F27);
                                        i37++;
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b18);
                            }
                        } else if (b18 == 12) {
                            h5eA002 = H5E.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b18);
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 55:
                if (c58942lE.A00 == A0E.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList16 = null;
                    String strA0l10 = null;
                    String strA0l11 = null;
                    String strA0l12 = null;
                    Boolean boolA096 = null;
                    H5E h5eA003 = null;
                    Long lA0C50 = null;
                    Long lA0C51 = null;
                    Long lA0C52 = null;
                    Long lA0C53 = null;
                    Long lA0C54 = null;
                    HashMap mapA1I15 = null;
                    Integer numA0B22 = null;
                    ArrayList arrayList17 = null;
                    ArrayList arrayList18 = null;
                    while (true) {
                        C58942lE c58942lEA0h19 = abstractC30253EFc.A0h();
                        byte b19 = c58942lEA0h19.A00;
                        if (b19 == 0) {
                            abstractC30253EFc.A0p();
                            H58 h58 = new H58();
                            h58.reactedToMessageId = strA0l10;
                            h58.reaction = strA0l11;
                            h58.previousReactionLogMessageId = strA0l12;
                            h58.shouldLogReaction = boolA096;
                            h58.messageMetadata = h5eA003;
                            h58.reactedToMessageSenderId = lA0C50;
                            h58.superReactType = lA0C51;
                            h58.reactionTimestampMs = lA0C52;
                            h58.irisSeqId = lA0C53;
                            h58.tqSeqId = lA0C54;
                            h58.requestContext = mapA1I15;
                            h58.randomNonce = numA0B22;
                            h58.participants = arrayList17;
                            h58.irisTags = arrayList18;
                            h58.metaTags = arrayList16;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H58.A00(h58);
                            return h58;
                        }
                        short s20 = c58942lEA0h19.A03;
                        if (s20 != 1000) {
                            switch (s20) {
                                case 1:
                                    if (b19 == 11) {
                                        strA0l10 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b19);
                                        break;
                                    }
                                case 2:
                                    if (b19 == 11) {
                                        strA0l11 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b19);
                                        break;
                                    }
                                case 3:
                                    if (b19 == 11) {
                                        strA0l12 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b19);
                                        break;
                                    }
                                case 4:
                                    if (b19 == 2) {
                                        boolA096 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b19);
                                        break;
                                    }
                                case 5:
                                    if (b19 == 12) {
                                        h5eA003 = H5E.A00(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b19);
                                        break;
                                    }
                                case 6:
                                    if (b19 == 10) {
                                        lA0C50 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b19);
                                        break;
                                    }
                                case 7:
                                    if (b19 == 10) {
                                        lA0C51 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b19);
                                        break;
                                    }
                                case 8:
                                    if (b19 == 10) {
                                        lA0C52 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b19);
                                        break;
                                    }
                                default:
                                    int i38 = 0;
                                    switch (s20) {
                                        case 1012:
                                            if (b19 == 13) {
                                                int iA0615 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                mapA1I15 = ECK.A1I(iA0615);
                                                if (iA0615 < 0) {
                                                    break;
                                                } else {
                                                    while (i38 < iA0615) {
                                                        AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I15);
                                                        i38++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b19);
                                                break;
                                            }
                                        case 1013:
                                            if (b19 == 8) {
                                                numA0B22 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b19);
                                                break;
                                            }
                                        case 1014:
                                            if (b19 == 15) {
                                                int i39 = abstractC30253EFc.A0i().A01;
                                                arrayList17 = new ArrayList(Math.max(0, i39));
                                                if (i39 < 0) {
                                                    break;
                                                } else {
                                                    while (i38 < i39) {
                                                        AbstractC30253EFc.A0K(abstractC30253EFc, arrayList17);
                                                        i38++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b19);
                                                break;
                                            }
                                        case 1015:
                                            if (b19 == 15) {
                                                int i40 = abstractC30253EFc.A0i().A01;
                                                arrayList18 = new ArrayList(Math.max(0, i40));
                                                if (i40 < 0) {
                                                    break;
                                                } else {
                                                    while (i38 < i40) {
                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList18);
                                                        i38++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b19);
                                                break;
                                            }
                                        case 1016:
                                            if (b19 == 15) {
                                                int i41 = abstractC30253EFc.A0i().A01;
                                                arrayList16 = new ArrayList(Math.max(0, i41));
                                                if (i41 < 0) {
                                                    break;
                                                } else {
                                                    while (i38 < i41) {
                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList16);
                                                        i38++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b19);
                                                break;
                                            }
                                        case 1017:
                                            if (b19 == 10) {
                                                lA0C54 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b19);
                                                break;
                                            }
                                        default:
                                            TIF.A00(abstractC30253EFc, b19);
                                            break;
                                    }
                            }
                        } else if (b19 == 10) {
                            lA0C53 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b19);
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                if (c58942lE.A00 == A0F.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList19 = null;
                    C35827H3r c35827H3rA009 = null;
                    String strA0l13 = null;
                    Long lA0C55 = null;
                    String strA0l14 = null;
                    C35823H3n c35823H3nA00 = null;
                    Long lA0C56 = null;
                    String strA0l15 = null;
                    Long lA0C57 = null;
                    Long lA0C58 = null;
                    HashMap map4 = null;
                    Integer numA0B23 = null;
                    ArrayList arrayList20 = null;
                    ArrayList arrayList21 = null;
                    while (true) {
                        C58942lE c58942lEA0h20 = abstractC30253EFc.A0h();
                        byte b20 = c58942lEA0h20.A00;
                        if (b20 == 0) {
                            abstractC30253EFc.A0p();
                            H55 h55 = new H55();
                            h55.threadKey = c35827H3rA009;
                            h55.reactedToMessageId = strA0l13;
                            h55.actorFbId = lA0C55;
                            h55.reactionLogMessageId = strA0l14;
                            h55.nonPersistedData = c35823H3nA00;
                            h55.timestamp = lA0C56;
                            h55.offlineThreadingId = strA0l15;
                            h55.irisSeqId = lA0C57;
                            h55.tqSeqId = lA0C58;
                            h55.requestContext = map4;
                            h55.randomNonce = numA0B23;
                            h55.participants = arrayList20;
                            h55.irisTags = arrayList21;
                            h55.metaTags = arrayList19;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H55.A00(h55);
                            return h55;
                        }
                        short s21 = c58942lEA0h20.A03;
                        if (s21 != 1000) {
                            switch (s21) {
                                case 1:
                                    if (b20 == 12) {
                                        c35827H3rA009 = C35827H3r.A00(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b20);
                                        break;
                                    }
                                case 2:
                                    if (b20 == 11) {
                                        strA0l13 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b20);
                                        break;
                                    }
                                case 3:
                                    if (b20 == 10) {
                                        lA0C55 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b20);
                                        break;
                                    }
                                case 4:
                                    if (b20 == 11) {
                                        strA0l14 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b20);
                                        break;
                                    }
                                case 5:
                                    if (b20 == 12) {
                                        c35823H3nA00 = C35823H3n.A00(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b20);
                                        break;
                                    }
                                case 6:
                                    if (b20 == 10) {
                                        lA0C56 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b20);
                                        break;
                                    }
                                case 7:
                                    if (b20 == 11) {
                                        strA0l15 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b20);
                                        break;
                                    }
                                default:
                                    int i42 = 0;
                                    switch (s21) {
                                        case 1012:
                                            if (b20 == 13) {
                                                int i43 = abstractC30253EFc.A0j().A02;
                                                map4 = new HashMap(Math.max(0, i43 * 2));
                                                if (i43 < 0) {
                                                    break;
                                                } else {
                                                    while (i42 < i43) {
                                                        AbstractC30253EFc.A0O(abstractC30253EFc, map4);
                                                        i42++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b20);
                                                break;
                                            }
                                        case 1013:
                                            if (b20 == 8) {
                                                numA0B23 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b20);
                                                break;
                                            }
                                        case 1014:
                                            if (b20 == 15) {
                                                int i44 = abstractC30253EFc.A0i().A01;
                                                arrayList20 = new ArrayList(Math.max(0, i44));
                                                if (i44 < 0) {
                                                    break;
                                                } else {
                                                    while (i42 < i44) {
                                                        AbstractC30253EFc.A0K(abstractC30253EFc, arrayList20);
                                                        i42++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b20);
                                                break;
                                            }
                                        case 1015:
                                            if (b20 == 15) {
                                                int i45 = abstractC30253EFc.A0i().A01;
                                                arrayList21 = new ArrayList(Math.max(0, i45));
                                                if (i45 < 0) {
                                                    break;
                                                } else {
                                                    while (i42 < i45) {
                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList21);
                                                        i42++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b20);
                                                break;
                                            }
                                        case 1016:
                                            if (b20 == 15) {
                                                int i46 = abstractC30253EFc.A0i().A01;
                                                arrayList19 = new ArrayList(Math.max(0, i46));
                                                if (i46 < 0) {
                                                    break;
                                                } else {
                                                    while (i42 < i46) {
                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList19);
                                                        i42++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b20);
                                                break;
                                            }
                                        case 1017:
                                            if (b20 == 10) {
                                                lA0C58 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b20);
                                                break;
                                            }
                                        default:
                                            TIF.A00(abstractC30253EFc, b20);
                                            break;
                                    }
                            }
                        } else if (b20 == 10) {
                            lA0C57 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b20);
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 57:
                if (c58942lE.A00 == A01.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList22 = null;
                    String strA0l16 = null;
                    H5E h5eA004 = null;
                    ArrayList arrayList23 = null;
                    Long lA0C59 = null;
                    Boolean boolA097 = null;
                    Boolean boolA098 = null;
                    Long lA0C60 = null;
                    Long lA0C61 = null;
                    HashMap mapA1I16 = null;
                    Integer numA0B24 = null;
                    ArrayList arrayList24 = null;
                    ArrayList arrayList25 = null;
                    while (true) {
                        C58942lE c58942lEA0h21 = abstractC30253EFc.A0h();
                        byte b21 = c58942lEA0h21.A00;
                        if (b21 == 0) {
                            abstractC30253EFc.A0p();
                            H51 h51 = new H51();
                            h51.pollMessageId = strA0l16;
                            h51.messageMetadata = h5eA004;
                            h51.voteOptionIds = arrayList23;
                            h51.pollMessageSenderId = lA0C59;
                            h51.shouldLogPollVote = boolA097;
                            h51.shouldNotLogPollVote = boolA098;
                            h51.irisSeqId = lA0C60;
                            h51.tqSeqId = lA0C61;
                            h51.requestContext = mapA1I16;
                            h51.randomNonce = numA0B24;
                            h51.participants = arrayList24;
                            h51.irisTags = arrayList25;
                            h51.metaTags = arrayList22;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H51.A00(h51);
                            return h51;
                        }
                        short s22 = c58942lEA0h21.A03;
                        if (s22 != 1000) {
                            int i47 = 0;
                            switch (s22) {
                                case 1:
                                    if (b21 == 11) {
                                        strA0l16 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b21);
                                        break;
                                    }
                                case 2:
                                    if (b21 == 12) {
                                        h5eA004 = H5E.A00(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b21);
                                        break;
                                    }
                                case 3:
                                    if (b21 == 15) {
                                        int i48 = abstractC30253EFc.A0i().A01;
                                        arrayList23 = new ArrayList(Math.max(0, i48));
                                        if (i48 < 0) {
                                            break;
                                        } else {
                                            while (i47 < i48) {
                                                AbstractC30253EFc.A0K(abstractC30253EFc, arrayList23);
                                                i47++;
                                            }
                                            break;
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b21);
                                        break;
                                    }
                                case 4:
                                    if (b21 == 10) {
                                        lA0C59 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b21);
                                        break;
                                    }
                                case 5:
                                    if (b21 == 2) {
                                        boolA097 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b21);
                                        break;
                                    }
                                case 6:
                                    if (b21 == 2) {
                                        boolA098 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b21);
                                        break;
                                    }
                                default:
                                    switch (s22) {
                                        case 1012:
                                            if (b21 == 13) {
                                                int iA0616 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                mapA1I16 = ECK.A1I(iA0616);
                                                if (iA0616 < 0) {
                                                    break;
                                                } else {
                                                    while (i47 < iA0616) {
                                                        AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I16);
                                                        i47++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b21);
                                                break;
                                            }
                                        case 1013:
                                            if (b21 == 8) {
                                                numA0B24 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b21);
                                                break;
                                            }
                                        case 1014:
                                            if (b21 == 15) {
                                                int i49 = abstractC30253EFc.A0i().A01;
                                                arrayList24 = new ArrayList(Math.max(0, i49));
                                                if (i49 < 0) {
                                                    break;
                                                } else {
                                                    while (i47 < i49) {
                                                        AbstractC30253EFc.A0K(abstractC30253EFc, arrayList24);
                                                        i47++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b21);
                                                break;
                                            }
                                        case 1015:
                                            if (b21 == 15) {
                                                int i50 = abstractC30253EFc.A0i().A01;
                                                arrayList25 = new ArrayList(Math.max(0, i50));
                                                if (i50 < 0) {
                                                    break;
                                                } else {
                                                    while (i47 < i50) {
                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList25);
                                                        i47++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b21);
                                                break;
                                            }
                                        case 1016:
                                            if (b21 == 15) {
                                                int i51 = abstractC30253EFc.A0i().A01;
                                                arrayList22 = new ArrayList(Math.max(0, i51));
                                                if (i51 < 0) {
                                                    break;
                                                } else {
                                                    while (i47 < i51) {
                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList22);
                                                        i47++;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b21);
                                                break;
                                            }
                                        case 1017:
                                            if (b21 == 10) {
                                                lA0C61 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b21);
                                                break;
                                            }
                                        default:
                                            TIF.A00(abstractC30253EFc, b21);
                                            break;
                                    }
                            }
                        } else if (b21 == 10) {
                            lA0C60 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b21);
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 58:
                if (c58942lE.A00 == A0j.A00) {
                    return H5L.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 59:
                if (c58942lE.A00 == A0D.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0010 = null;
                    FEn fEnA045 = null;
                    FEn fEnA046 = null;
                    Long lA0C62 = null;
                    Long lA0C63 = null;
                    HashMap mapA1I17 = null;
                    Integer numA0B25 = null;
                    ArrayList arrayList26 = null;
                    ArrayList arrayList27 = null;
                    ArrayList arrayList28 = null;
                    Long lA0C64 = null;
                    Long lA0C65 = null;
                    while (true) {
                        C58942lE c58942lEA0h22 = abstractC30253EFc.A0h();
                        byte b22 = c58942lEA0h22.A00;
                        if (b22 == 0) {
                            abstractC30253EFc.A0p();
                            H3V h3v = new H3V();
                            h3v.threadKey = c35827H3rA0010;
                            h3v.localGenericMapMutation = fEnA045;
                            h3v.globalGenericMapMutation = fEnA046;
                            h3v.deletionWatermarkMs = lA0C62;
                            h3v.irisSeqId = lA0C63;
                            h3v.requestContext = mapA1I17;
                            h3v.randomNonce = numA0B25;
                            h3v.participants = arrayList26;
                            h3v.irisTags = arrayList27;
                            h3v.metaTags = arrayList28;
                            h3v.tqSeqId = lA0C64;
                            h3v.igUserThreadFbid = lA0C65;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            h30 = h3v;
                            if (c35827H3rA0010 == null) {
                                throw FEj.A01(h3v, "Required field 'threadKey' was not present! Struct: ");
                            }
                        } else {
                            short s23 = c58942lEA0h22.A03;
                            if (s23 != 1) {
                                if (s23 != 2) {
                                    if (s23 != 3) {
                                        if (s23 != 4) {
                                            if (s23 != 1000) {
                                                int i52 = 0;
                                                switch (s23) {
                                                    case 1012:
                                                        if (b22 == 13) {
                                                            int iA0617 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                            mapA1I17 = ECK.A1I(iA0617);
                                                            if (iA0617 < 0) {
                                                                break;
                                                            } else {
                                                                while (i52 < iA0617) {
                                                                    AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I17);
                                                                    i52++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b22);
                                                            break;
                                                        }
                                                    case 1013:
                                                        if (b22 == 8) {
                                                            numA0B25 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b22);
                                                            break;
                                                        }
                                                    case 1014:
                                                        if (b22 == 15) {
                                                            int i53 = abstractC30253EFc.A0i().A01;
                                                            arrayList26 = new ArrayList(Math.max(0, i53));
                                                            if (i53 < 0) {
                                                                break;
                                                            } else {
                                                                while (i52 < i53) {
                                                                    AbstractC30253EFc.A0K(abstractC30253EFc, arrayList26);
                                                                    i52++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b22);
                                                            break;
                                                        }
                                                    case 1015:
                                                        if (b22 == 15) {
                                                            int i54 = abstractC30253EFc.A0i().A01;
                                                            arrayList27 = new ArrayList(Math.max(0, i54));
                                                            if (i54 < 0) {
                                                                break;
                                                            } else {
                                                                while (i52 < i54) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayList27);
                                                                    i52++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b22);
                                                            break;
                                                        }
                                                    case 1016:
                                                        if (b22 == 15) {
                                                            int i55 = abstractC30253EFc.A0i().A01;
                                                            arrayList28 = new ArrayList(Math.max(0, i55));
                                                            if (i55 < 0) {
                                                                break;
                                                            } else {
                                                                while (i52 < i55) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayList28);
                                                                    i52++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b22);
                                                            break;
                                                        }
                                                    case 1017:
                                                        if (b22 == 10) {
                                                            lA0C64 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b22);
                                                            break;
                                                        }
                                                    case 1018:
                                                        if (b22 == 10) {
                                                            lA0C65 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b22);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b22);
                                                        break;
                                                }
                                            } else if (b22 == 10) {
                                                lA0C63 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b22);
                                            }
                                        } else if (b22 == 10) {
                                            lA0C62 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b22);
                                        }
                                    } else if (b22 == 12) {
                                        fEnA046 = H08.A04(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b22);
                                    }
                                } else if (b22 == 12) {
                                    fEnA045 = H08.A04(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b22);
                                }
                            } else if (b22 == 12) {
                                c35827H3rA0010 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b22);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            default:
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A02(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc, short s) {
        byte b;
        C35817H3h c35817H3h;
        H3E h3e;
        switch (s) {
            case 15:
                b = c58942lE.A00;
                if (b == A0n.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList = null;
                    H5E h5eA00 = null;
                    Boolean boolA09 = null;
                    Long lA0C = null;
                    Long lA0C2 = null;
                    FPB fpb = null;
                    Boolean boolA092 = null;
                    String strA0l = null;
                    ArrayList arrayList2 = null;
                    Long lA0C3 = null;
                    Long lA0C4 = null;
                    HashMap mapA1I = null;
                    Integer numA0B = null;
                    ArrayList arrayList3 = null;
                    ArrayList arrayList4 = null;
                    while (true) {
                        C58942lE c58942lEA0h = abstractC30253EFc.A0h();
                        byte b2 = c58942lEA0h.A00;
                        if (b2 == 0) {
                            abstractC30253EFc.A0p();
                            C35817H3h c35817H3h2 = new C35817H3h();
                            c35817H3h2.messageMetadata = h5eA00;
                            c35817H3h2.answered = boolA09;
                            c35817H3h2.startTime = lA0C;
                            c35817H3h2.duration = lA0C2;
                            c35817H3h2.eventType = fpb;
                            c35817H3h2.acknowledged = boolA092;
                            c35817H3h2.callId = strA0l;
                            c35817H3h2.callCaptureAttachments = arrayList2;
                            c35817H3h2.irisSeqId = lA0C3;
                            c35817H3h2.tqSeqId = lA0C4;
                            c35817H3h2.requestContext = mapA1I;
                            c35817H3h2.randomNonce = numA0B;
                            c35817H3h2.participants = arrayList3;
                            c35817H3h2.irisTags = arrayList4;
                            c35817H3h2.metaTags = arrayList;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35817H3h = c35817H3h2;
                            if (h5eA00 == null) {
                                throw FEj.A01(c35817H3h2, "Required field 'messageMetadata' was not present! Struct: ");
                            }
                        } else {
                            short s2 = c58942lEA0h.A03;
                            if (s2 != 1000) {
                                int i = 0;
                                switch (s2) {
                                    case 1:
                                        if (b2 == 12) {
                                            h5eA00 = H5E.A00(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                            break;
                                        }
                                    case 2:
                                        if (b2 == 2) {
                                            boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                            break;
                                        }
                                    case 3:
                                        if (b2 == 10) {
                                            lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                            break;
                                        }
                                    case 4:
                                        if (b2 == 10) {
                                            lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                            break;
                                        }
                                    case 5:
                                        if (b2 == 8) {
                                            int iA0f = abstractC30253EFc.A0f();
                                            if (iA0f != 1) {
                                                if (iA0f != 2) {
                                                    fpb = null;
                                                    break;
                                                } else {
                                                    fpb = FPB.VIDEO_EVENT;
                                                    break;
                                                }
                                            } else {
                                                fpb = FPB.VOICE_EVENT;
                                                break;
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                            break;
                                        }
                                    case 6:
                                        if (b2 == 2) {
                                            boolA092 = AbstractC30253EFc.A09(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                            break;
                                        }
                                    case 7:
                                        if (b2 == 11) {
                                            strA0l = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                            break;
                                        }
                                    case 8:
                                        if (b2 == 15) {
                                            int i2 = abstractC30253EFc.A0i().A01;
                                            arrayList2 = new ArrayList(Math.max(0, i2));
                                            if (i2 < 0) {
                                                break;
                                            } else {
                                                while (i < i2) {
                                                    arrayList2.add(H5F.A00(abstractC30253EFc));
                                                    i++;
                                                }
                                                break;
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                            break;
                                        }
                                    default:
                                        switch (s2) {
                                            case 1012:
                                                if (b2 == 13) {
                                                    int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                    mapA1I = ECK.A1I(iA06);
                                                    if (iA06 < 0) {
                                                        break;
                                                    } else {
                                                        while (i < iA06) {
                                                            AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I);
                                                            i++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b2);
                                                    break;
                                                }
                                            case 1013:
                                                if (b2 == 8) {
                                                    numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b2);
                                                    break;
                                                }
                                            case 1014:
                                                if (b2 == 15) {
                                                    int i3 = abstractC30253EFc.A0i().A01;
                                                    arrayList3 = new ArrayList(Math.max(0, i3));
                                                    if (i3 < 0) {
                                                        break;
                                                    } else {
                                                        while (i < i3) {
                                                            AbstractC30253EFc.A0K(abstractC30253EFc, arrayList3);
                                                            i++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b2);
                                                    break;
                                                }
                                            case 1015:
                                                if (b2 == 15) {
                                                    int i4 = abstractC30253EFc.A0i().A01;
                                                    arrayList4 = new ArrayList(Math.max(0, i4));
                                                    if (i4 < 0) {
                                                        break;
                                                    } else {
                                                        while (i < i4) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayList4);
                                                            i++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b2);
                                                    break;
                                                }
                                            case 1016:
                                                if (b2 == 15) {
                                                    int i5 = abstractC30253EFc.A0i().A01;
                                                    arrayList = new ArrayList(Math.max(0, i5));
                                                    if (i5 < 0) {
                                                        break;
                                                    } else {
                                                        while (i < i5) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayList);
                                                            i++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b2);
                                                    break;
                                                }
                                            case 1017:
                                                if (b2 == 10) {
                                                    lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b2);
                                                    break;
                                                }
                                            default:
                                                TIF.A00(abstractC30253EFc, b2);
                                                break;
                                        }
                                }
                            } else if (b2 == 10) {
                                lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 16:
                b = c58942lE.A00;
                if (b == A0y.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F = null;
                    H5E h5eA002 = null;
                    Boolean boolA093 = null;
                    Long lA0C5 = null;
                    Long lA0C6 = null;
                    Long lA0C7 = null;
                    Long lA0C8 = null;
                    HashMap mapA1I2 = null;
                    Integer numA0B2 = null;
                    ArrayList arrayListA1F2 = null;
                    ArrayList arrayListA1F3 = null;
                    while (true) {
                        C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                        byte b3 = c58942lEA0h2.A00;
                        if (b3 == 0) {
                            abstractC30253EFc.A0p();
                            H3T h3t = new H3T();
                            h3t.messageMetadata = h5eA002;
                            h3t.answered = boolA093;
                            h3t.startTime = lA0C5;
                            h3t.duration = lA0C6;
                            h3t.irisSeqId = lA0C7;
                            h3t.tqSeqId = lA0C8;
                            h3t.requestContext = mapA1I2;
                            h3t.randomNonce = numA0B2;
                            h3t.participants = arrayListA1F2;
                            h3t.irisTags = arrayListA1F3;
                            h3t.metaTags = arrayListA1F;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35817H3h = h3t;
                            if (h5eA002 == null) {
                                throw FEj.A01(h3t, "Required field 'messageMetadata' was not present! Struct: ");
                            }
                        } else {
                            short s3 = c58942lEA0h2.A03;
                            if (s3 != 1) {
                                if (s3 != 2) {
                                    if (s3 != 3) {
                                        if (s3 != 4) {
                                            if (s3 != 1000) {
                                                int i6 = 0;
                                                switch (s3) {
                                                    case 1012:
                                                        if (b3 == 13) {
                                                            int iA062 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                            mapA1I2 = ECK.A1I(iA062);
                                                            if (iA062 < 0) {
                                                                break;
                                                            } else {
                                                                while (i6 < iA062) {
                                                                    AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I2);
                                                                    i6++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b3);
                                                            break;
                                                        }
                                                    case 1013:
                                                        if (b3 == 8) {
                                                            numA0B2 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b3);
                                                            break;
                                                        }
                                                    case 1014:
                                                        if (b3 == 15) {
                                                            int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F2 = ECK.A1F(iA07);
                                                            if (iA07 < 0) {
                                                                break;
                                                            } else {
                                                                while (i6 < iA07) {
                                                                    AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F2);
                                                                    i6++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b3);
                                                            break;
                                                        }
                                                    case 1015:
                                                        if (b3 == 15) {
                                                            int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F3 = ECK.A1F(iA072);
                                                            if (iA072 < 0) {
                                                                break;
                                                            } else {
                                                                while (i6 < iA072) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F3);
                                                                    i6++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b3);
                                                            break;
                                                        }
                                                    case 1016:
                                                        if (b3 == 15) {
                                                            int iA073 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F = ECK.A1F(iA073);
                                                            if (iA073 < 0) {
                                                                break;
                                                            } else {
                                                                while (i6 < iA073) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F);
                                                                    i6++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b3);
                                                            break;
                                                        }
                                                    case 1017:
                                                        if (b3 == 10) {
                                                            lA0C8 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b3);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b3);
                                                        break;
                                                }
                                            } else if (b3 == 10) {
                                                lA0C7 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b3);
                                            }
                                        } else if (b3 == 10) {
                                            lA0C6 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b3);
                                        }
                                    } else if (b3 == 10) {
                                        lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b3);
                                    }
                                } else if (b3 == 2) {
                                    boolA093 = AbstractC30253EFc.A09(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b3);
                                }
                            } else if (b3 == 12) {
                                h5eA002 = H5E.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b3);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 17:
                b = c58942lE.A00;
                if (b == A04.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList5 = null;
                    H5E h5eA003 = null;
                    String strA0l2 = null;
                    HashMap map = null;
                    EnumC182298hz enumC182298hz = null;
                    FEn fEnA04 = null;
                    FP0 fp0 = null;
                    Boolean boolA094 = null;
                    Long lA0C9 = null;
                    Long lA0C10 = null;
                    HashMap map2 = null;
                    Integer numA0B3 = null;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    while (true) {
                        C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                        byte b4 = c58942lEA0h3.A00;
                        if (b4 == 0) {
                            abstractC30253EFc.A0p();
                            H3Z h3z = new H3Z();
                            h3z.messageMetadata = h5eA003;
                            h3z.type = strA0l2;
                            h3z.untypedData = map;
                            h3z.ttl = enumC182298hz;
                            h3z.mutation = fEnA04;
                            h3z.mutationType = fp0;
                            h3z.snippetOnly = boolA094;
                            h3z.irisSeqId = lA0C9;
                            h3z.tqSeqId = lA0C10;
                            h3z.requestContext = map2;
                            h3z.randomNonce = numA0B3;
                            h3z.participants = arrayList6;
                            h3z.irisTags = arrayList7;
                            h3z.metaTags = arrayList5;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35817H3h = h3z;
                            if (h5eA003 == null) {
                                throw FEj.A01(h3z, "Required field 'messageMetadata' was not present! Struct: ");
                            }
                        } else {
                            short s4 = c58942lEA0h3.A03;
                            if (s4 != 1000) {
                                switch (s4) {
                                    case 1:
                                        if (b4 == 12) {
                                            h5eA003 = H5E.A00(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b4);
                                            break;
                                        }
                                    case 2:
                                        if (b4 == 11) {
                                            strA0l2 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b4);
                                            break;
                                        }
                                    case 3:
                                        if (b4 == 13) {
                                            int i7 = abstractC30253EFc.A0j().A02;
                                            map = new HashMap(ECJ.A00(i7 * 2));
                                            if (i7 < 0) {
                                                break;
                                            } else {
                                                for (int i8 = 0; i8 < i7; i8++) {
                                                    AbstractC30253EFc.A0M(abstractC30253EFc, map);
                                                }
                                                break;
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b4);
                                            break;
                                        }
                                    case 4:
                                        if (b4 == 8) {
                                            enumC182298hz = (EnumC182298hz) AbstractC93744aC.A0h(EnumC182298hz.A00, abstractC30253EFc.A0f());
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b4);
                                            break;
                                        }
                                    case 5:
                                        if (b4 == 12) {
                                            fEnA04 = H08.A04(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b4);
                                            break;
                                        }
                                    case 6:
                                        if (b4 == 8) {
                                            int iA0f2 = abstractC30253EFc.A0f();
                                            if (iA0f2 != 1) {
                                                if (iA0f2 != 2) {
                                                    fp0 = null;
                                                    break;
                                                } else {
                                                    fp0 = FP0.GLOBAL;
                                                    break;
                                                }
                                            } else {
                                                fp0 = FP0.MAILBOX;
                                                break;
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b4);
                                            break;
                                        }
                                    case 7:
                                        if (b4 == 2) {
                                            boolA094 = AbstractC30253EFc.A09(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b4);
                                            break;
                                        }
                                    default:
                                        switch (s4) {
                                            case 1012:
                                                if (b4 == 13) {
                                                    int i9 = abstractC30253EFc.A0j().A02;
                                                    map2 = new HashMap(ECJ.A00(i9 * 2));
                                                    if (i9 < 0) {
                                                        break;
                                                    } else {
                                                        for (int i10 = 0; i10 < i9; i10++) {
                                                            AbstractC30253EFc.A0O(abstractC30253EFc, map2);
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                    break;
                                                }
                                            case 1013:
                                                if (b4 == 8) {
                                                    numA0B3 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                    break;
                                                }
                                            case 1014:
                                                if (b4 == 15) {
                                                    int i11 = abstractC30253EFc.A0i().A01;
                                                    arrayList6 = new ArrayList(ECJ.A00(i11));
                                                    if (i11 < 0) {
                                                        break;
                                                    } else {
                                                        for (int i12 = 0; i12 < i11; i12++) {
                                                            AbstractC30253EFc.A0K(abstractC30253EFc, arrayList6);
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                    break;
                                                }
                                            case 1015:
                                                if (b4 == 15) {
                                                    int i13 = abstractC30253EFc.A0i().A01;
                                                    arrayList7 = new ArrayList(ECJ.A00(i13));
                                                    if (i13 < 0) {
                                                        break;
                                                    } else {
                                                        for (int i14 = 0; i14 < i13; i14++) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayList7);
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                    break;
                                                }
                                            case 1016:
                                                if (b4 == 15) {
                                                    int i15 = abstractC30253EFc.A0i().A01;
                                                    arrayList5 = new ArrayList(ECJ.A00(i15));
                                                    if (i15 < 0) {
                                                        break;
                                                    } else {
                                                        for (int i16 = 0; i16 < i15; i16++) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayList5);
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                    break;
                                                }
                                            case 1017:
                                                if (b4 == 10) {
                                                    lA0C10 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b4);
                                                    break;
                                                }
                                            default:
                                                TIF.A00(abstractC30253EFc, b4);
                                                break;
                                        }
                                }
                            } else if (b4 == 10) {
                                lA0C9 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b4);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 18:
                b = c58942lE.A00;
                if (b == A0J.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F4 = null;
                    C35827H3r c35827H3rA00 = null;
                    String strA0l3 = null;
                    Boolean boolA095 = null;
                    Boolean boolA096 = null;
                    Long lA0C11 = null;
                    Long lA0C12 = null;
                    HashMap mapA1I3 = null;
                    Integer numA0B4 = null;
                    ArrayList arrayListA1F5 = null;
                    while (true) {
                        C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                        byte b5 = c58942lEA0h4.A00;
                        if (b5 == 0) {
                            abstractC30253EFc.A0p();
                            H3E h3e2 = new H3E();
                            h3e2.threadKey = c35827H3rA00;
                            h3e2.messageId = strA0l3;
                            h3e2.isLazy = boolA095;
                            h3e2.forceInsert = boolA096;
                            h3e2.irisSeqId = lA0C11;
                            h3e2.tqSeqId = lA0C12;
                            h3e2.requestContext = mapA1I3;
                            h3e2.randomNonce = numA0B4;
                            h3e2.irisTags = arrayListA1F5;
                            h3e2.metaTags = arrayListA1F4;
                            h3e = h3e2;
                            break;
                        } else {
                            short s5 = c58942lEA0h4.A03;
                            if (s5 != 1) {
                                if (s5 != 2) {
                                    if (s5 != 3) {
                                        if (s5 != 4) {
                                            if (s5 != 1000) {
                                                int i17 = 0;
                                                if (s5 != 1012) {
                                                    if (s5 != 1013) {
                                                        switch (s5) {
                                                            case 1015:
                                                                if (b5 == 15) {
                                                                    int iA074 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                    arrayListA1F5 = ECK.A1F(iA074);
                                                                    if (iA074 < 0) {
                                                                        break;
                                                                    } else {
                                                                        while (i17 < iA074) {
                                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F5);
                                                                            i17++;
                                                                        }
                                                                        break;
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b5);
                                                                    break;
                                                                }
                                                            case 1016:
                                                                if (b5 == 15) {
                                                                    int iA075 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                    arrayListA1F4 = ECK.A1F(iA075);
                                                                    if (iA075 < 0) {
                                                                        break;
                                                                    } else {
                                                                        while (i17 < iA075) {
                                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F4);
                                                                            i17++;
                                                                        }
                                                                        break;
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b5);
                                                                    break;
                                                                }
                                                            case 1017:
                                                                if (b5 == 10) {
                                                                    lA0C12 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                    break;
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b5);
                                                                    break;
                                                                }
                                                            default:
                                                                TIF.A00(abstractC30253EFc, b5);
                                                                break;
                                                        }
                                                    } else if (b5 == 8) {
                                                        numA0B4 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b5);
                                                    }
                                                } else if (b5 == 13) {
                                                    int iA063 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                    mapA1I3 = ECK.A1I(iA063);
                                                    if (iA063 >= 0) {
                                                        while (i17 < iA063) {
                                                            AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I3);
                                                            i17++;
                                                        }
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                }
                                            } else if (b5 == 10) {
                                                lA0C11 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b5);
                                            }
                                        } else if (b5 == 2) {
                                            boolA096 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b5);
                                        }
                                    } else if (b5 == 2) {
                                        boolA095 = AbstractC30253EFc.A09(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b5);
                                    }
                                } else if (b5 == 11) {
                                    strA0l3 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b5);
                                }
                            } else if (b5 == 12) {
                                c35827H3rA00 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b5);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 19:
                b = c58942lE.A00;
                if (b == A0k.A00) {
                    return H59.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 20:
                b = c58942lE.A00;
                if (b == A09.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1G = null;
                    ArrayList arrayListA1G2 = null;
                    String strA0l4 = null;
                    Long lA0C13 = null;
                    ArrayList arrayListA1G3 = null;
                    Long lA0C14 = null;
                    Long lA0C15 = null;
                    HashMap mapA1H = null;
                    Integer numA0B5 = null;
                    ArrayList arrayListA1G4 = null;
                    while (true) {
                        C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                        byte b6 = c58942lEA0h5.A00;
                        if (b6 == 0) {
                            abstractC30253EFc.A0p();
                            H3D h3d = new H3D();
                            h3d.messageMetadatas = arrayListA1G2;
                            h3d.body = strA0l4;
                            h3d.stickerId = lA0C13;
                            h3d.attachments = arrayListA1G3;
                            h3d.irisSeqId = lA0C14;
                            h3d.tqSeqId = lA0C15;
                            h3d.requestContext = mapA1H;
                            h3d.randomNonce = numA0B5;
                            h3d.irisTags = arrayListA1G4;
                            h3d.metaTags = arrayListA1G;
                            h3e = h3d;
                        } else {
                            short s6 = c58942lEA0h5.A03;
                            if (s6 != 1) {
                                if (s6 != 2) {
                                    if (s6 != 4) {
                                        if (s6 != 5) {
                                            if (s6 != 1000) {
                                                if (s6 != 1012) {
                                                    if (s6 != 1013) {
                                                        switch (s6) {
                                                            case 1015:
                                                                if (b6 == 15) {
                                                                    int iA076 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                    arrayListA1G4 = ECK.A1G(iA076);
                                                                    if (iA076 < 0) {
                                                                        break;
                                                                    } else {
                                                                        for (int i18 = 0; i18 < iA076; i18++) {
                                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1G4);
                                                                        }
                                                                        break;
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b6);
                                                                    break;
                                                                }
                                                            case 1016:
                                                                if (b6 == 15) {
                                                                    int iA077 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                    arrayListA1G = ECK.A1G(iA077);
                                                                    if (iA077 < 0) {
                                                                        break;
                                                                    } else {
                                                                        for (int i19 = 0; i19 < iA077; i19++) {
                                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1G);
                                                                        }
                                                                        break;
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b6);
                                                                    break;
                                                                }
                                                            case 1017:
                                                                if (b6 == 10) {
                                                                    lA0C15 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                    break;
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b6);
                                                                    break;
                                                                }
                                                            default:
                                                                TIF.A00(abstractC30253EFc, b6);
                                                                break;
                                                        }
                                                    } else if (b6 == 8) {
                                                        numA0B5 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b6);
                                                    }
                                                } else if (b6 == 13) {
                                                    int iA064 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                    mapA1H = ECK.A1H(iA064 * 2);
                                                    if (iA064 < 0) {
                                                        break;
                                                    } else {
                                                        for (int i20 = 0; i20 < iA064; i20++) {
                                                            AbstractC30253EFc.A0O(abstractC30253EFc, mapA1H);
                                                        }
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b6);
                                                }
                                            } else if (b6 == 10) {
                                                lA0C14 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b6);
                                            }
                                        } else if (b6 == 15) {
                                            int iA078 = AbstractC30253EFc.A07(abstractC30253EFc);
                                            arrayListA1G3 = ECK.A1G(iA078);
                                            if (iA078 < 0) {
                                                break;
                                            } else {
                                                for (int i21 = 0; i21 < iA078; i21++) {
                                                    arrayListA1G3.add(H5F.A00(abstractC30253EFc));
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b6);
                                        }
                                    } else if (b6 == 10) {
                                        lA0C13 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b6);
                                    }
                                } else if (b6 == 11) {
                                    strA0l4 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b6);
                                }
                            } else if (b6 == 15) {
                                int iA079 = AbstractC30253EFc.A07(abstractC30253EFc);
                                arrayListA1G2 = ECK.A1G(iA079);
                                if (iA079 < 0) {
                                    break;
                                } else {
                                    for (int i22 = 0; i22 < iA079; i22++) {
                                        arrayListA1G2.add(H5E.A00(abstractC30253EFc));
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b6);
                            }
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return h3e;
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 21:
                b = c58942lE.A00;
                if (b == A0R.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F6 = null;
                    ArrayList arrayListA1F7 = null;
                    Long lA0C16 = null;
                    ArrayList arrayListA1F8 = null;
                    Long lA0C17 = null;
                    Long lA0C18 = null;
                    HashMap mapA1I4 = null;
                    Integer numA0B6 = null;
                    ArrayList arrayListA1F9 = null;
                    while (true) {
                        C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
                        byte b7 = c58942lEA0h6.A00;
                        if (b7 == 0) {
                            abstractC30253EFc.A0p();
                            H39 h39 = new H39();
                            h39.folders = arrayListA1F7;
                            h39.timestamp = lA0C16;
                            h39.folderIds = arrayListA1F8;
                            h39.irisSeqId = lA0C17;
                            h39.tqSeqId = lA0C18;
                            h39.requestContext = mapA1I4;
                            h39.randomNonce = numA0B6;
                            h39.irisTags = arrayListA1F9;
                            h39.metaTags = arrayListA1F6;
                            h3e = h39;
                            break;
                        } else {
                            short s7 = c58942lEA0h6.A03;
                            int i23 = 0;
                            if (s7 != 1) {
                                if (s7 != 2) {
                                    if (s7 != 3) {
                                        if (s7 != 1000) {
                                            if (s7 != 1012) {
                                                if (s7 != 1013) {
                                                    switch (s7) {
                                                        case 1015:
                                                            if (b7 == 15) {
                                                                int iA0710 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1F9 = ECK.A1F(iA0710);
                                                                if (iA0710 < 0) {
                                                                    break;
                                                                } else {
                                                                    while (i23 < iA0710) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F9);
                                                                        i23++;
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b7);
                                                                break;
                                                            }
                                                        case 1016:
                                                            if (b7 == 15) {
                                                                int iA0711 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1F6 = ECK.A1F(iA0711);
                                                                if (iA0711 < 0) {
                                                                    break;
                                                                } else {
                                                                    while (i23 < iA0711) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F6);
                                                                        i23++;
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b7);
                                                                break;
                                                            }
                                                        case 1017:
                                                            if (b7 == 10) {
                                                                lA0C18 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b7);
                                                                break;
                                                            }
                                                        default:
                                                            TIF.A00(abstractC30253EFc, b7);
                                                            break;
                                                    }
                                                } else if (b7 == 8) {
                                                    numA0B6 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            } else if (b7 == 13) {
                                                int iA065 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                mapA1I4 = ECK.A1I(iA065);
                                                if (iA065 < 0) {
                                                    break;
                                                } else {
                                                    while (i23 < iA065) {
                                                        AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I4);
                                                        i23++;
                                                    }
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b7);
                                            }
                                        } else if (b7 == 10) {
                                            lA0C17 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b7);
                                        }
                                    } else if (b7 == 15) {
                                        int iA0712 = AbstractC30253EFc.A07(abstractC30253EFc);
                                        arrayListA1F8 = ECK.A1F(iA0712);
                                        if (iA0712 >= 0) {
                                            while (i23 < iA0712) {
                                                arrayListA1F8.add(H08.A05(abstractC30253EFc));
                                                i23++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b7);
                                    }
                                } else if (b7 == 10) {
                                    lA0C16 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b7);
                                }
                            } else if (b7 == 15) {
                                int iA0713 = AbstractC30253EFc.A07(abstractC30253EFc);
                                arrayListA1F7 = ECK.A1F(iA0713);
                                if (iA0713 >= 0) {
                                    while (i23 < iA0713) {
                                        arrayListA1F7.add(EnumC32573FPx.A00(abstractC30253EFc.A0f()));
                                        i23++;
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b7);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 22:
                b = c58942lE.A00;
                if (b == A0p.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1G5 = null;
                    H5E h5eA004 = null;
                    ArrayList arrayListA1G6 = null;
                    EnumC182298hz enumC182298hz2 = null;
                    HashMap mapA1H2 = null;
                    Long lA0C19 = null;
                    Long lA0C20 = null;
                    HashMap mapA1H3 = null;
                    Integer numA0B7 = null;
                    ArrayList arrayListA1G7 = null;
                    ArrayList arrayListA1G8 = null;
                    while (true) {
                        C58942lE c58942lEA0h7 = abstractC30253EFc.A0h();
                        byte b8 = c58942lEA0h7.A00;
                        if (b8 == 0) {
                            abstractC30253EFc.A0p();
                            H3Q h3q = new H3Q();
                            h3q.messageMetadata = h5eA004;
                            h3q.attachments = arrayListA1G6;
                            h3q.ttl = enumC182298hz2;
                            h3q.data = mapA1H2;
                            h3q.irisSeqId = lA0C19;
                            h3q.tqSeqId = lA0C20;
                            h3q.requestContext = mapA1H3;
                            h3q.randomNonce = numA0B7;
                            h3q.participants = arrayListA1G7;
                            h3q.irisTags = arrayListA1G8;
                            h3q.metaTags = arrayListA1G5;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35817H3h = h3q;
                            if (h5eA004 == null) {
                                throw FEj.A01(h3q, "Required field 'messageMetadata' was not present! Struct: ");
                            }
                        } else {
                            short s8 = c58942lEA0h7.A03;
                            if (s8 != 1) {
                                if (s8 != 2) {
                                    if (s8 != 3) {
                                        if (s8 != 4) {
                                            if (s8 != 1000) {
                                                switch (s8) {
                                                    case 1012:
                                                        if (b8 == 13) {
                                                            int iA066 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                            mapA1H3 = ECK.A1H(iA066 * 2);
                                                            if (iA066 < 0) {
                                                                break;
                                                            } else {
                                                                for (int i24 = 0; i24 < iA066; i24++) {
                                                                    AbstractC30253EFc.A0O(abstractC30253EFc, mapA1H3);
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b8);
                                                            break;
                                                        }
                                                    case 1013:
                                                        if (b8 == 8) {
                                                            numA0B7 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b8);
                                                            break;
                                                        }
                                                    case 1014:
                                                        if (b8 == 15) {
                                                            int iA0714 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1G7 = ECK.A1G(iA0714);
                                                            if (iA0714 < 0) {
                                                                break;
                                                            } else {
                                                                for (int i25 = 0; i25 < iA0714; i25++) {
                                                                    AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1G7);
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b8);
                                                            break;
                                                        }
                                                    case 1015:
                                                        if (b8 == 15) {
                                                            int iA0715 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1G8 = ECK.A1G(iA0715);
                                                            if (iA0715 < 0) {
                                                                break;
                                                            } else {
                                                                for (int i26 = 0; i26 < iA0715; i26++) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1G8);
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b8);
                                                            break;
                                                        }
                                                    case 1016:
                                                        if (b8 == 15) {
                                                            int iA0716 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1G5 = ECK.A1G(iA0716);
                                                            if (iA0716 < 0) {
                                                                break;
                                                            } else {
                                                                for (int i27 = 0; i27 < iA0716; i27++) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1G5);
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b8);
                                                            break;
                                                        }
                                                    case 1017:
                                                        if (b8 == 10) {
                                                            lA0C20 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b8);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b8);
                                                        break;
                                                }
                                            } else if (b8 == 10) {
                                                lA0C19 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b8);
                                            }
                                        } else if (b8 == 13) {
                                            int iA067 = AbstractC30253EFc.A06(abstractC30253EFc);
                                            mapA1H2 = ECK.A1H(iA067 * 2);
                                            if (iA067 < 0) {
                                                break;
                                            } else {
                                                for (int i28 = 0; i28 < iA067; i28++) {
                                                    AbstractC30253EFc.A0M(abstractC30253EFc, mapA1H2);
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b8);
                                        }
                                    } else if (b8 == 8) {
                                        enumC182298hz2 = (EnumC182298hz) AbstractC93744aC.A0h(EnumC182298hz.A00, abstractC30253EFc.A0f());
                                    } else {
                                        TIF.A00(abstractC30253EFc, b8);
                                    }
                                } else if (b8 == 15) {
                                    int iA0717 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1G6 = ECK.A1G(iA0717);
                                    if (iA0717 >= 0) {
                                        for (int i29 = 0; i29 < iA0717; i29++) {
                                            arrayListA1G6.add(H5F.A00(abstractC30253EFc));
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                }
                            } else if (b8 == 12) {
                                h5eA004 = H5E.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b8);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 23:
                b = c58942lE.A00;
                if (b == A0i.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F10 = null;
                    ArrayList arrayListA1F11 = null;
                    Long lA0C21 = null;
                    Long lA0C22 = null;
                    HashMap mapA1I5 = null;
                    Integer numA0B8 = null;
                    ArrayList arrayListA1F12 = null;
                    while (true) {
                        C58942lE c58942lEA0h8 = abstractC30253EFc.A0h();
                        byte b9 = c58942lEA0h8.A00;
                        if (b9 == 0) {
                            abstractC30253EFc.A0p();
                            C35803H2t c35803H2t = new C35803H2t();
                            c35803H2t.threadKeys = arrayListA1F11;
                            c35803H2t.irisSeqId = lA0C21;
                            c35803H2t.tqSeqId = lA0C22;
                            c35803H2t.requestContext = mapA1I5;
                            c35803H2t.randomNonce = numA0B8;
                            c35803H2t.irisTags = arrayListA1F12;
                            c35803H2t.metaTags = arrayListA1F10;
                            h3e = c35803H2t;
                            break;
                        } else {
                            short s9 = c58942lEA0h8.A03;
                            int i30 = 0;
                            if (s9 != 1) {
                                if (s9 != 1000) {
                                    if (s9 != 1012) {
                                        if (s9 != 1013) {
                                            switch (s9) {
                                                case 1015:
                                                    if (b9 == 15) {
                                                        int iA0718 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F12 = ECK.A1F(iA0718);
                                                        if (iA0718 < 0) {
                                                            break;
                                                        } else {
                                                            while (i30 < iA0718) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F12);
                                                                i30++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b9);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b9 == 15) {
                                                        int iA0719 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F10 = ECK.A1F(iA0719);
                                                        if (iA0719 < 0) {
                                                            break;
                                                        } else {
                                                            while (i30 < iA0719) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F10);
                                                                i30++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b9);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b9 == 10) {
                                                        lA0C22 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b9);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b9);
                                                    break;
                                            }
                                        } else if (b9 == 8) {
                                            numA0B8 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b9);
                                        }
                                    } else if (b9 == 13) {
                                        int iA068 = AbstractC30253EFc.A06(abstractC30253EFc);
                                        mapA1I5 = ECK.A1I(iA068);
                                        if (iA068 < 0) {
                                            break;
                                        } else {
                                            while (i30 < iA068) {
                                                AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I5);
                                                i30++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b9);
                                    }
                                } else if (b9 == 10) {
                                    lA0C21 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b9);
                                }
                            } else if (b9 == 15) {
                                int iA0720 = AbstractC30253EFc.A07(abstractC30253EFc);
                                arrayListA1F11 = ECK.A1F(iA0720);
                                if (iA0720 >= 0) {
                                    while (i30 < iA0720) {
                                        arrayListA1F11.add(C35827H3r.A00(abstractC30253EFc));
                                        i30++;
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b9);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 24:
                b = c58942lE.A00;
                if (b == A0f.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F13 = null;
                    H5E h5eA005 = null;
                    String strA0l5 = null;
                    FPX fpx = null;
                    Long lA0C23 = null;
                    Long lA0C24 = null;
                    HashMap mapA1I6 = null;
                    Integer numA0B9 = null;
                    ArrayList arrayListA1F14 = null;
                    ArrayList arrayListA1F15 = null;
                    while (true) {
                        C58942lE c58942lEA0h9 = abstractC30253EFc.A0h();
                        byte b10 = c58942lEA0h9.A00;
                        if (b10 == 0) {
                            abstractC30253EFc.A0p();
                            H3G h3g = new H3G();
                            h3g.messageMetadata = h5eA005;
                            h3g.activityToken = strA0l5;
                            h3g.replyType = fpx;
                            h3g.irisSeqId = lA0C23;
                            h3g.tqSeqId = lA0C24;
                            h3g.requestContext = mapA1I6;
                            h3g.randomNonce = numA0B9;
                            h3g.participants = arrayListA1F14;
                            h3g.irisTags = arrayListA1F15;
                            h3g.metaTags = arrayListA1F13;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35817H3h = h3g;
                            if (h5eA005 == null) {
                                throw FEj.A01(h3g, "Required field 'messageMetadata' was not present! Struct: ");
                            }
                        } else {
                            short s10 = c58942lEA0h9.A03;
                            if (s10 != 1) {
                                if (s10 != 2) {
                                    if (s10 != 3) {
                                        if (s10 != 1000) {
                                            int i31 = 0;
                                            switch (s10) {
                                                case 1012:
                                                    if (b10 == 13) {
                                                        int iA069 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                        mapA1I6 = ECK.A1I(iA069);
                                                        if (iA069 < 0) {
                                                            break;
                                                        } else {
                                                            while (i31 < iA069) {
                                                                AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I6);
                                                                i31++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b10);
                                                        break;
                                                    }
                                                case 1013:
                                                    if (b10 == 8) {
                                                        numA0B9 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b10);
                                                        break;
                                                    }
                                                case 1014:
                                                    if (b10 == 15) {
                                                        int iA0721 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F14 = ECK.A1F(iA0721);
                                                        if (iA0721 < 0) {
                                                            break;
                                                        } else {
                                                            while (i31 < iA0721) {
                                                                AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F14);
                                                                i31++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b10);
                                                        break;
                                                    }
                                                case 1015:
                                                    if (b10 == 15) {
                                                        int iA0722 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F15 = ECK.A1F(iA0722);
                                                        if (iA0722 < 0) {
                                                            break;
                                                        } else {
                                                            while (i31 < iA0722) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F15);
                                                                i31++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b10);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b10 == 15) {
                                                        int iA0723 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F13 = ECK.A1F(iA0723);
                                                        if (iA0723 < 0) {
                                                            break;
                                                        } else {
                                                            while (i31 < iA0723) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F13);
                                                                i31++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b10);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b10 == 10) {
                                                        lA0C24 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b10);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b10);
                                                    break;
                                            }
                                        } else if (b10 == 10) {
                                            lA0C23 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                        }
                                    } else if (b10 == 8) {
                                        int iA0f3 = abstractC30253EFc.A0f();
                                        fpx = iA0f3 != 1 ? iA0f3 != 2 ? iA0f3 != 3 ? null : FPX.COMMERCE_UNLINK : FPX.COMMERCE_LINK : FPX.ACTIVITY_REPLY;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b10);
                                    }
                                } else if (b10 == 11) {
                                    strA0l5 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b10);
                                }
                            } else if (b10 == 12) {
                                h5eA005 = H5E.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b10);
                            }
                        }
                    }
                    return c35817H3h;
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 25:
                b = c58942lE.A00;
                if (b == A0G.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList8 = null;
                    C35827H3r c35827H3rA002 = null;
                    Long lA0C25 = null;
                    String strA0l6 = null;
                    Long lA0C26 = null;
                    Long lA0C27 = null;
                    ArrayList arrayList9 = null;
                    Long lA0C28 = null;
                    String strA0l7 = null;
                    Long lA0C29 = null;
                    Long lA0C30 = null;
                    HashMap map3 = null;
                    Integer numA0B10 = null;
                    ArrayList arrayList10 = null;
                    while (true) {
                        C58942lE c58942lEA0h10 = abstractC30253EFc.A0h();
                        byte b11 = c58942lEA0h10.A00;
                        if (b11 == 0) {
                            abstractC30253EFc.A0p();
                            C35810H3a c35810H3a = new C35810H3a();
                            c35810H3a.threadKey = c35827H3rA002;
                            c35810H3a.actorFbId = lA0C25;
                            c35810H3a.deviceId = strA0l6;
                            c35810H3a.appId = lA0C26;
                            c35810H3a.timestampMs = lA0C27;
                            c35810H3a.messageIds = arrayList9;
                            c35810H3a.deliveredWatermarkTimestampMs = lA0C28;
                            c35810H3a.source = strA0l7;
                            c35810H3a.irisSeqId = lA0C29;
                            c35810H3a.tqSeqId = lA0C30;
                            c35810H3a.requestContext = map3;
                            c35810H3a.randomNonce = numA0B10;
                            c35810H3a.irisTags = arrayList10;
                            c35810H3a.metaTags = arrayList8;
                            h3e = c35810H3a;
                            break;
                        } else {
                            short s11 = c58942lEA0h10.A03;
                            if (s11 != 1000) {
                                int i32 = 0;
                                if (s11 != 1012) {
                                    if (s11 != 1013) {
                                        switch (s11) {
                                            case 1:
                                                if (b11 == 12) {
                                                    c35827H3rA002 = C35827H3r.A00(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            case 2:
                                                if (b11 == 10) {
                                                    lA0C25 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            case 3:
                                                if (b11 == 11) {
                                                    strA0l6 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            case 4:
                                                if (b11 == 10) {
                                                    lA0C26 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            case 5:
                                                if (b11 == 10) {
                                                    lA0C27 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            case 6:
                                                if (b11 == 15) {
                                                    int i33 = abstractC30253EFc.A0i().A01;
                                                    arrayList9 = new ArrayList(Math.max(0, i33));
                                                    if (i33 < 0) {
                                                        break;
                                                    } else {
                                                        while (i32 < i33) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayList9);
                                                            i32++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            case 7:
                                                if (b11 == 10) {
                                                    lA0C28 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            case 8:
                                                if (b11 == 11) {
                                                    strA0l7 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            default:
                                                switch (s11) {
                                                    case 1015:
                                                        if (b11 == 15) {
                                                            int i34 = abstractC30253EFc.A0i().A01;
                                                            arrayList10 = new ArrayList(Math.max(0, i34));
                                                            if (i34 < 0) {
                                                                break;
                                                            } else {
                                                                while (i32 < i34) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayList10);
                                                                    i32++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b11);
                                                            break;
                                                        }
                                                    case 1016:
                                                        if (b11 == 15) {
                                                            int i35 = abstractC30253EFc.A0i().A01;
                                                            arrayList8 = new ArrayList(Math.max(0, i35));
                                                            if (i35 < 0) {
                                                                break;
                                                            } else {
                                                                while (i32 < i35) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayList8);
                                                                    i32++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b11);
                                                            break;
                                                        }
                                                    case 1017:
                                                        if (b11 == 10) {
                                                            lA0C30 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b11);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b11);
                                                        break;
                                                }
                                        }
                                    } else if (b11 == 8) {
                                        numA0B10 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b11);
                                    }
                                } else if (b11 == 13) {
                                    int i36 = abstractC30253EFc.A0j().A02;
                                    map3 = new HashMap(Math.max(0, i36 * 2));
                                    if (i36 >= 0) {
                                        while (i32 < i36) {
                                            AbstractC30253EFc.A0O(abstractC30253EFc, map3);
                                            i32++;
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b11);
                                }
                            } else if (b11 == 10) {
                                lA0C29 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b11);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 26:
                b = c58942lE.A00;
                if (b == A0d.A00) {
                    abstractC30253EFc.A0o();
                    H5E h5eA006 = null;
                    Long lA0C31 = null;
                    EnumC32572FPw enumC32572FPwA00 = null;
                    Long lA0C32 = null;
                    Long lA0C33 = null;
                    Long lA0C34 = null;
                    String strA0l8 = null;
                    String strA0l9 = null;
                    String strA0l10 = null;
                    Long lA0C35 = null;
                    Long lA0C36 = null;
                    String strA0l11 = null;
                    Long lA0C37 = null;
                    Long lA0C38 = null;
                    String strA0l12 = null;
                    Long lA0C39 = null;
                    Long lA0C40 = null;
                    HashMap mapA1I7 = null;
                    Integer numA0B11 = null;
                    ArrayList arrayList11 = null;
                    ArrayList arrayList12 = null;
                    ArrayList arrayList13 = null;
                    while (true) {
                        C58942lE c58942lEA0h11 = abstractC30253EFc.A0h();
                        byte b12 = c58942lEA0h11.A00;
                        if (b12 == 0) {
                            abstractC30253EFc.A0p();
                            C35819H3j c35819H3j = new C35819H3j();
                            c35819H3j.messageMetadata = h5eA006;
                            c35819H3j.transferId = lA0C31;
                            c35819H3j.messageType = enumC32572FPwA00;
                            c35819H3j.requestId = lA0C32;
                            c35819H3j.irisSeqId = lA0C33;
                            c35819H3j.tqSeqId = lA0C34;
                            c35819H3j.subtype = strA0l8;
                            c35819H3j.amount = strA0l9;
                            c35819H3j.currency = strA0l10;
                            c35819H3j.creationTime = lA0C35;
                            c35819H3j.completedTime = lA0C36;
                            c35819H3j.senderName = strA0l11;
                            c35819H3j.senderId = lA0C37;
                            c35819H3j.senderCredentialId = lA0C38;
                            c35819H3j.receiverName = strA0l12;
                            c35819H3j.receiverId = lA0C39;
                            c35819H3j.receiverCredentialId = lA0C40;
                            c35819H3j.requestContext = mapA1I7;
                            c35819H3j.randomNonce = numA0B11;
                            c35819H3j.participants = arrayList11;
                            c35819H3j.irisTags = arrayList12;
                            c35819H3j.metaTags = arrayList13;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35817H3h = c35819H3j;
                            if (h5eA006 == null) {
                                throw FEj.A01(c35819H3j, "Required field 'messageMetadata' was not present! Struct: ");
                            }
                        } else {
                            short s12 = c58942lEA0h11.A03;
                            if (s12 != 1) {
                                if (s12 != 2) {
                                    if (s12 != 3) {
                                        if (s12 != 4) {
                                            int i37 = 0;
                                            switch (s12) {
                                                case SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE /* 1000 */:
                                                    if (b12 == 10) {
                                                        lA0C33 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1001:
                                                    if (b12 == 11) {
                                                        strA0l8 = abstractC30253EFc.A0l();
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1002:
                                                    if (b12 == 11) {
                                                        strA0l9 = abstractC30253EFc.A0l();
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1003:
                                                    if (b12 == 11) {
                                                        strA0l10 = abstractC30253EFc.A0l();
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1004:
                                                    if (b12 == 10) {
                                                        lA0C35 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1005:
                                                    if (b12 == 10) {
                                                        lA0C36 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1006:
                                                    if (b12 == 11) {
                                                        strA0l11 = abstractC30253EFc.A0l();
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1007:
                                                    if (b12 == 10) {
                                                        lA0C37 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1008:
                                                    if (b12 == 10) {
                                                        lA0C38 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1009:
                                                    if (b12 == 11) {
                                                        strA0l12 = abstractC30253EFc.A0l();
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1010:
                                                    if (b12 == 10) {
                                                        lA0C39 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1011:
                                                    if (b12 == 10) {
                                                        lA0C40 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1012:
                                                    if (b12 == 13) {
                                                        int iA0610 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                        mapA1I7 = ECK.A1I(iA0610);
                                                        if (iA0610 < 0) {
                                                            break;
                                                        } else {
                                                            while (i37 < iA0610) {
                                                                AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I7);
                                                                i37++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1013:
                                                    if (b12 == 8) {
                                                        numA0B11 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1014:
                                                    if (b12 == 15) {
                                                        int i38 = abstractC30253EFc.A0i().A01;
                                                        arrayList11 = new ArrayList(Math.max(0, i38));
                                                        if (i38 < 0) {
                                                            break;
                                                        } else {
                                                            while (i37 < i38) {
                                                                AbstractC30253EFc.A0K(abstractC30253EFc, arrayList11);
                                                                i37++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1015:
                                                    if (b12 == 15) {
                                                        int i39 = abstractC30253EFc.A0i().A01;
                                                        arrayList12 = new ArrayList(Math.max(0, i39));
                                                        if (i39 < 0) {
                                                            break;
                                                        } else {
                                                            while (i37 < i39) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList12);
                                                                i37++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b12 == 15) {
                                                        int i40 = abstractC30253EFc.A0i().A01;
                                                        arrayList13 = new ArrayList(Math.max(0, i40));
                                                        if (i40 < 0) {
                                                            break;
                                                        } else {
                                                            while (i37 < i40) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList13);
                                                                i37++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b12 == 10) {
                                                        lA0C34 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b12);
                                                    break;
                                            }
                                        } else if (b12 == 10) {
                                            lA0C32 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                        }
                                    } else if (b12 == 8) {
                                        enumC32572FPwA00 = EnumC32572FPw.A00(abstractC30253EFc.A0f());
                                    } else {
                                        TIF.A00(abstractC30253EFc, b12);
                                    }
                                } else if (b12 == 10) {
                                    lA0C31 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b12);
                                }
                            } else if (b12 == 12) {
                                h5eA006 = H5E.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b12);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 27:
                b = c58942lE.A00;
                if (b == A0I.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F16 = null;
                    EnumC32573FPx enumC32573FPxA00 = null;
                    Integer numA0B12 = null;
                    Boolean boolA097 = null;
                    HashMap mapA1H4 = null;
                    C56612SLn c56612SLnA05 = null;
                    Long lA0C41 = null;
                    Long lA0C42 = null;
                    HashMap mapA1H5 = null;
                    Integer numA0B13 = null;
                    ArrayList arrayListA1F17 = null;
                    while (true) {
                        C58942lE c58942lEA0h12 = abstractC30253EFc.A0h();
                        byte b13 = c58942lEA0h12.A00;
                        if (b13 == 0) {
                            abstractC30253EFc.A0p();
                            H3O h3o = new H3O();
                            h3o.threadFolder = enumC32573FPxA00;
                            h3o.count = numA0B12;
                            h3o.hasMore = boolA097;
                            h3o.counts = mapA1H4;
                            h3o.folderId = c56612SLnA05;
                            h3o.irisSeqId = lA0C41;
                            h3o.tqSeqId = lA0C42;
                            h3o.requestContext = mapA1H5;
                            h3o.randomNonce = numA0B13;
                            h3o.irisTags = arrayListA1F17;
                            h3o.metaTags = arrayListA1F16;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35817H3h = h3o;
                            if (enumC32573FPxA00 == null) {
                                throw FEj.A01(h3o, "Required field 'threadFolder' was not present! Struct: ");
                            }
                        } else {
                            short s13 = c58942lEA0h12.A03;
                            if (s13 != 1) {
                                if (s13 != 2) {
                                    if (s13 != 3) {
                                        if (s13 != 4) {
                                            if (s13 != 5) {
                                                if (s13 != 1000) {
                                                    if (s13 != 1012) {
                                                        if (s13 != 1013) {
                                                            switch (s13) {
                                                                case 1015:
                                                                    if (b13 == 15) {
                                                                        int iA0724 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                        arrayListA1F17 = ECK.A1F(iA0724);
                                                                        if (iA0724 < 0) {
                                                                            break;
                                                                        } else {
                                                                            for (int i41 = 0; i41 < iA0724; i41++) {
                                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F17);
                                                                            }
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b13);
                                                                        break;
                                                                    }
                                                                case 1016:
                                                                    if (b13 == 15) {
                                                                        int iA0725 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                        arrayListA1F16 = ECK.A1F(iA0725);
                                                                        if (iA0725 < 0) {
                                                                            break;
                                                                        } else {
                                                                            for (int i42 = 0; i42 < iA0725; i42++) {
                                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F16);
                                                                            }
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b13);
                                                                        break;
                                                                    }
                                                                case 1017:
                                                                    if (b13 == 10) {
                                                                        lA0C42 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                        break;
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b13);
                                                                        break;
                                                                    }
                                                                default:
                                                                    TIF.A00(abstractC30253EFc, b13);
                                                                    break;
                                                            }
                                                        } else if (b13 == 8) {
                                                            numA0B13 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b13);
                                                        }
                                                    } else if (b13 == 13) {
                                                        int iA0611 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                        mapA1H5 = ECK.A1H(iA0611 * 2);
                                                        if (iA0611 < 0) {
                                                            break;
                                                        } else {
                                                            for (int i43 = 0; i43 < iA0611; i43++) {
                                                                AbstractC30253EFc.A0O(abstractC30253EFc, mapA1H5);
                                                            }
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b13);
                                                    }
                                                } else if (b13 == 10) {
                                                    lA0C41 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b13);
                                                }
                                            } else if (b13 == 12) {
                                                c56612SLnA05 = H08.A05(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b13);
                                            }
                                        } else if (b13 == 13) {
                                            int iA0612 = AbstractC30253EFc.A06(abstractC30253EFc);
                                            mapA1H4 = ECK.A1H(iA0612 * 2);
                                            if (iA0612 < 0) {
                                                break;
                                            } else {
                                                for (int i44 = 0; i44 < iA0612; i44++) {
                                                    int iA0f4 = abstractC30253EFc.A0f();
                                                    FPT fpt = iA0f4 != 1 ? iA0f4 != 2 ? iA0f4 != 3 ? null : FPT.UNSEEN : FPT.UNREAD : FPT.TOTAL;
                                                    abstractC30253EFc.A0o();
                                                    Integer numA0B14 = null;
                                                    Boolean boolA098 = null;
                                                    while (true) {
                                                        C58942lE c58942lEA0h13 = abstractC30253EFc.A0h();
                                                        byte b14 = c58942lEA0h13.A00;
                                                        if (b14 == 0) {
                                                            abstractC30253EFc.A0p();
                                                            C35769H1l c35769H1l = new C35769H1l();
                                                            c35769H1l.count = numA0B14;
                                                            c35769H1l.hasMore = boolA098;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            if (numA0B14 == null) {
                                                                throw FEj.A01(c35769H1l, "Required field 'count' was not present! Struct: ");
                                                            }
                                                            mapA1H4.put(fpt, c35769H1l);
                                                        } else {
                                                            short s14 = c58942lEA0h13.A03;
                                                            if (s14 != 1) {
                                                                if (s14 == 2 && b14 == 2) {
                                                                    boolA098 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b14);
                                                                }
                                                            } else if (b14 == 8) {
                                                                numA0B14 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b14);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b13);
                                        }
                                    } else if (b13 == 2) {
                                        boolA097 = AbstractC30253EFc.A09(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                    }
                                } else if (b13 == 8) {
                                    numA0B12 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b13);
                                }
                            } else if (b13 == 8) {
                                enumC32573FPxA00 = EnumC32573FPx.A00(abstractC30253EFc.A0f());
                            } else {
                                TIF.A00(abstractC30253EFc, b13);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 28:
                b = c58942lE.A00;
                if (b == A0e.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F18 = null;
                    C35827H3r c35827H3rA003 = null;
                    String strA0l13 = null;
                    Long lA0C43 = null;
                    Long lA0C44 = null;
                    HashMap mapA1I8 = null;
                    Integer numA0B15 = null;
                    ArrayList arrayListA1F19 = null;
                    while (true) {
                        C58942lE c58942lEA0h14 = abstractC30253EFc.A0h();
                        byte b15 = c58942lEA0h14.A00;
                        if (b15 == 0) {
                            abstractC30253EFc.A0p();
                            H32 h32 = new H32();
                            h32.threadKey = c35827H3rA003;
                            h32.jsonBlob = strA0l13;
                            h32.irisSeqId = lA0C43;
                            h32.tqSeqId = lA0C44;
                            h32.requestContext = mapA1I8;
                            h32.randomNonce = numA0B15;
                            h32.irisTags = arrayListA1F19;
                            h32.metaTags = arrayListA1F18;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35817H3h = h32;
                            if (c35827H3rA003 == null) {
                                throw FEj.A01(h32, "Required field 'threadKey' was not present! Struct: ");
                            }
                        } else {
                            short s15 = c58942lEA0h14.A03;
                            if (s15 != 1) {
                                if (s15 != 2) {
                                    if (s15 != 1000) {
                                        int i45 = 0;
                                        if (s15 != 1012) {
                                            if (s15 != 1013) {
                                                switch (s15) {
                                                    case 1015:
                                                        if (b15 == 15) {
                                                            int iA0726 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F19 = ECK.A1F(iA0726);
                                                            if (iA0726 < 0) {
                                                                break;
                                                            } else {
                                                                while (i45 < iA0726) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F19);
                                                                    i45++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b15);
                                                            break;
                                                        }
                                                    case 1016:
                                                        if (b15 == 15) {
                                                            int iA0727 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F18 = ECK.A1F(iA0727);
                                                            if (iA0727 < 0) {
                                                                break;
                                                            } else {
                                                                while (i45 < iA0727) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F18);
                                                                    i45++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b15);
                                                            break;
                                                        }
                                                    case 1017:
                                                        if (b15 == 10) {
                                                            lA0C44 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b15);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b15);
                                                        break;
                                                }
                                            } else if (b15 == 8) {
                                                numA0B15 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b15);
                                            }
                                        } else if (b15 == 13) {
                                            int iA0613 = AbstractC30253EFc.A06(abstractC30253EFc);
                                            mapA1I8 = ECK.A1I(iA0613);
                                            if (iA0613 >= 0) {
                                                while (i45 < iA0613) {
                                                    AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I8);
                                                    i45++;
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b15);
                                        }
                                    } else if (b15 == 10) {
                                        lA0C43 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b15);
                                    }
                                } else if (b15 == 11) {
                                    strA0l13 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b15);
                                }
                            } else if (b15 == 12) {
                                c35827H3rA003 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b15);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 29:
                b = c58942lE.A00;
                if (b == A0b.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F20 = null;
                    C35827H3r c35827H3rA004 = null;
                    ArrayList arrayListA1F21 = null;
                    Long lA0C45 = null;
                    Long lA0C46 = null;
                    HashMap mapA1I9 = null;
                    Integer numA0B16 = null;
                    ArrayList arrayListA1F22 = null;
                    while (true) {
                        C58942lE c58942lEA0h15 = abstractC30253EFc.A0h();
                        byte b16 = c58942lEA0h15.A00;
                        if (b16 == 0) {
                            abstractC30253EFc.A0p();
                            H31 h31 = new H31();
                            h31.threadKey = c35827H3rA004;
                            h31.doNotDisturbRanges = arrayListA1F21;
                            h31.irisSeqId = lA0C45;
                            h31.tqSeqId = lA0C46;
                            h31.requestContext = mapA1I9;
                            h31.randomNonce = numA0B16;
                            h31.irisTags = arrayListA1F22;
                            h31.metaTags = arrayListA1F20;
                            h3e = h31;
                            break;
                        } else {
                            short s16 = c58942lEA0h15.A03;
                            if (s16 != 1) {
                                int i46 = 0;
                                if (s16 != 2) {
                                    if (s16 != 1000) {
                                        if (s16 != 1012) {
                                            if (s16 != 1013) {
                                                switch (s16) {
                                                    case 1015:
                                                        if (b16 == 15) {
                                                            int iA0728 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F22 = ECK.A1F(iA0728);
                                                            if (iA0728 < 0) {
                                                                break;
                                                            } else {
                                                                while (i46 < iA0728) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F22);
                                                                    i46++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b16);
                                                            break;
                                                        }
                                                    case 1016:
                                                        if (b16 == 15) {
                                                            int iA0729 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F20 = ECK.A1F(iA0729);
                                                            if (iA0729 < 0) {
                                                                break;
                                                            } else {
                                                                while (i46 < iA0729) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F20);
                                                                    i46++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b16);
                                                            break;
                                                        }
                                                    case 1017:
                                                        if (b16 == 10) {
                                                            lA0C46 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b16);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b16);
                                                        break;
                                                }
                                            } else if (b16 == 8) {
                                                numA0B16 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b16);
                                            }
                                        } else if (b16 == 13) {
                                            int iA0614 = AbstractC30253EFc.A06(abstractC30253EFc);
                                            mapA1I9 = ECK.A1I(iA0614);
                                            if (iA0614 < 0) {
                                                break;
                                            } else {
                                                while (i46 < iA0614) {
                                                    AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I9);
                                                    i46++;
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b16);
                                        }
                                    } else if (b16 == 10) {
                                        lA0C45 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b16);
                                    }
                                } else if (b16 == 15) {
                                    int iA0730 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F21 = ECK.A1F(iA0730);
                                    if (iA0730 >= 0) {
                                        while (i46 < iA0730) {
                                            abstractC30253EFc.A0o();
                                            Byte bValueOf = null;
                                            Short shValueOf = null;
                                            Short shValueOf2 = null;
                                            while (true) {
                                                C58942lE c58942lEA0h16 = abstractC30253EFc.A0h();
                                                byte b17 = c58942lEA0h16.A00;
                                                if (b17 == 0) {
                                                    break;
                                                }
                                                short s17 = c58942lEA0h16.A03;
                                                if (s17 != 1) {
                                                    if (s17 != 2) {
                                                        if (s17 == 3 && b17 == 6) {
                                                            shValueOf2 = Short.valueOf(abstractC30253EFc.A0m());
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b17);
                                                        }
                                                    } else if (b17 == 6) {
                                                        shValueOf = Short.valueOf(abstractC30253EFc.A0m());
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b17);
                                                    }
                                                } else if (b17 == 3) {
                                                    bValueOf = Byte.valueOf(abstractC30253EFc.A0c());
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b17);
                                                }
                                            }
                                            abstractC30253EFc.A0p();
                                            H4B h4b = new H4B();
                                            h4b.days = bValueOf;
                                            h4b.startMinutes = shValueOf;
                                            h4b.durationMinutes = shValueOf2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            H4B.A00(h4b);
                                            arrayListA1F21.add(h4b);
                                            i46++;
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b16);
                                }
                            } else if (b16 == 12) {
                                c35827H3rA004 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b16);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            default:
                return A01(c58942lE, abstractC30253EFc, s);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.H08
    public Object A07(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc) {
        byte b;
        C35808H2y c35808H2y;
        H2P h2p;
        short s = c58942lE.A03;
        if (s == 1001) {
            b = c58942lE.A00;
            if (b == A0A.A00) {
                abstractC30253EFc.A0o();
                ArrayList arrayListA1F = null;
                Boolean boolA09 = null;
                Boolean boolA092 = null;
                Long lA0C = null;
                Long lA0C2 = null;
                HashMap mapA1I = null;
                Integer numA0B = null;
                ArrayList arrayListA1F2 = null;
                while (true) {
                    C58942lE c58942lEA0h = abstractC30253EFc.A0h();
                    byte b2 = c58942lEA0h.A00;
                    if (b2 == 0) {
                        abstractC30253EFc.A0p();
                        C35808H2y c35808H2y2 = new C35808H2y();
                        c35808H2y2.isDelete = boolA09;
                        c35808H2y2.hardDelete = boolA092;
                        c35808H2y2.irisSeqId = lA0C;
                        c35808H2y2.tqSeqId = lA0C2;
                        c35808H2y2.requestContext = mapA1I;
                        c35808H2y2.randomNonce = numA0B;
                        c35808H2y2.irisTags = arrayListA1F2;
                        c35808H2y2.metaTags = arrayListA1F;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c35808H2y = c35808H2y2;
                        if (boolA09 == null) {
                            throw FEj.A01(c35808H2y2, "Required field 'isDelete' was not present! Struct: ");
                        }
                    } else {
                        short s2 = c58942lEA0h.A03;
                        if (s2 != 1) {
                            if (s2 != 2) {
                                if (s2 != 1000) {
                                    int i = 0;
                                    if (s2 != 1012) {
                                        if (s2 != 1013) {
                                            switch (s2) {
                                                case 1015:
                                                    if (b2 == 15) {
                                                        int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F2 = ECK.A1F(iA07);
                                                        if (iA07 < 0) {
                                                            break;
                                                        } else {
                                                            while (i < iA07) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F2);
                                                                i++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b2);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b2 == 15) {
                                                        int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F = ECK.A1F(iA072);
                                                        if (iA072 < 0) {
                                                            break;
                                                        } else {
                                                            while (i < iA072) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F);
                                                                i++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b2);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b2 == 10) {
                                                        lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b2);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b2);
                                                    break;
                                            }
                                        } else if (b2 == 8) {
                                            numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    } else if (b2 == 13) {
                                        int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                                        mapA1I = ECK.A1I(iA06);
                                        if (iA06 >= 0) {
                                            while (i < iA06) {
                                                AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I);
                                                i++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b2);
                                    }
                                } else if (b2 == 10) {
                                    lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b2);
                                }
                            } else if (b2 == 2) {
                                boolA092 = AbstractC30253EFc.A09(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                            }
                        } else if (b2 == 2) {
                            boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b2);
                        }
                    }
                }
                return c35808H2y;
            }
            TIF.A00(abstractC30253EFc, b);
            return null;
        }
        if (s == 1002) {
            b = c58942lE.A00;
            if (b == A0M.A00) {
                abstractC30253EFc.A0o();
                ArrayList arrayListA1F3 = null;
                C35827H3r c35827H3rA00 = null;
                String strA0l = null;
                FEn fEnA04 = null;
                Long lA0C3 = null;
                Long lA0C4 = null;
                Long lA0C5 = null;
                Long lA0C6 = null;
                HashMap mapA1I2 = null;
                Integer numA0B2 = null;
                ArrayList arrayListA1F4 = null;
                while (true) {
                    C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                    byte b3 = c58942lEA0h2.A00;
                    if (b3 == 0) {
                        abstractC30253EFc.A0p();
                        C35859H4x c35859H4x = new C35859H4x();
                        c35859H4x.threadKey = c35827H3rA00;
                        c35859H4x.messageId = strA0l;
                        c35859H4x.mutation = fEnA04;
                        c35859H4x.actorFbId = lA0C3;
                        c35859H4x.actionTimestamp = lA0C4;
                        c35859H4x.irisSeqId = lA0C5;
                        c35859H4x.tqSeqId = lA0C6;
                        c35859H4x.requestContext = mapA1I2;
                        c35859H4x.randomNonce = numA0B2;
                        c35859H4x.irisTags = arrayListA1F4;
                        c35859H4x.metaTags = arrayListA1F3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C35859H4x.A00(c35859H4x);
                        return c35859H4x;
                    }
                    short s3 = c58942lEA0h2.A03;
                    if (s3 != 1) {
                        if (s3 != 2) {
                            if (s3 != 3) {
                                if (s3 != 4) {
                                    if (s3 != 5) {
                                        if (s3 != 1000) {
                                            int i2 = 0;
                                            if (s3 != 1012) {
                                                if (s3 != 1013) {
                                                    switch (s3) {
                                                        case 1015:
                                                            if (b3 == 15) {
                                                                int iA073 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1F4 = ECK.A1F(iA073);
                                                                if (iA073 < 0) {
                                                                    break;
                                                                } else {
                                                                    while (i2 < iA073) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F4);
                                                                        i2++;
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b3);
                                                                break;
                                                            }
                                                        case 1016:
                                                            if (b3 == 15) {
                                                                int iA074 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1F3 = ECK.A1F(iA074);
                                                                if (iA074 < 0) {
                                                                    break;
                                                                } else {
                                                                    while (i2 < iA074) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F3);
                                                                        i2++;
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b3);
                                                                break;
                                                            }
                                                        case 1017:
                                                            if (b3 == 10) {
                                                                lA0C6 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b3);
                                                                break;
                                                            }
                                                        default:
                                                            TIF.A00(abstractC30253EFc, b3);
                                                            break;
                                                    }
                                                } else if (b3 == 8) {
                                                    numA0B2 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b3);
                                                }
                                            } else if (b3 == 13) {
                                                int iA062 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                mapA1I2 = ECK.A1I(iA062);
                                                if (iA062 >= 0) {
                                                    while (i2 < iA062) {
                                                        AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I2);
                                                        i2++;
                                                    }
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b3);
                                            }
                                        } else if (b3 == 10) {
                                            lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b3);
                                        }
                                    } else if (b3 == 10) {
                                        lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b3);
                                    }
                                } else if (b3 == 10) {
                                    lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b3);
                                }
                            } else if (b3 == 12) {
                                fEnA04 = H08.A04(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b3);
                            }
                        } else if (b3 == 11) {
                            strA0l = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b3);
                        }
                    } else if (b3 == 12) {
                        c35827H3rA00 = C35827H3r.A00(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b3);
                    }
                }
                AbstractC30253EFc.A0E();
                throw C0RU.createAndThrow();
            }
            TIF.A00(abstractC30253EFc, b);
            return null;
        }
        switch (s) {
            case 1:
                b = c58942lE.A00;
                if (b == A0c.A00) {
                    abstractC30253EFc.A0o();
                    Integer numA0B3 = null;
                    Long lA0C7 = null;
                    Long lA0C8 = null;
                    ArrayList arrayListA1F5 = null;
                    while (true) {
                        C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                        byte b4 = c58942lEA0h3.A00;
                        if (b4 == 0) {
                            abstractC30253EFc.A0p();
                            H2P h2p2 = new H2P();
                            h2p2.numNoOps = numA0B3;
                            h2p2.irisSeqId = lA0C7;
                            h2p2.tqSeqId = lA0C8;
                            h2p2.irisTags = arrayListA1F5;
                            h2p = h2p2;
                        } else {
                            short s4 = c58942lEA0h3.A03;
                            if (s4 != 1) {
                                if (s4 != 1000) {
                                    if (s4 != 1015) {
                                        if (s4 == 1017 && b4 == 10) {
                                            lA0C8 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b4);
                                        }
                                    } else if (b4 == 15) {
                                        int iA075 = AbstractC30253EFc.A07(abstractC30253EFc);
                                        arrayListA1F5 = ECK.A1F(iA075);
                                        if (iA075 < 0) {
                                            break;
                                        } else {
                                            for (int i3 = 0; i3 < iA075; i3++) {
                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F5);
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b4);
                                    }
                                } else if (b4 == 10) {
                                    lA0C7 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b4);
                                }
                            } else if (b4 == 8) {
                                numA0B3 = AbstractC30253EFc.A0B(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b4);
                            }
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return h2p;
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 2:
                b = c58942lE.A00;
                if (b == A0Y.A00) {
                    return H5C.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 3:
                b = c58942lE.A00;
                if (b == A0X.A00) {
                    abstractC30253EFc.A0o();
                    C35823H3n c35823H3nA00 = null;
                    C35827H3r c35827H3rA002 = null;
                    ArrayList arrayList = null;
                    Long lA0C9 = null;
                    Integer numA0B4 = null;
                    Long lA0C10 = null;
                    Long lA0C11 = null;
                    String strA0l2 = null;
                    Long lA0C12 = null;
                    FEn fEnA042 = null;
                    FEn fEnA043 = null;
                    Long lA0C13 = null;
                    Long lA0C14 = null;
                    Long lA0C15 = null;
                    HashMap map = null;
                    Integer numA0B5 = null;
                    ArrayList arrayList2 = null;
                    ArrayList arrayList3 = null;
                    while (true) {
                        C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                        byte b5 = c58942lEA0h4.A00;
                        if (b5 == 0) {
                            abstractC30253EFc.A0p();
                            C35818H3i c35818H3i = new C35818H3i();
                            c35818H3i.threadKey = c35827H3rA002;
                            c35818H3i.participants = arrayList;
                            c35818H3i.timestamp = lA0C9;
                            c35818H3i.groupThreadSubType = numA0B4;
                            c35818H3i.groupOriginatingOTID = lA0C10;
                            c35818H3i.actorFbId = lA0C11;
                            c35818H3i.name = strA0l2;
                            c35818H3i.igUserThreadFbid = lA0C12;
                            c35818H3i.localMutation = fEnA042;
                            c35818H3i.globalMutation = fEnA043;
                            c35818H3i.deletionWatermarkMs = lA0C13;
                            c35818H3i.irisSeqId = lA0C14;
                            c35818H3i.tqSeqId = lA0C15;
                            c35818H3i.requestContext = map;
                            c35818H3i.randomNonce = numA0B5;
                            c35818H3i.irisTags = arrayList2;
                            c35818H3i.metaTags = arrayList3;
                            c35818H3i.nonPersistedData = c35823H3nA00;
                            h2p = c35818H3i;
                        } else {
                            short s5 = c58942lEA0h4.A03;
                            if (s5 != 1000) {
                                if (s5 != 1012) {
                                    if (s5 != 1013) {
                                        switch (s5) {
                                            case 1:
                                                if (b5 == 12) {
                                                    c35827H3rA002 = C35827H3r.A00(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 2:
                                                if (b5 == 15) {
                                                    int i4 = abstractC30253EFc.A0i().A01;
                                                    arrayList = new ArrayList(Math.max(0, i4));
                                                    if (i4 < 0) {
                                                        break;
                                                    } else {
                                                        for (int i5 = 0; i5 < i4; i5++) {
                                                            arrayList.add(C35855H4t.A00(abstractC30253EFc));
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 3:
                                                if (b5 == 10) {
                                                    lA0C9 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 4:
                                                if (b5 == 8) {
                                                    numA0B4 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 5:
                                                if (b5 == 10) {
                                                    lA0C10 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 6:
                                                if (b5 == 10) {
                                                    lA0C11 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 7:
                                                if (b5 == 11) {
                                                    strA0l2 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 8:
                                                if (b5 == 10) {
                                                    lA0C12 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 9:
                                                if (b5 == 12) {
                                                    fEnA042 = H08.A04(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 10:
                                                if (b5 == 12) {
                                                    fEnA043 = H08.A04(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            case 11:
                                                if (b5 == 10) {
                                                    lA0C13 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                    break;
                                                }
                                            default:
                                                switch (s5) {
                                                    case 1015:
                                                        if (b5 == 15) {
                                                            int i6 = abstractC30253EFc.A0i().A01;
                                                            arrayList2 = new ArrayList(Math.max(0, i6));
                                                            if (i6 < 0) {
                                                                break;
                                                            } else {
                                                                for (int i7 = 0; i7 < i6; i7++) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayList2);
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b5);
                                                            break;
                                                        }
                                                    case 1016:
                                                        if (b5 == 15) {
                                                            int i8 = abstractC30253EFc.A0i().A01;
                                                            arrayList3 = new ArrayList(Math.max(0, i8));
                                                            if (i8 < 0) {
                                                                break;
                                                            } else {
                                                                for (int i9 = 0; i9 < i8; i9++) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayList3);
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b5);
                                                            break;
                                                        }
                                                    case 1017:
                                                        if (b5 == 10) {
                                                            lA0C15 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b5);
                                                            break;
                                                        }
                                                    case 1018:
                                                        if (b5 == 12) {
                                                            c35823H3nA00 = C35823H3n.A00(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b5);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b5);
                                                        break;
                                                }
                                        }
                                    } else if (b5 == 8) {
                                        numA0B5 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b5);
                                    }
                                } else if (b5 == 13) {
                                    int i10 = abstractC30253EFc.A0j().A02;
                                    map = new HashMap(Math.max(0, i10 * 2));
                                    if (i10 < 0) {
                                        break;
                                    } else {
                                        for (int i11 = 0; i11 < i10; i11++) {
                                            AbstractC30253EFc.A0O(abstractC30253EFc, map);
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b5);
                                }
                            } else if (b5 == 10) {
                                lA0C14 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b5);
                            }
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return h2p;
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 4:
                b = c58942lE.A00;
                if (b == A0S.A00) {
                    abstractC30253EFc.A0o();
                    C35823H3n c35823H3nA002 = null;
                    ArrayList arrayList4 = null;
                    ArrayList arrayList5 = null;
                    Long lA0C16 = null;
                    Long lA0C17 = null;
                    C35828H3s c35828H3sA00 = null;
                    String strA0l3 = null;
                    C35828H3s c35828H3sA002 = null;
                    Long lA0C18 = null;
                    Long lA0C19 = null;
                    HashMap map2 = null;
                    Integer numA0B6 = null;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    while (true) {
                        C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                        byte b6 = c58942lEA0h5.A00;
                        if (b6 == 0) {
                            abstractC30253EFc.A0p();
                            C35812H3c c35812H3c = new C35812H3c();
                            c35812H3c.threadKeys = arrayList4;
                            c35812H3c.folders = arrayList5;
                            c35812H3c.watermarkTimestamp = lA0C16;
                            c35812H3c.actionTimestamp = lA0C17;
                            c35812H3c.lastSeenItemIdBlob = c35828H3sA00;
                            c35812H3c.offlineThreadingId = strA0l3;
                            c35812H3c.lastShhSeenItemIdBlob = c35828H3sA002;
                            c35812H3c.irisSeqId = lA0C18;
                            c35812H3c.tqSeqId = lA0C19;
                            c35812H3c.requestContext = map2;
                            c35812H3c.randomNonce = numA0B6;
                            c35812H3c.irisTags = arrayList6;
                            c35812H3c.metaTags = arrayList7;
                            c35812H3c.nonPersistedData = c35823H3nA002;
                            h2p = c35812H3c;
                            break;
                        } else {
                            short s6 = c58942lEA0h5.A03;
                            if (s6 != 8) {
                                if (s6 != 1000) {
                                    int i12 = 0;
                                    if (s6 != 1012) {
                                        if (s6 != 1013) {
                                            switch (s6) {
                                                case 1:
                                                    if (b6 == 15) {
                                                        int i13 = abstractC30253EFc.A0i().A01;
                                                        arrayList4 = new ArrayList(Math.max(0, i13));
                                                        if (i13 < 0) {
                                                            break;
                                                        } else {
                                                            while (i12 < i13) {
                                                                arrayList4.add(C35827H3r.A00(abstractC30253EFc));
                                                                i12++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b6);
                                                        break;
                                                    }
                                                case 2:
                                                    if (b6 == 15) {
                                                        int i14 = abstractC30253EFc.A0i().A01;
                                                        arrayList5 = new ArrayList(Math.max(0, i14));
                                                        if (i14 < 0) {
                                                            break;
                                                        } else {
                                                            while (i12 < i14) {
                                                                arrayList5.add(EnumC32573FPx.A00(abstractC30253EFc.A0f()));
                                                                i12++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b6);
                                                        break;
                                                    }
                                                case 3:
                                                    if (b6 == 10) {
                                                        lA0C16 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b6);
                                                        break;
                                                    }
                                                case 4:
                                                    if (b6 == 10) {
                                                        lA0C17 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b6);
                                                        break;
                                                    }
                                                case 5:
                                                    if (b6 == 12) {
                                                        c35828H3sA00 = C35828H3s.A00(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b6);
                                                        break;
                                                    }
                                                case 6:
                                                    if (b6 == 11) {
                                                        strA0l3 = abstractC30253EFc.A0l();
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b6);
                                                        break;
                                                    }
                                                default:
                                                    switch (s6) {
                                                        case 1015:
                                                            if (b6 == 15) {
                                                                int i15 = abstractC30253EFc.A0i().A01;
                                                                arrayList6 = new ArrayList(Math.max(0, i15));
                                                                if (i15 < 0) {
                                                                    break;
                                                                } else {
                                                                    while (i12 < i15) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList6);
                                                                        i12++;
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b6);
                                                                break;
                                                            }
                                                        case 1016:
                                                            if (b6 == 15) {
                                                                int i16 = abstractC30253EFc.A0i().A01;
                                                                arrayList7 = new ArrayList(Math.max(0, i16));
                                                                if (i16 < 0) {
                                                                    break;
                                                                } else {
                                                                    while (i12 < i16) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList7);
                                                                        i12++;
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b6);
                                                                break;
                                                            }
                                                        case 1017:
                                                            if (b6 == 10) {
                                                                lA0C19 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b6);
                                                                break;
                                                            }
                                                        case 1018:
                                                            if (b6 == 12) {
                                                                c35823H3nA002 = C35823H3n.A00(abstractC30253EFc);
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b6);
                                                                break;
                                                            }
                                                        default:
                                                            TIF.A00(abstractC30253EFc, b6);
                                                            break;
                                                    }
                                            }
                                        } else if (b6 == 8) {
                                            numA0B6 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b6);
                                        }
                                    } else if (b6 == 13) {
                                        int i17 = abstractC30253EFc.A0j().A02;
                                        map2 = new HashMap(Math.max(0, i17 * 2));
                                        if (i17 >= 0) {
                                            while (i12 < i17) {
                                                AbstractC30253EFc.A0O(abstractC30253EFc, map2);
                                                i12++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b6);
                                    }
                                } else if (b6 == 10) {
                                    lA0C18 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b6);
                                }
                            } else if (b6 == 12) {
                                c35828H3sA002 = C35828H3s.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b6);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 5:
                b = c58942lE.A00;
                if (b == A0T.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F6 = null;
                    ArrayList arrayListA1F7 = null;
                    ArrayList arrayListA1F8 = null;
                    Long lA0C20 = null;
                    Long lA0C21 = null;
                    Long lA0C22 = null;
                    HashMap mapA1I3 = null;
                    Integer numA0B7 = null;
                    ArrayList arrayListA1F9 = null;
                    while (true) {
                        C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
                        byte b7 = c58942lEA0h6.A00;
                        if (b7 == 0) {
                            abstractC30253EFc.A0p();
                            H3A h3a = new H3A();
                            h3a.threadKeys = arrayListA1F7;
                            h3a.folders = arrayListA1F8;
                            h3a.actionTimestamp = lA0C20;
                            h3a.irisSeqId = lA0C21;
                            h3a.tqSeqId = lA0C22;
                            h3a.requestContext = mapA1I3;
                            h3a.randomNonce = numA0B7;
                            h3a.irisTags = arrayListA1F9;
                            h3a.metaTags = arrayListA1F6;
                            h2p = h3a;
                            break;
                        } else {
                            short s7 = c58942lEA0h6.A03;
                            int i18 = 0;
                            if (s7 != 1) {
                                if (s7 != 2) {
                                    if (s7 != 3) {
                                        if (s7 != 1000) {
                                            if (s7 != 1012) {
                                                if (s7 != 1013) {
                                                    switch (s7) {
                                                        case 1015:
                                                            if (b7 == 15) {
                                                                int iA076 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1F9 = ECK.A1F(iA076);
                                                                if (iA076 < 0) {
                                                                    break;
                                                                } else {
                                                                    while (i18 < iA076) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F9);
                                                                        i18++;
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b7);
                                                                break;
                                                            }
                                                        case 1016:
                                                            if (b7 == 15) {
                                                                int iA077 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1F6 = ECK.A1F(iA077);
                                                                if (iA077 < 0) {
                                                                    break;
                                                                } else {
                                                                    while (i18 < iA077) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F6);
                                                                        i18++;
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b7);
                                                                break;
                                                            }
                                                        case 1017:
                                                            if (b7 == 10) {
                                                                lA0C22 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b7);
                                                                break;
                                                            }
                                                        default:
                                                            TIF.A00(abstractC30253EFc, b7);
                                                            break;
                                                    }
                                                } else if (b7 == 8) {
                                                    numA0B7 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            } else if (b7 == 13) {
                                                int iA063 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                mapA1I3 = ECK.A1I(iA063);
                                                if (iA063 < 0) {
                                                    break;
                                                } else {
                                                    while (i18 < iA063) {
                                                        AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I3);
                                                        i18++;
                                                    }
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b7);
                                            }
                                        } else if (b7 == 10) {
                                            lA0C21 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b7);
                                        }
                                    } else if (b7 == 10) {
                                        lA0C20 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b7);
                                    }
                                } else if (b7 == 15) {
                                    int iA078 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F8 = ECK.A1F(iA078);
                                    if (iA078 >= 0) {
                                        while (i18 < iA078) {
                                            arrayListA1F8.add(EnumC32573FPx.A00(abstractC30253EFc.A0f()));
                                            i18++;
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b7);
                                }
                            } else if (b7 == 15) {
                                int iA079 = AbstractC30253EFc.A07(abstractC30253EFc);
                                arrayListA1F7 = ECK.A1F(iA079);
                                if (iA079 >= 0) {
                                    while (i18 < iA079) {
                                        arrayListA1F7.add(C35827H3r.A00(abstractC30253EFc));
                                        i18++;
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b7);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 6:
                b = c58942lE.A00;
                if (b == A0U.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList8 = null;
                    C35827H3r c35827H3rA003 = null;
                    ArrayList arrayList9 = null;
                    Boolean boolA093 = null;
                    EnumC32573FPx enumC32573FPxA00 = null;
                    Long lA0C23 = null;
                    C35823H3n c35823H3nA003 = null;
                    String strA0l4 = null;
                    Long lA0C24 = null;
                    Long lA0C25 = null;
                    HashMap map3 = null;
                    Integer numA0B8 = null;
                    ArrayList arrayList10 = null;
                    ArrayList arrayList11 = null;
                    while (true) {
                        C58942lE c58942lEA0h7 = abstractC30253EFc.A0h();
                        byte b8 = c58942lEA0h7.A00;
                        if (b8 == 0) {
                            abstractC30253EFc.A0p();
                            C35813H3d c35813H3d = new C35813H3d();
                            c35813H3d.threadKey = c35827H3rA003;
                            c35813H3d.messageIds = arrayList9;
                            c35813H3d.shouldRetainThreadIfEmpty = boolA093;
                            c35813H3d.folder = enumC32573FPxA00;
                            c35813H3d.actorFbId = lA0C23;
                            c35813H3d.nonPersistedData = c35823H3nA003;
                            c35813H3d.offlineThreadingId = strA0l4;
                            c35813H3d.irisSeqId = lA0C24;
                            c35813H3d.tqSeqId = lA0C25;
                            c35813H3d.requestContext = map3;
                            c35813H3d.randomNonce = numA0B8;
                            c35813H3d.irisTags = arrayList10;
                            c35813H3d.metaTags = arrayList11;
                            c35813H3d.attachments = arrayList8;
                            h2p = c35813H3d;
                            break;
                        } else {
                            short s8 = c58942lEA0h7.A03;
                            if (s8 != 1000) {
                                if (s8 != 1012) {
                                    if (s8 != 1013) {
                                        switch (s8) {
                                            case 1:
                                                if (b8 == 12) {
                                                    c35827H3rA003 = C35827H3r.A00(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b8);
                                                    break;
                                                }
                                            case 2:
                                                if (b8 == 15) {
                                                    int i19 = abstractC30253EFc.A0i().A01;
                                                    arrayList9 = new ArrayList(Math.max(0, i19));
                                                    if (i19 < 0) {
                                                        break;
                                                    } else {
                                                        for (int i20 = 0; i20 < i19; i20++) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayList9);
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b8);
                                                    break;
                                                }
                                            case 3:
                                                if (b8 == 2) {
                                                    boolA093 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b8);
                                                    break;
                                                }
                                            case 4:
                                                if (b8 == 8) {
                                                    enumC32573FPxA00 = EnumC32573FPx.A00(abstractC30253EFc.A0f());
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b8);
                                                    break;
                                                }
                                            case 5:
                                                if (b8 == 10) {
                                                    lA0C23 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b8);
                                                    break;
                                                }
                                            case 6:
                                                if (b8 == 12) {
                                                    c35823H3nA003 = C35823H3n.A00(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b8);
                                                    break;
                                                }
                                            case 7:
                                                if (b8 == 11) {
                                                    strA0l4 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b8);
                                                    break;
                                                }
                                            default:
                                                switch (s8) {
                                                    case 1015:
                                                        if (b8 == 15) {
                                                            int i21 = abstractC30253EFc.A0i().A01;
                                                            arrayList10 = new ArrayList(Math.max(0, i21));
                                                            if (i21 < 0) {
                                                                break;
                                                            } else {
                                                                for (int i22 = 0; i22 < i21; i22++) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayList10);
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b8);
                                                            break;
                                                        }
                                                    case 1016:
                                                        if (b8 == 15) {
                                                            int i23 = abstractC30253EFc.A0i().A01;
                                                            arrayList11 = new ArrayList(Math.max(0, i23));
                                                            if (i23 < 0) {
                                                                break;
                                                            } else {
                                                                for (int i24 = 0; i24 < i23; i24++) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayList11);
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b8);
                                                            break;
                                                        }
                                                    case 1017:
                                                        if (b8 == 10) {
                                                            lA0C25 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b8);
                                                            break;
                                                        }
                                                    case 1018:
                                                        if (b8 == 15) {
                                                            int i25 = abstractC30253EFc.A0i().A01;
                                                            arrayList8 = new ArrayList(Math.max(0, i25));
                                                            if (i25 < 0) {
                                                                break;
                                                            } else {
                                                                for (int i26 = 0; i26 < i25; i26++) {
                                                                    arrayList8.add(H5F.A00(abstractC30253EFc));
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b8);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b8);
                                                        break;
                                                }
                                        }
                                    } else if (b8 == 8) {
                                        numA0B8 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b8);
                                    }
                                } else if (b8 == 13) {
                                    int i27 = abstractC30253EFc.A0j().A02;
                                    map3 = new HashMap(Math.max(0, i27 * 2));
                                    if (i27 >= 0) {
                                        for (int i28 = 0; i28 < i27; i28++) {
                                            AbstractC30253EFc.A0O(abstractC30253EFc, map3);
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                }
                            } else if (b8 == 10) {
                                lA0C24 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b8);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 7:
                b = c58942lE.A00;
                if (b == A0s.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F10 = null;
                    ArrayList arrayListA1F11 = null;
                    Long lA0C26 = null;
                    String strA0l5 = null;
                    FPD fpd = null;
                    Long lA0C27 = null;
                    Long lA0C28 = null;
                    C35823H3n c35823H3nA004 = null;
                    HashMap mapA1H = null;
                    Integer numA0B9 = null;
                    ArrayList arrayListA1F12 = null;
                    while (true) {
                        C58942lE c58942lEA0h8 = abstractC30253EFc.A0h();
                        byte b9 = c58942lEA0h8.A00;
                        if (b9 == 0) {
                            abstractC30253EFc.A0p();
                            H3R h3r = new H3R();
                            h3r.threadKeys = arrayListA1F11;
                            h3r.actorFbId = lA0C26;
                            h3r.offlineThreadingId = strA0l5;
                            h3r.source = fpd;
                            h3r.irisSeqId = lA0C27;
                            h3r.tqSeqId = lA0C28;
                            h3r.nonPersistedData = c35823H3nA004;
                            h3r.requestContext = mapA1H;
                            h3r.randomNonce = numA0B9;
                            h3r.irisTags = arrayListA1F12;
                            h3r.metaTags = arrayListA1F10;
                            h2p = h3r;
                            break;
                        } else {
                            short s9 = c58942lEA0h8.A03;
                            if (s9 != 1) {
                                if (s9 != 2) {
                                    if (s9 != 3) {
                                        if (s9 != 4) {
                                            if (s9 != 1000) {
                                                if (s9 != 1001) {
                                                    if (s9 != 1012) {
                                                        if (s9 != 1013) {
                                                            switch (s9) {
                                                                case 1015:
                                                                    if (b9 == 15) {
                                                                        int iA0710 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                        arrayListA1F12 = ECK.A1F(iA0710);
                                                                        if (iA0710 < 0) {
                                                                            break;
                                                                        } else {
                                                                            for (int i29 = 0; i29 < iA0710; i29++) {
                                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F12);
                                                                            }
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b9);
                                                                        break;
                                                                    }
                                                                case 1016:
                                                                    if (b9 == 15) {
                                                                        int iA0711 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                        arrayListA1F10 = ECK.A1F(iA0711);
                                                                        if (iA0711 < 0) {
                                                                            break;
                                                                        } else {
                                                                            for (int i30 = 0; i30 < iA0711; i30++) {
                                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F10);
                                                                            }
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b9);
                                                                        break;
                                                                    }
                                                                case 1017:
                                                                    if (b9 == 10) {
                                                                        lA0C28 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                        break;
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b9);
                                                                        break;
                                                                    }
                                                                default:
                                                                    TIF.A00(abstractC30253EFc, b9);
                                                                    break;
                                                            }
                                                        } else if (b9 == 8) {
                                                            numA0B9 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    } else if (b9 == 13) {
                                                        int iA064 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                        mapA1H = ECK.A1H(iA064 * 2);
                                                        if (iA064 < 0) {
                                                            break;
                                                        } else {
                                                            for (int i31 = 0; i31 < iA064; i31++) {
                                                                AbstractC30253EFc.A0O(abstractC30253EFc, mapA1H);
                                                            }
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b9);
                                                    }
                                                } else if (b9 == 12) {
                                                    c35823H3nA004 = C35823H3n.A00(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b9);
                                                }
                                            } else if (b9 == 10) {
                                                lA0C27 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b9);
                                            }
                                        } else if (b9 == 8) {
                                            int iA0f = abstractC30253EFc.A0f();
                                            fpd = iA0f != 0 ? iA0f != 1 ? null : FPD.DECLINE_THREAD : FPD.HIDE_THREAD;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b9);
                                        }
                                    } else if (b9 == 11) {
                                        strA0l5 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b9);
                                    }
                                } else if (b9 == 10) {
                                    lA0C26 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b9);
                                }
                            } else if (b9 == 15) {
                                int iA0712 = AbstractC30253EFc.A07(abstractC30253EFc);
                                arrayListA1F11 = ECK.A1F(iA0712);
                                if (iA0712 >= 0) {
                                    for (int i32 = 0; i32 < iA0712; i32++) {
                                        arrayListA1F11.add(C35827H3r.A00(abstractC30253EFc));
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b9);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 8:
                b = c58942lE.A00;
                if (b == A0g.A00) {
                    abstractC30253EFc.A0o();
                    H5E h5eA00 = null;
                    ArrayList arrayListA1G = null;
                    HashMap mapA1H2 = null;
                    FEn fEnA044 = null;
                    Boolean boolA094 = null;
                    Long lA0C29 = null;
                    Long lA0C30 = null;
                    HashMap mapA1H3 = null;
                    Integer numA0B10 = null;
                    ArrayList arrayListA1G2 = null;
                    ArrayList arrayListA1G3 = null;
                    ArrayList arrayListA1G4 = null;
                    while (true) {
                        C58942lE c58942lEA0h9 = abstractC30253EFc.A0h();
                        byte b10 = c58942lEA0h9.A00;
                        if (b10 == 0) {
                            abstractC30253EFc.A0p();
                            H3W h3w = new H3W();
                            h3w.messageMetadata = h5eA00;
                            h3w.addedParticipants = arrayListA1G;
                            h3w.data = mapA1H2;
                            h3w.mutation = fEnA044;
                            h3w.updateJoinerThreadTimestamp = boolA094;
                            h3w.irisSeqId = lA0C29;
                            h3w.tqSeqId = lA0C30;
                            h3w.requestContext = mapA1H3;
                            h3w.randomNonce = numA0B10;
                            h3w.participants = arrayListA1G2;
                            h3w.irisTags = arrayListA1G3;
                            h3w.metaTags = arrayListA1G4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35808H2y = h3w;
                            if (h5eA00 == null) {
                                throw FEj.A01(h3w, "Required field 'messageMetadata' was not present! Struct: ");
                            }
                        } else {
                            short s10 = c58942lEA0h9.A03;
                            if (s10 != 1) {
                                if (s10 != 2) {
                                    if (s10 != 3) {
                                        if (s10 != 4) {
                                            if (s10 != 5) {
                                                if (s10 != 1000) {
                                                    switch (s10) {
                                                        case 1012:
                                                            if (b10 == 13) {
                                                                int iA065 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                                mapA1H3 = ECK.A1H(iA065 * 2);
                                                                if (iA065 < 0) {
                                                                    break;
                                                                } else {
                                                                    for (int i33 = 0; i33 < iA065; i33++) {
                                                                        AbstractC30253EFc.A0O(abstractC30253EFc, mapA1H3);
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b10);
                                                                break;
                                                            }
                                                        case 1013:
                                                            if (b10 == 8) {
                                                                numA0B10 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b10);
                                                                break;
                                                            }
                                                        case 1014:
                                                            if (b10 == 15) {
                                                                int iA0713 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1G2 = ECK.A1G(iA0713);
                                                                if (iA0713 < 0) {
                                                                    break;
                                                                } else {
                                                                    for (int i34 = 0; i34 < iA0713; i34++) {
                                                                        AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1G2);
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b10);
                                                                break;
                                                            }
                                                        case 1015:
                                                            if (b10 == 15) {
                                                                int iA0714 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1G3 = ECK.A1G(iA0714);
                                                                if (iA0714 < 0) {
                                                                    break;
                                                                } else {
                                                                    for (int i35 = 0; i35 < iA0714; i35++) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1G3);
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b10);
                                                                break;
                                                            }
                                                        case 1016:
                                                            if (b10 == 15) {
                                                                int iA0715 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1G4 = ECK.A1G(iA0715);
                                                                if (iA0715 < 0) {
                                                                    break;
                                                                } else {
                                                                    for (int i36 = 0; i36 < iA0715; i36++) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1G4);
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b10);
                                                                break;
                                                            }
                                                        case 1017:
                                                            if (b10 == 10) {
                                                                lA0C30 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b10);
                                                                break;
                                                            }
                                                        default:
                                                            TIF.A00(abstractC30253EFc, b10);
                                                            break;
                                                    }
                                                } else if (b10 == 10) {
                                                    lA0C29 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b10);
                                                }
                                            } else if (b10 == 2) {
                                                boolA094 = AbstractC30253EFc.A09(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b10);
                                            }
                                        } else if (b10 == 12) {
                                            fEnA044 = H08.A04(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                        }
                                    } else if (b10 == 13) {
                                        int iA066 = AbstractC30253EFc.A06(abstractC30253EFc);
                                        mapA1H2 = ECK.A1H(iA066 * 2);
                                        if (iA066 >= 0) {
                                            for (int i37 = 0; i37 < iA066; i37++) {
                                                AbstractC30253EFc.A0M(abstractC30253EFc, mapA1H2);
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b10);
                                    }
                                } else if (b10 == 15) {
                                    int iA0716 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1G = ECK.A1G(iA0716);
                                    if (iA0716 < 0) {
                                        break;
                                    } else {
                                        for (int i38 = 0; i38 < iA0716; i38++) {
                                            arrayListA1G.add(C35855H4t.A00(abstractC30253EFc));
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b10);
                                }
                            } else if (b10 == 12) {
                                h5eA00 = H5E.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b10);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 9:
                b = c58942lE.A00;
                if (b == A0h.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F13 = null;
                    H5E h5eA002 = null;
                    Long lA0C31 = null;
                    FEn fEnA045 = null;
                    Long lA0C32 = null;
                    Long lA0C33 = null;
                    HashMap mapA1I4 = null;
                    Integer numA0B11 = null;
                    ArrayList arrayListA1F14 = null;
                    ArrayList arrayListA1F15 = null;
                    while (true) {
                        C58942lE c58942lEA0h10 = abstractC30253EFc.A0h();
                        byte b11 = c58942lEA0h10.A00;
                        if (b11 == 0) {
                            abstractC30253EFc.A0p();
                            H3H h3h = new H3H();
                            h3h.messageMetadata = h5eA002;
                            h3h.leftParticipantFbId = lA0C31;
                            h3h.mutation = fEnA045;
                            h3h.irisSeqId = lA0C32;
                            h3h.tqSeqId = lA0C33;
                            h3h.requestContext = mapA1I4;
                            h3h.randomNonce = numA0B11;
                            h3h.participants = arrayListA1F14;
                            h3h.irisTags = arrayListA1F15;
                            h3h.metaTags = arrayListA1F13;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (h5eA002 == null) {
                                throw FEj.A02(h3h, "Required field 'messageMetadata' was not present! Struct: ");
                            }
                            if (lA0C31 != null) {
                                return h3h;
                            }
                            throw FEj.A02(h3h, "Required field 'leftParticipantFbId' was not present! Struct: ");
                        }
                        short s11 = c58942lEA0h10.A03;
                        if (s11 != 1) {
                            if (s11 != 2) {
                                if (s11 != 3) {
                                    if (s11 != 1000) {
                                        int i39 = 0;
                                        switch (s11) {
                                            case 1012:
                                                if (b11 == 13) {
                                                    int iA067 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                    mapA1I4 = ECK.A1I(iA067);
                                                    if (iA067 < 0) {
                                                        break;
                                                    } else {
                                                        while (i39 < iA067) {
                                                            AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I4);
                                                            i39++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            case 1013:
                                                if (b11 == 8) {
                                                    numA0B11 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            case 1014:
                                                if (b11 == 15) {
                                                    int iA0717 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                    arrayListA1F14 = ECK.A1F(iA0717);
                                                    if (iA0717 < 0) {
                                                        break;
                                                    } else {
                                                        while (i39 < iA0717) {
                                                            AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F14);
                                                            i39++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            case 1015:
                                                if (b11 == 15) {
                                                    int iA0718 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                    arrayListA1F15 = ECK.A1F(iA0718);
                                                    if (iA0718 < 0) {
                                                        break;
                                                    } else {
                                                        while (i39 < iA0718) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F15);
                                                            i39++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            case 1016:
                                                if (b11 == 15) {
                                                    int iA0719 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                    arrayListA1F13 = ECK.A1F(iA0719);
                                                    if (iA0719 < 0) {
                                                        break;
                                                    } else {
                                                        while (i39 < iA0719) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F13);
                                                            i39++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            case 1017:
                                                if (b11 == 10) {
                                                    lA0C33 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b11);
                                                    break;
                                                }
                                            default:
                                                TIF.A00(abstractC30253EFc, b11);
                                                break;
                                        }
                                    } else if (b11 == 10) {
                                        lA0C32 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b11);
                                    }
                                } else if (b11 == 12) {
                                    fEnA045 = H08.A04(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b11);
                                }
                            } else if (b11 == 10) {
                                lA0C31 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b11);
                            }
                        } else if (b11 == 12) {
                            h5eA002 = H5E.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b11);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 10:
                b = c58942lE.A00;
                if (b == A0x.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F16 = null;
                    H5E h5eA003 = null;
                    String strA0l6 = null;
                    Long lA0C34 = null;
                    Long lA0C35 = null;
                    ArrayList arrayListA1F17 = null;
                    HashMap mapA1I5 = null;
                    Integer numA0B12 = null;
                    ArrayList arrayListA1F18 = null;
                    ArrayList arrayListA1F19 = null;
                    while (true) {
                        C58942lE c58942lEA0h11 = abstractC30253EFc.A0h();
                        byte b12 = c58942lEA0h11.A00;
                        if (b12 == 0) {
                            abstractC30253EFc.A0p();
                            H3J h3j = new H3J();
                            h3j.messageMetadata = h5eA003;
                            h3j.name = strA0l6;
                            h3j.irisSeqId = lA0C34;
                            h3j.tqSeqId = lA0C35;
                            h3j.recipientFbIds = arrayListA1F17;
                            h3j.requestContext = mapA1I5;
                            h3j.randomNonce = numA0B12;
                            h3j.participants = arrayListA1F18;
                            h3j.irisTags = arrayListA1F19;
                            h3j.metaTags = arrayListA1F16;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35808H2y = h3j;
                            if (h5eA003 == null) {
                                throw FEj.A01(h3j, "Required field 'messageMetadata' was not present! Struct: ");
                            }
                        } else {
                            short s12 = c58942lEA0h11.A03;
                            if (s12 != 1) {
                                if (s12 != 2) {
                                    if (s12 != 1000) {
                                        int i40 = 0;
                                        if (s12 != 1001) {
                                            switch (s12) {
                                                case 1012:
                                                    if (b12 == 13) {
                                                        int iA068 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                        mapA1I5 = ECK.A1I(iA068);
                                                        if (iA068 < 0) {
                                                            break;
                                                        } else {
                                                            while (i40 < iA068) {
                                                                AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I5);
                                                                i40++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1013:
                                                    if (b12 == 8) {
                                                        numA0B12 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1014:
                                                    if (b12 == 15) {
                                                        int iA0720 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F18 = ECK.A1F(iA0720);
                                                        if (iA0720 < 0) {
                                                            break;
                                                        } else {
                                                            while (i40 < iA0720) {
                                                                AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F18);
                                                                i40++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1015:
                                                    if (b12 == 15) {
                                                        int iA0721 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F19 = ECK.A1F(iA0721);
                                                        if (iA0721 < 0) {
                                                            break;
                                                        } else {
                                                            while (i40 < iA0721) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F19);
                                                                i40++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b12 == 15) {
                                                        int iA0722 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F16 = ECK.A1F(iA0722);
                                                        if (iA0722 < 0) {
                                                            break;
                                                        } else {
                                                            while (i40 < iA0722) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F16);
                                                                i40++;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b12 == 10) {
                                                        lA0C35 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b12);
                                                    break;
                                            }
                                        } else if (b12 == 15) {
                                            int iA0723 = AbstractC30253EFc.A07(abstractC30253EFc);
                                            arrayListA1F17 = ECK.A1F(iA0723);
                                            if (iA0723 >= 0) {
                                                while (i40 < iA0723) {
                                                    AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F17);
                                                    i40++;
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                        }
                                    } else if (b12 == 10) {
                                        lA0C34 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b12);
                                    }
                                } else if (b12 == 11) {
                                    strA0l6 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b12);
                                }
                            } else if (b12 == 12) {
                                h5eA003 = H5E.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b12);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 11:
                b = c58942lE.A00;
                if (b == A0v.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F20 = null;
                    H5E h5eA004 = null;
                    H5F h5fA00 = null;
                    Long lA0C36 = null;
                    Long lA0C37 = null;
                    HashMap mapA1I6 = null;
                    Integer numA0B13 = null;
                    ArrayList arrayListA1F21 = null;
                    ArrayList arrayListA1F22 = null;
                    while (true) {
                        C58942lE c58942lEA0h12 = abstractC30253EFc.A0h();
                        byte b13 = c58942lEA0h12.A00;
                        if (b13 == 0) {
                            abstractC30253EFc.A0p();
                            H3C h3c = new H3C();
                            h3c.messageMetadata = h5eA004;
                            h3c.image = h5fA00;
                            h3c.irisSeqId = lA0C36;
                            h3c.tqSeqId = lA0C37;
                            h3c.requestContext = mapA1I6;
                            h3c.randomNonce = numA0B13;
                            h3c.participants = arrayListA1F21;
                            h3c.irisTags = arrayListA1F22;
                            h3c.metaTags = arrayListA1F20;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35808H2y = h3c;
                            if (h5eA004 == null) {
                                throw FEj.A01(h3c, "Required field 'messageMetadata' was not present! Struct: ");
                            }
                        } else {
                            short s13 = c58942lEA0h12.A03;
                            if (s13 != 1) {
                                if (s13 != 2) {
                                    if (s13 != 1000) {
                                        int i41 = 0;
                                        switch (s13) {
                                            case 1012:
                                                if (b13 == 13) {
                                                    int iA069 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                    mapA1I6 = ECK.A1I(iA069);
                                                    if (iA069 < 0) {
                                                        break;
                                                    } else {
                                                        while (i41 < iA069) {
                                                            AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I6);
                                                            i41++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b13);
                                                    break;
                                                }
                                            case 1013:
                                                if (b13 == 8) {
                                                    numA0B13 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b13);
                                                    break;
                                                }
                                            case 1014:
                                                if (b13 == 15) {
                                                    int iA0724 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                    arrayListA1F21 = ECK.A1F(iA0724);
                                                    if (iA0724 < 0) {
                                                        break;
                                                    } else {
                                                        while (i41 < iA0724) {
                                                            AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F21);
                                                            i41++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b13);
                                                    break;
                                                }
                                            case 1015:
                                                if (b13 == 15) {
                                                    int iA0725 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                    arrayListA1F22 = ECK.A1F(iA0725);
                                                    if (iA0725 < 0) {
                                                        break;
                                                    } else {
                                                        while (i41 < iA0725) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F22);
                                                            i41++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b13);
                                                    break;
                                                }
                                            case 1016:
                                                if (b13 == 15) {
                                                    int iA0726 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                    arrayListA1F20 = ECK.A1F(iA0726);
                                                    if (iA0726 < 0) {
                                                        break;
                                                    } else {
                                                        while (i41 < iA0726) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F20);
                                                            i41++;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b13);
                                                    break;
                                                }
                                            case 1017:
                                                if (b13 == 10) {
                                                    lA0C37 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b13);
                                                    break;
                                                }
                                            default:
                                                TIF.A00(abstractC30253EFc, b13);
                                                break;
                                        }
                                    } else if (b13 == 10) {
                                        lA0C36 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                    }
                                } else if (b13 == 12) {
                                    h5fA00 = H5F.A00(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b13);
                                }
                            } else if (b13 == 12) {
                                h5eA004 = H5E.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b13);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 12:
                b = c58942lE.A00;
                if (b == A0w.A00) {
                    abstractC30253EFc.A0o();
                    C35823H3n c35823H3nA005 = null;
                    C35827H3r c35827H3rA004 = null;
                    Long lA0C38 = null;
                    Long lA0C39 = null;
                    String strA0l7 = null;
                    Long lA0C40 = null;
                    Long lA0C41 = null;
                    HashMap mapA1I7 = null;
                    Integer numA0B14 = null;
                    ArrayList arrayListA1F23 = null;
                    ArrayList arrayListA1F24 = null;
                    while (true) {
                        C58942lE c58942lEA0h13 = abstractC30253EFc.A0h();
                        byte b14 = c58942lEA0h13.A00;
                        if (b14 == 0) {
                            abstractC30253EFc.A0p();
                            H3S h3s = new H3S();
                            h3s.threadKey = c35827H3rA004;
                            h3s.expireTime = lA0C38;
                            h3s.actorFbId = lA0C39;
                            h3s.offlineThreadingId = strA0l7;
                            h3s.irisSeqId = lA0C40;
                            h3s.tqSeqId = lA0C41;
                            h3s.requestContext = mapA1I7;
                            h3s.randomNonce = numA0B14;
                            h3s.irisTags = arrayListA1F23;
                            h3s.metaTags = arrayListA1F24;
                            h3s.nonPersistedData = c35823H3nA005;
                            h2p = h3s;
                        } else {
                            short s14 = c58942lEA0h13.A03;
                            if (s14 != 1) {
                                if (s14 != 2) {
                                    if (s14 != 3) {
                                        if (s14 != 4) {
                                            if (s14 != 1000) {
                                                int i42 = 0;
                                                if (s14 != 1012) {
                                                    if (s14 != 1013) {
                                                        switch (s14) {
                                                            case 1015:
                                                                if (b14 == 15) {
                                                                    int iA0727 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                    arrayListA1F23 = ECK.A1F(iA0727);
                                                                    if (iA0727 < 0) {
                                                                        break;
                                                                    } else {
                                                                        while (i42 < iA0727) {
                                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F23);
                                                                            i42++;
                                                                        }
                                                                        break;
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b14);
                                                                    break;
                                                                }
                                                            case 1016:
                                                                if (b14 == 15) {
                                                                    int iA0728 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                    arrayListA1F24 = ECK.A1F(iA0728);
                                                                    if (iA0728 < 0) {
                                                                        break;
                                                                    } else {
                                                                        while (i42 < iA0728) {
                                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F24);
                                                                            i42++;
                                                                        }
                                                                        break;
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b14);
                                                                    break;
                                                                }
                                                            case 1017:
                                                                if (b14 == 10) {
                                                                    lA0C41 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                    break;
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b14);
                                                                    break;
                                                                }
                                                            case 1018:
                                                                if (b14 == 12) {
                                                                    c35823H3nA005 = C35823H3n.A00(abstractC30253EFc);
                                                                    break;
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b14);
                                                                    break;
                                                                }
                                                            default:
                                                                TIF.A00(abstractC30253EFc, b14);
                                                                break;
                                                        }
                                                    } else if (b14 == 8) {
                                                        numA0B14 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b14);
                                                    }
                                                } else if (b14 == 13) {
                                                    int iA0610 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                    mapA1I7 = ECK.A1I(iA0610);
                                                    if (iA0610 < 0) {
                                                        break;
                                                    } else {
                                                        while (i42 < iA0610) {
                                                            AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I7);
                                                            i42++;
                                                        }
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b14);
                                                }
                                            } else if (b14 == 10) {
                                                lA0C40 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b14);
                                            }
                                        } else if (b14 == 11) {
                                            strA0l7 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b14);
                                        }
                                    } else if (b14 == 10) {
                                        lA0C39 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b14);
                                    }
                                } else if (b14 == 10) {
                                    lA0C38 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b14);
                                }
                            } else if (b14 == 12) {
                                c35827H3rA004 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b14);
                            }
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return h2p;
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 13:
                b = c58942lE.A00;
                if (b == A0r.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F25 = null;
                    C35827H3r c35827H3rA005 = null;
                    EnumC32564FPo enumC32564FPo = null;
                    Long lA0C42 = null;
                    Long lA0C43 = null;
                    HashMap mapA1I8 = null;
                    Integer numA0B15 = null;
                    ArrayList arrayListA1F26 = null;
                    while (true) {
                        C58942lE c58942lEA0h14 = abstractC30253EFc.A0h();
                        byte b15 = c58942lEA0h14.A00;
                        if (b15 == 0) {
                            abstractC30253EFc.A0p();
                            H34 h34 = new H34();
                            h34.threadKey = c35827H3rA005;
                            h34.action = enumC32564FPo;
                            h34.irisSeqId = lA0C42;
                            h34.tqSeqId = lA0C43;
                            h34.requestContext = mapA1I8;
                            h34.randomNonce = numA0B15;
                            h34.irisTags = arrayListA1F26;
                            h34.metaTags = arrayListA1F25;
                            h2p = h34;
                            break;
                        } else {
                            short s15 = c58942lEA0h14.A03;
                            if (s15 != 1) {
                                if (s15 != 2) {
                                    if (s15 != 1000) {
                                        int i43 = 0;
                                        if (s15 != 1012) {
                                            if (s15 != 1013) {
                                                switch (s15) {
                                                    case 1015:
                                                        if (b15 == 15) {
                                                            int iA0729 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F26 = ECK.A1F(iA0729);
                                                            if (iA0729 < 0) {
                                                                break;
                                                            } else {
                                                                while (i43 < iA0729) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F26);
                                                                    i43++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b15);
                                                            break;
                                                        }
                                                    case 1016:
                                                        if (b15 == 15) {
                                                            int iA0730 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                            arrayListA1F25 = ECK.A1F(iA0730);
                                                            if (iA0730 < 0) {
                                                                break;
                                                            } else {
                                                                while (i43 < iA0730) {
                                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F25);
                                                                    i43++;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b15);
                                                            break;
                                                        }
                                                    case 1017:
                                                        if (b15 == 10) {
                                                            lA0C43 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b15);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b15);
                                                        break;
                                                }
                                            } else if (b15 == 8) {
                                                numA0B15 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b15);
                                            }
                                        } else if (b15 == 13) {
                                            int iA0611 = AbstractC30253EFc.A06(abstractC30253EFc);
                                            mapA1I8 = ECK.A1I(iA0611);
                                            if (iA0611 >= 0) {
                                                while (i43 < iA0611) {
                                                    AbstractC30253EFc.A0O(abstractC30253EFc, mapA1I8);
                                                    i43++;
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b15);
                                        }
                                    } else if (b15 == 10) {
                                        lA0C42 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b15);
                                    }
                                } else if (b15 == 8) {
                                    int iA0f2 = abstractC30253EFc.A0f();
                                    enumC32564FPo = iA0f2 != 0 ? iA0f2 != 1 ? iA0f2 != 2 ? iA0f2 != 3 ? iA0f2 != 4 ? null : EnumC32564FPo.ACTION_PAGE_FOLLOWUP_REMOVE : EnumC32564FPo.ACTION_PAGE_FOLLOWUP : EnumC32564FPo.ACTION_UNARCHIVED : EnumC32564FPo.ACTION_ARCHIVED : EnumC32564FPo.ACTION_INVALID;
                                } else {
                                    TIF.A00(abstractC30253EFc, b15);
                                }
                            } else if (b15 == 12) {
                                c35827H3rA005 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b15);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            case 14:
                b = c58942lE.A00;
                if (b == A0t.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList12 = null;
                    C35827H3r c35827H3rA006 = null;
                    EnumC32573FPx enumC32573FPxA002 = null;
                    C56612SLn c56612SLnA05 = null;
                    FEn fEnA046 = null;
                    Long lA0C44 = null;
                    String strA0l8 = null;
                    Long lA0C45 = null;
                    Long lA0C46 = null;
                    C56612SLn c56612SLnA052 = null;
                    C35823H3n c35823H3nA006 = null;
                    HashMap map4 = null;
                    Integer numA0B16 = null;
                    ArrayList arrayList13 = null;
                    while (true) {
                        C58942lE c58942lEA0h15 = abstractC30253EFc.A0h();
                        byte b16 = c58942lEA0h15.A00;
                        if (b16 == 0) {
                            abstractC30253EFc.A0p();
                            C35814H3e c35814H3e = new C35814H3e();
                            c35814H3e.threadKey = c35827H3rA006;
                            c35814H3e.folder = enumC32573FPxA002;
                            c35814H3e.folderId = c56612SLnA05;
                            c35814H3e.mutation = fEnA046;
                            c35814H3e.actorFbId = lA0C44;
                            c35814H3e.offlineThreadingId = strA0l8;
                            c35814H3e.irisSeqId = lA0C45;
                            c35814H3e.tqSeqId = lA0C46;
                            c35814H3e.originalFolderId = c56612SLnA052;
                            c35814H3e.nonPersistedData = c35823H3nA006;
                            c35814H3e.requestContext = map4;
                            c35814H3e.randomNonce = numA0B16;
                            c35814H3e.irisTags = arrayList13;
                            c35814H3e.metaTags = arrayList12;
                            h2p = c35814H3e;
                            break;
                        } else {
                            short s16 = c58942lEA0h15.A03;
                            if (s16 != 1012) {
                                if (s16 != 1013) {
                                    switch (s16) {
                                        case 1:
                                            if (b16 == 12) {
                                                c35827H3rA006 = C35827H3r.A00(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b16);
                                                break;
                                            }
                                        case 2:
                                            if (b16 == 8) {
                                                enumC32573FPxA002 = EnumC32573FPx.A00(abstractC30253EFc.A0f());
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b16);
                                                break;
                                            }
                                        case 3:
                                            if (b16 == 12) {
                                                c56612SLnA05 = H08.A05(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b16);
                                                break;
                                            }
                                        case 4:
                                            if (b16 == 12) {
                                                fEnA046 = H08.A04(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b16);
                                                break;
                                            }
                                        case 5:
                                            if (b16 == 10) {
                                                lA0C44 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b16);
                                                break;
                                            }
                                        case 6:
                                            if (b16 == 11) {
                                                strA0l8 = abstractC30253EFc.A0l();
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b16);
                                                break;
                                            }
                                        default:
                                            switch (s16) {
                                                case SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE /* 1000 */:
                                                    if (b16 == 10) {
                                                        lA0C45 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b16);
                                                        break;
                                                    }
                                                case 1001:
                                                    if (b16 == 12) {
                                                        c56612SLnA052 = H08.A05(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b16);
                                                        break;
                                                    }
                                                case 1002:
                                                    if (b16 == 12) {
                                                        c35823H3nA006 = C35823H3n.A00(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b16);
                                                        break;
                                                    }
                                                default:
                                                    switch (s16) {
                                                        case 1015:
                                                            if (b16 == 15) {
                                                                int i44 = abstractC30253EFc.A0i().A01;
                                                                arrayList13 = new ArrayList(Math.max(0, i44));
                                                                if (i44 < 0) {
                                                                    break;
                                                                } else {
                                                                    for (int i45 = 0; i45 < i44; i45++) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList13);
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b16);
                                                                break;
                                                            }
                                                        case 1016:
                                                            if (b16 == 15) {
                                                                int i46 = abstractC30253EFc.A0i().A01;
                                                                arrayList12 = new ArrayList(Math.max(0, i46));
                                                                if (i46 < 0) {
                                                                    break;
                                                                } else {
                                                                    for (int i47 = 0; i47 < i46; i47++) {
                                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList12);
                                                                    }
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b16);
                                                                break;
                                                            }
                                                        case 1017:
                                                            if (b16 == 10) {
                                                                lA0C46 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b16);
                                                                break;
                                                            }
                                                        default:
                                                            TIF.A00(abstractC30253EFc, b16);
                                                            break;
                                                    }
                                            }
                                    }
                                } else if (b16 == 8) {
                                    numA0B16 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b16);
                                }
                            } else if (b16 == 13) {
                                int i48 = abstractC30253EFc.A0j().A02;
                                map4 = new HashMap(Math.max(0, i48 * 2));
                                if (i48 >= 0) {
                                    for (int i49 = 0; i49 < i48; i49++) {
                                        AbstractC30253EFc.A0O(abstractC30253EFc, map4);
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b16);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, b);
                return null;
            default:
                return A02(c58942lE, abstractC30253EFc, s);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof C32394FEw) {
            return A0A((H08) obj);
        }
        return false;
    }

    @Override // p000X.H08
    public C58942lE getFieldDesc(int i) {
        if (i == 1001) {
            return A0A;
        }
        if (i == 1002) {
            return A0M;
        }
        switch (i) {
            case 1:
                return A0c;
            case 2:
                return A0Y;
            case 3:
                return A0X;
            case 4:
                return A0S;
            case 5:
                return A0T;
            case 6:
                return A0U;
            case 7:
                return A0s;
            case 8:
                return A0g;
            case 9:
                return A0h;
            case 10:
                return A0x;
            case 11:
                return A0v;
            case 12:
                return A0w;
            case 13:
                return A0r;
            case 14:
                return A0t;
            case 15:
                return A0n;
            case 16:
                return A0y;
            case 17:
                return A04;
            case 18:
                return A0J;
            case 19:
                return A0k;
            case 20:
                return A09;
            case 21:
                return A0R;
            case 22:
                return A0p;
            case 23:
                return A0i;
            case 24:
                return A0f;
            case 25:
                return A0G;
            case 26:
                return A0d;
            case 27:
                return A0I;
            case 28:
                return A0e;
            case 29:
                return A0b;
            case 30:
                return A0m;
            case 31:
                return A0z;
            case 32:
                return A0V;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return A0L;
            case 34:
                return A0K;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return A02;
            case 36:
                return A03;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return A0o;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return A0Q;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return A07;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return A08;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A06;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A0B;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return A0a;
            case 44:
                return A0N;
            case 45:
                return A0O;
            case 46:
                return A0C;
            case 47:
                return A0l;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return A0W;
            case 49:
                return A0q;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return A0u;
            case 51:
                return A0Z;
            case 52:
                return A0H;
            case 53:
                return A0P;
            case 54:
                return A05;
            case 55:
                return A0E;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return A0F;
            case 57:
                return A01;
            case 58:
                return A0j;
            case 59:
                return A0D;
            default:
                throw AbstractC10760Rg.A03("Unknown field id ", i);
        }
    }

    public int hashCode() {
        return H08.A03(this);
    }
}
