package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.ArrayMap;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.analytics.reliability.AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo;
import com.facebook.messaging.business.share.model.MessengerPlatformExtensibleShareContentFields;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.AiActivityShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ContactShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.LinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.OpenGraphShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.PlatformExtensionShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.PlatformLinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.ContactShareModel;
import com.facebook.messaging.sharing.broadcastflow.model.rooms.SpeakeasyRoomShareIntentModel;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.msys.mci.PlatformLogger;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.share.model.LinksPreview;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GT7 {
    public Context A00;
    public EPL A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public D9J A0N;
    public C35481Gt2 A0O;
    public C35478Gsz A0P;
    public ImmutableList A0Q;

    public static long A00(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        if (str.equals("image/gif")) {
            return 3L;
        }
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length < 2) {
            return 0L;
        }
        String str2 = strArrSplit[0];
        switch (str2.hashCode()) {
            case 93166550:
                return str2.equals("audio") ? 5L : 0L;
            case 100313435:
                return str2.equals("image") ? 2L : 0L;
            case 112202875:
                return str2.equals("video") ? 4L : 0L;
            default:
                return 0L;
        }
    }

    public static BroadcastFlowMnetItem A01(ThreadKey threadKey, BroadcastFlowMnetItem broadcastFlowMnetItem) {
        if (broadcastFlowMnetItem == null) {
            return null;
        }
        int i = broadcastFlowMnetItem.A00;
        String str = broadcastFlowMnetItem.A0C;
        String str2 = broadcastFlowMnetItem.A0D;
        Long l = broadcastFlowMnetItem.A09;
        Long l2 = broadcastFlowMnetItem.A0A;
        String str3 = broadcastFlowMnetItem.A0E;
        int i2 = broadcastFlowMnetItem.A01;
        Boolean bool = broadcastFlowMnetItem.A08;
        String str4 = broadcastFlowMnetItem.A0F;
        String str5 = broadcastFlowMnetItem.A0G;
        String str6 = broadcastFlowMnetItem.A0H;
        FOT fot = broadcastFlowMnetItem.A05;
        ImmutableMap immutableMap = broadcastFlowMnetItem.A07;
        int i3 = broadcastFlowMnetItem.A02;
        String str7 = broadcastFlowMnetItem.A0I;
        String str8 = broadcastFlowMnetItem.A0J;
        String str9 = broadcastFlowMnetItem.A0K;
        String str10 = broadcastFlowMnetItem.A0L;
        String str11 = broadcastFlowMnetItem.A0M;
        String str12 = broadcastFlowMnetItem.A0N;
        FO6 fo6 = broadcastFlowMnetItem.A06;
        String str13 = broadcastFlowMnetItem.A0O;
        String str14 = broadcastFlowMnetItem.A0P;
        String str15 = broadcastFlowMnetItem.A0Q;
        long j = broadcastFlowMnetItem.A04;
        return new BroadcastFlowMnetItem(fot, fo6, immutableMap, bool, l, l2, broadcastFlowMnetItem.A0B, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, broadcastFlowMnetItem.A0R, C18N.A0y(broadcastFlowMnetItem.A0S), i, i2, i3, ECI.A04(threadKey), j);
    }

    public static ImmutableList A02(FbUserSession fbUserSession, C1CR c1cr, ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, GT7 gt7, String str) {
        ImmutableList.Builder builderA0i;
        ImmutableList immutableList;
        if (c1cr == C1CR.A05) {
            if ((broadcastFlowIntentModel instanceof ForwardIntentModel) && gt7.A08(broadcastFlowIntentModel, str)) {
                C35481Gt2 c35481Gt2 = gt7.A0O;
                FbUserSession fbUserSession2 = gt7.A02;
                Message message = ((ForwardIntentModel) broadcastFlowIntentModel).A00;
                AbstractC93754aD.A1K(fbUserSession2, message);
                builderA0i = ImmutableList.builder();
                if ((str != null || (str = AbstractC93734aB.A13(message)) != null) && str.length() != 0) {
                    builderA0i.add((Object) ((A6P) C273418w.A0D(c35481Gt2.A03)).A0J(fbUserSession2, threadKey, str));
                }
                C4GG c4ggA0e = C18N.A0e(message.A10);
                while (c4ggA0e.hasNext()) {
                    Attachment attachment = (Attachment) c4ggA0e.next();
                    C5QF c5qfA0C = ((A6P) C273418w.A0D(c35481Gt2.A03)).A0C(fbUserSession2, message, threadKey);
                    c5qfA0C.A1a = attachment.A0H;
                    c5qfA0C.A0F(ImmutableList.m410of());
                    ECH.A1N(c5qfA0C, builderA0i);
                }
            } else if ((broadcastFlowIntentModel instanceof MediaShareIntentModel) && gt7.A08(broadcastFlowIntentModel, str)) {
                C35478Gsz c35478Gsz = gt7.A0P;
                MediaShareIntentModel mediaShareIntentModel = (MediaShareIntentModel) broadcastFlowIntentModel;
                builderA0i = ECI.A0i(fbUserSession);
                if (mediaShareIntentModel != null && (immutableList = mediaShareIntentModel.A03) != null && !immutableList.isEmpty()) {
                    if (str != null && str.length() != 0) {
                        builderA0i.add((Object) ((A6P) C273418w.A0D(c35478Gsz.A01)).A0J(fbUserSession, threadKey, str));
                    }
                    ContentAppAttribution contentAppAttribution = mediaShareIntentModel.A00;
                    int size = immutableList.size();
                    for (int i = 0; i < size; i++) {
                        builderA0i.add((Object) ((A6P) C273418w.A0D(c35478Gsz.A01)).A0D(fbUserSession, contentAppAttribution, threadKey, "", AbstractC93734aB.A0y(immutableList.get(i))));
                    }
                }
            }
            return C1C4.A01(builderA0i);
        }
        C4GG it = gt7.A0Q.iterator();
        while (it.hasNext()) {
            HQH hqh = (HQH) it.next();
            if (hqh.BH7().equals(broadcastFlowIntentModel.getClass())) {
                return ThreadKey.A0Y(threadKey) ? hqh.AJU(threadKey, broadcastFlowIntentModel, str) : hqh.AL8(threadKey, broadcastFlowIntentModel, str);
            }
        }
        C18960nH.A0G("BroadcastFlowMessageSender", "Could not parse messages from intentModel");
        C18N.A0I(gt7.A06).DBI("BroadcastFlowMessageSender", "Could not parse messages from intentModel");
        return ImmutableList.m410of();
    }

    public static void A03(final FbUserSession fbUserSession, final C1CR c1cr, final ThreadKey threadKey, final BroadcastFlowMnetItem broadcastFlowMnetItem, final InterfaceC36310HNl interfaceC36310HNl, final C33932FyL c33932FyL, final InterfaceC36404HRe interfaceC36404HRe, final GT7 gt7, final ListenableFuture listenableFuture, final String str, final String str2) {
        final C4A5 c4a5A03 = C1CO.A03();
        ((Executor) gt7.A04.get()).execute(new Runnable() { // from class: X.HFd
            public static final String __redex_internal_original_name = "BroadcastFlowMessageSender$$ExternalSyntheticLambda5";

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:195:0x05d3  */
            /* JADX WARN: Removed duplicated region for block: B:233:0x068c  */
            /* JADX WARN: Removed duplicated region for block: B:241:0x06f0  */
            /* JADX WARN: Removed duplicated region for block: B:254:0x072a  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() throws JSONException, NumberFormatException, IOException {
                LinksPreview linksPreview;
                String str3;
                MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields;
                List listA0w;
                String string;
                String strA00;
                String string2;
                String str4;
                String str5;
                String str6;
                boolean z;
                C7JN c7jn;
                C7JN c7jn2;
                String str7;
                int iIndexOf;
                String str8;
                ContactShareModel contactShareModel;
                GT7 gt72 = gt7;
                ListenableFuture listenableFuture2 = listenableFuture;
                ThreadKey threadKey2 = threadKey;
                String str9 = str2;
                BroadcastFlowMnetItem broadcastFlowMnetItem2 = broadcastFlowMnetItem;
                FbUserSession fbUserSession2 = fbUserSession;
                String str10 = str;
                InterfaceC36404HRe interfaceC36404HRe2 = interfaceC36404HRe;
                C33932FyL c33932FyL2 = c33932FyL;
                C4A5 c4a5 = c4a5A03;
                C1CR c1cr2 = c1cr;
                InterfaceC36310HNl interfaceC36310HNl2 = interfaceC36310HNl;
                G4D g4d = (G4D) C272118f.A01(99797);
                C273418w.A0C(g4d.A04).markerPoint(908402127, g4d.A00, "send_attempt");
                BroadcastFlowIntentModel broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(listenableFuture2, "sendMessage");
                if (broadcastFlowIntentModelA00 != null) {
                    gt72.A0M.get();
                    String strA0j = AbstractC93744aC.A0j();
                    C2R7 c2r7A0H = ECF.A0H(C18M.A00(broadcastFlowIntentModelA00 instanceof ForwardIntentModel ? 1327 : 2119));
                    c2r7A0H.A0E("pigeon_reserved_keyword_module", "broadcast_flow");
                    c2r7A0H.A0E("section", str9);
                    c2r7A0H.A0C("recipient_count", 1);
                    c2r7A0H.A0C("user_count", 1);
                    boolean zA0n = ThreadKey.A0n(threadKey2);
                    c2r7A0H.A0C("group_count", zA0n ? 1 : 0);
                    c2r7A0H.A0G("single_pick", true);
                    c2r7A0H.A0E("message_type", broadcastFlowIntentModelA00.AYy());
                    long jA0w = threadKey2.A0w();
                    c2r7A0H.A0D("target_id", jA0w);
                    c2r7A0H.A0E("target_type", zA0n ? "group" : "user");
                    EPL epl = gt72.A01;
                    if (epl == null) {
                        epl = new EPL();
                        epl.A01(((C35291fi) gt72.A0L.get()).A00);
                        gt72.A01 = epl;
                    }
                    epl.A03(c2r7A0H);
                    if (broadcastFlowMnetItem2 != null) {
                        ((C34358GJt) gt72.A09.get()).A01(gt72.A02, broadcastFlowMnetItem2, strA0j);
                    }
                    boolean z2 = broadcastFlowIntentModelA00 instanceof ContactShareIntentModel;
                    if (z2 && (contactShareModel = ((ContactShareIntentModel) broadcastFlowIntentModelA00).A01) != null && contactShareModel.A07) {
                        gt72.A0N.A0B(C0RG.A0N, contactShareModel.A00, contactShareModel.A08);
                    }
                    boolean z3 = broadcastFlowIntentModelA00 instanceof PlatformLinkShareIntentModel;
                    if (z3 || (broadcastFlowIntentModelA00 instanceof PlatformExtensionShareIntentModel) || ((broadcastFlowIntentModelA00 instanceof OpenGraphShareIntentModel) && ((OpenGraphShareIntentModel) broadcastFlowIntentModelA00).A01 != null)) {
                        CUH cuh = (CUH) gt72.A0E.get();
                        C24750yX.A0G(fbUserSession2, 0);
                        if (z3) {
                            messengerPlatformExtensibleShareContentFields = ((PlatformLinkShareIntentModel) broadcastFlowIntentModelA00).A00;
                        } else {
                            if (!(broadcastFlowIntentModelA00 instanceof PlatformExtensionShareIntentModel)) {
                                if (!(broadcastFlowIntentModelA00 instanceof OpenGraphShareIntentModel) || (linksPreview = ((OpenGraphShareIntentModel) broadcastFlowIntentModelA00).A01) == null) {
                                    return;
                                }
                                String strA0c = linksPreview.properties.containsKey("id") ? AnonymousClass001.A0c("id", linksPreview.properties) : null;
                                if (strA0c == null) {
                                    strA0c = "";
                                }
                                Integer num = C0RG.A0j;
                                String str11 = linksPreview.name;
                                String str12 = linksPreview.description;
                                if (str12 == null || (listA0w = C18O.A0w(str12, "\n", 0)) == null || (str3 = (String) AbstractC12100Xa.A0V(listA0w)) == null) {
                                    str3 = "";
                                }
                                String strA002 = linksPreview.A00();
                                String str13 = strA002 != null ? strA002 : "";
                                String str14 = linksPreview.href;
                                messengerPlatformExtensibleShareContentFields = new MessengerPlatformExtensibleShareContentFields(GEX.A00("OPEN_GRAPH"), num, null, null, null, null, null, null, str13, str14, null, null, null, str14, null, strA0c, str3, null, str11);
                                C273418w.A0E(cuh.A03).execute(new RunnableC28890DiR(fbUserSession2, messengerPlatformExtensibleShareContentFields, threadKey2, cuh, str10));
                                return;
                            }
                            messengerPlatformExtensibleShareContentFields = ((PlatformExtensionShareIntentModel) broadcastFlowIntentModelA00).A00;
                        }
                        if (messengerPlatformExtensibleShareContentFields == null) {
                            return;
                        }
                        C273418w.A0E(cuh.A03).execute(new RunnableC28890DiR(fbUserSession2, messengerPlatformExtensibleShareContentFields, threadKey2, cuh, str10));
                        return;
                    }
                    String strTrim = str10.trim();
                    if (broadcastFlowIntentModelA00 instanceof SpeakeasyRoomShareIntentModel) {
                        ((C34637Gcn) gt72.A0G.get()).A00(fbUserSession2, broadcastFlowIntentModelA00, c33932FyL2, ImmutableList.m411of((Object) threadKey2), strTrim);
                        return;
                    }
                    if (z2 && (!ThreadKey.A0Y(threadKey2) || !C18N.A1X(c4a5, 2378182417530750226L))) {
                        Context context = gt72.A00;
                        AbstractC272018e.A07(context, 148022);
                        C24750yX.A0H(context, 1, fbUserSession2);
                        C32756Fax c32756Fax = new C32756Fax();
                        c32756Fax.A00 = context;
                        c32756Fax.A01 = fbUserSession2;
                        c32756Fax.A04 = AbstractC165607oQ.A0J();
                        c32756Fax.A02 = C273318u.A01(context, 100034);
                        c32756Fax.A03 = C27791Ba.A00(context, 69572);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        String strValueOf = String.valueOf(jA0w);
                        String str15 = ((ContactShareIntentModel) broadcastFlowIntentModelA00).A01.A06;
                        C2N6.A07(str15, "contactId");
                        C2N6.A07(strValueOf, "receiverThreadId");
                        C2N6.A07(str15, "contactId");
                        C2N6.A07(strValueOf, "receiverThreadId");
                        C32633FSg c32633FSg = (C32633FSg) C273418w.A0D(c32756Fax.A02);
                        FbUserSession fbUserSession3 = c32756Fax.A01;
                        C24750yX.A0G(fbUserSession3, 0);
                        EZI ezi = new EZI(46);
                        ezi.A0A("contact_id", str15);
                        ezi.A0A("text", "");
                        ezi.A0A("thread_id", strValueOf);
                        AbstractC272018e.A09(c32633FSg.A00.A00.A00, 66026);
                        C1OB c1obA02 = C1O9.A02(fbUserSession3);
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        graphQlQueryParamSetA0U.A01(ezi, "data");
                        C273418w.A0J(c32756Fax.A04, new C35961H8z(broadcastFlowIntentModelA00, threadKey2, c32756Fax, strTrim, 8), ECI.A0p(c1obA02, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30920Ee9.class, "ContactShareMutation", null, "data", "fbandroid", 761062319, 192, 1717194363L, 1717194363L, false, true)), 461672704902838L));
                        return;
                    }
                    ImmutableList immutableListA02 = GT7.A02(fbUserSession2, c1cr2, threadKey2, broadcastFlowIntentModelA00, gt72, strTrim);
                    if (immutableListA02 == null || immutableListA02.isEmpty()) {
                        return;
                    }
                    NavigationTrigger navigationTriggerB1c = broadcastFlowIntentModelA00.B1c();
                    String strAYy = broadcastFlowIntentModelA00.AYy();
                    String strA003 = ((C32890FeA) gt72.A08.get()).A00(fbUserSession2, broadcastFlowIntentModelA00);
                    if (z2 && ThreadKey.A0Y(threadKey2) && C18N.A1X(c4a5, 2378182417530750226L)) {
                        ContactShareModel contactShareModel2 = ((ContactShareIntentModel) broadcastFlowIntentModelA00).A01;
                        int i = interfaceC36404HRe2.B0k().A00;
                        if (contactShareModel2.A02 != null) {
                            if (contactShareModel2.A07) {
                                ((C32246F7x) C1C7.A02(gt72.A00, gt72.A02, 66655)).A00(ThreadKey.A00(C2M9.A03), Long.parseLong(contactShareModel2.A06)).addResultCallback(ECI.A18(), new C35653Gxc(navigationTriggerB1c, contactShareModel2, gt72, immutableListA02, strAYy, strA003, i, 0));
                                return;
                            } else {
                                GT7.A05(navigationTriggerB1c, contactShareModel2, gt72, immutableListA02, strAYy, strA003, contactShareModel2.A01, i);
                                return;
                            }
                        }
                    }
                    if (broadcastFlowIntentModelA00 instanceof AiActivityShareIntentModel) {
                        AiActivityShareIntentModel aiActivityShareIntentModel = (AiActivityShareIntentModel) broadcastFlowIntentModelA00;
                        int i2 = interfaceC36404HRe2.B0k().A00;
                        if (aiActivityShareIntentModel.isValid() && (str8 = aiActivityShareIntentModel.A01) != null) {
                            C272118f.A01(49307);
                            Message messageA0i = AbstractC93734aB.A0i(immutableListA02, 0);
                            C5QF c5qfA0k = ECF.A0k(messageA0i);
                            c5qfA0k.A0S = GF5.A00(null, null, new SendTamXMAMessageParams(null, null, null, null, "none", AbstractC93734aB.A0H(StringFormatUtil.formatStrLocaleSafe(AbstractC93724aA.A00(1161), Long.valueOf(Long.parseLong(str8)))).toString(), null, null, str8, aiActivityShareIntentModel.A04, aiActivityShareIntentModel.A03, aiActivityShareIntentModel.A02, null, null, null, null, null, null, null, null, null, 0, i2, false));
                            GT7.A04(null, AbstractC93734aB.A0g(c5qfA0k), navigationTriggerB1c, gt72, strAYy, strA003, messageA0i.A1q, false);
                            return;
                        }
                    }
                    if ((broadcastFlowIntentModelA00 instanceof LinkShareIntentModel) && (interfaceC36310HNl2 instanceof C35454GsY)) {
                        if (broadcastFlowIntentModelA00.BDW() == EnumC32463FLf.A06 && ThreadKey.A0Y(threadKey2)) {
                            C35454GsY c35454GsY = (C35454GsY) interfaceC36310HNl2;
                            int i3 = interfaceC36404HRe2.B0k().A00;
                            if (i3 == 2007 && C18N.A1X(C1CO.A08(), 36315739498162380L)) {
                                Message messageA0i2 = AbstractC93734aB.A0i(immutableListA02, 0);
                                String str16 = c35454GsY.A04;
                                if (str16 != null || c35454GsY.A03 != null) {
                                    C5QF c5qfA0k2 = ECF.A0k(messageA0i2);
                                    String strA13 = AbstractC93734aB.A13(messageA0i2);
                                    Uri uri = c35454GsY.A00;
                                    c5qfA0k2.A0S = GF5.A00(null, null, new SendTamXMAMessageParams(null, null, null, null, "none", strA13, null, null, null, uri == null ? null : uri.toString(), str16, c35454GsY.A03, null, null, null, null, null, null, null, null, null, 0, i3, false));
                                    GT7.A04(null, AbstractC93734aB.A0g(c5qfA0k2), navigationTriggerB1c, gt72, strAYy, strA003, messageA0i2.A1q, false);
                                    return;
                                }
                            }
                        }
                        if (broadcastFlowIntentModelA00.BDW().isExternalShareSource || GT7.A0A((C35454GsY) interfaceC36310HNl2)) {
                            C35454GsY c35454GsY2 = (C35454GsY) interfaceC36310HNl2;
                            Message messageA0i3 = AbstractC93734aB.A0i(immutableListA02, 0);
                            String strA132 = AbstractC93734aB.A13(messageA0i3);
                            if (strA132 == null || !strA132.startsWith("mp:")) {
                                string = "";
                            } else {
                                int length = "mp:".length();
                                int iIndexOf2 = strA132.indexOf("ms:");
                                string = strA132.substring(length, iIndexOf2);
                                strA132 = strA132.substring(iIndexOf2 + "ms:".length());
                            }
                            if (strA132 != null) {
                                Spannable spannableA05 = ECH.A05(strA132);
                                gt72.A07.get();
                                C8Vw.A00(spannableA05, null, null, null, 1);
                                URLSpan[] uRLSpanArr = (URLSpan[]) spannableA05.getSpans(0, spannableA05.length(), URLSpan.class);
                                if (uRLSpanArr.length > 0) {
                                    String url = uRLSpanArr[0].getURL();
                                    StringBuilder sb = new StringBuilder(string);
                                    if (url != null && (iIndexOf = strA132.indexOf(url)) >= 0) {
                                        strA132 = strA132.substring(0, iIndexOf);
                                    }
                                    if (strA132.length() > 0) {
                                        if (sb.length() > 0) {
                                            sb.append(" ");
                                        }
                                        sb.append(strA132);
                                    }
                                    string = sb.toString();
                                    strA132 = url;
                                }
                            }
                            Pair pair = new Pair(string, strA132);
                            String string3 = c35454GsY2.A02;
                            if (string3 == null) {
                                string3 = null;
                                if (!C18N.A1X(C1CO.A08(), 36315739500128476L)) {
                                    C2D2 c2d2A03 = C2CI.A00().A05().A03(1, 1);
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    ((Bitmap) c2d2A03.A09()).compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    File fileA08 = ((L9S) gt72.A0I.get()).A08(C0RG.A00, "temp", null);
                                    if (fileA08 != null) {
                                        try {
                                            try {
                                                FileOutputStream fileOutputStream = new FileOutputStream(fileA08);
                                                try {
                                                    fileOutputStream.write(byteArray);
                                                    fileOutputStream.flush();
                                                    Uri uriFromFile = Uri.fromFile(fileA08);
                                                    try {
                                                        fileOutputStream.close();
                                                    } catch (IOException unused) {
                                                    }
                                                    if (uriFromFile != null) {
                                                        string3 = uriFromFile.toString();
                                                    }
                                                } catch (IOException unused2) {
                                                    fileOutputStream.close();
                                                } catch (Throwable th) {
                                                    try {
                                                        fileOutputStream.close();
                                                        throw th;
                                                    } catch (IOException unused3) {
                                                        throw th;
                                                    }
                                                }
                                            } catch (IOException unused4) {
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            }
                            if (string3 != null || c35454GsY2.A04 != null || c35454GsY2.A03 != null) {
                                String str17 = c35454GsY2.A05;
                                C7JN c7jn3 = c35454GsY2.A01;
                                if (c7jn3 == null || (str7 = c7jn3.A0I) == null) {
                                    strA00 = null;
                                    string2 = null;
                                    str4 = null;
                                } else {
                                    Uri uriA04 = null;
                                    try {
                                        uriA04 = C0C4.A04(str7);
                                    } catch (SecurityException | UnsupportedOperationException unused5) {
                                    }
                                    if (GHH.A00(uriA04) && C18N.A1X(C1CO.A03(), 72343875083118834L)) {
                                        string2 = gt72.A00.getString(2132023591);
                                        str4 = c7jn3.A0I;
                                        str17 = c35454GsY2.A03;
                                        strA00 = AbstractC93724aA.A00(281);
                                    }
                                }
                                C5QF c5qfA0k3 = ECF.A0k(messageA0i3);
                                String str18 = (String) pair.second;
                                C7JN c7jn4 = c35454GsY2.A01;
                                if (c7jn4 != null) {
                                    String str19 = c7jn4.A0I;
                                    C24750yX.A0G(str19, 0);
                                    str5 = (C18O.A1V(str19, AbstractC30267EFv.A01) || !GT7.A09(c35454GsY2)) ? c35454GsY2.A04 : null;
                                }
                                if (GT7.A09(c35454GsY2)) {
                                    str17 = null;
                                }
                                String str20 = (String) pair.first;
                                String strA0k = str20.isEmpty() ? (String) pair.second : AbstractC10760Rg.A0k(str20, " ", (String) pair.second);
                                if (GT7.A09(c35454GsY2) && (c7jn2 = c35454GsY2.A01) != null) {
                                    String str21 = c7jn2.A0I;
                                    C24750yX.A0G(str21, 0);
                                    strA0k = (C18O.A1V(str21, AbstractC30267EFv.A00) && C18N.A1X(C1CO.A03(), 72343952392464657L)) ? c7jn2.A0F : null;
                                }
                                if (!GT7.A09(c35454GsY2) || (c7jn = c35454GsY2.A01) == null) {
                                    str6 = null;
                                } else {
                                    String str22 = c7jn.A0I;
                                    C24750yX.A0G(str22, 0);
                                    if (!C18O.A1V(str22, AbstractC30267EFv.A00) || (str6 = c7jn.A0H) == null || !C18N.A1X(C1CO.A03(), 72343952392464657L)) {
                                    }
                                }
                                c5qfA0k3.A0S = GF5.A00(null, null, new SendTamXMAMessageParams(null, null, null, null, "none", str18, null, null, null, string3, str5, str17, strA0k, str6, null, null, strA00, string2, str4, str4, null, 0, MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS, false));
                                String str23 = (String) pair.first;
                                if (str23.isEmpty()) {
                                    ThreadKey threadKey3 = messageA0i3.A0V;
                                    if (threadKey3 != null && threadKey3.A15()) {
                                        C5QF.A00(c5qfA0k3, "");
                                    }
                                } else {
                                    C5QF.A00(c5qfA0k3, AbstractC10760Rg.A0b(str23, (String) pair.second, '\n'));
                                }
                                C5XE c5xeA02 = AbstractC33554FrY.A00.A02(gt72.A00, gt72.A02, c7jn3);
                                if (c5xeA02 != null) {
                                    z = GT7.A0A(c35454GsY2);
                                }
                                GT7.A04(z ? c5xeA02 : null, AbstractC93734aB.A0g(c5qfA0k3), navigationTriggerB1c, gt72, strAYy, strA003, messageA0i3.A1q, AnonymousClass001.A1T(string3));
                                return;
                            }
                        }
                    }
                    if (GT7.A07(broadcastFlowIntentModelA00)) {
                        GT7.A06(gt72, immutableListA02, broadcastFlowIntentModelA00.B1c().toString());
                    }
                    boolean zA07 = GT7.A07(broadcastFlowIntentModelA00);
                    Boolean boolValueOf = Boolean.valueOf(zA07);
                    if (immutableListA02.size() > 1 && boolValueOf != null && zA07 && AbstractC93734aB.A0i(immutableListA02, 0).A0q != null && AbstractC93734aB.A0i(immutableListA02, 0).A0q.A00 != null) {
                        GT7.A04(null, (Message) immutableListA02.get(0), navigationTriggerB1c, gt72, strAYy, strA003, AbstractC93734aB.A0i(immutableListA02, 0).A1q, false);
                        return;
                    }
                    C4GG it = immutableListA02.iterator();
                    while (it.hasNext()) {
                        Message message = (Message) it.next();
                        GT7.A04(null, message, navigationTriggerB1c, gt72, strAYy, strA003, message.A1q, false);
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:246:0x024d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(InterfaceC114275Yq interfaceC114275Yq, Message message, NavigationTrigger navigationTrigger, GT7 gt7, String str, String str2, String str3, boolean z) throws NumberFormatException {
        String strA02;
        String str4;
        String str5;
        SendTamXMAMessageParams sendTamXMAMessageParams;
        long j;
        SentShareAttachment sentShareAttachment;
        FbUserSession fbUserSession = gt7.A02;
        HashMap map = new HashMap(message.A1B);
        map.put("bcf_message_type", "content");
        map.put(C18M.A00(1424), str);
        if (str2 != null) {
            map.put(TraceFieldType.ContentType, str2);
        }
        C5QF c5qfA0k = ECF.A0k(message);
        c5qfA0k.A0J(map);
        if (str3 != null) {
            c5qfA0k.A1g = str3;
        }
        C51U c51u = (C51U) gt7.A0K.get();
        ThreadKey threadKey = message.A0V;
        C06D.A02(threadKey);
        c51u.A00(fbUserSession, threadKey);
        int i = (C2A7.A0G(message) || C2A7.A0F(message) || C2A7.A0c(message) || C2A7.A0E(message) || ((sentShareAttachment = message.A0S) != null && sentShareAttachment.A01 == FLS.A03)) ? 4 : 1;
        if (threadKey != null && threadKey.A15()) {
            int i2 = i;
            i = 15;
            if (i2 == 1) {
                i = 13;
            }
        }
        Integer num = C0RG.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C18N.A1R(arrayListA0t, C5QO.A00(threadKey).intValue());
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (message.A1b != null || message.A0T != null) {
            C18N.A1R(arrayListA0t, 50301L);
            ThreadKey threadKey2 = message.A0T;
            if (threadKey2 != null) {
                num = threadKey2.A15() ? C0RG.A0N : C0RG.A0C;
            }
        } else {
            if ((i == 15 || i == 13) && !C18N.A1X(interfaceC90164IoA08, 36320983644128302L)) {
                strA02 = null;
                c5qfA0k.A1r = strA02;
                ((C5QQ) C1C7.A02(gt7.A00, fbUserSession, 49653)).A0N(C5QV.A1H, interfaceC114275Yq, AbstractC93734aB.A0g(c5qfA0k), null, navigationTrigger, AbstractC93724aA.A00(802), null, false);
            }
            C18N.A1R(arrayListA0t, 50300L);
            num = C0RG.A01;
        }
        SentShareAttachment sentShareAttachment2 = message.A0S;
        if (sentShareAttachment2 != null && (sendTamXMAMessageParams = sentShareAttachment2.A04) != null) {
            int i3 = sendTamXMAMessageParams.A00;
            if (i3 == 2000 || i3 == 3006) {
                j = sendTamXMAMessageParams.A0N ? 70552L : 70553L;
            } else if (i3 == 3000) {
                j = (sendTamXMAMessageParams.A0J == null || z) ? 70551L : 70550L;
            }
            C18N.A1R(arrayListA0t, j);
        }
        ImmutableList immutableList = message.A18;
        if (C0DB.A00(immutableList)) {
            C18N.A1R(arrayListA0t, A00(AbstractC93734aB.A0r(immutableList, 0).A0y));
            C18N.A1R(arrayListA0t, immutableList.size());
        }
        ImmutableList immutableList2 = message.A10;
        if (!immutableList2.isEmpty()) {
            C18N.A1R(arrayListA0t, A00(ECF.A0j(immutableList2, 0).A0N));
            C18N.A1R(arrayListA0t, immutableList2.size());
        }
        if (message.A1w != null) {
            arrayListA0t.add(1L);
            arrayListA0t.add(1L);
        }
        Context context = gt7.A00;
        if (AnonymousClass001.A1U(AbstractC272018e.A07(context, 98344))) {
            C18N.A1R(arrayListA0t, 151L);
        }
        gt7.A05.get();
        C18N.A1R(arrayListA0t, 150L);
        C0M4 c0m4 = gt7.A0C;
        strA02 = ((C105094wT) c0m4.get()).A02(message.A1q, arrayListA0t, i);
        if (str3 != null) {
            long j2 = Long.parseLong(str3);
            if (j2 != 0 && str2 != null) {
                int iHashCode = str2.hashCode();
                switch (iHashCode) {
                    case -1844755410:
                        str4 = "EXTERNAL_LINK_SHARE";
                        break;
                    case -1251261605:
                        str4 = "FORWARD_LINK_OR_XMA_SHARE";
                        break;
                    case -329460324:
                        str4 = "FORWARD_AUDIO";
                        break;
                    case -315983880:
                        str4 = "FORWARD_PHOTO";
                        break;
                    case -310423999:
                        str4 = "FORWARD_VIDEO";
                        break;
                    case -61380265:
                        str4 = "MEDIA_SHARE_FILE";
                        break;
                    case 697199296:
                        str4 = "CONTACT_SHARE";
                        break;
                }
                if (str2.equals(str4) && ThreadKey.A0Y(threadKey) && C18N.A1X(interfaceC90164IoA08, 36324909244307448L)) {
                    PlatformLogger.platformEventStructuredLoggerFBNStartS2SFlowForMedia(j2, 0, "broadcast_flow_sender", strA02);
                    if (context != null) {
                        PlatformLogger.platformEventStructuredLoggerFBNAddS2SStrAnnotationForMedia(j2, 0, "entry_point", C5QP.A00(context, num));
                    }
                    PlatformLogger.platformEventStructuredLoggerFBNAddS2SStrAnnotationForMedia(j2, 0, TraceFieldType.ContentType, str2);
                    int i4 = 5;
                    switch (iHashCode) {
                        case -1844755410:
                            str5 = "EXTERNAL_LINK_SHARE";
                            if (str2.equals(str5)) {
                                i4 = 7;
                                PlatformLogger.platformEventStructuredLoggerFBNAddS2SStrAnnotationForMedia(j2, 0, "at", String.valueOf(i4));
                                break;
                            }
                            break;
                        case -1251261605:
                            str5 = "FORWARD_LINK_OR_XMA_SHARE";
                            if (str2.equals(str5)) {
                            }
                            break;
                        case -329460324:
                            if (str2.equals("FORWARD_AUDIO")) {
                                PlatformLogger.platformEventStructuredLoggerFBNAddS2SStrAnnotationForMedia(j2, 0, "at", String.valueOf(i4));
                                break;
                            }
                            break;
                        case -315983880:
                            if (str2.equals("FORWARD_PHOTO")) {
                                i4 = 2;
                                PlatformLogger.platformEventStructuredLoggerFBNAddS2SStrAnnotationForMedia(j2, 0, "at", String.valueOf(i4));
                                break;
                            }
                            break;
                        case -310423999:
                            if (str2.equals("FORWARD_VIDEO")) {
                                i4 = 4;
                                PlatformLogger.platformEventStructuredLoggerFBNAddS2SStrAnnotationForMedia(j2, 0, "at", String.valueOf(i4));
                                break;
                            }
                            break;
                        case 697199296:
                            str5 = "CONTACT_SHARE";
                            if (str2.equals(str5)) {
                            }
                            break;
                    }
                }
            }
        }
        if (strA02 != null) {
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put(4L, Long.valueOf(threadKey != null ? threadKey.A01 : 0L));
            c0m4.get();
            TraceLogger.logWithLabeledTags(null, i, null, 2222, strA02, null, 0, C5QP.A01(context, num), arrayMap, null);
        }
        c5qfA0k.A1r = strA02;
        ((C5QQ) C1C7.A02(gt7.A00, fbUserSession, 49653)).A0N(C5QV.A1H, interfaceC114275Yq, AbstractC93734aB.A0g(c5qfA0k), null, navigationTrigger, AbstractC93724aA.A00(802), null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A05(NavigationTrigger navigationTrigger, ContactShareModel contactShareModel, GT7 gt7, ImmutableList immutableList, String str, String str2, String str3, int i) throws NumberFormatException {
        Message message = (Message) immutableList.get(0);
        C5QF c5qfA0k = ECF.A0k(message);
        c5qfA0k.A0S = GF5.A00(null, null, new SendTamXMAMessageParams(null, null, null, null, "none", AbstractC93734aB.A13(message), null, null, contactShareModel.A06, contactShareModel.A04, contactShareModel.A02, str3, null, null, null, null, null, null, null, null, null, 0, i, false));
        A04(null, AbstractC93734aB.A0g(c5qfA0k), navigationTrigger, gt7, str, str2, message.A1q, false);
    }

    public static void A06(GT7 gt7, ImmutableList immutableList, String str) {
        AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo;
        int size;
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            Message messageA0h = AbstractC93734aB.A0h(it);
            C104134tx c104134tx = (C104134tx) gt7.A03.get();
            FbUserSession fbUserSession = gt7.A02;
            String str2 = C5VY.A0P.analyticsName;
            synchronized (c104134tx) {
                if (C104134tx.A03(c104134tx) && messageA0h != null && C104134tx.A05(messageA0h)) {
                    C0CO.A02(c104134tx.A00);
                    LinkedHashMap linkedHashMap = c104134tx.A00;
                    String str3 = messageA0h.A1q;
                    if (((AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo) linkedHashMap.get(str3)) == null) {
                        String str4 = messageA0h.A1w;
                        if (!AbstractC29281Ij.A09(str4)) {
                            long jA0D = C18P.A0D(c104134tx.A01);
                            String strA01 = ((C82883ss) c104134tx.A04.get()).A01(fbUserSession, messageA0h);
                            ThreadKey threadKey = messageA0h.A0V;
                            C0CO.A02(str4);
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo = new AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo(threadKey, strA01, str4, jA0D);
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.sendSource = str2;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.entryPoint = str;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.mediaSource = C5VZ.A06.toString();
                        } else {
                            long jA0D2 = C18P.A0D(c104134tx.A01);
                            String strA012 = ((C82883ss) c104134tx.A04.get()).A01(fbUserSession, messageA0h);
                            ThreadKey threadKey2 = messageA0h.A0V;
                            String string = C5VZ.A06.toString();
                            ImmutableList immutableList2 = messageA0h.A18;
                            if (C0DB.A00(immutableList2)) {
                                size = immutableList2.size();
                            } else {
                                ImmutableList immutableList3 = messageA0h.A10;
                                size = C0DB.A00(immutableList3) ? immutableList3.size() : 0;
                            }
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo = new AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo();
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.mqttAttempts = 0;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.graphAttempts = 0;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.preparationAttempts = -1;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.numOfFailure = 0;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.outcome = Fhs.A00(C0RG.A00);
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.startTimestamp = jA0D2;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.messageType = strA012;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.threadType = threadKey2 != null ? threadKey2.A06.toString() : null;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.threadKey = threadKey2 != null ? threadKey2.A0z() : null;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.sendSource = str2;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.entryPoint = str;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.mediaSource = string;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.numberOfSubAttachments = size;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.preparationAttempts = 1;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C104134tx.A01(aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo, c104134tx, messageA0h);
                        }
                        c104134tx.A00.put(str3, aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo);
                    }
                    C104134tx.A02(c104134tx);
                }
            }
        }
    }

    public static boolean A07(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        if (broadcastFlowIntentModel instanceof ForwardIntentModel) {
            return true;
        }
        return (broadcastFlowIntentModel instanceof MediaShareIntentModel) && EnumC32463FLf.A0A.equals(broadcastFlowIntentModel.BDW());
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0062 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08(BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        boolean zA0A;
        ImmutableList immutableList;
        boolean z = broadcastFlowIntentModel instanceof ForwardIntentModel;
        if (z) {
            Message message = ((ForwardIntentModel) broadcastFlowIntentModel).A00;
            if (C0DB.A00(message.A10)) {
                if (AbstractC29281Ij.A0A(str)) {
                    zA0A = AbstractC29281Ij.A0A(AbstractC93734aB.A13(message));
                    if (!zA0A) {
                    }
                }
                this.A0H.get();
                if (C18N.A1X(C1CO.A0A(this.A02), 36312891925862428L)) {
                    return true;
                }
            }
        } else if ((broadcastFlowIntentModel instanceof MediaShareIntentModel) && C0DB.A00(((MediaShareIntentModel) broadcastFlowIntentModel).A03)) {
            zA0A = AbstractC29281Ij.A0A(str);
            if (!zA0A) {
                this.A0H.get();
                if (C18N.A1X(C1CO.A0A(this.A02), 36312891925862428L)) {
                }
            }
        }
        if (z) {
            immutableList = ((ForwardIntentModel) broadcastFlowIntentModel).A00.A10;
        } else {
            if (!(broadcastFlowIntentModel instanceof MediaShareIntentModel)) {
                return false;
            }
            immutableList = ((MediaShareIntentModel) broadcastFlowIntentModel).A03;
        }
        if (!C0DB.A00(immutableList) || immutableList.size() <= 1) {
            return false;
        }
        this.A0H.get();
        return C18N.A1X(C1CO.A0A(this.A02), 36312891925796891L);
    }

    public static boolean A09(C35454GsY c35454GsY) {
        C7JN c7jn = c35454GsY.A01;
        return c7jn != null && AbstractC30267EFv.A00(c7jn.A0I) && C18N.A1X(C1CO.A03(), 72339915125427791L);
    }

    public static boolean A0A(C35454GsY c35454GsY) {
        String str;
        if (C18N.A1X(C1CO.A03(), 72339915124706890L) || A09(c35454GsY)) {
            return true;
        }
        C7JN c7jn = c35454GsY.A01;
        if (c7jn != null && (str = c7jn.A0I) != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (GHH.A00(uriA04) && C18N.A1X(C1CO.A03(), 72343875083118834L)) {
                return true;
            }
        }
        return false;
    }
}
