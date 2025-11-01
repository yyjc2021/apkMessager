package p000X;

import android.os.Parcel;
import com.facebook.messaging.lockchat.auth.AuthLockChatState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.wearable.airshield.security.InitializationVector;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.wearable.airshield.stream.CipherBuilder;
import com.facebook.wearable.airshield.stream.Framing;
import com.facebook.wearable.applinks.AppLinkLinkInfoRequest;
import com.facebook.wearable.applinks.AppLinkLinkInfoResponse;
import com.facebook.wearable.applinks.AppLinkRegisterRequest;
import com.facebook.wearable.applinks.IAppLinkLinkInfoResponseCallback;
import com.facebook.wearable.applinks.IAppLinkServiceV2$Stub$Proxy;
import com.facebook.wearable.datax.TypedBuffer;
import com.meta.wearable.applinks.sdk.LinkedAppManagerImpl$registerLinkableAppService$1$1$1;
import com.oculus.atc.EnableEncryption;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC51209Omj;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.ECI;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ola, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51175Ola implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3085$t;
    public final Object A00;
    public final Object A01;

    public C51175Ola(Object obj, Object obj2, int i) {
        this.f3085$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        switch (this.f3085$t) {
            case 0:
                C53942QjS c53942QjS = (C53942QjS) this.A00;
                Object obj = this.A01;
                synchronized (c53942QjS.A02) {
                    C0WC c0wc = c53942QjS.A03;
                    Iterable iterable = (Iterable) c0wc.getValue();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj2 : iterable) {
                        if (C24750yX.areEqual((C54193Qy1) obj2, obj)) {
                            c0wc.D60(arrayListA0t);
                            break;
                        } else {
                            arrayListA0t.add(obj2);
                        }
                    }
                    c0wc.D60(arrayListA0t);
                }
            case 1:
                C30607EVz c30607EVz = (C30607EVz) this.A00;
                ThreadKey threadKey = (ThreadKey) this.A01;
                ((AuthLockChatState) c30607EVz.A0o.get()).A01.set(false);
                C30607EVz.A09(threadKey, c30607EVz);
                return null;
            case 2:
                C54038Qmm c54038Qmm = (C54038Qmm) this.A00;
                TypedBuffer typedBuffer = (TypedBuffer) this.A01;
                try {
                    c54038Qmm.A04.A04(new QNO(AbstractC10760Rg.A0Z("Receiving message on service: ", QTi.A01(AbstractC53278QAf.A00(typedBuffer.type)))));
                } catch (IllegalStateException unused) {
                }
                ByteBuffer byteBuffer = typedBuffer.bytes;
                if (byteBuffer == null) {
                    throw AnonymousClass001.A0H("buffer is disposed");
                }
                Pd7 pd7 = new Pd7();
                pd7.A00 = byteBuffer;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (typedBuffer.type != QTi.A00(C0RG.A01)) {
                    throw AnonymousClass001.A0H("Unsupported message type");
                }
                EnableEncryption enableEncryption = (EnableEncryption) AbstractC51181Om7.A03(EnableEncryption.DEFAULT_INSTANCE, pd7);
                C24750yX.A0C(enableEncryption);
                CipherBuilder cipherBuilderA00 = C54038Qmm.A00(c54038Qmm);
                C40463JFg c40463JFg = PublicKey.Companion;
                byte[] bArrA05 = enableEncryption.publicKey_.A05();
                C24750yX.A0C(bArrA05);
                PublicKey publicKey = new PublicKey(null);
                publicKey.setRaw(bArrA05);
                cipherBuilderA00.setRemotePublicKey(publicKey);
                C53242Q8p c53242Q8p = InitializationVector.Companion;
                byte[] bArrA052 = enableEncryption.iv_.A05();
                C24750yX.A0C(bArrA052);
                InitializationVector initializationVector = new InitializationVector();
                initializationVector.setRaw(bArrA052);
                cipherBuilderA00.setInitializationVector(initializationVector);
                cipherBuilderA00.setSeed(enableEncryption.seed_.A05());
                boolean z = (enableEncryption.parameters_ & 1) == 1;
                C54038Qmm.A04(cipherBuilderA00.seed);
                C54038Qmm.A04(cipherBuilderA00.initializationVector.toByteArray());
                C54038Qmm.A04(cipherBuilderA00.challenge);
                PublicKey publicKey2 = cipherBuilderA00.remotePublicKey;
                if (publicKey2 == null) {
                    throw AnonymousClass001.A0O();
                }
                C54038Qmm.A04(publicKey2.serialize());
                C54038Qmm.A04(cipherBuilderA00.buildRxChallenge().toByteArray());
                Framing framingBuildDecryptionFraming = cipherBuilderA00.buildDecryptionFraming(enableEncryption.base_, z);
                C24750yX.A0G(framingBuildDecryptionFraming, 1);
                RD5 rd5 = new RD5();
                rd5.A00 = framingBuildDecryptionFraming;
                int iOuterFrameSizeNative = new Framing(null).outerFrameSizeNative(Integer.MAX_VALUE);
                C24750yX.A0G(C0RG.A00, 1);
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iOuterFrameSizeNative);
                byteBufferAllocateDirect.limit(0);
                rd5.A01 = byteBufferAllocateDirect;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c54038Qmm.A09.interruptWithError(AbstractC53325QCh.A01);
                C53999QlK c53999QlK = c54038Qmm.A05;
                synchronized (c53999QlK.A09) {
                    C52655Pr3 c52655Pr3 = c53999QlK.A00;
                    if (c52655Pr3 != null) {
                        c52655Pr3.A01 = rd5;
                    }
                }
                C54038Qmm.A03(c54038Qmm, new C55046RYj(rd5, 12));
                C54038Qmm.A02(c54038Qmm, new C55046RYj(cipherBuilderA00, 13));
                break;
            case 3:
                C51251OoY c51251OoY = (C51251OoY) this.A00;
                AppLinkRegisterRequest appLinkRegisterRequest = (AppLinkRegisterRequest) this.A01;
                IAppLinkServiceV2$Stub$Proxy iAppLinkServiceV2$Stub$Proxy = c51251OoY.A03;
                if (iAppLinkServiceV2$Stub$Proxy != null) {
                    LinkedAppManagerImpl$registerLinkableAppService$1$1$1 linkedAppManagerImpl$registerLinkableAppService$1$1$1 = new LinkedAppManagerImpl$registerLinkableAppService$1$1$1(appLinkRegisterRequest, c51251OoY);
                    int iA03 = C0DX.A03(-500542851);
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("com.facebook.wearable.applinks.IAppLinkServiceV2");
                        if (appLinkRegisterRequest != null) {
                            parcelObtain.writeInt(1);
                            appLinkRegisterRequest.writeToParcel(parcelObtain, 0);
                        } else {
                            parcelObtain.writeInt(0);
                        }
                        parcelObtain.writeStrongInterface(linkedAppManagerImpl$registerLinkableAppService$1$1$1);
                        iAppLinkServiceV2$Stub$Proxy.A00.transact(2, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        C0DX.A09(-2025023728, iA03);
                        break;
                    } catch (Throwable th) {
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        C0DX.A09(-1946289491, iA03);
                        throw th;
                    }
                }
                break;
            case 4:
                C51251OoY.A01((AppLinkRegisterRequest) this.A01, (C51251OoY) this.A00);
                break;
            case 5:
                C51251OoY c51251OoY2 = (C51251OoY) this.A00;
                AppLinkLinkInfoRequest appLinkLinkInfoRequest = (AppLinkLinkInfoRequest) this.A01;
                IAppLinkServiceV2$Stub$Proxy iAppLinkServiceV2$Stub$Proxy2 = c51251OoY2.A03;
                if (iAppLinkServiceV2$Stub$Proxy2 != null) {
                    iAppLinkServiceV2$Stub$Proxy2.A00(appLinkLinkInfoRequest, new IAppLinkLinkInfoResponseCallback.Stub() { // from class: com.meta.wearable.applinks.sdk.LinkedAppManagerImpl$releaseMwaResources$1$1$1
                        {
                            C0DX.A09(1803108404, C0DX.A03(1235970174));
                        }

                        @Override // com.facebook.wearable.applinks.IAppLinkLinkInfoResponseCallback
                        public void C3C(int i, String str) {
                            int iA032 = C0DX.A03(-944983399);
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("releaseMwaResources: onError ");
                            sbA0k.append(i);
                            sbA0k.append(". ");
                            sbA0k.append(str);
                            AbstractC50864Ofz.A1Q(AnonymousClass001.A0g(sbA0k, '.'));
                            C0DX.A09(-1867728351, iA032);
                        }

                        @Override // com.facebook.wearable.applinks.IAppLinkLinkInfoResponseCallback
                        public void CQM(AppLinkLinkInfoResponse appLinkLinkInfoResponse) {
                            int iA032 = C0DX.A03(1541034034);
                            AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0Z(appLinkLinkInfoResponse, "releaseMwaResources: onResult ", ECI.A13(appLinkLinkInfoResponse)));
                            C0DX.A09(875307780, iA032);
                        }
                    });
                    break;
                }
                break;
            case 6:
                C53914QiW c53914QiW = (C53914QiW) this.A00;
                Throwable th2 = (Throwable) this.A01;
                if (AbstractC44812L6r.A1Y(c53914QiW.A0D)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Device link failed ");
                    C18960nH.A0Q("lam:LinkedDevice", th2, AnonymousClass001.A0b(c53914QiW.A0B, sbA0k));
                    if (th2 instanceof C79433mZ) {
                        c53914QiW.A0G.invoke(c53914QiW.A0C, th2);
                        break;
                    }
                }
                break;
            default:
                C47R c47r = (C47R) ((C55107RaO) this.A01).A00.invoke(this.A00);
                C52416Pmx c52416Pmx = new C52416Pmx();
                c52416Pmx.A00 = c47r;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52416Pmx;
        }
        return C0Es.A00;
    }
}
