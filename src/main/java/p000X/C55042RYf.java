package p000X;

import com.facebook.wearable.airshield.security.InitializationVector;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.wearable.airshield.stream.CipherBuilder;
import com.facebook.wearable.airshield.stream.Framing;
import com.facebook.wearable.datax.RemoteChannel;
import com.facebook.wearable.datax.TypedBuffer;
import com.google.repack.protobuf.MessageLite;
import com.oculus.atc.EnableEncryption;
import com.oculus.atc.EndLinkSetup;
import com.oculus.atc.RequestEncryption;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.RYf */
/* loaded from: classes10.dex */
public final class C55042RYf implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3231$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C55042RYf(int i, Object obj, Object obj2, Object obj3) {
        this.f3231$t = i;
        this.A00 = obj;
        this.A01 = obj3;
        this.A02 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        MessageLite messageLite;
        switch (this.f3231$t) {
            case 0:
                UUID uuid = (UUID) this.A00;
                EnumC52261PjT enumC52261PjT = (EnumC52261PjT) this.A01;
                C54038Qmm c54038Qmm = (C54038Qmm) this.A02;
                C24750yX.A0G(enumC52261PjT, 1);
                PWM pwmNewBuilder = EndLinkSetup.newBuilder();
                ((EndLinkSetup) AbstractC51198OmT.A00(pwmNewBuilder)).state_ = enumC52261PjT.getNumber();
                ((EndLinkSetup) pwmNewBuilder.A00).uuid_ = AbstractC51238Oo2.A02(pwmNewBuilder, QTK.A01(uuid), 16);
                c54038Qmm.A02.send(Q97.A00(pwmNewBuilder.A01(), QTi.A00(C0RG.A0N)));
                C54038Qmm.A03(c54038Qmm, new C55044RYh(enumC52261PjT, uuid, 4));
                c54038Qmm.A0E.invoke();
                break;
            case 1:
                final C54038Qmm c54038Qmm2 = (C54038Qmm) this.A00;
                TypedBuffer typedBuffer = (TypedBuffer) this.A01;
                final RemoteChannel remoteChannel = (RemoteChannel) this.A02;
                c54038Qmm2.A04.A04(new QNO(AbstractC10760Rg.A0Z("Receiving message on service: ", QTi.A01(AbstractC53278QAf.A00(typedBuffer.type)))));
                ByteBuffer byteBuffer = typedBuffer.bytes;
                if (byteBuffer == null) {
                    throw AnonymousClass001.A0H("buffer is disposed");
                }
                Pd7 pd7 = new Pd7();
                pd7.A00 = byteBuffer;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                int i = typedBuffer.type;
                Integer num = C0RG.A00;
                if (i == QTi.A00(num)) {
                    messageLite = (RequestEncryption) AbstractC51181Om7.A03(RequestEncryption.DEFAULT_INSTANCE, pd7);
                } else {
                    if (i != QTi.A00(C0RG.A0N)) {
                        throw AnonymousClass001.A0H("Unsupported message type");
                    }
                    messageLite = (EndLinkSetup) AbstractC51181Om7.A03(EndLinkSetup.DEFAULT_INSTANCE, pd7);
                }
                C24750yX.A0C(messageLite);
                MessageLite messageLite2 = messageLite;
                if (messageLite2 instanceof RequestEncryption) {
                    CipherBuilder cipherBuilderA00 = C54038Qmm.A00(c54038Qmm2);
                    final int iA03 = AbstractC066207a.A03(AbstractC08010Dg.A00, new C066307b(0, Integer.MAX_VALUE));
                    RequestEncryption requestEncryption = (RequestEncryption) messageLite2;
                    final boolean zA1P = AnonymousClass001.A1P(requestEncryption.supportedParameters_ & 1, 1);
                    final CipherBuilder cipherBuilder = new CipherBuilder();
                    cipherBuilder.setPrivateKey(cipherBuilderA00.privateKey);
                    cipherBuilder.setChallenge(requestEncryption.challenge_.A05());
                    C40463JFg c40463JFg = PublicKey.Companion;
                    byte[] bArrA05 = requestEncryption.publicKey_.A05();
                    C24750yX.A0C(bArrA05);
                    PublicKey publicKey = new PublicKey(null);
                    publicKey.setRaw(bArrA05);
                    cipherBuilder.setRemotePublicKey(publicKey);
                    Framing framingBuildEncryptionFraming = cipherBuilder.buildEncryptionFraming(iA03, zA1P);
                    C24750yX.A0G(framingBuildEncryptionFraming, 1);
                    final RD6 rd6 = new RD6();
                    rd6.A00 = framingBuildEncryptionFraming;
                    int iOuterFrameSizeNative = new Framing(null).outerFrameSizeNative(Integer.MAX_VALUE);
                    C24750yX.A0G(num, 1);
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iOuterFrameSizeNative);
                    byteBufferAllocateDirect.limit(0);
                    rd6.A01 = byteBufferAllocateDirect;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c54038Qmm2.A05.A09(new Function1() { // from class: X.RYt
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            final C54038Qmm c54038Qmm3 = c54038Qmm2;
                            final RemoteChannel remoteChannel2 = remoteChannel;
                            final CipherBuilder cipherBuilder2 = cipherBuilder;
                            final int i2 = iA03;
                            final boolean z = zA1P;
                            final RD6 rd62 = rd6;
                            C54038Qmm.A01(c54038Qmm3, new Function0() { // from class: X.RYp
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() throws C79433mZ {
                                    RemoteChannel remoteChannel3 = remoteChannel2;
                                    CipherBuilder cipherBuilder3 = cipherBuilder2;
                                    int i3 = i2;
                                    boolean z2 = z;
                                    C54038Qmm c54038Qmm4 = c54038Qmm3;
                                    RD6 rd63 = rd62;
                                    C54038Qmm.A04(cipherBuilder3.seed);
                                    C54038Qmm.A04(cipherBuilder3.initializationVector.toByteArray());
                                    C54038Qmm.A04(cipherBuilder3.challenge);
                                    PublicKey publicKey2 = cipherBuilder3.remotePublicKey;
                                    if (publicKey2 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    C54038Qmm.A04(publicKey2.serialize());
                                    C54038Qmm.A04(cipherBuilder3.buildTxChallenge().toByteArray());
                                    byte[] bArrSerialize = cipherBuilder3.privateKey.recoverPublicKey().serialize();
                                    byte[] bArr = cipherBuilder3.seed;
                                    InitializationVector initializationVector = cipherBuilder3.initializationVector;
                                    AbstractC93764aE.A13(bArrSerialize, bArr, initializationVector);
                                    PWL pwlNewBuilder = EnableEncryption.newBuilder();
                                    ((EnableEncryption) pwlNewBuilder.A00).publicKey_ = AbstractC51238Oo2.A02(pwlNewBuilder, bArrSerialize, bArrSerialize.length);
                                    ((EnableEncryption) pwlNewBuilder.A00).seed_ = AbstractC51238Oo2.A02(pwlNewBuilder, bArr, bArr.length);
                                    byte[] byteArray = initializationVector.toByteArray();
                                    ((EnableEncryption) pwlNewBuilder.A00).iv_ = AbstractC51238Oo2.A02(pwlNewBuilder, byteArray, byteArray.length);
                                    ((EnableEncryption) AbstractC51198OmT.A00(pwlNewBuilder)).base_ = i3;
                                    ((EnableEncryption) AbstractC51198OmT.A00(pwlNewBuilder)).parameters_ = z2 ? 1 : 0;
                                    remoteChannel3.send(Q97.A00(pwlNewBuilder.A01(), QTi.A00(C0RG.A01)));
                                    C53999QlK c53999QlK = c54038Qmm4.A05;
                                    synchronized (c53999QlK.A09) {
                                        C52607PqE c52607PqE = c53999QlK.A01;
                                        if (c52607PqE != null) {
                                            c52607PqE.A00 = rd63;
                                        }
                                    }
                                    C54038Qmm.A03(c54038Qmm4, new C55046RYj(rd63, 14));
                                    C54038Qmm.A02(c54038Qmm4, new C55046RYj(cipherBuilder3, 8));
                                    return C0Es.A00;
                                }
                            });
                            return C53919Qis.A09;
                        }
                    });
                    break;
                } else {
                    if (!(messageLite2 instanceof EndLinkSetup)) {
                        throw AnonymousClass001.A0H("Unsupported message");
                    }
                    c54038Qmm2.A09.interruptWithError(AbstractC53325QCh.A00);
                    C54038Qmm.A03(c54038Qmm2, new C55046RYj(messageLite2, 11));
                    break;
                }
            case 2:
                Object obj = this.A00;
                C52722PsF c52722PsF = (C52722PsF) this.A01;
                C51251OoY c51251OoY = (C51251OoY) this.A02;
                AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0Z(obj, "Cleaning up linkedDeviceManager for uuid=", AnonymousClass001.A0k()));
                ArrayDeque arrayDeque = c52722PsF.A07;
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    try {
                        ((Function0) it.next()).invoke();
                    } catch (Throwable th) {
                        C0AX.A00(th);
                    }
                }
                arrayDeque.clear();
                new C51134Oki(28).invoke(null);
                c51251OoY.A0A.remove(obj);
                break;
            default:
                return null;
        }
        return C0Es.A00;
    }
}
