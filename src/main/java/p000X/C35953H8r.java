package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.H8r, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35953H8r implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Message A01;
    public final /* synthetic */ C1278060h A02;
    public final /* synthetic */ UserKey A03;
    public final /* synthetic */ ImmutableMap A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ boolean A0A;

    public C35953H8r(Context context, Message message, C1278060h c1278060h, UserKey userKey, ImmutableMap immutableMap, String str, String str2, String str3, String str4, String str5, boolean z) {
        this.A02 = c1278060h;
        this.A00 = context;
        this.A05 = str;
        this.A01 = message;
        this.A04 = immutableMap;
        this.A08 = str2;
        this.A09 = str3;
        this.A07 = str4;
        this.A03 = userKey;
        this.A06 = str5;
        this.A0A = z;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C18960nH.A0I(AbstractC93724aA.A00(265), "Unable to complete resolveOneToOneThreadKeyAsync(...)", th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String str;
        ThreadKey threadKey = (ThreadKey) obj;
        if (threadKey != null) {
            final Context context = this.A00;
            A6P a6p = (A6P) C28231Dh.A01(context, 69572);
            final C1278060h c1278060h = this.A02;
            FbUserSession fbUserSession = c1278060h.A01;
            Message messageA0J = a6p.A0J(fbUserSession, threadKey, "");
            C5QF c5qfA0k = ECF.A0k(messageA0J);
            final String str2 = this.A05;
            Message message = this.A01;
            EnumC54922cc enumC54922ccValueOf = EnumC54922cc.A03;
            MontageMetadata montageMetadata = message.A0X;
            if (montageMetadata != null && (str = montageMetadata.A0K) != null) {
                enumC54922ccValueOf = EnumC54922cc.valueOf(str);
            }
            C6GH c6gh = (C6GH) C28231Dh.A01(context, 68048);
            ThreadKey threadKey2 = message.A0V;
            Preconditions.checkNotNull(threadKey2);
            long jA0w = threadKey2.A0w();
            long j = message.A05;
            ImmutableMultimap immutableMultimap = message.A0A().A00;
            String str3 = message.A1n;
            ImmutableList immutableList = message.A15;
            MontageAttributionData montageAttributionData = message.A0W;
            ImmutableList immutableList2 = message.A10;
            ImmutableList immutableList3 = message.A18;
            String str4 = message.A1q;
            String str5 = message.A1i;
            C2A9 c2a9A04 = message.A04();
            C7UF c7uf = C7UF.$redex_init_class;
            int iOrdinal = c2a9A04.ordinal();
            int i = 1;
            if (iOrdinal != 28) {
                i = 3;
                if (iOrdinal != 29) {
                    i = iOrdinal != 1 ? 0 : 2;
                }
            }
            Long l = message.A1V;
            String str6 = message.A1w;
            ContentAppAttribution contentAppAttribution = message.A0A;
            long jA05 = c6gh.A05(fbUserSession, message);
            ImmutableMap immutableMap = message.A1C;
            MontageUser montageUserA01 = C6GH.A01(message);
            String strA13 = AbstractC93734aB.A13(message);
            MontageCard montageCard = new MontageCard(contentAppAttribution, message, enumC54922ccValueOf, montageUserA01, montageAttributionData, null, immutableList, immutableList2, immutableList3, null, immutableMap, immutableMultimap, l, str2, str3, null, str4, str5, strA13 != null ? strA13 : null, str6, i, 0, jA0w, j, jA05, false, true, false, false, false);
            final C5QV c5qv = C5QV.A0i;
            String string = c5qv.toString();
            ImmutableMap immutableMap2 = this.A04;
            String str7 = this.A08;
            String str8 = this.A09;
            String str9 = this.A07;
            AbstractC22361AkM.A0y(0, fbUserSession, context, string);
            C24750yX.A0G(str7, 7);
            GF7.A00(context, fbUserSession, c5qfA0k, messageA0J, montageCard, string, str7, str8, str9, immutableMap2, true);
            final Message messageA0g = AbstractC93734aB.A0g(c5qfA0k);
            UserKey userKey = this.A03;
            final String str10 = this.A06;
            final boolean z = this.A0A;
            final C5QQ c5qq = (C5QQ) C1C7.A04(fbUserSession, 49653);
            final ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16426);
            final InterfaceC36296HMx interfaceC36296HMx = new InterfaceC36296HMx() { // from class: X.GmM
                @Override // p000X.InterfaceC36296HMx
                public final void CQj(C32670FUy c32670FUy) throws JSONException {
                    C5XE c5xe;
                    C1278060h c1278060h2 = c1278060h;
                    String str11 = str10;
                    String str12 = str2;
                    boolean z2 = z;
                    C5QQ c5qq2 = c5qq;
                    Message message2 = messageA0g;
                    C5QV c5qv2 = c5qv;
                    ScheduledExecutorService scheduledExecutorService2 = scheduledExecutorService;
                    if (str11 == null || str11.isEmpty() || !C18N.A1X(C1CO.A03(), 72342771276719212L)) {
                        c5xe = null;
                    } else {
                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                        try {
                            jSONObjectA15.put("story_id", str11);
                        } catch (JSONException unused) {
                        }
                        try {
                            jSONObjectA15.put("story_card_id", str12);
                        } catch (JSONException unused2) {
                        }
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        String strA00 = AbstractC93724aA.A00(1550);
                        try {
                            if (boolValueOf == null) {
                                AbstractC93734aB.A1Z(strA00, jSONObjectA15);
                            } else {
                                jSONObjectA15.put(strA00, z2);
                            }
                        } catch (JSONException unused3) {
                        }
                        EZX ezx = new EZX();
                        EZW ezw = new EZW();
                        try {
                            jSONObjectA15.put("__typename", "XMSGXmaMentionsTemplateData");
                        } catch (JSONException unused4) {
                        }
                        try {
                            AbstractC93734aB.A1O(ezw, jSONObjectA15, "custom_template_data");
                        } catch (JSONException unused5) {
                        }
                        EZZ.A02(ezw, ezx);
                        ezx.A03(EnumC138776ej.SINGLE, "layout_type");
                        ezx.A05(TraceFieldType.ContentType, Integer.valueOf(SnAppManagerProtos.SNAPP_STOP_RESPONSE_MSGTYPE));
                        c5xe = new C5XE(ezx.A00);
                    }
                    Preconditions.checkNotNull(c5qq2);
                    NavigationTrigger navigationTrigger = c1278060h2.A00;
                    Preconditions.checkNotNull(navigationTrigger);
                    EDM.A02(c5qq2.A0N(c5qv2, c5xe, message2, null, navigationTrigger, "messenger_montage_mention_tag", null, false), c1278060h2, scheduledExecutorService2, 39);
                }
            };
            InterfaceC36296HMx interfaceC36296HMx2 = new InterfaceC36296HMx() { // from class: X.GmL
                @Override // p000X.InterfaceC36296HMx
                public final void CQj(C32670FUy c32670FUy) {
                    C1278060h c1278060h2 = c1278060h;
                    Context context2 = context;
                    Message message2 = messageA0g;
                    InterfaceC36296HMx interfaceC36296HMx3 = interfaceC36296HMx;
                    ThreadKey threadKey3 = c32670FUy.A00;
                    Preconditions.checkNotNull(threadKey3);
                    FbUserSession fbUserSession2 = c1278060h2.A01;
                    if (fbUserSession2 != null) {
                        new GA7(fbUserSession2, context2).A00(threadKey3);
                    }
                    try {
                        Preconditions.checkArgument(threadKey3.equals(message2.A0V), "thread_key_mismatch_error");
                        interfaceC36296HMx3.CQj(c32670FUy);
                    } catch (IllegalArgumentException e) {
                        C18960nH.A0Q(AbstractC93724aA.A00(265), e, "thread_key_mismatch_error");
                    }
                }
            };
            Executor executor = (Executor) C272118f.A01(16426);
            C32974FgS c32974FgS = (C32974FgS) AbstractC272018e.A07(context, 99188);
            ThreadKey threadKeyA00 = C51S.A00((C51S) C28231Dh.A01(context, 65901), userKey);
            C32670FUy c32670FUy = new C32670FUy();
            c32670FUy.A00 = threadKeyA00;
            c32670FUy.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            EnumC27841Bf enumC27841Bf = userKey.type;
            EnumC27841Bf enumC27841Bf2 = EnumC27841Bf.FACEBOOK;
            Preconditions.checkArgument(C18O.A1W(enumC27841Bf, enumC27841Bf2));
            C1CP c1cpA0g = AbstractC22352AkD.A0g();
            c1cpA0g.A01(enumC27841Bf2, userKey.f3830id);
            C1E6.A0E(new EGA(11, interfaceC36296HMx2, c32670FUy, c1278060h), c32974FgS.A01(fbUserSession, ECF.A11(c1cpA0g)), executor);
        }
    }
}
