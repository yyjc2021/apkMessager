package p000X;

import com.facebook.proxygen.MQTTClientCallback;
import com.facebook.proxygen.MQTTClientError;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import java.io.EOFException;
import java.io.IOException;
import java.net.SocketException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.DataFormatException;
import redex.C$StoreFenceHelper;

/* renamed from: X.TjI */
/* loaded from: classes11.dex */
public final class C59154TjI implements InterfaceC261413y {
    public C57140Sgs A00;
    public C59136Tix A01;
    public C59137Tiy A02;
    public MQTTClientCallback A03;
    public C07900Ct A04;
    public InterfaceC255011m A05;
    public AnonymousClass146 A06;
    public String A07;
    public String A08;

    public static C261814c A00(EnumC262814n enumC262814n, int i) {
        C262614k c262614k = new C262614k(enumC262814n);
        C262714m c262714m = new C262714m();
        c262714m.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iOrdinal = enumC262814n.ordinal();
        return iOrdinal != 3 ? iOrdinal != 8 ? new C261814c(c262614k, c262714m, null) : new C263814x(c262614k, c262714m, null) : new C263514u(c262614k, c262714m, null);
    }

    public static Exception A01(MQTTClientError mQTTClientError) {
        String str = mQTTClientError.mErrMsg;
        switch (mQTTClientError.mErrType) {
            case PARSE_ERROR:
                return new DataFormatException(str);
            case TRANSPORT_CONNECT_ERROR:
                return new SocketException(str);
            case MQTT_CONNECT_ERROR:
            case PING_TIMEOUT:
            case DISCONNECT:
            default:
                return AnonymousClass001.A0T(str);
            case CONNECTION_CLOSED:
                return new SocketException(str);
            case READ_ERROR:
                return new IOException(str);
            case WRITE_ERROR:
            case COMPRESSION_ERROR:
                return new DataFormatException(str);
            case EOF:
                return new EOFException(str);
        }
    }

    public static String A02(C59154TjI c59154TjI) {
        return c59154TjI.A06.A00.A0d.toString();
    }

    @Override // p000X.InterfaceC261413y
    public void AFC() {
        InterfaceC255011m interfaceC255011m = this.A05;
        C14F c14f = this.A06.A00;
        AtomicInteger atomicInteger = C14F.A0j;
        interfaceC255011m.AOe(c14f.A0a, A02(this));
        C57140Sgs c57140Sgs = this.A00;
        c57140Sgs.A01.execute(new TtV(c57140Sgs));
        c57140Sgs.A01.execute(new TtU(c57140Sgs));
        this.A06.A02(C0C8.DISCONNECTED);
        this.A06.A00();
        this.A07 = null;
    }

    @Override // p000X.InterfaceC261413y
    public void AHk(C262314h c262314h, String str, int i, int i2, boolean z, boolean z2) {
        List listA0r;
        C256712d c256712d;
        try {
            List list = c262314h.A06;
            if (list == null) {
                listA0r = Collections.emptyList();
            } else {
                listA0r = C18O.A0r(list);
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    it.next();
                    throw AnonymousClass001.A0R("topic");
                }
            }
            String str2 = c262314h.A01;
            String str3 = c262314h.A05;
            String str4 = c262314h.A04;
            C59226TkU c59226TkUA00 = C59158TjM.A00(c262314h);
            String str5 = c262314h.A02;
            Map map = c262314h.A00.A0L;
            String str6 = c262314h.A03;
            C59209TkD c59209TkD = new C59209TkD();
            c59209TkD.hostName = str6;
            c59209TkD.port = 0;
            c59209TkD.hostIpAddress = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C59222TkQ c59222TkQ = new C59222TkQ();
            c59222TkQ.clientIdentifier = str2;
            c59222TkQ.willTopic = str3;
            c59222TkQ.willMessage = str4;
            c59222TkQ.clientInfo = c59226TkUA00;
            c59222TkQ.password = str5;
            c59222TkQ.getDiffsRequests = null;
            c59222TkQ.proxygenInfo = null;
            c59222TkQ.combinedPublishes = listA0r;
            c59222TkQ.zeroRatingTokenHash = null;
            c59222TkQ.appSpecificInfo = map;
            c59222TkQ.phpOverride = c59209TkD;
            c59222TkQ.tokenBindingMessage = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            try {
                byte[] bArrA00 = ECI.A0e().A00(c59222TkQ);
                C57140Sgs c57140Sgs = this.A00;
                c57140Sgs.A01.execute(new RunnableC59734TwV(c57140Sgs, str, bArrA00, i, bArrA00.length, z2));
                this.A06.A06(AnonymousClass000.A00(169), "");
                C59136Tix c59136Tix = this.A01;
                if (c59136Tix != null && (c256712d = c59136Tix.A02) != null) {
                    c59136Tix.A00 = c256712d.A04();
                }
                this.A08 = AbstractC10760Rg.A0k(str, ":", String.valueOf(i));
                this.A05.connect();
            } catch (C79233mE e) {
            }
        } catch (IOException e2) {
            C18960nH.A0L("WhistleClientCore", "Failed to encode connectPayload=%s", e2, c262314h);
            this.A06.A01(new C260913t(C14S.FAILED_CONNECT_MESSAGE, e2));
        }
    }

    @Override // p000X.InterfaceC261413y
    public String ANE(C263614v c263614v) {
        return ((C263714w) c263614v.A02).A01;
    }

    @Override // p000X.InterfaceC261413y
    public byte Aet() {
        return (byte) 4;
    }

    @Override // p000X.InterfaceC261413y
    public String Agh() {
        return "WhistleClientCore";
    }

    @Override // p000X.InterfaceC261413y
    public String B9W() {
        String str = this.A07;
        return str == null ? "" : str;
    }

    @Override // p000X.InterfaceC261413y
    public void CvO() {
        C57140Sgs c57140Sgs = this.A00;
        c57140Sgs.A01.execute(new TtW(c57140Sgs));
    }

    @Override // p000X.InterfaceC261413y
    public void CvP() {
        C57140Sgs c57140Sgs = this.A00;
        c57140Sgs.A01.execute(new TtX(c57140Sgs));
    }

    @Override // p000X.InterfaceC261413y
    public void CvR(int i, Object obj) {
    }

    @Override // p000X.InterfaceC261413y
    public void CvS(String str, byte[] bArr, int i, int i2) {
        this.A05.CvS(str, bArr, i, i2);
        C57140Sgs c57140Sgs = this.A00;
        c57140Sgs.A01.execute(new RunnableC59729TwQ(c57140Sgs, str, bArr, i, i2));
    }

    @Override // p000X.InterfaceC261413y
    @Deprecated
    public void Cva(List list, int i) {
        String[] strArr = new String[list.size()];
        int[] iArr = new int[list.size()];
        for (int i2 = 0; i2 < list.size(); i2++) {
            SubscribeTopic subscribeTopic = (SubscribeTopic) list.get(i2);
            strArr[i2] = subscribeTopic.A01;
            iArr[i2] = subscribeTopic.A00;
        }
        C57140Sgs c57140Sgs = this.A00;
        c57140Sgs.A01.execute(new RunnableC59693Tvf(c57140Sgs, iArr, strArr));
    }

    @Override // p000X.InterfaceC261413y
    public void Cvd(List list, int i) {
        String[] strArr = new String[list.size()];
        list.toArray(strArr);
        Arrays.toString(strArr);
        C57140Sgs c57140Sgs = this.A00;
        c57140Sgs.A01.execute(new RunnableC59694Tvg(c57140Sgs, strArr, i));
    }

    @Override // p000X.InterfaceC261413y
    public void Cww(AnonymousClass145 anonymousClass145, AnonymousClass146 anonymousClass146) {
        this.A06 = anonymousClass146;
        C59137Tiy c59137Tiy = this.A02;
        if (c59137Tiy != null) {
            c59137Tiy.A00 = anonymousClass145;
        }
    }

    @Override // p000X.InterfaceC261413y
    public void CzF(boolean z) {
        C57140Sgs c57140Sgs = this.A00;
        c57140Sgs.A01.execute(new RunnableC59666Tuw(c57140Sgs, z));
    }

    @Override // p000X.InterfaceC261413y
    public void DDE() {
        C57140Sgs c57140Sgs = this.A00;
        c57140Sgs.A01.execute(new RunnableC59594TtY(c57140Sgs));
    }
}
