package p000X;

import android.os.DeadObjectException;
import android.os.Parcel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.meta.wearable.acdc.ACDCService;
import com.meta.wearable.acdc.BtcDisposeLeaseRequest;
import com.meta.wearable.acdc.BtcLeaseRequest;
import com.meta.wearable.acdc.WiFiLeaseRequest;
import com.meta.wearable.acdc.sdk.device.MwaLinkLeaseClient$BtcLeaseDisposeCallbackImpl;
import com.meta.wearable.acdc.sdk.device.MwaLinkLeaseClient$BtcLeaseResponseCallbackImpl;
import com.meta.wearable.acdc.sdk.device.MwaLinkLeaseClient$WiFiLeaseDisposeCallbackImpl;
import com.meta.wearable.acdc.sdk.device.MwaLinkLeaseClient$WiFiLeaseResponseCallbackImpl;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kl0 */
/* loaded from: classes8.dex */
public final class C43778Kl0 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2591$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43778Kl0(Object obj, Object obj2, String str, int i, int i2) {
        super(1);
        this.f2591$t = i2;
        this.A02 = obj;
        this.A00 = i;
        this.A03 = str;
        this.A01 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ThreadSummary threadSummary;
        ThreadParticipant threadParticipantA02;
        ParticipantInfo participantInfo;
        UserKey userKey;
        String str;
        ImmutableList immutableList;
        C39705ItX c39705ItX;
        String str2;
        String str3;
        String str4;
        MwaLinkLeaseClient$BtcLeaseResponseCallbackImpl mwaLinkLeaseClient$BtcLeaseResponseCallbackImpl;
        ACDCService.Stub.Proxy proxy;
        int iA03;
        Parcel parcelObtain;
        Parcel parcelObtain2;
        MwaLinkLeaseClient$WiFiLeaseResponseCallbackImpl mwaLinkLeaseClient$WiFiLeaseResponseCallbackImpl;
        ACDCService.Stub.Proxy proxy2;
        int iA032;
        Parcel parcelObtain3;
        Parcel parcelObtain4;
        Function1 function1;
        EnumC39930IxD enumC39930IxD;
        MwaLinkLeaseClient$BtcLeaseDisposeCallbackImpl mwaLinkLeaseClient$BtcLeaseDisposeCallbackImpl;
        ACDCService.Stub.Proxy proxy3;
        int iA033;
        Parcel parcelObtain5;
        Parcel parcelObtain6;
        MwaLinkLeaseClient$WiFiLeaseDisposeCallbackImpl mwaLinkLeaseClient$WiFiLeaseDisposeCallbackImpl;
        ACDCService.Stub.Proxy proxy4;
        int iA034;
        Parcel parcelObtain7;
        Parcel parcelObtain8;
        switch (this.f2591$t) {
            case 0:
                C24991Boi c24991Boi = (C24991Boi) this.A02;
                int i = this.A00;
                String str5 = this.A03;
                FbUserSession fbUserSession = c24991Boi.A00;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "avatar_greetings_sticker_sent");
                if (c62112rgA0A.isSampled() && (threadSummary = c24991Boi.A03) != null && (threadParticipantA02 = C2P5.A02(threadSummary)) != null && (participantInfo = threadParticipantA02.A05) != null && (userKey = participantInfo.A0G) != null && (str = userKey.f3830id) != null && (immutableList = c24991Boi.A02.A00) != null) {
                    int size = immutableList.size();
                    c62112rgA0A.A6X("user_id", C18O.A0c(((FbUserSessionImpl) fbUserSession).A02));
                    c62112rgA0A.A6X(AbstractC22351AkC.A00(747), C18N.A0l(size));
                    c62112rgA0A.A7f(AbstractC93724aA.A00(98), str);
                    c62112rgA0A.A6X("position", C18N.A0l(i));
                    c62112rgA0A.A6X(AbstractC93724aA.A00(102), Long.valueOf(C24750yX.areEqual(str5, "") ? 0L : Long.parseLong(str5)));
                    c62112rgA0A.Beo();
                }
                C95K c95k = c24991Boi.A01;
                if (c95k != null) {
                    QuickReplyItem quickReplyItem = (QuickReplyItem) this.A01;
                    ThreadKey threadKey = c24991Boi.A02.A01;
                    if (threadKey == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c95k.A00(quickReplyItem, threadKey, i);
                }
                return C0Es.A00;
            case 1:
                List list = (List) obj;
                C24750yX.A0G(list, 0);
                C34177GAy c34177GAy = (C34177GAy) this.A02;
                int i2 = this.A00;
                String str6 = this.A03;
                Executor executorA1F = AbstractC93734aB.A1F(16437);
                C273418w c273418wA0L = C18N.A0L();
                C273418w c273418wA0d = AbstractC93734aB.A0d();
                C273418w c273418wA00 = C273318u.A00(81982);
                C1OB c1obA02 = C1O9.A02(c34177GAy.A02);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A05(ECE.A00(66), Integer.valueOf(i2));
                C24750yX.A0G(str6, 0);
                graphQlQueryParamSetA0U.A06("viewer_id", str6);
                graphQlQueryParamSetA0U.A07("entity_ids", list);
                C1E6.A0E(new C30357EJp(2, c273418wA0d, c34177GAy, c273418wA00, c273418wA0L), c1obA02.A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(I5G.class, null, "FeatureBank", null, "fbandroid", null, -2079281069, 0, 1959899529L, 1959899529L, false, true))), executorA1F);
                return C0Es.A00;
            case 2:
                C26940Cm3 c26940Cm3 = ((C24790BlT) this.A02).A04;
                String str7 = this.A03;
                int i3 = this.A00;
                InterfaceC146816tC interfaceC146816tC = (InterfaceC146816tC) this.A01;
                AbstractC93754aD.A1K(str7, interfaceC146816tC);
                C25691C4m c25691C4m = c26940Cm3.A00;
                if (!c25691C4m.A0G) {
                    if (c25691C4m.A01 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    User user = c25691C4m.A0A;
                    if (user == null) {
                        throw AnonymousClass001.A0O();
                    }
                    GFE.A00(user.A17, i3);
                    C113905Vz c113905Vz = new C113905Vz();
                    c113905Vz.A02 = str7;
                    c113905Vz.A0A = AbstractC93744aC.A0j();
                    interfaceC146816tC.ARd(AbstractC1519979g.A00(c113905Vz, AbstractC147366u7.A00(C0RG.A01), null));
                }
                return C0Es.A00;
            case 3:
                ACDCService aCDCService = (ACDCService) obj;
                C24750yX.A0G(aCDCService, 0);
                c39705ItX = C39705ItX.A00;
                J67 j67 = (J67) this.A02;
                String str8 = j67.A04;
                str2 = "MwaLinkLeaseClient";
                c39705ItX.mo3i("MwaLinkLeaseClient", AbstractC10760Rg.A0Z("createMwaBtcLinkLease: deviceBleAddress=", str8));
                BtcLeaseRequest btcLeaseRequest = new BtcLeaseRequest(str8, this.A00, this.A03, "7.0.0.0.0");
                try {
                    mwaLinkLeaseClient$BtcLeaseResponseCallbackImpl = new MwaLinkLeaseClient$BtcLeaseResponseCallbackImpl(j67, new C43768Kkq((Function1) this.A01, 37));
                    proxy = (ACDCService.Stub.Proxy) aCDCService;
                    iA03 = C0DX.A03(-1494134966);
                    parcelObtain = Parcel.obtain();
                    parcelObtain2 = Parcel.obtain();
                } catch (DeadObjectException e) {
                    e = e;
                    str4 = "Cannot get BTC peer socket info because the MWA app dropped the IPC connection. This can happen if the MWA app crashed.";
                    c39705ItX.mo2e(str2, str4, e);
                    function1 = (Function1) this.A01;
                    enumC39930IxD = EnumC39930IxD.A07;
                    AbstractC42006Jte.A05(function1, enumC39930IxD);
                    return C0Es.A00;
                } catch (Exception e2) {
                    e = e2;
                    str3 = "Cannot get BTC peer socket info app due to a generic failure";
                    c39705ItX.mo2e(str2, str3, e);
                    function1 = (Function1) this.A01;
                    enumC39930IxD = EnumC39930IxD.A0A;
                    AbstractC42006Jte.A05(function1, enumC39930IxD);
                    return C0Es.A00;
                }
                try {
                    AbstractC36439HSu.A17(mwaLinkLeaseClient$BtcLeaseResponseCallbackImpl, parcelObtain, btcLeaseRequest);
                    proxy.A00.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1123405821, iA03);
                    return C0Es.A00;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-719948605, iA03);
                    throw th;
                }
            case 4:
                ACDCService aCDCService2 = (ACDCService) obj;
                C24750yX.A0G(aCDCService2, 0);
                c39705ItX = C39705ItX.A00;
                J67 j672 = (J67) this.A02;
                String str9 = j672.A04;
                str2 = "MwaLinkLeaseClient";
                c39705ItX.mo3i("MwaLinkLeaseClient", AbstractC10760Rg.A0Z("createMwaWiFiDirectLinkLease: deviceBleAddress=", str9));
                WiFiLeaseRequest wiFiLeaseRequest = new WiFiLeaseRequest("7.0.0.0.0", str9, this.A00, this.A03);
                try {
                    mwaLinkLeaseClient$WiFiLeaseResponseCallbackImpl = new MwaLinkLeaseClient$WiFiLeaseResponseCallbackImpl(j672, new C43768Kkq((Function1) this.A01, 40));
                    proxy2 = (ACDCService.Stub.Proxy) aCDCService2;
                    iA032 = C0DX.A03(-1260806292);
                    parcelObtain3 = Parcel.obtain();
                    parcelObtain4 = Parcel.obtain();
                } catch (DeadObjectException e3) {
                    e = e3;
                    str4 = "Cannot get peer socket info because the MWA app dropped the IPC connection. This can happen if the MWA app crashed.";
                    c39705ItX.mo2e(str2, str4, e);
                    function1 = (Function1) this.A01;
                    enumC39930IxD = EnumC39930IxD.A07;
                    AbstractC42006Jte.A05(function1, enumC39930IxD);
                    return C0Es.A00;
                } catch (Exception e4) {
                    e = e4;
                    str3 = "Cannot get peer socket info app due to a generic failure";
                    c39705ItX.mo2e(str2, str3, e);
                    function1 = (Function1) this.A01;
                    enumC39930IxD = EnumC39930IxD.A0A;
                    AbstractC42006Jte.A05(function1, enumC39930IxD);
                    return C0Es.A00;
                }
                try {
                    AbstractC36439HSu.A17(mwaLinkLeaseClient$WiFiLeaseResponseCallbackImpl, parcelObtain3, wiFiLeaseRequest);
                    proxy2.A00.transact(4, parcelObtain3, parcelObtain4, 0);
                    parcelObtain4.readException();
                    parcelObtain4.recycle();
                    parcelObtain3.recycle();
                    C0DX.A09(1523854245, iA032);
                    return C0Es.A00;
                } catch (Throwable th2) {
                    parcelObtain4.recycle();
                    parcelObtain3.recycle();
                    C0DX.A09(1096370974, iA032);
                    throw th2;
                }
            case 5:
                ACDCService aCDCService3 = (ACDCService) obj;
                C24750yX.A0G(aCDCService3, 0);
                c39705ItX = C39705ItX.A00;
                J67 j673 = (J67) this.A02;
                String str10 = j673.A04;
                str2 = "MwaLinkLeaseClient";
                c39705ItX.mo3i("MwaLinkLeaseClient", AbstractC10760Rg.A0Z("disposeBtcLinkLeaseInMwa: deviceBleAddress=", str10));
                BtcDisposeLeaseRequest btcDisposeLeaseRequest = new BtcDisposeLeaseRequest(str10, this.A00, this.A03, "7.0.0.0.0");
                try {
                    mwaLinkLeaseClient$BtcLeaseDisposeCallbackImpl = new MwaLinkLeaseClient$BtcLeaseDisposeCallbackImpl(j673, new C43768Kkq((Function1) this.A01, 43));
                    proxy3 = (ACDCService.Stub.Proxy) aCDCService3;
                    iA033 = C0DX.A03(1761315633);
                    parcelObtain5 = Parcel.obtain();
                    parcelObtain6 = Parcel.obtain();
                } catch (DeadObjectException e5) {
                    e = e5;
                    str4 = "Cannot dispose MWA BTC lease because the MWA app dropped the IPC connection. This can happen if the MWA app crashed.";
                    c39705ItX.mo2e(str2, str4, e);
                    function1 = (Function1) this.A01;
                    enumC39930IxD = EnumC39930IxD.A07;
                    AbstractC42006Jte.A05(function1, enumC39930IxD);
                    return C0Es.A00;
                } catch (Exception e6) {
                    e = e6;
                    str3 = "Cannot dispose MWA BTC lease due to a generic failure";
                    c39705ItX.mo2e(str2, str3, e);
                    function1 = (Function1) this.A01;
                    enumC39930IxD = EnumC39930IxD.A0A;
                    AbstractC42006Jte.A05(function1, enumC39930IxD);
                    return C0Es.A00;
                }
                try {
                    AbstractC36439HSu.A17(mwaLinkLeaseClient$BtcLeaseDisposeCallbackImpl, parcelObtain5, btcDisposeLeaseRequest);
                    proxy3.A00.transact(8, parcelObtain5, parcelObtain6, 0);
                    parcelObtain6.readException();
                    parcelObtain6.recycle();
                    parcelObtain5.recycle();
                    C0DX.A09(977033505, iA033);
                    return C0Es.A00;
                } catch (Throwable th3) {
                    parcelObtain6.recycle();
                    parcelObtain5.recycle();
                    C0DX.A09(1237213541, iA033);
                    throw th3;
                }
            default:
                ACDCService aCDCService4 = (ACDCService) obj;
                C24750yX.A0G(aCDCService4, 0);
                c39705ItX = C39705ItX.A00;
                J67 j674 = (J67) this.A02;
                String str11 = j674.A04;
                str2 = "MwaLinkLeaseClient";
                c39705ItX.mo3i("MwaLinkLeaseClient", AbstractC10760Rg.A0Z("disposeWiFiDirectLinkLeaseInMwa: deviceBleAddress=", str11));
                WiFiLeaseRequest wiFiLeaseRequest2 = new WiFiLeaseRequest("7.0.0.0.0", str11, this.A00, this.A03);
                try {
                    mwaLinkLeaseClient$WiFiLeaseDisposeCallbackImpl = new MwaLinkLeaseClient$WiFiLeaseDisposeCallbackImpl(j674, new C43768Kkq((Function1) this.A01, 46));
                    proxy4 = (ACDCService.Stub.Proxy) aCDCService4;
                    iA034 = C0DX.A03(34775523);
                    parcelObtain7 = Parcel.obtain();
                    parcelObtain8 = Parcel.obtain();
                } catch (DeadObjectException e7) {
                    c39705ItX.mo2e("MwaLinkLeaseClient", "Cannot get peer socket info because the MWA app dropped the IPC connection. This can happen if the MWA app crashed.", e7);
                    function1 = (Function1) this.A01;
                    enumC39930IxD = EnumC39930IxD.A07;
                    AbstractC42006Jte.A05(function1, enumC39930IxD);
                    return C0Es.A00;
                } catch (Exception e8) {
                    e = e8;
                    str3 = "Cannot register app due to a generic failure";
                    c39705ItX.mo2e(str2, str3, e);
                    function1 = (Function1) this.A01;
                    enumC39930IxD = EnumC39930IxD.A0A;
                    AbstractC42006Jte.A05(function1, enumC39930IxD);
                    return C0Es.A00;
                }
                try {
                    AbstractC36439HSu.A17(mwaLinkLeaseClient$WiFiLeaseDisposeCallbackImpl, parcelObtain7, wiFiLeaseRequest2);
                    proxy4.A00.transact(5, parcelObtain7, parcelObtain8, 0);
                    parcelObtain8.readException();
                    parcelObtain8.recycle();
                    parcelObtain7.recycle();
                    C0DX.A09(-1884802153, iA034);
                    return C0Es.A00;
                } catch (Throwable th4) {
                    parcelObtain8.recycle();
                    parcelObtain7.recycle();
                    C0DX.A09(-1707701679, iA034);
                    throw th4;
                }
        }
    }
}
