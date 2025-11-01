package p000X;

import android.text.TextUtils;
import com.facebook.proxygen.MQTTClientCallback;
import com.facebook.proxygen.MQTTClientError;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tiz */
/* loaded from: classes11.dex */
public final class C59138Tiz implements MQTTClientCallback {
    public AtomicBoolean A00 = AbstractC93744aC.A10();
    public final /* synthetic */ C59154TjI A01;

    public C59138Tiz(C59154TjI c59154TjI) {
        this.A01 = c59154TjI;
    }

    public static Exception A00(C59154TjI c59154TjI, MQTTClientError mQTTClientError) {
        Exception excA01 = C59154TjI.A01(mQTTClientError);
        c59154TjI.A05.CyU(mQTTClientError.toString());
        return excA01;
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onConnectFailure(MQTTClientError mQTTClientError) {
        C59154TjI c59154TjI = this.A01;
        c59154TjI.AFC();
        byte b = (byte) mQTTClientError.mConnAckCode;
        c59154TjI.A06.A01(new C260913t(b != 4 ? b != 5 ? b != 17 ? b != 19 ? C14S.FAILED_CONNECTION_REFUSED : C14S.FAILED_CONNECTION_UNKNOWN_CONNECT_HASH : C14S.FAILED_CONNECTION_REFUSED_SERVER_SHEDDING_LOAD : C14S.FAILED_CONNECTION_REFUSED_NOT_AUTHORIZED : C14S.FAILED_CONNECTION_REFUSED_BAD_USER_NAME_OR_PASSWORD, b));
        c59154TjI.A07 = null;
        InterfaceC255011m interfaceC255011m = c59154TjI.A05;
        C14F c14f = c59154TjI.A06.A00;
        AtomicInteger atomicInteger = C14F.A0j;
        interfaceC255011m.BxM(c14f.A0a, C59154TjI.A02(c59154TjI), mQTTClientError.toString());
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onConnectSent() {
        AnonymousClass146 anonymousClass146 = this.A01.A06;
        C14F c14f = anonymousClass146.A00;
        AtomicInteger atomicInteger = C14F.A0j;
        if (c14f.A0R) {
            anonymousClass146.A02(C0C8.CONNECT_SENT);
            if (c14f.A0I.A0S) {
                anonymousClass146.A02(C0C8.CONNECTED);
                anonymousClass146.A00();
            }
            final C13H c13h = c14f.A0c;
            if (c13h != null) {
                c13h.A02.A06.post(new Runnable() { // from class: X.139
                    public static final String __redex_internal_original_name = "FbnsConnectionManager$CallbackHandler$1";

                    @Override // java.lang.Runnable
                    public void run() throws NoSuchAlgorithmException, UnsupportedEncodingException, C14K {
                        ArrayList arrayListA0t;
                        C13H c13h2 = c13h;
                        C13J c13j = c13h2.A02;
                        c13j.A0N.onConnectSent();
                        if (c13h2.A01) {
                            C13H.A00(c13h2);
                            C14F c14f2 = c13j.A12;
                            C14F c14f3 = c13h2.A00;
                            if (c14f2 == c14f3) {
                                c13j.A0F();
                                c13j.A0N.BxX();
                                synchronized (c14f3) {
                                    arrayListA0t = AnonymousClass001.A0t();
                                    List list = c14f3.A0M;
                                    if (list != null) {
                                        arrayListA0t.addAll(list);
                                    }
                                }
                                c13j.A0W(arrayListA0t);
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onConnectSuccess(byte[] bArr) throws NumberFormatException {
        C258212s c258212s;
        C59154TjI c59154TjI = this.A01;
        try {
            C262014e c262014eA00 = C262014e.A00(new String(bArr, "UTF-8"));
            c59154TjI.A06.A05(c262014eA00.A05);
            if (TextUtils.isEmpty(c262014eA00.A03) || TextUtils.isEmpty(c262014eA00.A04)) {
                c258212s = C258212s.A01;
            } else {
                C258212s c258212s2 = C258212s.A01;
                c258212s = new C258212s(c262014eA00.A03, c262014eA00.A04, System.currentTimeMillis());
            }
            if (!this.A00.compareAndSet(false, true)) {
                c59154TjI.A06.A07("Whisle Client Error", "onConnectSuccess being called twice", new Throwable());
            }
            String str = c262014eA00.A01;
            if (str == null) {
                str = "";
            }
            String str2 = c262014eA00.A02;
            if (str2 == null) {
                str2 = "";
            }
            C260913t c260913t = new C260913t(C0DL.A00(str, str2), c258212s);
            c59154TjI.A07 = c59154TjI.A08;
            InterfaceC255011m interfaceC255011m = c59154TjI.A05;
            C14F c14f = c59154TjI.A06.A00;
            AtomicInteger atomicInteger = C14F.A0j;
            interfaceC255011m.BxO(c14f.A0a, C59154TjI.A02(c59154TjI));
            c59154TjI.A06.A02(C0C8.CONNECTED);
            c59154TjI.A06.A00();
            c59154TjI.A06.A01(c260913t);
        } catch (UnsupportedEncodingException e) {
            Arrays.toString(bArr);
            c59154TjI.A06.A01(new C260913t(C14S.FAILED_CONNACK_READ, e));
        }
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onError(MQTTClientError mQTTClientError) {
        AnonymousClass146 anonymousClass146;
        C14T c14tA00;
        C59154TjI c59154TjI = this.A01;
        C18960nH.A0O("WhistleClientCore", "onError=%s", mQTTClientError);
        Exception excA01 = null;
        c59154TjI.A07 = null;
        c59154TjI.A05.CyU(mQTTClientError.toString());
        MQTTClientError.MQTTErrorType mQTTErrorType = mQTTClientError.mErrType;
        if (mQTTErrorType.equals(MQTTClientError.MQTTErrorType.DISCONNECT)) {
            anonymousClass146 = c59154TjI.A06;
            c14tA00 = C14T.A03;
        } else if (mQTTErrorType.equals(MQTTClientError.MQTTErrorType.STOPPED_BEFORE_MQTT_CONNECT)) {
            anonymousClass146 = c59154TjI.A06;
            c14tA00 = C14T.A01;
        } else {
            excA01 = C59154TjI.A01(mQTTClientError);
            anonymousClass146 = c59154TjI.A06;
            c14tA00 = C14T.A00(excA01);
        }
        anonymousClass146.A03(C14P.NETWORK_THREAD_LOOP, c14tA00, excA01);
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onPingRequest() {
        this.A01.A06.A04(C59154TjI.A00(EnumC262814n.PINGREQ, 0));
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onPingRequestFailure(MQTTClientError mQTTClientError) {
        C59154TjI c59154TjI = this.A01;
        Exception excA00 = A00(c59154TjI, mQTTClientError);
        c59154TjI.A06.A03(C14P.PING, C14T.A01(excA00), excA00);
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onPingRequestSent() {
        this.A01.A06.A06("PINGREQ", "");
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onPingResponse() {
        this.A01.A06.A04(C59154TjI.A00(EnumC262814n.PINGRESP, 0));
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onPingResponseFailure(MQTTClientError mQTTClientError) {
        C59154TjI c59154TjI = this.A01;
        Exception excA00 = A00(c59154TjI, mQTTClientError);
        c59154TjI.A06.A03(C14P.PINGRESP, C14T.A01(excA00), excA00);
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onPublish(String str, byte[] bArr, int i, int i2) {
        EnumC262814n enumC262814n = EnumC262814n.PUBLISH;
        C262614k c262614k = new C262614k();
        c262614k.A02 = enumC262814n;
        c262614k.A03 = false;
        c262614k.A00 = i;
        c262614k.A04 = false;
        c262614k.A01 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C263714w c263714w = new C263714w();
        c263714w.A01 = str;
        c263714w.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C263614v c263614v = new C263614v(c262614k, c263714w, bArr);
        C59154TjI c59154TjI = this.A01;
        InterfaceC255011m interfaceC255011m = c59154TjI.A05;
        C14F c14f = c59154TjI.A06.A00;
        AtomicInteger atomicInteger = C14F.A0j;
        interfaceC255011m.CND(C59154TjI.A02(c59154TjI), str, bArr, i, c14f.A0a);
        c59154TjI.A06.A04(c263614v);
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onPublishAck(int i) {
        C59154TjI c59154TjI = this.A01;
        InterfaceC255011m interfaceC255011m = c59154TjI.A05;
        C14F c14f = c59154TjI.A06.A00;
        AtomicInteger atomicInteger = C14F.A0j;
        interfaceC255011m.CNE(c14f.A0a, C59154TjI.A02(c59154TjI), i);
        c59154TjI.A06.A04(C59154TjI.A00(EnumC262814n.PUBACK, i));
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onPublishAckFailure(MQTTClientError mQTTClientError) {
        C59154TjI c59154TjI = this.A01;
        Exception excA00 = A00(c59154TjI, mQTTClientError);
        c59154TjI.A06.A03(C14P.PUBACK, C14T.A01(excA00), excA00);
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onPublishFailure(int i, MQTTClientError mQTTClientError) {
        C59154TjI c59154TjI = this.A01;
        Exception excA01 = C59154TjI.A01(mQTTClientError);
        InterfaceC255011m interfaceC255011m = c59154TjI.A05;
        C14F c14f = c59154TjI.A06.A00;
        AtomicInteger atomicInteger = C14F.A0j;
        interfaceC255011m.CNI(c14f.A0a, C59154TjI.A02(c59154TjI), i, mQTTClientError.toString());
        interfaceC255011m.CyU(mQTTClientError.toString());
        c59154TjI.A06.A03(C14P.PUBLISH, C14T.A01(excA01), excA01);
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onPublishSent(String str, int i) {
        C59154TjI c59154TjI = this.A01;
        String strA01 = C0C5.A01(str);
        if (strA01 != null) {
            str = strA01;
        }
        InterfaceC255011m interfaceC255011m = c59154TjI.A05;
        C14F c14f = c59154TjI.A06.A00;
        AtomicInteger atomicInteger = C14F.A0j;
        interfaceC255011m.CNJ(c14f.A0a, C59154TjI.A02(c59154TjI), i);
        c59154TjI.A06.A06("PUBLISH", str);
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onReceiveTrace(String str) {
        C59154TjI c59154TjI = this.A01;
        AnonymousClass156 anonymousClass156A00 = AnonymousClass155.A00(str);
        if (anonymousClass156A00.A00()) {
            C59136Tix c59136Tix = c59154TjI.A01;
            c59136Tix.A01.A0D(anonymousClass156A00.A03, anonymousClass156A00.A01, anonymousClass156A00.A00);
        }
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    @Deprecated
    public void onSubscribeAck(int i) {
        C59154TjI c59154TjI = this.A01;
        C18960nH.A0E("WhistleClientCore", "SubAck msgId=%d, messageId");
        c59154TjI.A06.A04(C59154TjI.A00(EnumC262814n.SUBACK, i));
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    @Deprecated
    public void onSubscribeFailure(int i, MQTTClientError mQTTClientError) {
        C59154TjI c59154TjI = this.A01;
        C18960nH.A0E("WhistleClientCore", "Subscribe should not be used");
        Exception excA00 = A00(c59154TjI, mQTTClientError);
        c59154TjI.A06.A03(C14P.SUBSCRIBE, C14T.A01(excA00), excA00);
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onUnsubscribeAck(int i) {
        this.A01.A06.A04(C59154TjI.A00(EnumC262814n.UNSUBACK, i));
    }

    @Override // com.facebook.proxygen.MQTTClientCallback
    public void onUnsubscribeFailure(int i, MQTTClientError mQTTClientError) {
        C59154TjI c59154TjI = this.A01;
        Exception excA00 = A00(c59154TjI, mQTTClientError);
        c59154TjI.A06.A03(C14P.UNSUBSCRIBE, C14T.A01(excA00), excA00);
    }
}
