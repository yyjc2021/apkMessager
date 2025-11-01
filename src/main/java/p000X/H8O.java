package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.messaging.games.interfaces.GamesStartConfig;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.ixt.MessengerIXTActivity;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H8O implements C4LW {

    /* renamed from: $t */
    public final int f2036$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public H8O(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2036$t = i;
        this.A03 = obj4;
        this.A01 = obj3;
        this.A00 = obj;
        this.A02 = obj2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2036$t) {
            case 0:
                ((C48345Mzi) this.A02).A00();
                C18960nH.A0H("MSGBloksAsyncActionImplementation", "Failed to initFetch bloks payload from server", th);
                C48625NCy.A00(EnumC46650MKc.FETCHING_FAILED, (C48625NCy) this.A03);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                GIS.A01(StringLocaleUtil.A00("Error: %s", th.getLocalizedMessage()), (Uri) this.A02);
                break;
            case 2:
                ((C27635Cz2) this.A02).A00();
                break;
            default:
                C18960nH.A0I(C34633Gcj.__redex_internal_original_name, "Failed to create optimistic group thread in db", th);
                C34633Gcj c34633Gcj = (C34633Gcj) this.A00;
                C1OF c1of = c34633Gcj.A05;
                Message message = (Message) this.A02;
                ThreadKey threadKey = message.A0V;
                Preconditions.checkNotNull(threadKey);
                Intent intentA03 = AbstractC76803hP.A03();
                intentA03.setAction("com.facebook.orca.ACTION_SERVER_KEY_FAILED_FOR_PENDING_THREAD");
                intentA03.putExtra("pending_thread_key", threadKey);
                intentA03.putExtra("calling_class", C34633Gcj.__redex_internal_original_name);
                C1BN.A0B();
                C1OF.A02(intentA03, c1of);
                C78643l3 c78643l3 = c34633Gcj.A06;
                FOW fow = (FOW) this.A01;
                CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) this.A03;
                ImmutableList immutableListA05 = createCustomizableGroupParams.A05();
                c78643l3.A02(AbstractC77253iK.A00(threadKey), fow, immutableListA05, Long.valueOf(createCustomizableGroupParams.A00), null, createCustomizableGroupParams.A0E, th);
                c34633Gcj.A01.A01();
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) c34633Gcj.A0A.remove(message.A1q);
                if (abstractC62992t9 != null) {
                    abstractC62992t9.setException(th);
                    break;
                }
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String str;
        Object obj2;
        ThreadThemeInfo threadThemeInfo;
        ImmutableList immutableList;
        ThreadThemeInfo threadThemeInfo2;
        String str2;
        HT4 ht4;
        HT4 ht4A0J;
        String queryParameter;
        Uri uriA00;
        switch (this.f2036$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C34050G1w c34050G1w = (C34050G1w) this.A00;
                if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
                    JT1 jt1A01 = AbstractC36921HfV.A01((C58462jc) obj2, (L00) c34050G1w.A01.get());
                    if (jt1A01 != null) {
                        C48625NCy.A00(EnumC46650MKc.FETCHING_DONE, (C48625NCy) this.A03);
                        Context context = c34050G1w.A00;
                        ((C48345Mzi) this.A02).A01 = jt1A01;
                        C24750yX.A0G(context, 0);
                        Intent intentA0E = C18N.A0E(context, MessengerIXTActivity.class);
                        intentA0E.addFlags(268435456);
                        AbstractC10200Or.A09(context, intentA0E);
                        break;
                    } else {
                        str = "Failed to parse bloks action";
                    }
                } else {
                    str = "Bloks payload is null in GraphQL response";
                }
                C18960nH.A0E("IXTTriggerMQTTHandler", str);
                ((C48345Mzi) this.A02).A00();
                C48625NCy.A00(EnumC46650MKc.RENDERING_FAILED, (C48625NCy) this.A03);
                break;
            case 1:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                Context context2 = (Context) this.A00;
                Uri uri = (Uri) this.A02;
                if (abstractC1519679d2 == null || (ht4 = (HT4) abstractC1519679d2.A03) == null || (ht4A0J = C18N.A0J(ht4, C30917Ee6.class, -1263938996, -316708794)) == null) {
                    str2 = "Invalid deeplink graphql response, got null result.";
                } else {
                    Uri uriA002 = GIS.A00(uri, ht4A0J.A0t(1044567235));
                    if (uriA002 == null) {
                        Uri uriA003 = GIS.A00(uri, ht4A0J.A0t(-813274674));
                        if (uriA003 != null) {
                            new C14530dk().Bd4(context2, uriA003);
                        }
                        str2 = "Invalid deeplink, no valid navigation field was provided in deeplink response.";
                    } else if (!((C84753wp) AbstractC93744aC.A0c(context2, 1, 101007)).A00(context2, uriA002, new GamesStartConfig(null, null, null, null, null, null, null, null, null, null, null, null, null, null, AbstractC47194Me2.A00(C0RG.A0R), null, null, null, null, null, null, true, false))) {
                        if (AnonymousClass001.A1Q(uriA002, "fb-messenger") && "extbrowser".equals(uriA002.getAuthority()) && (queryParameter = uriA002.getQueryParameter("url")) != null && queryParameter.length() != 0 && (uriA00 = GIS.A00(uri, queryParameter)) != null) {
                            new C14530dk().Bd4(context2, uriA00);
                            break;
                        } else {
                            new C15450fI(new C16070gR("android.intent.action.VIEW")).Bd4(context2, uriA002);
                            break;
                        }
                    }
                }
                GIS.A01(str2, uri);
                break;
            case 2:
                BTS bts = (BTS) obj;
                C27635Cz2 c27635Cz2 = (C27635Cz2) this.A02;
                Long lValueOf = null;
                if (bts == null || (threadThemeInfo2 = (ThreadThemeInfo) bts.A00) == null) {
                    if (bts == null) {
                        threadThemeInfo = null;
                        immutableList = null;
                    }
                    c27635Cz2.A02((C0X0) this.A01, (ThreadKey) this.A03, (Capabilities) this.A00, threadThemeInfo, immutableList, lValueOf);
                    break;
                } else {
                    lValueOf = Long.valueOf(threadThemeInfo2.A0S);
                }
                threadThemeInfo = (ThreadThemeInfo) bts.A00;
                immutableList = (ImmutableList) bts.A01;
                c27635Cz2.A02((C0X0) this.A01, (ThreadKey) this.A03, (Capabilities) this.A00, threadThemeInfo, immutableList, lValueOf);
                break;
            default:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                Preconditions.checkNotNull(threadSummary);
                ThreadKey threadKey = threadSummary.A0i;
                C34633Gcj c34633Gcj = (C34633Gcj) this.A00;
                C1OF c1of = c34633Gcj.A05;
                FbUserSession fbUserSession = c34633Gcj.A00;
                Message message = (Message) this.A02;
                ThreadKey threadKey2 = message.A0V;
                Preconditions.checkNotNull(threadKey2);
                Intent intentA03 = AbstractC76803hP.A03();
                intentA03.setAction(C18M.A00(364));
                intentA03.putExtra("pending_thread_key", threadKey2);
                intentA03.putExtra("server_thread_key", threadKey);
                intentA03.putExtra("calling_class", C34633Gcj.__redex_internal_original_name);
                C1OF.A02(intentA03, c1of);
                CreateGroupAggregatedLatencyLogger createGroupAggregatedLatencyLogger = (CreateGroupAggregatedLatencyLogger) c34633Gcj.A02.get();
                CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) this.A03;
                long j = createCustomizableGroupParams.A00;
                C24750yX.A0G(fbUserSession, 0);
                AbstractC34250GEt.A01(createGroupAggregatedLatencyLogger.A03, FL8.A09, j);
                long jA0x = createCustomizableGroupParams.A0K ? threadKey.A0x() : threadKey.A03;
                C78643l3 c78643l3 = c34633Gcj.A06;
                FOW fow = (FOW) this.A01;
                c78643l3.A03(AbstractC77253iK.A00(threadKey), fow, createCustomizableGroupParams.A05(), createCustomizableGroupParams.A0E, jA0x);
                c78643l3.A04(fow, jA0x);
                c34633Gcj.A01.A01();
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) c34633Gcj.A0A.remove(message.A1q);
                if (abstractC62992t9 != null) {
                    FVd fVd = new FVd();
                    fVd.A00 = message;
                    fVd.A01 = threadKey;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    abstractC62992t9.set(fVd);
                    break;
                }
                break;
        }
    }
}
