package p000X;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.graphics.Shader;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.text.SpannableStringBuilder;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.wearable.airshield.security.Hash;
import com.facebook.wearable.airshield.security.PrivateKey;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.wearable.airshield.security.Signature;
import com.facebook.wearable.datax.RemoteChannel;
import com.facebook.wearable.manifest.Manifest;
import com.facebook.wearable.manifest.ManifestDevice;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.common.monad.railway.Result;
import com.meta.constellationauth.EnableTrust;
import com.meta.wearable.acdc.ACDCService;
import com.meta.wearable.acdc.AppRegisterRequest;
import com.meta.wearable.acdc.AppUnregisterRequest;
import com.meta.wearable.acdc.BtcLeaseResponseSuccess;
import com.meta.wearable.acdc.WiFiLeaseResponse;
import com.meta.wearable.acdc.sdk.auth.ConstellationAuthentication;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import com.meta.wearable.acdc.sdk.registrar.ACDCSecureRegistrarDelegate$AppRegistrationCallbackImpl;
import com.meta.wearable.acdc.sdk.registrar.ACDCSecureRegistrarDelegate$AppUnregistrationCallbackImpl;
import com.meta.wearable.acdc.sdk.socketfactory.ble.BluetoothLowEnergySocketFactory;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kop */
/* loaded from: classes8.dex */
public final class C43994Kop extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2612$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43994Kop(int i, Object obj, Object obj2) {
        super(1);
        this.f2612$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static StringBuilder A00(C43994Kop c43994Kop) {
        StringBuilder sb = new StringBuilder();
        sb.append("[leaseId=");
        sb.append(((C194999Ho) c43994Kop.A00).A02);
        return sb;
    }

    public static void A01(Result result, Object obj, Object obj2, int i) {
        result.A05(new C43994Kop(i, obj, obj2));
    }

    public static void A02(Result result, Object obj, Object obj2, int i) {
        result.A06(new C43994Kop(i, obj, obj2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:254:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x03f5  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        EnumC39893Iwc enumC39893Iwc;
        PublicKey publicKey;
        Function1 function1;
        Object obj2;
        ACDCService.Stub.Proxy proxy;
        int iA03;
        Parcel parcelObtain;
        Parcel parcelObtain2;
        ACDCSecureRegistrarDelegate$AppRegistrationCallbackImpl aCDCSecureRegistrarDelegate$AppRegistrationCallbackImpl;
        ACDCService.Stub.Proxy proxy2;
        int iA032;
        Parcel parcelObtain3;
        Parcel parcelObtain4;
        C41877Jqx c41877Jqx;
        UUID uuid;
        long jA0F;
        UUID uuid2;
        int i;
        int i2;
        Integer numValueOf;
        String str;
        EnumC40071Izl enumC40071Izl;
        Object obj3;
        C39705ItX c39705ItXA00;
        String str2;
        StringBuilder sbA00;
        String str3;
        C39705ItX c39705ItX;
        String str4;
        StringBuilder sbA002;
        String str5;
        C194999Ho c194999Ho;
        C0WC c0wc;
        Boolean boolA0K;
        C42893KPs c42893KPs;
        String strA0g;
        EnumC77263iL enumC77263iLA00;
        C2ON c2on;
        int i3;
        int i4;
        int i5;
        Object objA09;
        Object value;
        C141626jv c141626jvA02;
        switch (this.f2612$t) {
            case 0:
                InterfaceC22272Ais.A00.A00((Context) this.A00, (AnonymousClass473) this.A01, C0RG.A01, C0RG.A0Y, AbstractC22356AkH.A0v(obj));
                return C0Es.A00;
            case 1:
                c141626jvA02 = AbstractC41826JoJ.A02(C38581IQx.A06, false);
                c141626jvA02.A04(EnumC40018Iyh.A07, "search_summary");
                AbstractC41144Jct.A01(c141626jvA02, this.A00);
                return C0Es.A00;
            case 2:
            case 3:
                AbstractC41144Jct.A01(AbstractC41826JoJ.A02(C38577IQt.A07, false), this.A00);
                AbstractC189058vW abstractC189058vW = ((C38577IQt) this.A01).A01;
                if (abstractC189058vW != null) {
                    abstractC189058vW.A00(1, 59, null);
                }
                return C0Es.A00;
            case 4:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                C24750yX.A0G(spannableStringBuilder, 0);
                C43765Kkn c43765KknA03 = C43765Kkn.A03(this.A01, 17);
                Function1 function12 = (Function1) this.A00;
                C38987Idl c38987Idl = new C38987Idl(c43765KknA03);
                int length = spannableStringBuilder.length();
                function12.invoke(spannableStringBuilder);
                spannableStringBuilder.setSpan(c38987Idl, length, spannableStringBuilder.length(), 17);
                return C0Es.A00;
            case 5:
                C37158Hjc c37158Hjc = (C37158Hjc) obj;
                C24750yX.A0G(c37158Hjc, 0);
                AbstractC40518JHl.A00(c37158Hjc, EnumC40033Iyx.A1k, new C43994Kop(4, this.A00, this.A01));
                return C0Es.A00;
            case 6:
                c141626jvA02 = AbstractC41826JoJ.A02(C0RG.A1G, false);
                c141626jvA02.A05(((C38533IPa) this.A01).A00);
                AbstractC41144Jct.A01(c141626jvA02, this.A00);
                return C0Es.A00;
            case 7:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C38588IRe c38588IRe = (C38588IRe) this.A01;
                c49412FrA0g.A02(new C36627Hac(38, this.A00, c38588IRe), new Object[]{c38588IRe.A07, c38588IRe.A08});
                return C0Es.A00;
            case 8:
                C2KK c2kk = (C2KK) obj;
                C24750yX.A0G(c2kk, 0);
                if (c2kk.A04 <= 0 || c2kk.A00 <= 10.0f) {
                    boolean z = AbstractC22360AkL.A1X((C1075453g) this.A00) ? false : true;
                    C0WC c0wc2 = ((IRK) this.A01).A03.A0V;
                    do {
                        value = c0wc2.getValue();
                    } while (!c0wc2.AH4(value, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value, null, null, null, null, null, null, null, null, null, null, 0, Integer.MAX_VALUE, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, z, false, false)));
                }
                return C0Es.A00;
            case 9:
                C26742Cip c26742Cip = (C26742Cip) obj;
                C24750yX.A0G(c26742Cip, 0);
                long j = JJ2.A00;
                BSM bsm = c26742Cip.A00;
                long j2 = bsm.A00;
                IFq iFq = new IFq();
                iFq.A02 = j;
                iFq.A01 = j2;
                iFq.A00 = 0.0f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C2H4 c2h4 = (C2H4) this.A00;
                ((List) bsm.A01).add(new IFe(null, JDB.A00(Shader.TileMode.CLAMP, new BTS(37, 42, null, new int[]{AbstractC42038JuL.A03(c2h4, ((IM7) this.A01).A01, null), AbstractC42038JuL.A03(c2h4, EnumC40033Iyx.A3f, null)}), j, AbstractC41820JoD.A00(AbstractC36440HSv.A00(bsm.A00), 0.0f)), iFq, 3));
                return C0Es.A00;
            case 10:
                function1 = (Function1) this.A01;
                objA09 = this.A00;
                function1.invoke(objA09);
                return C0Es.A00;
            case 11:
                C24750yX.A0G(obj, 0);
                ((C38491INk) this.A01).A05.invoke(((KPV) ((InterfaceC44196Kse) this.A00)).A01.A01, obj);
                return C0Es.A00;
            case 12:
                function1 = ((IM9) this.A01).A02;
                objA09 = AbstractC165617oR.A09(this.A00);
                function1.invoke(objA09);
                return C0Es.A00;
            case 13:
                C24570Bhv c24570Bhv = (C24570Bhv) this.A01;
                Integer num = c24570Bhv.A03;
                Integer num2 = C0RG.A01;
                C2J8 c2j8 = (C2J8) AbstractC165617oR.A0o(this.A00);
                ThreadKey threadKey = c24570Bhv.A01;
                if (num == num2) {
                    strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
                    enumC77263iLA00 = C2J9.A00(threadKey);
                    c2on = null;
                    i3 = Integer.MIN_VALUE;
                    i4 = 1;
                    i5 = 79;
                } else {
                    strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
                    enumC77263iLA00 = C2J9.A00(threadKey);
                    c2on = null;
                    i3 = Integer.MIN_VALUE;
                    i4 = 1;
                    i5 = 81;
                }
                C2J8.A04(c2on, c2on, enumC77263iLA00, c2on, c2on, c2j8, c2on, c2on, c2on, c2on, strA0g, c2on, c2on, c2on, i4, i5, i3);
                return C0Es.A00;
            case 14:
                C2J8 c2j82 = (C2J8) AbstractC165617oR.A0o(this.A00);
                ThreadKey threadKey2 = ((C24314Bdn) this.A01).A01;
                C2J8.A0B(null, C2J9.A00(threadKey2), c2j82, null, null, threadKey2 != null ? C18O.A0g(threadKey2) : null, 1, 78);
                return C0Es.A00;
            case 15:
                ((ConstellationAuthentication) this.A01).sendTrustResult((RemoteChannel) this.A00);
                return C0Es.A00;
            case 16:
                EnumC39893Iwc enumC39893Iwc2 = (EnumC39893Iwc) obj;
                C24750yX.A0G(enumC39893Iwc2, 0);
                try {
                    ((RemoteChannel) this.A00).send(new C53919Qis(enumC39893Iwc2.value));
                } catch (C79433mZ e) {
                    C39705ItX c39705ItX2 = C39705ItX.A00;
                    StringBuilder sbA0w = AbstractC36438HSt.A0w();
                    ConstellationAuthentication constellationAuthentication = (ConstellationAuthentication) this.A01;
                    AbstractC36435HSq.A1W(constellationAuthentication, sbA0w);
                    sbA0w.append("] Failed to send ");
                    sbA0w.append(enumC39893Iwc2);
                    c39705ItX2.mo2e(ConstellationAuthentication.TAG, AnonymousClass001.A0e(" back to peer", sbA0w), e);
                    Function1 function13 = constellationAuthentication.onTrustEnabledCallback;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("\n                          ACDC received an enable trust message from the wearable during\n                          authentication and signature verification failed, but ACDC failed to send\n                          the ");
                    sbA0k.append(enumC39893Iwc2);
                    sbA0k.append(" error message to the wearable due to a DataX Protocol\n                          Exception: ");
                    sbA0k.append(e);
                    AbstractC42006Jte.A03(C0RG.A0C, AbstractC18280lx.A0m(AnonymousClass001.A0e("\n                          ", sbA0k)), function13, 2030);
                }
                return C0Es.A00;
            case 17:
                C39705ItX c39705ItXA002 = AbstractC42362K4q.A00(obj);
                StringBuilder sbA0w2 = AbstractC36438HSt.A0w();
                ConstellationAuthentication constellationAuthentication2 = (ConstellationAuthentication) this.A01;
                AbstractC36435HSq.A1W(constellationAuthentication2, sbA0w2);
                c39705ItXA002.mo1e(ConstellationAuthentication.TAG, AnonymousClass001.A0Z(obj, "] handleManifestFileTransferComplete: Manifest received from peer cannot be loaded properly. Sending InvalidManifest error back to peer: ", sbA0w2));
                if (obj == EnumC39846Ivr.A0C) {
                    constellationAuthentication2.registrar.CmO(new C36486HVd(21, obj, this.A00, constellationAuthentication2));
                } else {
                    RemoteChannel remoteChannel = (RemoteChannel) this.A00;
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("\n                    ACDC failed to load new manifest from the wearable during authentication: ");
                    sbA0k2.append(obj);
                    constellationAuthentication2.sendInvalidManifestMessage(remoteChannel, new BT8(C0RG.A01, AnonymousClass001.A0e("\n                    ", sbA0k2), 2029));
                }
                return C0Es.A00;
            case 18:
                Manifest manifest = (Manifest) obj;
                C24750yX.A0G(manifest, 0);
                EnableTrust enableTrust = (EnableTrust) this.A00;
                byte[] bArrA05 = enableTrust.keyTag_.A05();
                C24750yX.A0C(bArrA05);
                ManifestDevice device = manifest.getDevice(bArrA05);
                if (device == null || (publicKey = device.publicKey) == null) {
                    ConstellationAuthentication constellationAuthentication3 = (ConstellationAuthentication) this.A01;
                    C39705ItX c39705ItX3 = C39705ItX.A00;
                    StringBuilder sbA0n = AnonymousClass001.A0n("[session=");
                    AbstractC36435HSq.A1W(constellationAuthentication3, sbA0n);
                    AbstractC42362K4q.A04(c39705ItX3, "] handleEnableTrustReceived(): Peer key tag not found in manifest, sending INVALID_PEER error back to peer", ConstellationAuthentication.TAG, sbA0n);
                    enumC39893Iwc = EnumC39893Iwc.A04;
                } else {
                    byte[] bArrA052 = enableTrust.signature_.A05();
                    ConstellationAuthentication constellationAuthentication4 = (ConstellationAuthentication) this.A01;
                    int i6 = ConstellationAuthentication.KEY_TAG_PREFIX_SIZE;
                    C52851PuW c52851PuW = constellationAuthentication4.challenges;
                    if (c52851PuW == null) {
                        C24750yX.A0O("challenges");
                        throw C0RU.createAndThrow();
                    }
                    Hash hash = c52851PuW.A00;
                    C40464JFh c40464JFh = Signature.Companion;
                    C24750yX.A0F(bArrA052);
                    C24750yX.A0G(bArrA052, 0);
                    Signature signature = new Signature(null);
                    signature.setRaw(bArrA052);
                    boolean zVerifySignature = publicKey.verifySignature(hash, signature);
                    C39705ItX c39705ItX4 = C39705ItX.A00;
                    StringBuilder sbA0n2 = AnonymousClass001.A0n("[session=");
                    UUID uuid3 = constellationAuthentication4.session;
                    if (zVerifySignature) {
                        sbA0n2.append(uuid3);
                        AbstractC42362K4q.A05(c39705ItX4, "] handleEnableTrustReceived(): Signature verified", ConstellationAuthentication.TAG, sbA0n2);
                        return AbstractC42006Jte.A02(C0Es.A00);
                    }
                    sbA0n2.append(uuid3);
                    AbstractC42362K4q.A04(c39705ItX4, "] handleEnableTrustReceived(): Unable to verify signature", ConstellationAuthentication.TAG, sbA0n2);
                    enumC39893Iwc = EnumC39893Iwc.A02;
                }
                return AbstractC42006Jte.A01(enumC39893Iwc);
            case 19:
                BtcLeaseResponseSuccess btcLeaseResponseSuccess = (BtcLeaseResponseSuccess) obj;
                C39705ItX c39705ItXA003 = AbstractC42362K4q.A00(btcLeaseResponseSuccess);
                c42893KPs = (C42893KPs) this.A01;
                AbstractC42362K4q.A05(c39705ItXA003, "] Successfully secured MWA BTC resource. This app is now allowed to connect over BTC.", c42893KPs.A08, A00(this));
                C0WC c0wc3 = c42893KPs.A0L;
                byte[] bArr = btcLeaseResponseSuccess.btcMacAddress;
                C24750yX.A0B(bArr);
                c0wc3.D60(new String(bArr, AnonymousClass062.A05));
                c0wc = c42893KPs.A0H;
                boolA0K = AnonymousClass001.A0K();
                c0wc.D60(boolA0K);
                return C0Es.A00;
            case 20:
                EnumC39930IxD enumC39930IxD = (EnumC39930IxD) obj;
                C24750yX.A0G(enumC39930IxD, 0);
                int i7 = enumC39930IxD.errorCode;
                if (i7 < 1000 || i7 >= 10000) {
                    boolean z2 = i7 != EnumC39930IxD.A0B.errorCode;
                    if (z2) {
                        C39705ItX c39705ItX5 = C39705ItX.A00;
                        C42893KPs c42893KPs2 = (C42893KPs) this.A01;
                        String str6 = c42893KPs2.A08;
                        StringBuilder sbA0n3 = AnonymousClass001.A0n("[leaseId=");
                        C194999Ho c194999Ho2 = (C194999Ho) this.A00;
                        sbA0n3.append(c194999Ho2.A02);
                        c39705ItX5.mo4w(str6, AnonymousClass001.A0Z(enumC39930IxD, "] Failed to create MWA BTC Link Lease for retryable error. Scheduling to recreate MEDIUM link lease: ", sbA0n3));
                        C0WC c0wc4 = c42893KPs2.A0M;
                        ArrayList arrayListA0z = AbstractC36438HSt.A0z(c0wc4);
                        arrayListA0z.add(c194999Ho2);
                        c0wc4.D60(arrayListA0z);
                        c0wc = c42893KPs2.A0L;
                        boolA0K = null;
                        c0wc.D60(boolA0K);
                    } else if (i7 < 2000 || i7 > 2999) {
                        boolean z3 = i7 == EnumC39930IxD.A0B.errorCode;
                        C39705ItX c39705ItX6 = C39705ItX.A00;
                        c42893KPs = (C42893KPs) this.A01;
                        String str7 = c42893KPs.A08;
                        StringBuilder sbA0n4 = AnonymousClass001.A0n("[leaseId=");
                        c194999Ho = (C194999Ho) this.A00;
                        Object obj4 = c194999Ho.A02;
                        if (z3) {
                            sbA0n4.append(obj4);
                            c39705ItX6.mo4w(str7, AnonymousClass001.A0Z(enumC39930IxD, "] Failed to create MWA BTC Link Lease. Falling back to using the old BTC link lease creation witout MWA: ", sbA0n4));
                            c0wc = c42893KPs.A0H;
                            boolA0K = AnonymousClass001.A0K();
                            c0wc.D60(boolA0K);
                        } else {
                            sbA0n4.append(obj4);
                            c39705ItX6.mo1e(str7, AnonymousClass001.A0Z(enumC39930IxD, "] Failed to create MWA BTC Link Lease for non-retryable error. Terminating MEDIUM link lease: ", sbA0n4));
                            ((InterfaceC44399Kw2) c194999Ho.A01).AP5();
                        }
                    }
                }
                return C0Es.A00;
            case 21:
                Result resultA0q = AbstractC36437HSs.A0q(obj);
                C42893KPs c42893KPs3 = (C42893KPs) this.A01;
                obj3 = c42893KPs3.A07;
                Object obj5 = this.A00;
                synchronized (obj3) {
                    A02(resultA0q, obj5, c42893KPs3, 19);
                    A01(resultA0q, obj5, c42893KPs3, 20);
                    return C0Es.A00;
                }
            case 22:
                WiFiLeaseResponse wiFiLeaseResponse = (WiFiLeaseResponse) obj;
                C39705ItX c39705ItXA004 = AbstractC42362K4q.A00(wiFiLeaseResponse);
                C42893KPs c42893KPs4 = (C42893KPs) this.A01;
                AbstractC42362K4q.A05(c39705ItXA004, "] Successfully created MWA Wi-Fi Direct Link Lease", c42893KPs4.A08, A00(this));
                c42893KPs4.A0R.D60(C18O.A0y(InetAddress.getByAddress(wiFiLeaseResponse.peerIPAddress), wiFiLeaseResponse.peerPort));
                AbstractC22355AkG.A1W(c42893KPs4.A0I, true);
                c42893KPs4.A0G.DG3(EnumC39787Iuu.A02);
                return C0Es.A00;
            case 23:
                EnumC39930IxD enumC39930IxD2 = (EnumC39930IxD) obj;
                C24750yX.A0G(enumC39930IxD2, 0);
                int i8 = enumC39930IxD2.errorCode;
                if (i8 < 1000 || i8 >= 10000) {
                    boolean z4 = i8 != EnumC39930IxD.A0B.errorCode;
                    C39705ItX c39705ItX7 = C39705ItX.A00;
                    C42893KPs c42893KPs5 = (C42893KPs) this.A01;
                    String str8 = c42893KPs5.A08;
                    StringBuilder sbA0n5 = AnonymousClass001.A0n("[leaseId=");
                    c194999Ho = (C194999Ho) this.A00;
                    Object obj6 = c194999Ho.A02;
                    if (z4) {
                        sbA0n5.append(obj6);
                        c39705ItX7.mo4w(str8, AnonymousClass001.A0Z(enumC39930IxD2, "] Failed to create MWA Wi-Fi Direct Link Lease for retryable error. Scheduling to recreate HIGH link lease: ", sbA0n5));
                        C0WC c0wc5 = c42893KPs5.A0O;
                        ArrayList arrayListA0z2 = AbstractC36438HSt.A0z(c0wc5);
                        arrayListA0z2.add(c194999Ho);
                        c0wc5.D60(arrayListA0z2);
                        c0wc = c42893KPs5.A0R;
                        boolA0K = null;
                        c0wc.D60(boolA0K);
                    } else {
                        sbA0n5.append(obj6);
                        c39705ItX7.mo1e(str8, AnonymousClass001.A0Z(enumC39930IxD2, "] Failed to create MWA Wi-Fi Direct Link Lease for non-retryable error. Terminating HIGH link lease: ", sbA0n5));
                        ((InterfaceC44399Kw2) c194999Ho.A01).AP5();
                    }
                }
                return C0Es.A00;
            case 24:
                Result resultA0q2 = AbstractC36437HSs.A0q(obj);
                C42893KPs c42893KPs6 = (C42893KPs) this.A01;
                obj3 = c42893KPs6.A07;
                Object obj7 = this.A00;
                synchronized (obj3) {
                    A02(resultA0q2, obj7, c42893KPs6, 22);
                    A01(resultA0q2, obj7, c42893KPs6, 23);
                    return C0Es.A00;
                }
            case 25:
                c39705ItX = C39705ItX.A00;
                str4 = ((C42893KPs) this.A01).A08;
                sbA002 = A00(this);
                str5 = "] Successfully disposed MWA BTC Link Lease";
                AbstractC42362K4q.A05(c39705ItX, str5, str4, sbA002);
                return C0Es.A00;
            case 26:
                c39705ItXA00 = AbstractC42362K4q.A00(obj);
                str2 = ((C42893KPs) this.A01).A08;
                sbA00 = A00(this);
                str3 = "] Failed to dispose MWA BTC Link Lease for error: ";
                c39705ItXA00.mo1e(str2, AnonymousClass001.A0Z(obj, str3, sbA00));
                return C0Es.A00;
            case 27:
                Result resultA0q3 = AbstractC36437HSs.A0q(obj);
                C42893KPs c42893KPs7 = (C42893KPs) this.A01;
                obj3 = c42893KPs7.A07;
                Object obj8 = this.A00;
                synchronized (obj3) {
                    A02(resultA0q3, obj8, c42893KPs7, 25);
                    A01(resultA0q3, obj8, c42893KPs7, 26);
                    return C0Es.A00;
                }
            case 28:
                c39705ItX = C39705ItX.A00;
                str4 = ((C42893KPs) this.A01).A08;
                sbA002 = A00(this);
                str5 = "] Successfully disposed MWA Wi-Fi Direct Link Lease";
                AbstractC42362K4q.A05(c39705ItX, str5, str4, sbA002);
                return C0Es.A00;
            case 29:
                c39705ItXA00 = AbstractC42362K4q.A00(obj);
                str2 = ((C42893KPs) this.A01).A08;
                sbA00 = A00(this);
                str3 = "] Failed to dispose MWA Wi-Fi Direct Link Lease for error: ";
                c39705ItXA00.mo1e(str2, AnonymousClass001.A0Z(obj, str3, sbA00));
                return C0Es.A00;
            case 30:
                Result resultA0q4 = AbstractC36437HSs.A0q(obj);
                C42893KPs c42893KPs8 = (C42893KPs) this.A01;
                obj3 = c42893KPs8.A07;
                Object obj9 = this.A00;
                synchronized (obj3) {
                    A02(resultA0q4, obj9, c42893KPs8, 28);
                    A01(resultA0q4, obj9, c42893KPs8, 29);
                    return C0Es.A00;
                }
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            default:
                EnumC46614MHw enumC46614MHw = (EnumC46614MHw) obj;
                C24750yX.A0G(enumC46614MHw, 0);
                function1 = (Function1) this.A00;
                int iOrdinal = enumC46614MHw.ordinal();
                if (iOrdinal == 0) {
                    obj2 = EnumC39930IxD.A09;
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    obj2 = EnumC39930IxD.A0F;
                }
                objA09 = AbstractC42006Jte.A01(obj2);
                function1.invoke(objA09);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
                BT8 bt8 = (BT8) obj;
                C24750yX.A0G(bt8, 0);
                LinkConnectionJob linkConnectionJob = (LinkConnectionJob) this.A01;
                c41877Jqx = linkConnectionJob.A08;
                uuid = (UUID) this.A00;
                jA0F = AbstractC36436HSr.A0F(uuid);
                IFF iff = linkConnectionJob.A04;
                uuid2 = (UUID) iff.A02;
                i = iff.A00;
                i2 = linkConnectionJob.A03;
                numValueOf = Integer.valueOf(bt8.A00);
                str = bt8.A02;
                C18P.A1J(uuid, uuid2);
                enumC40071Izl = EnumC40071Izl.DISCONNECTED;
                C41877Jqx.A01(enumC40071Izl, c41877Jqx, numValueOf, str, uuid2, uuid, i, i2, jA0F);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                LinkConnectionJob linkConnectionJob2 = (LinkConnectionJob) this.A01;
                C41877Jqx c41877Jqx2 = linkConnectionJob2.A08;
                UUID uuid4 = (UUID) this.A00;
                long jA0F2 = AbstractC36436HSr.A0F(uuid4);
                IFF iff2 = linkConnectionJob2.A04;
                UUID uuid5 = (UUID) iff2.A02;
                int i9 = iff2.A00;
                int i10 = linkConnectionJob2.A03;
                C18P.A1J(uuid4, uuid5);
                C41877Jqx.A02(EnumC40071Izl.CREATE_SOCKET_SUCCESS, c41877Jqx2, uuid5, uuid4, i9, i10, jA0F2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                BT8 bt82 = (BT8) obj;
                C24750yX.A0G(bt82, 0);
                LinkConnectionJob linkConnectionJob3 = (LinkConnectionJob) this.A01;
                c41877Jqx = linkConnectionJob3.A08;
                uuid = (UUID) this.A00;
                jA0F = AbstractC36436HSr.A0F(uuid);
                IFF iff3 = linkConnectionJob3.A04;
                uuid2 = (UUID) iff3.A02;
                i = iff3.A00;
                i2 = linkConnectionJob3.A03;
                numValueOf = Integer.valueOf(bt82.A00);
                str = bt82.A02;
                C18P.A1J(uuid, uuid2);
                enumC40071Izl = EnumC40071Izl.CREATE_SOCKET_FAILURE;
                C41877Jqx.A01(enumC40071Izl, c41877Jqx, numValueOf, str, uuid2, uuid, i, i2, jA0F);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                LinkConnectionJob linkConnectionJob4 = (LinkConnectionJob) this.A01;
                C41877Jqx c41877Jqx3 = linkConnectionJob4.A08;
                UUID uuid6 = (UUID) this.A00;
                long jA0F3 = AbstractC36436HSr.A0F(uuid6);
                IFF iff4 = linkConnectionJob4.A04;
                UUID uuid7 = (UUID) iff4.A02;
                int i11 = iff4.A00;
                int i12 = linkConnectionJob4.A03;
                C18P.A1J(uuid6, uuid7);
                C41877Jqx.A02(EnumC40071Izl.SOCKET_CONNECTION_SUCCESS, c41877Jqx3, uuid7, uuid6, i11, i12, jA0F3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                BT8 bt83 = (BT8) obj;
                C24750yX.A0G(bt83, 0);
                LinkConnectionJob linkConnectionJob5 = (LinkConnectionJob) this.A01;
                c41877Jqx = linkConnectionJob5.A08;
                uuid = (UUID) this.A00;
                jA0F = AbstractC36436HSr.A0F(uuid);
                IFF iff5 = linkConnectionJob5.A04;
                uuid2 = (UUID) iff5.A02;
                i = iff5.A00;
                i2 = linkConnectionJob5.A03;
                numValueOf = Integer.valueOf(bt83.A00);
                str = bt83.A02;
                C18P.A1J(uuid, uuid2);
                enumC40071Izl = EnumC40071Izl.SOCKET_CONNECTION_FAILURE;
                C41877Jqx.A01(enumC40071Izl, c41877Jqx, numValueOf, str, uuid2, uuid, i, i2, jA0F);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C39705ItX c39705ItXA005 = AbstractC42362K4q.A00(obj);
                LinkConnectionJob linkConnectionJob6 = (LinkConnectionJob) this.A01;
                String str9 = linkConnectionJob6.A0E;
                StringBuilder sbA0w3 = AbstractC36438HSt.A0w();
                UUID uuid8 = (UUID) this.A00;
                sbA0w3.append(uuid8);
                AbstractC42362K4q.A05(c39705ItXA005, "] Connection session is secure, authenticated, and ready to use", str9, sbA0w3);
                linkConnectionJob6.A0K.D60(obj);
                C41877Jqx c41877Jqx4 = linkConnectionJob6.A08;
                long jA0F4 = AbstractC36436HSr.A0F(uuid8);
                IFF iff6 = linkConnectionJob6.A04;
                UUID uuid9 = (UUID) iff6.A02;
                int i13 = iff6.A00;
                int i14 = linkConnectionJob6.A03;
                C18P.A1J(uuid8, uuid9);
                C41877Jqx.A02(EnumC40071Izl.CONNECTED, c41877Jqx4, uuid9, uuid8, i13, i14, jA0F4);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                BT8 bt84 = (BT8) obj;
                C39705ItX c39705ItXA006 = AbstractC42362K4q.A00(bt84);
                LinkConnectionJob linkConnectionJob7 = (LinkConnectionJob) this.A01;
                String str10 = linkConnectionJob7.A0E;
                StringBuilder sbA0w4 = AbstractC36438HSt.A0w();
                sbA0w4.append(this.A00);
                AbstractC42362K4q.A02(c39705ItXA006, bt84, "] Connection session failed for reason ", str10, sbA0w4);
                LinkConnectionJob.A01(bt84, linkConnectionJob7);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C39705ItX c39705ItX8 = C39705ItX.A00;
                LinkConnectionJob linkConnectionJob8 = (LinkConnectionJob) this.A01;
                String str11 = linkConnectionJob8.A0E;
                StringBuilder sbA0w5 = AbstractC36438HSt.A0w();
                UUID uuid10 = (UUID) this.A00;
                sbA0w5.append(uuid10);
                AbstractC42362K4q.A06(c39705ItX8, "] Constellation authentication succeeded", str11, sbA0w5);
                EnumC52261PjT enumC52261PjT = C1GT.A00(linkConnectionJob8.A0G, EnumC39827IvY.A03, linkConnectionJob8.A0A) ? EnumC52261PjT.MAIN : EnumC52261PjT.READY;
                C41877Jqx c41877Jqx5 = linkConnectionJob8.A08;
                long jCurrentTimeMillis = System.currentTimeMillis();
                IFF iff7 = linkConnectionJob8.A04;
                UUID uuid11 = (UUID) iff7.A02;
                int i15 = iff7.A00;
                int i16 = linkConnectionJob8.A03;
                String str12 = enumC52261PjT == EnumC52261PjT.MAIN ? "MAIN link" : "READY link";
                C18P.A1J(uuid10, uuid11);
                C41877Jqx.A01(EnumC40071Izl.AUTH_SUCCESS, c41877Jqx5, null, str12, uuid11, uuid10, i15, i16, jCurrentTimeMillis);
                C54038Qmm c54038Qmm = linkConnectionJob8.A00;
                if (c54038Qmm != null) {
                    UUID uuidRandomUUID = UUID.randomUUID();
                    C24750yX.A0C(uuidRandomUUID);
                    c54038Qmm.A06(enumC52261PjT, uuidRandomUUID);
                }
                return C0Es.A00;
            case 44:
                ACDCService aCDCService = (ACDCService) obj;
                C24750yX.A0G(aCDCService, 0);
                C42887KPm c42887KPm = (C42887KPm) this.A01;
                C41798Jnl c41798Jnl = c42887KPm.A01;
                PrivateKey privateKeyA01 = c41798Jnl.A01();
                if (privateKeyA01 == null) {
                    privateKeyA01 = new PrivateKey();
                    privateKeyA01.generate();
                }
                synchronized (C41798Jnl.A06) {
                    c41798Jnl.A00.A02(privateKeyA01);
                    c41798Jnl.A01.A02(privateKeyA01);
                }
                AppRegisterRequest appRegisterRequest = new AppRegisterRequest(privateKeyA01.recoverPublicKey().serialize(), "7.0.0.0.0");
                try {
                    aCDCSecureRegistrarDelegate$AppRegistrationCallbackImpl = new ACDCSecureRegistrarDelegate$AppRegistrationCallbackImpl(c42887KPm, (Function1) this.A00);
                    proxy2 = (ACDCService.Stub.Proxy) aCDCService;
                    iA032 = C0DX.A03(1139270279);
                    parcelObtain3 = Parcel.obtain();
                    parcelObtain4 = Parcel.obtain();
                } catch (DeadObjectException e2) {
                    C39705ItX.A00.mo2e("ACDCSecureRegistrarDelegate", "Cannot register app because the Meta View app dropped the IPC connection. This can happen if the Meta View app crashed.", e2);
                    function1 = (Function1) this.A00;
                    obj2 = EnumC39931IxE.A07;
                    break;
                } catch (SecurityException e3) {
                    C39705ItX.A00.mo2e("ACDCSecureRegistrarDelegate", "Cannot register app because this app is not trusted", e3);
                    function1 = (Function1) this.A00;
                    obj2 = EnumC39931IxE.A0J;
                    break;
                } catch (Exception e4) {
                    C39705ItX.A00.mo2e("ACDCSecureRegistrarDelegate", "Cannot register app due to a generic failure", e4);
                    function1 = (Function1) this.A00;
                    obj2 = EnumC39931IxE.A0B;
                    break;
                }
                try {
                    AbstractC36439HSu.A17(aCDCSecureRegistrarDelegate$AppRegistrationCallbackImpl, parcelObtain3, appRegisterRequest);
                    proxy2.A00.transact(2, parcelObtain3, parcelObtain4, 0);
                    parcelObtain4.readException();
                    parcelObtain4.recycle();
                    parcelObtain3.recycle();
                    C0DX.A09(1833768022, iA032);
                    return C0Es.A00;
                } catch (Throwable th) {
                    parcelObtain4.recycle();
                    parcelObtain3.recycle();
                    C0DX.A09(1038642734, iA032);
                    throw th;
                }
            case 45:
            case 47:
                EnumC46614MHw enumC46614MHw2 = (EnumC46614MHw) obj;
                C24750yX.A0G(enumC46614MHw2, 0);
                function1 = (Function1) this.A00;
                int iOrdinal2 = enumC46614MHw2.ordinal();
                if (iOrdinal2 == 0) {
                    obj2 = EnumC39931IxE.A09;
                } else {
                    if (iOrdinal2 != 1) {
                        throw C18N.A16();
                    }
                    obj2 = EnumC39931IxE.A0J;
                }
                objA09 = AbstractC42006Jte.A01(obj2);
                function1.invoke(objA09);
                return C0Es.A00;
            case 46:
                ACDCService aCDCService2 = (ACDCService) obj;
                C24750yX.A0G(aCDCService2, 0);
                AppUnregisterRequest appUnregisterRequest = new AppUnregisterRequest("7.0.0.0.0");
                C42887KPm c42887KPm2 = (C42887KPm) this.A01;
                function1 = (Function1) this.A00;
                ACDCSecureRegistrarDelegate$AppUnregistrationCallbackImpl aCDCSecureRegistrarDelegate$AppUnregistrationCallbackImpl = new ACDCSecureRegistrarDelegate$AppUnregistrationCallbackImpl(c42887KPm2, function1);
                try {
                    proxy = (ACDCService.Stub.Proxy) aCDCService2;
                    iA03 = C0DX.A03(-970871657);
                    parcelObtain = Parcel.obtain();
                    parcelObtain2 = Parcel.obtain();
                } catch (DeadObjectException e5) {
                    C39705ItX.A00.mo2e("ACDCSecureRegistrarDelegate", "Cannot unregister app because the Meta View app dropped the IPC connection. This can happen if the Meta View app crashed.", e5);
                    obj2 = EnumC39931IxE.A07;
                    break;
                } catch (SecurityException e6) {
                    C39705ItX.A00.mo2e("ACDCSecureRegistrarDelegate", "Cannot unregister app because this app is not trusted", e6);
                    obj2 = EnumC39931IxE.A0J;
                    break;
                } catch (Exception e7) {
                    C39705ItX.A00.mo2e("ACDCSecureRegistrarDelegate", "Cannot unregister app due to a generic failure", e7);
                    obj2 = EnumC39931IxE.A0B;
                    break;
                }
                try {
                    AbstractC36439HSu.A17(aCDCSecureRegistrarDelegate$AppUnregistrationCallbackImpl, parcelObtain, appUnregisterRequest);
                    proxy.A00.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-940635285, iA03);
                    int iA033 = C0DX.A03(-1478453094);
                    Parcel parcelObtain5 = Parcel.obtain();
                    Parcel parcelObtain6 = Parcel.obtain();
                    try {
                        parcelObtain5.writeInterfaceToken("com.meta.wearable.acdc.ACDCService");
                        parcelObtain5.writeStrongInterface(aCDCSecureRegistrarDelegate$AppUnregistrationCallbackImpl);
                        proxy.A00.transact(3, parcelObtain5, parcelObtain6, 0);
                        parcelObtain6.readException();
                        parcelObtain6.recycle();
                        parcelObtain5.recycle();
                        C0DX.A09(-1434055729, iA033);
                        return C0Es.A00;
                    } catch (Throwable th2) {
                        parcelObtain6.recycle();
                        parcelObtain5.recycle();
                        C0DX.A09(1550632028, iA033);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-997471717, iA03);
                    throw th3;
                }
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                C24750yX.A0G(bluetoothDevice, 0);
                return BluetoothLowEnergySocketFactory.A01(bluetoothDevice, (BluetoothLowEnergySocketFactory) this.A01, (UUID) this.A00);
            case 49:
                C0MK c0mk = (C0MK) obj;
                C24750yX.A0G(c0mk, 0);
                return BluetoothLowEnergySocketFactory.A00((BluetoothDevice) c0mk.first, (BluetoothGatt) c0mk.third, (BluetoothLowEnergySocketFactory) this.A01, (UUID) this.A00, AnonymousClass001.A01(c0mk.second));
        }
    }
}
