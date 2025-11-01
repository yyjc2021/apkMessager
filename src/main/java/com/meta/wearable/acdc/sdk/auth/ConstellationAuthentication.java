package com.meta.wearable.acdc.sdk.auth;

import com.facebook.wearable.airshield.security.PrivateKey;
import com.facebook.wearable.airshield.security.Signature;
import com.facebook.wearable.datax.Connection;
import com.facebook.wearable.datax.LocalChannel;
import com.facebook.wearable.datax.RemoteChannel;
import com.facebook.wearable.datax.Service;
import com.facebook.wearable.datax.TypedBuffer;
import com.meta.common.monad.railway.Result;
import com.meta.constellationauth.EnableTrust;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import dalvik.annotation.optimization.NeverInline;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC061004r;
import p000X.AbstractC066207a;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18280lx;
import p000X.AbstractC22363AkO;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC42006Jte;
import p000X.AbstractC42362K4q;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BT8;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C22428AlS;
import p000X.C24750yX;
import p000X.C39705ItX;
import p000X.C40529JHw;
import p000X.C41798Jnl;
import p000X.C43768Kkq;
import p000X.C43973KoQ;
import p000X.C43974KoR;
import p000X.C43975KoS;
import p000X.C43994Kop;
import p000X.C52851PuW;
import p000X.C53919Qis;
import p000X.C79433mZ;
import p000X.EnumC39893Iwc;
import p000X.InterfaceC44499Kxg;
import p000X.PVC;
import p000X.Pd4;
import p000X.PdI;

/* loaded from: classes8.dex */
public final class ConstellationAuthentication extends Service {
    public static final C40529JHw Companion = new C40529JHw();
    public static final int KEY_TAG_PREFIX_SIZE = 8;
    public static final int MANIFEST_CHUNK_SIZE = 1024;
    public static final String TAG = "ConstellationAuthentication";
    public C52851PuW challenges;
    public final Connection connection;
    public LocalChannel localChannel;
    public boolean okMessageReceived;
    public boolean okMessageSent;
    public Function1 onTrustEnabledCallback;
    public final ByteArrayOutputStream receivedManifestByteStream;
    public final InterfaceC44499Kxg registrar;
    public final UUID session;
    public final C41798Jnl store;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstellationAuthentication(UUID uuid, Connection connection, C41798Jnl c41798Jnl, InterfaceC44499Kxg interfaceC44499Kxg) {
        super(79);
        AbstractC22363AkO.A1U(uuid, connection, c41798Jnl, interfaceC44499Kxg);
        this.session = uuid;
        this.connection = connection;
        this.store = c41798Jnl;
        this.registrar = interfaceC44499Kxg;
        this.onTrustEnabledCallback = C43975KoS.A00;
        this.receivedManifestByteStream = new ByteArrayOutputStream();
        connection.register(this);
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            default:
                return 4;
        }
    }

    public final TypedBuffer createEnableTrustMessage(AbstractC51192OmL abstractC51192OmL, AbstractC51192OmL abstractC51192OmL2, long j, String str) {
        PVC pvcNewBuilder = EnableTrust.newBuilder();
        pvcNewBuilder.A02();
        EnableTrust enableTrust = (EnableTrust) pvcNewBuilder.A00;
        abstractC51192OmL.getClass();
        enableTrust.keyTag_ = abstractC51192OmL;
        pvcNewBuilder.A02();
        EnableTrust enableTrust2 = (EnableTrust) pvcNewBuilder.A00;
        abstractC51192OmL2.getClass();
        enableTrust2.signature_ = abstractC51192OmL2;
        pvcNewBuilder.A02();
        ((EnableTrust) pvcNewBuilder.A00).manifestVersion_ = j;
        String strA0Z = AbstractC10760Rg.A0Z("acdc-android:", str);
        pvcNewBuilder.A02();
        EnableTrust enableTrust3 = (EnableTrust) pvcNewBuilder.A00;
        strA0Z.getClass();
        enableTrust3.clientVersion_ = strA0Z;
        AbstractC51181Om7 abstractC51181Om7A01 = pvcNewBuilder.A01();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(abstractC51181Om7A01.getSerializedSize());
        C24750yX.A0F(byteBufferAllocateDirect);
        abstractC51181Om7A01.writeTo(new PdI(byteBufferAllocateDirect));
        byteBufferAllocateDirect.flip();
        return new TypedBuffer(A00(C0RG.A00), byteBufferAllocateDirect);
    }

    private final TypedBuffer createManifestFileTransferMessage(byte[] bArr, boolean z) {
        int iA00 = A00(z ? C0RG.A0N : C0RG.A01);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr);
        byteBufferAllocateDirect.flip();
        return new TypedBuffer(iA00, byteBufferAllocateDirect);
    }

    public final synchronized LocalChannel getChannel() {
        LocalChannel localChannel;
        localChannel = this.localChannel;
        if (localChannel == null || localChannel.getClosed()) {
            localChannel = new LocalChannel(this.connection, 79);
            localChannel.onError = new C43768Kkq(this, 11);
            this.localChannel = localChannel;
        }
        return localChannel;
    }

    private final void handleEnableTrustReceived(RemoteChannel remoteChannel, TypedBuffer typedBuffer) {
        EnableTrust from;
        Function1 function1;
        String strA0m;
        Integer num;
        int i;
        C39705ItX c39705ItX = C39705ItX.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[session=");
        AbstractC36435HSq.A1V(this, sbA0k);
        c39705ItX.mo3i(TAG, AnonymousClass001.A0e("] handleEnableTrustReceived(): Received enable trust message from peer", sbA0k));
        try {
            from = EnableTrust.parseFrom(typedBuffer.bytes);
            C24750yX.A0F(from);
        } catch (Pd4 e) {
            StringBuilder sbA0n = AnonymousClass001.A0n("[session=");
            AbstractC36435HSq.A1V(this, sbA0n);
            AbstractC42362K4q.A07(c39705ItX, "] handleEnableTrustReceived(): Error while parsing enable trust message received", TAG, sbA0n, e);
            PVC pvcNewBuilder = EnableTrust.newBuilder();
            pvcNewBuilder.A02();
            ((EnableTrust) pvcNewBuilder.A00).manifestVersion_ = 0L;
            AbstractC51181Om7 abstractC51181Om7A01 = pvcNewBuilder.A01();
            C24750yX.A0F(abstractC51181Om7A01);
            from = (EnableTrust) abstractC51181Om7A01;
        }
        long j = from.manifestVersion_;
        long jA01 = AnonymousClass001.A01(this.store.A02().A04(C43973KoQ.A00, C43974KoR.A00));
        if (j == jA01) {
            StringBuilder sbA0n2 = AnonymousClass001.A0n("[session=");
            AbstractC36435HSq.A1V(this, sbA0n2);
            AbstractC93744aC.A1Q("] handleEnableTrustReceived(): [peerVersion=", ", selfVersion=", sbA0n2, j);
            sbA0n2.append(jA01);
            AbstractC42362K4q.A05(c39705ItX, "] Peer has same manifest version", TAG, sbA0n2);
            if (((int) j) != 0) {
                Result resultVerifySignature = verifySignature(from);
                C43994Kop.A02(resultVerifySignature, remoteChannel, this, 15);
                C43994Kop.A01(resultVerifySignature, remoteChannel, this, 16);
                return;
            }
            StringBuilder sbA0n3 = AnonymousClass001.A0n("[session=");
            AbstractC36435HSq.A1V(this, sbA0n3);
            AbstractC42362K4q.A04(c39705ItX, "] handleEnableTrustReceived(): Manifest not found in both peers", TAG, sbA0n3);
            try {
                remoteChannel.send(new C53919Qis(EnumC39893Iwc.A02.value));
                function1 = this.onTrustEnabledCallback;
                strA0m = "ACDC received an enable trust message from the wearable during authentication,\nbut the enable trust message didn't have a manifest and neither does this app.";
                num = C0RG.A01;
                i = 2018;
            } catch (C79433mZ e2) {
                StringBuilder sbA0n4 = AnonymousClass001.A0n("[session=");
                AbstractC36435HSq.A1V(this, sbA0n4);
                AbstractC42362K4q.A07(c39705ItX, "] handleEnableTrustReceived(): Failed to send enable trust failure message", TAG, sbA0n4, e2);
                Function1 function12 = this.onTrustEnabledCallback;
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("\n                      ACDC received an enable trust message from the wearable during authentication,\n                      but the enable trust message didn't have a manifest, so ACDC tried to send a\n                      `Failure` error back to the wearable. However, that failed to send due to a\n                      DataX Protocol Exception: ");
                sbA0k2.append(e2);
                AbstractC42006Jte.A03(C0RG.A0C, AbstractC18280lx.A0m(AnonymousClass001.A0e("\n                      ", sbA0k2)), function12, 2017);
                return;
            }
        } else {
            StringBuilder sbA0n5 = AnonymousClass001.A0n("[session=");
            AbstractC36435HSq.A1V(this, sbA0n5);
            AbstractC93744aC.A1Q("] handleEnableTrustReceived(): [peerVersion=", ", selfVersion=", sbA0n5, j);
            if (j > jA01) {
                sbA0n5.append(jA01);
                AbstractC42362K4q.A05(c39705ItX, "] Peer has newer manifest version, sending NEED_MANIFEST", TAG, sbA0n5);
                try {
                    remoteChannel.send(new C53919Qis(EnumC39893Iwc.A06.value));
                    return;
                } catch (C79433mZ e3) {
                    StringBuilder sbA0n6 = AnonymousClass001.A0n("[session=");
                    AbstractC36435HSq.A1V(this, sbA0n6);
                    AbstractC42362K4q.A07(c39705ItX, "] handleEnableTrustReceived(): Failed to send need manifest message", TAG, sbA0n6, e3);
                    function1 = this.onTrustEnabledCallback;
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    AbstractC93744aC.A1Q("\n                    ACDC received an enable trust message from the wearable during authentication,\n                    and the wearable has a higher manifest version (", ") than this app's\n                    manifest (", sbA0k3, j);
                    sbA0k3.append(jA01);
                    AbstractC93744aC.A1N(e3, "). So ACDC tried to send a NEED_MANIFEST message to the\n                    wearable, but that message failed to send due to a DataX Protocol Exception: ", "\n                    ", sbA0k3);
                    strA0m = AbstractC18280lx.A0m(sbA0k3.toString());
                    num = C0RG.A0C;
                    i = 2019;
                }
            } else {
                sbA0n5.append(jA01);
                AbstractC42362K4q.A05(c39705ItX, "] Peer has older manifest version, sending MANIFEST_OUT_OF_DATE", TAG, sbA0n5);
                try {
                    remoteChannel.send(new C53919Qis(EnumC39893Iwc.A05.value));
                    return;
                } catch (C79433mZ e4) {
                    StringBuilder sbA0n7 = AnonymousClass001.A0n("[session=");
                    AbstractC36435HSq.A1V(this, sbA0n7);
                    AbstractC42362K4q.A07(c39705ItX, "] handleEnableTrustReceived(): Failed to send invalid manifest message", TAG, sbA0n7, e4);
                    function1 = this.onTrustEnabledCallback;
                    StringBuilder sbA0k4 = AnonymousClass001.A0k();
                    AbstractC93744aC.A1Q("\n                    ACDC received an enable trust message from the wearable during authentication,\n                    and the wearable has a lower manifest version (", ") than this app's\n                    manifest (", sbA0k4, j);
                    sbA0k4.append(jA01);
                    AbstractC93744aC.A1N(e4, "). So ACDC tried to send a MANIFEST_OUT_OF_DATE message\n                    to the wearable, but that message failed to send due to a DataX Protocol Exception: ", "\n                    ", sbA0k4);
                    strA0m = AbstractC18280lx.A0m(sbA0k4.toString());
                    num = C0RG.A0C;
                    i = 2020;
                }
            }
        }
        AbstractC42006Jte.A03(num, strA0m, function1, i);
    }

    private final void handleManifestFileTransferComplete(RemoteChannel remoteChannel, TypedBuffer typedBuffer) throws IOException {
        C39705ItX c39705ItX = C39705ItX.A00;
        StringBuilder sbA0w = AbstractC36438HSt.A0w();
        AbstractC36435HSq.A1V(this, sbA0w);
        sbA0w.append("] Received last manifest file chunk of size ");
        sbA0w.append(typedBuffer.getSize());
        AbstractC42362K4q.A08(c39705ItX, " from peer", sbA0w);
        this.receivedManifestByteStream.write(AbstractC36438HSt.A1b(typedBuffer));
        byte[] byteArray = this.receivedManifestByteStream.toByteArray();
        this.receivedManifestByteStream.reset();
        C41798Jnl c41798Jnl = this.store;
        C24750yX.A0F(byteArray);
        Result resultA03 = c41798Jnl.A03(byteArray);
        Result.A00(resultA03, this, 12);
        C43994Kop.A01(resultA03, remoteChannel, this, 17);
    }

    private final void handleManifestFileTransferData(RemoteChannel remoteChannel, TypedBuffer typedBuffer) throws IOException {
        C39705ItX c39705ItX = C39705ItX.A00;
        StringBuilder sbA0w = AbstractC36438HSt.A0w();
        AbstractC36435HSq.A1V(this, sbA0w);
        sbA0w.append("] Received manifest file chunk of size ");
        sbA0w.append(typedBuffer.getSize());
        AbstractC42362K4q.A08(c39705ItX, " from peer", sbA0w);
        this.receivedManifestByteStream.write(AbstractC36438HSt.A1b(typedBuffer));
    }

    private final boolean isTrustEnabled() {
        return this.okMessageReceived && this.okMessageSent;
    }

    public final void onError(C79433mZ c79433mZ) {
        Function1 function1;
        String strA0Z;
        Integer num;
        int i;
        int i2 = c79433mZ.error.A00;
        if (i2 == EnumC39893Iwc.A06.value) {
            sendManifest(this.store.A06());
            sendEnableTrust(getChannel());
            return;
        }
        if (i2 == EnumC39893Iwc.A03.value) {
            this.registrar.DGx(new C43768Kkq(this, 16));
            function1 = this.onTrustEnabledCallback;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AbstractC93744aC.A1N(c79433mZ, "\n                    ACDC received an invalid manifest error from peer during constellation authentication.\n                    The peer received our manifest, but it was invalid from the peer's perspective.\n                    This means our manifest was built from a different private authority key than the peer's manifest.\n                    This can happen if the user reinstalled the companion app, but this app wasn't made aware.\n                    App is in a bad state so unregistering this app from ACDC: ", "\n                    ", sbA0k);
            strA0Z = AbstractC18280lx.A0m(sbA0k.toString());
            num = C0RG.A0C;
            i = 2027;
        } else if (i2 == EnumC39893Iwc.A04.value) {
            this.registrar.DGx(new C43768Kkq(this, 19));
            function1 = this.onTrustEnabledCallback;
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            AbstractC93744aC.A1N(c79433mZ, "\n                    ACDC received an invalid peer error from peer during constellation authentication.\n                    Peer could not find this app in their manifest.\n                    This can happen if the user unregisters the app from the companion app, but this app wasn't made aware.\n                    App is in a bad state so unregistering this app from ACDC: ", "\n                    ", sbA0k2);
            strA0Z = AbstractC18280lx.A0m(sbA0k2.toString());
            num = C0RG.A0C;
            i = 2028;
        } else {
            if (i2 == EnumC39893Iwc.A05.value) {
                C39705ItX c39705ItX = C39705ItX.A00;
                StringBuilder sbA0w = AbstractC36438HSt.A0w();
                AbstractC36435HSq.A1V(this, sbA0w);
                AbstractC42362K4q.A08(c39705ItX, "] Waiting on receiving new manifest", sbA0w);
                return;
            }
            if (i2 == C53919Qis.A09.A00) {
                setOkMessageReceived(true);
                return;
            }
            int i3 = EnumC39893Iwc.A02.value;
            function1 = this.onTrustEnabledCallback;
            StringBuilder sbA0k3 = AnonymousClass001.A0k();
            if (i2 == i3) {
                strA0Z = AnonymousClass001.A0Z(c79433mZ, "ACDC received a generic failure from peer during constellation authentication: ", sbA0k3);
                num = C0RG.A01;
                i = 2023;
            } else {
                strA0Z = AnonymousClass001.A0Z(c79433mZ, "ACDC received an unknown failure from peer during constellation authentication: ", sbA0k3);
                num = C0RG.A01;
                i = 2026;
            }
        }
        AbstractC42006Jte.A03(num, strA0Z, function1, i);
    }

    public final void sendEnableTrust(LocalChannel localChannel) {
        PrivateKey privateKeyA01 = this.store.A01();
        if (privateKeyA01 == null) {
            C39705ItX c39705ItX = C39705ItX.A00;
            StringBuilder sbA0w = AbstractC36438HSt.A0w();
            AbstractC36435HSq.A1V(this, sbA0w);
            c39705ItX.mo1e(TAG, AnonymousClass001.A0e("] sendEnableTrust(): No app private key on disk", sbA0w));
            AbstractC42006Jte.A03(C0RG.A01, "ACDC failed to construct an EnableTrust message for the wearable during authentication \nbecause there is no app private key found on disk. This can happen if the app's \ndisk space was cleared or this app did not register properly.", this.onTrustEnabledCallback, SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE);
            return;
        }
        C52851PuW c52851PuW = this.challenges;
        if (c52851PuW == null) {
            C24750yX.A0O("challenges");
            throw C0RU.createAndThrow();
        }
        Signature signatureSign = privateKeyA01.sign(c52851PuW.A01);
        Result resultA02 = this.store.A02();
        resultA02.A06(new C22428AlS(41, privateKeyA01, localChannel, signatureSign, this));
        resultA02.A05(new C43768Kkq(this, 20));
    }

    @NeverInline
    public final void sendInvalidManifestMessage(RemoteChannel remoteChannel, BT8 bt8) {
        C39705ItX c39705ItX = C39705ItX.A00;
        StringBuilder sbA0w = AbstractC36438HSt.A0w();
        AbstractC36435HSq.A1V(this, sbA0w);
        c39705ItX.mo1e(TAG, AnonymousClass001.A0Z(bt8, "] Sending invalid manifest message to peer. Reason: ", sbA0w));
        remoteChannel.send(new C53919Qis(EnumC39893Iwc.A03.value));
        AbstractC42006Jte.A05(this.onTrustEnabledCallback, bt8);
    }

    private final void sendManifest(byte[] bArr) {
        try {
            int length = bArr.length;
            LocalChannel channel = getChannel();
            int i = 0;
            int i2 = 0;
            while (length > 0) {
                int iMin = Math.min(1024, length);
                byte[] bArrA0K = AbstractC061004r.A0K(AbstractC066207a.A09(i, i + iMin), bArr);
                boolean zA1P = AnonymousClass001.A1P(length, iMin);
                C39705ItX c39705ItX = C39705ItX.A00;
                StringBuilder sbA0n = AnonymousClass001.A0n("[session=");
                AbstractC36435HSq.A1V(this, sbA0n);
                sbA0n.append("] Sending ");
                sbA0n.append(zA1P ? "last " : "");
                sbA0n.append("manifest file chunk #");
                sbA0n.append(i2);
                sbA0n.append(" of size ");
                c39705ItX.mo3i(TAG, AbstractC93734aB.A1A(sbA0n, bArrA0K.length));
                channel.send(createManifestFileTransferMessage(bArrA0K, zA1P));
                length -= iMin;
                i += iMin;
                i2++;
            }
            C39705ItX c39705ItX2 = C39705ItX.A00;
            StringBuilder sbA0n2 = AnonymousClass001.A0n("[session=");
            AbstractC36435HSq.A1V(this, sbA0n2);
            AbstractC42362K4q.A05(c39705ItX2, "] Finished sending manifest", TAG, sbA0n2);
        } catch (C79433mZ e) {
            C39705ItX c39705ItX3 = C39705ItX.A00;
            StringBuilder sbA0n3 = AnonymousClass001.A0n("[session=");
            AbstractC36435HSq.A1V(this, sbA0n3);
            AbstractC42362K4q.A07(c39705ItX3, "] Failed to send manifest file transfer data message", TAG, sbA0n3, e);
            Function1 function1 = this.onTrustEnabledCallback;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("\n                    ACDC failed to send the last chunk of the manifest file to the wearable during authentication due to a DataX Protocol Exception: ");
            sbA0k.append(e);
            AbstractC42006Jte.A03(C0RG.A0C, AbstractC18280lx.A0m(AnonymousClass001.A0e("\n                  ", sbA0k)), function1, 2024);
        }
    }

    public final void sendTrustResult(RemoteChannel remoteChannel) {
        C39705ItX c39705ItX = C39705ItX.A00;
        StringBuilder sbA0w = AbstractC36438HSt.A0w();
        AbstractC36435HSq.A1V(this, sbA0w);
        AbstractC42362K4q.A08(c39705ItX, "] Sending trust result OK message to peer", sbA0w);
        try {
            remoteChannel.send(C53919Qis.A09);
        } catch (C79433mZ e) {
            Function1 function1 = this.onTrustEnabledCallback;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("\n                    ACDC failed to send the trust result OK message to the wearable during authentication due to a DataX Protocol Exception: ");
            sbA0k.append(e);
            AbstractC42006Jte.A03(C0RG.A0C, AbstractC18280lx.A0m(AnonymousClass001.A0e("\n                  ", sbA0k)), function1, 2025);
        }
        setOkMessageSent(true);
    }

    private final void setOkMessageReceived(boolean z) {
        this.okMessageReceived = z;
        if (isTrustEnabled()) {
            AbstractC42006Jte.A04(this.onTrustEnabledCallback, C0Es.A00);
        }
    }

    private final void setOkMessageSent(boolean z) {
        this.okMessageSent = z;
        if (isTrustEnabled()) {
            AbstractC42006Jte.A04(this.onTrustEnabledCallback, C0Es.A00);
        }
    }

    private final Result verifySignature(EnableTrust enableTrust) {
        return (Result) this.store.A02().A04(new C43994Kop(18, enableTrust, this), new C43768Kkq(this, 21));
    }

    public final void detach() {
        C39705ItX c39705ItX = C39705ItX.A00;
        StringBuilder sbA0w = AbstractC36438HSt.A0w();
        AbstractC36435HSq.A1V(this, sbA0w);
        AbstractC42362K4q.A08(c39705ItX, "] Detaching from connection", sbA0w);
        try {
            getChannel().close();
        } catch (Throwable unused) {
        }
        unregister();
    }

    @Override // com.facebook.wearable.datax.Service
    public void onReceived(RemoteChannel remoteChannel, TypedBuffer typedBuffer) throws IOException {
        C24750yX.A0I(remoteChannel, typedBuffer);
        int i = typedBuffer.type;
        if (i == A00(C0RG.A00)) {
            handleEnableTrustReceived(remoteChannel, typedBuffer);
            return;
        }
        Integer num = C0RG.A01;
        if (i == A00(num)) {
            handleManifestFileTransferData(remoteChannel, typedBuffer);
            return;
        }
        if (i == A00(C0RG.A0N)) {
            handleManifestFileTransferComplete(remoteChannel, typedBuffer);
            return;
        }
        C39705ItX c39705ItX = C39705ItX.A00;
        StringBuilder sbA0w = AbstractC36438HSt.A0w();
        AbstractC36435HSq.A1V(this, sbA0w);
        sbA0w.append("] Received unknown message type: ");
        c39705ItX.mo1e(TAG, AbstractC93734aB.A1A(sbA0w, typedBuffer.type));
        try {
            remoteChannel.send(C53919Qis.A0G);
        } catch (C79433mZ e) {
            Function1 function1 = this.onTrustEnabledCallback;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("\n                      ACDC received an unknown message type ");
            sbA0k.append(typedBuffer.type);
            sbA0k.append(" during authentication,\n                      so ACDC tried to send an `UnknownType` error back to the wearable,\n                      but it failed to send due to a DataX Protocol Exception: ");
            sbA0k.append(e);
            AbstractC42006Jte.A03(num, AbstractC18280lx.A0m(AnonymousClass001.A0e("\n                      ", sbA0k)), function1, 2000);
        }
    }

    public final void startAuthentication(C52851PuW c52851PuW, Function1 function1) {
        C24750yX.A0I(c52851PuW, function1);
        this.challenges = c52851PuW;
        this.onTrustEnabledCallback = function1;
        sendEnableTrust(getChannel());
    }
}
