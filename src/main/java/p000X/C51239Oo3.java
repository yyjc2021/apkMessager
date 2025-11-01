package p000X;

import com.facebook.messaging.wearable.callengine.WarpMessengerCallEngine;
import com.facebook.wearable.airshield.security.Hash;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.wearable.airshield.security.Signature;
import com.facebook.wearable.datax.RemoteChannel;
import com.facebook.wearable.datax.TypedBuffer;
import com.meta.warp.core.api.engine.camera.CameraActions$CancelActivateCameraHardware;
import com.oculus.applinks.EnableTrust;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.Oo3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51239Oo3 extends C0L1 implements Function2 {

    /* renamed from: $t */
    public final int f3086$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C51239Oo3(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f3086$t = i;
        switch (i) {
            case 0:
                cls = WarpMessengerCallEngine.class;
                str = "handleActivateCameraFailed(Ljava/lang/String;Ljava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "handleActivateCameraFailed";
                break;
            case 1:
                cls = HandlerThreadC51365Orl.class;
                str = "handleAggregatedSinkParams(Ljava/lang/Integer;Ljava/util/List;)V";
                i2 = 0;
                i3 = 2;
                str2 = "handleAggregatedSinkParams";
                break;
            case 2:
                cls = C54038Qmm.class;
                str = "parseServiceMessage(Lcom/facebook/wearable/datax/RemoteChannel;Lcom/facebook/wearable/datax/TypedBuffer;)V";
                i2 = 0;
                i3 = 2;
                str2 = "parseServiceMessage";
                break;
            case 3:
                cls = C51251OoY.class;
                str = "handleLinkFailure(Ljava/util/UUID;Lcom/facebook/wearable/datax/ProtocolException;)V";
                i2 = 0;
                i3 = 2;
                str2 = "handleLinkFailure";
                break;
            case 4:
            case 5:
                cls = C52722PsF.class;
                str = "handleLinkFailure(Ljava/util/UUID;Lcom/facebook/wearable/datax/ProtocolException;)V";
                i2 = 0;
                i3 = 2;
                str2 = "handleLinkFailure";
                break;
            case 6:
                cls = C53562QOe.class;
                str = "handleMessage(Lcom/facebook/wearable/datax/RemoteChannel;Lcom/facebook/wearable/datax/TypedBuffer;)V";
                i2 = 0;
                i3 = 2;
                str2 = "handleMessage";
                break;
            default:
                cls = QID.class;
                str = "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z";
                i2 = 0;
                i3 = 2;
                str2 = "readIfAbsent";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0152  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean z;
        C53747QaE c53747QaE;
        Object obj3;
        Function2 function2;
        switch (this.f3086$t) {
            case 0:
                String str = (String) obj;
                C24750yX.A0G(str, 0);
                WarpMessengerCallEngine warpMessengerCallEngine = (WarpMessengerCallEngine) this.receiver;
                PVR pvrNewBuilder = CameraActions$CancelActivateCameraHardware.newBuilder();
                ((CameraActions$CancelActivateCameraHardware) AbstractC51198OmT.A00(pvrNewBuilder)).arbitraryCallId_ = str;
                warpMessengerCallEngine.dispatchBlocking(AbstractC53362QDu.A00.A01(pvrNewBuilder.A01()));
                return C0Es.A00;
            case 1:
                List list = (List) obj2;
                C24750yX.A0G(list, 1);
                HandlerThreadC51365Orl.A00((HandlerThreadC51365Orl) this.receiver, (Integer) obj, list);
                return C0Es.A00;
            case 2:
                boolean zA0V = C24750yX.A0V(obj, obj2);
                C54038Qmm c54038Qmm = (C54038Qmm) this.receiver;
                C54038Qmm.A01(c54038Qmm, new C55042RYf(zA0V ? 1 : 0, c54038Qmm, obj, obj2));
                return C0Es.A00;
            case 3:
                C24750yX.A0I(obj, obj2);
                Function2 function22 = ((C51251OoY) this.receiver).A0K;
                function2 = function22;
                obj3 = obj2;
                if (function22 != null) {
                }
                return C0Es.A00;
            case 4:
            case 5:
            default:
                Throwable th = (Throwable) obj2;
                C24750yX.A0I(obj, th);
                C52722PsF c52722PsF = (C52722PsF) this.receiver;
                C18960nH.A0Q("lam:LinkedDeviceManager", th, AnonymousClass001.A0Z(obj, "handleLinkFailure serviceUuid=", AnonymousClass001.A0k()));
                function2 = c52722PsF.A0C;
                obj3 = th;
                break;
            case 6:
                RemoteChannel remoteChannel = (RemoteChannel) obj;
                TypedBuffer typedBuffer = (TypedBuffer) obj2;
                C24750yX.A0I(remoteChannel, typedBuffer);
                C53562QOe c53562QOe = (C53562QOe) this.receiver;
                ByteBuffer byteBuffer = typedBuffer.bytes;
                if (byteBuffer != null) {
                    Hash hash = c53562QOe.A00;
                    if (hash == null) {
                        C18960nH.A0H("lam:LinkAuthentication", "No rx challenge! Cannot authenticate.", null);
                        c53562QOe.A0A.invoke(new C79433mZ(C53919Qis.A03));
                    } else {
                        int i = typedBuffer.type;
                        if (i == EnumC52276Pji.ENABLE_TRUST.getNumber()) {
                            EnableTrust from = EnableTrust.parseFrom(byteBuffer);
                            QTD qtd = Hash.Companion;
                            PublicKey publicKey = c53562QOe.A03;
                            byte[] bArrSerialize = publicKey.serialize();
                            C24750yX.A0G(bArrSerialize, 0);
                            Hash hash2 = new Hash(null);
                            hash2.hashBytes(bArrSerialize);
                            byte[] bArrA05 = from.identifier_.A05();
                            C24750yX.A0C(bArrA05);
                            if (hash2.equals(QTD.A00(bArrA05))) {
                                C40464JFh c40464JFh = Signature.Companion;
                                byte[] bArrA052 = from.signature_.A05();
                                C24750yX.A0C(bArrA052);
                                Signature signature = new Signature(null);
                                signature.setRaw(bArrA052);
                                if (publicKey.verifySignature(hash, signature)) {
                                    remoteChannel.send(new C53919Qis(C53747QaE.A04.A00));
                                    C53562QOe.A00(c53562QOe, new C55043RYg(c53562QOe, 22));
                                } else {
                                    C18960nH.A0H("lam:LinkAuthentication", "Enable trust failed, invalid signature", null);
                                    c53747QaE = C53747QaE.A03;
                                }
                            } else {
                                C18960nH.A0H("lam:LinkAuthentication", "Enable trust failed, identity mismatch", null);
                                c53747QaE = C53747QaE.A02;
                            }
                            remoteChannel.send(new C53919Qis(c53747QaE.A00));
                        } else {
                            C18960nH.A0I("lam:LinkAuthentication", AbstractC10760Rg.A0V("Unknown message type ", i), null);
                        }
                    }
                }
                return C0Es.A00;
            case 7:
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                int iA01 = AnonymousClass001.A01(obj2);
                QID qid = (QID) AbstractC22356AkH.A0o(serialDescriptor, this);
                if (!serialDescriptor.BWg(iA01)) {
                    z = serialDescriptor.AlL(iA01).BZd();
                }
                qid.A00 = z;
                return Boolean.valueOf(z);
        }
        function2.invoke(obj, obj3);
        return C0Es.A00;
    }
}
