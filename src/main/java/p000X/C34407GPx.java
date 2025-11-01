package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.model.LoadMoreState;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.GPx */
/* loaded from: classes7.dex */
public final class C34407GPx {
    public static final FO6 A0K = FO6.LANDING_STATE;
    public FbUserSession A00;
    public G6C A01;
    public String A02;
    public boolean A03;
    public final boolean A0J;
    public final C273418w A0E = C273318u.A00(99318);
    public final C273418w A0F = C273318u.A00(99319);
    public final C273418w A0D = AbstractC22354AkF.A0J();
    public final C273418w A0B = C273318u.A00(99312);
    public final C273418w A08 = AbstractC165607oQ.A0O();
    public final C273418w A09 = C273518x.A00(99347);
    public final C273418w A0C = C273318u.A00(99317);
    public final C273418w A05 = C273318u.A00(99968);
    public final C273418w A06 = C273318u.A00(99345);
    public final C273418w A0H = C273518x.A00(66956);
    public final C273418w A0G = ECG.A0L();
    public final C273418w A04 = C273518x.A00(99316);
    public final C273418w A0A = C273518x.A00(99348);
    public final C273418w A07 = C273518x.A00(99835);
    public final SettableFuture A0I = C18N.A0f();

    public C34407GPx() {
        C273418w.A0D(this.A0G);
        C1BN.A09();
        this.A0J = C18N.A1X(C1CO.A08(), 36315932762909136L);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x003c A[Catch: all -> 0x0295, TryCatch #0 {all -> 0x0295, blocks: (B:95:0x0008, B:98:0x0019, B:100:0x0022, B:177:0x028d, B:178:0x0290, B:179:0x0294, B:101:0x0030, B:103:0x003c, B:105:0x005d, B:107:0x0068, B:110:0x0074, B:112:0x007e, B:114:0x0084, B:116:0x008a, B:118:0x008e, B:120:0x0095, B:121:0x00a2, B:123:0x00aa, B:125:0x00b1, B:127:0x00b7, B:129:0x00bd, B:150:0x014c, B:152:0x0171, B:154:0x0180, B:160:0x0198, B:162:0x01a5, B:164:0x01d9, B:167:0x01ec, B:169:0x0213, B:171:0x0229, B:173:0x023f, B:157:0x0192, B:159:0x0196, B:139:0x00f9, B:141:0x0102, B:143:0x0115, B:145:0x011e, B:149:0x0137, B:132:0x00c2, B:134:0x00cb, B:136:0x00de, B:176:0x0289), top: B:183:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00aa A[Catch: all -> 0x0295, TryCatch #0 {all -> 0x0295, blocks: (B:95:0x0008, B:98:0x0019, B:100:0x0022, B:177:0x028d, B:178:0x0290, B:179:0x0294, B:101:0x0030, B:103:0x003c, B:105:0x005d, B:107:0x0068, B:110:0x0074, B:112:0x007e, B:114:0x0084, B:116:0x008a, B:118:0x008e, B:120:0x0095, B:121:0x00a2, B:123:0x00aa, B:125:0x00b1, B:127:0x00b7, B:129:0x00bd, B:150:0x014c, B:152:0x0171, B:154:0x0180, B:160:0x0198, B:162:0x01a5, B:164:0x01d9, B:167:0x01ec, B:169:0x0213, B:171:0x0229, B:173:0x023f, B:157:0x0192, B:159:0x0196, B:139:0x00f9, B:141:0x0102, B:143:0x0115, B:145:0x011e, B:149:0x0137, B:132:0x00c2, B:134:0x00cb, B:136:0x00de, B:176:0x0289), top: B:183:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final SettableFuture A00(EnumC32514FNq enumC32514FNq, ThreadKey threadKey, C34407GPx c34407GPx, String str) {
        int iA08;
        G6C g6c;
        int iA082;
        boolean z;
        LoadMoreState loadMoreState;
        LoadMoreState loadMoreState2;
        C02M.A05("BroadcastFlowSuggestionsFetcher.fetchTopContacts", -1666812300);
        try {
            C35640Gwp c35640Gwp = new C35640Gwp(enumC32514FNq, c34407GPx, str, 9);
            if (threadKey != null) {
                C273418w.A0D(c34407GPx.A0G);
                if (c34407GPx.A00 != null) {
                    ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323002280464090L);
                    C33931FyK c33931FyK = (C33931FyK) C273418w.A0D(c34407GPx.A04);
                    if (c34407GPx.A00 == null) {
                        C273418w.A0C(c33931FyK.A00).markerAnnotate(276892616, "top_contacts_client_type", enumC32514FNq.name());
                        C273418w.A0C(c33931FyK.A00).markerPoint(276892616, "top_contacts/query_start");
                        if (c34407GPx.A00 != null) {
                            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                            FbUserSession fbUserSession = c34407GPx.A00;
                            if (fbUserSession != null) {
                                C52Y c52y = (C52Y) C1C7.A05(fbUserSession, 98472);
                                G6C g6c2 = c34407GPx.A01;
                                if (g6c2 != null) {
                                    C0M4 c0m4A0I = AbstractC165607oQ.A0I(c34407GPx.A07);
                                    FbUserSession fbUserSession2 = c34407GPx.A00;
                                    if (fbUserSession2 != null) {
                                        if (!C34267GFq.A00(fbUserSession2) || (loadMoreState2 = g6c2.A0D) == LoadMoreState.LOADING || loadMoreState2 == LoadMoreState.LOADED) {
                                            C273418w.A0D(c34407GPx.A0G);
                                            if (c34407GPx.A00 != null) {
                                                if (C31351Sk.A05(C18N.A1X(C1CO.A08(), 36321507631056534L))) {
                                                    C273418w.A0D(c34407GPx.A0G);
                                                    C1BN.A09();
                                                    iA08 = C18N.A08(C1CO.A08(), 36602982607821311L);
                                                } else {
                                                    iA08 = 80;
                                                }
                                                Integer numValueOf = Integer.valueOf(iA08);
                                                g6c = c34407GPx.A01;
                                                if (g6c != null) {
                                                    c0m4A0I.get();
                                                    FbUserSession fbUserSession3 = c34407GPx.A00;
                                                    if (fbUserSession3 != null) {
                                                        if (!C34267GFq.A00(fbUserSession3) || (loadMoreState = g6c.A0D) == LoadMoreState.LOADING || loadMoreState == LoadMoreState.LOADED) {
                                                            C273418w.A0D(c34407GPx.A0G);
                                                            if (c34407GPx.A00 != null) {
                                                                if (C31351Sk.A05(C18N.A1X(C1CO.A08(), 36321507631187607L))) {
                                                                    C273418w.A0D(c34407GPx.A0G);
                                                                    if (c34407GPx.A00 != null) {
                                                                        if (C31351Sk.A05(C18N.A1X(C1CO.A08(), 36321507631384217L))) {
                                                                            iA082 = 100;
                                                                        } else {
                                                                            C273418w.A0D(c34407GPx.A0G);
                                                                            C1BN.A09();
                                                                            iA082 = C18N.A08(C1CO.A08(), 36602982607952384L);
                                                                        }
                                                                    }
                                                                } else {
                                                                    iA082 = MapboxConstants.ANIMATION_DURATION;
                                                                }
                                                            }
                                                        } else {
                                                            iA082 = 0;
                                                        }
                                                        Integer numValueOf2 = Integer.valueOf(iA082);
                                                        C273418w.A0D(c34407GPx.A0G);
                                                        C1BN.A09();
                                                        Integer numValueOf3 = Integer.valueOf(C18N.A08(C1CO.A03(), 72622931993232590L));
                                                        Boolean boolA0K = AnonymousClass001.A0K();
                                                        G6C g6c3 = c34407GPx.A01;
                                                        if (g6c3 != null) {
                                                            Boolean boolValueOf = Boolean.valueOf(g6c3.A0u);
                                                            C273418w.A0D(c34407GPx.A0G);
                                                            if (c34407GPx.A00 != null) {
                                                                if (!C18N.A1X(C1CO.A08(), 36323002279087821L)) {
                                                                    G6C g6c4 = c34407GPx.A01;
                                                                    z = g6c4 != null ? g6c4.A0u : false;
                                                                }
                                                                Boolean boolValueOf2 = Boolean.valueOf(z);
                                                                C273418w.A0G(c34407GPx.A0H);
                                                                if (c34407GPx.A00 != null) {
                                                                    Boolean boolA0b = C18P.A0b(C1CO.A08(), 36317045160161278L);
                                                                    Boolean boolValueOf3 = Boolean.valueOf(c34407GPx.A03);
                                                                    Boolean boolValueOf4 = Boolean.valueOf(((C31351Sk) C273418w.A0D(c34407GPx.A0G)).A06());
                                                                    Integer numA11 = AbstractC165607oQ.A11();
                                                                    C273418w.A0D(c34407GPx.A0G);
                                                                    if (c34407GPx.A00 != null) {
                                                                        Integer numValueOf4 = Integer.valueOf(C18N.A1X(C1CO.A08(), 36321507630859925L) ? 51 : 34);
                                                                        ImmutableList immutableListM410of = ImmutableList.m410of();
                                                                        C273418w.A0D(c34407GPx.A0G);
                                                                        Boolean boolValueOf5 = Boolean.valueOf(C31351Sk.A02());
                                                                        Boolean boolA0b2 = C18P.A0b(interfaceC90164IoA08, 36322426753141628L);
                                                                        C273418w.A0D(c34407GPx.A0G);
                                                                        if (c34407GPx.A00 != null) {
                                                                            Boolean boolA0b3 = C18P.A0b(C1CO.A08(), 36323002279546579L);
                                                                            C273418w.A0D(c34407GPx.A0G);
                                                                            if (c34407GPx.A00 != null) {
                                                                                Boolean boolA0b4 = C18P.A0b(C1CO.A08(), 36323002280529627L);
                                                                                C273418w.A0D(c34407GPx.A0G);
                                                                                if (c34407GPx.A00 != null) {
                                                                                    Boolean boolA0b5 = C18P.A0b(C1CO.A08(), 36323002280857310L);
                                                                                    Double dValueOf = Double.valueOf(0.0d);
                                                                                    Double dValueOf2 = Double.valueOf(1.0d);
                                                                                    PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c34407GPx.A0D).A00("1231747217564692");
                                                                                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52y.mMailboxApiHandleMetaProvider.ARm(0);
                                                                                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c35640Gwp);
                                                                                    C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new Gy3(c52y, mailboxFutureImplA06, privacyContextA00, boolA0K, boolValueOf, boolValueOf2, boolA0b, boolValueOf3, boolValueOf4, false, false, boolValueOf5, boolA0K, boolA0b2, false, boolA0b3, boolA0b4, false, boolA0b5, false, numValueOf, numValueOf2, numValueOf3, numA11, numValueOf4, dValueOf, dValueOf2, immutableListM410of), false);
                                                                                    SettableFuture settableFuture = c34407GPx.A0I;
                                                                                    C02M.A00(754672341);
                                                                                    return settableFuture;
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
                                        } else {
                                            c0m4A0I.get();
                                            if (c34407GPx.A00 != null) {
                                                iA08 = C18N.A08(C1CO.A08(), 36604618989706498L);
                                                Integer numValueOf5 = Integer.valueOf(iA08);
                                                g6c = c34407GPx.A01;
                                                if (g6c != null) {
                                                }
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O("model");
                            }
                        }
                    }
                }
                C24750yX.A0O("fbUserSession");
            } else {
                C33931FyK c33931FyK2 = (C33931FyK) C273418w.A0D(c34407GPx.A04);
                if (c34407GPx.A00 == null) {
                    C24750yX.A0O("fbUserSession");
                }
            }
            throw C0RU.createAndThrow();
        } catch (Throwable th) {
            C02M.A00(-2110392547);
            throw th;
        }
    }
}
