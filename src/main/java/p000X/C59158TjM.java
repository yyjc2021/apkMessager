package p000X;

import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.TjM, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59158TjM implements C15A {
    public static C59226TkU A00(C262314h c262314h) {
        C262414i c262414i = c262314h.A00;
        if (c262414i == null) {
            throw new IOException("No user name to fill ClientInfo");
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : c262414i.A0K) {
            Object obj2 = C0C5.A01.get(obj);
            if (obj2 != null) {
                arrayListA0t.add(FQ1.A00.get(obj2));
            } else {
                C18960nH.A0O("ThriftPayloadEncoder", "Topic %s does not have an id!", obj);
            }
        }
        EnumC24480xt enumC24480xt = EnumC24480xt.DEFAULT;
        EnumC24480xt enumC24480xt2 = c262414i.A01;
        if (enumC24480xt2 != null) {
            enumC24480xt = enumC24480xt2;
        }
        Long l = c262414i.A0C;
        String str = c262414i.A0J;
        Long l2 = c262414i.A08;
        Long l3 = c262414i.A0A;
        int i = c262414i.A00;
        SYA sya = i != 0 ? i != 1 ? SYA.ZLIB_OPTIONAL : SYA.ZLIB : SYA.RAW;
        Boolean bool = c262414i.A04;
        Boolean bool2 = c262414i.A02;
        String str2 = c262414i.A0H;
        Boolean bool3 = c262414i.A03;
        Integer num = c262414i.A07;
        Integer num2 = c262414i.A06;
        Long l4 = c262414i.A0B;
        String str3 = c262414i.A0E;
        String str4 = c262414i.A0D;
        Long lA0c = str4 == null ? null : C18O.A0c(str4);
        String str5 = c262414i.A0F;
        byte[] bArrA01 = str5 == null ? null : C0DH.A01(str5);
        String str6 = c262414i.A0G;
        String str7 = c262414i.A0I;
        Byte b = c262414i.A05;
        Long l5 = c262414i.A09;
        Map mapA0w = c262314h.A07;
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
        }
        C59226TkU c59226TkU = new C59226TkU();
        c59226TkU.userId = l;
        c59226TkU.userAgent = str;
        c59226TkU.clientCapabilities = l2;
        c59226TkU.endpointCapabilities = l3;
        c59226TkU.publishFormat = sya;
        c59226TkU.noAutomaticForeground = bool;
        c59226TkU.makeUserAvailableInForeground = bool2;
        c59226TkU.deviceId = str2;
        c59226TkU.isInitiallyForeground = bool3;
        c59226TkU.networkType = num;
        c59226TkU.networkSubtype = num2;
        c59226TkU.clientMqttSessionId = l4;
        c59226TkU.clientIpAddress = null;
        c59226TkU.subscribeTopics = arrayListA0t;
        c59226TkU.clientType = str3;
        c59226TkU.appId = lA0c;
        c59226TkU.overrideNectarLogging = null;
        c59226TkU.connectTokenHash = bArrA01;
        c59226TkU.regionPreference = str6;
        c59226TkU.deviceSecret = str7;
        c59226TkU.clientStack = b;
        c59226TkU.fbnsConnectionKey = null;
        c59226TkU.fbnsConnectionSecret = null;
        c59226TkU.fbnsDeviceId = null;
        c59226TkU.fbnsDeviceSecret = null;
        c59226TkU.luid = l5;
        c59226TkU.networkTypeInfo = enumC24480xt;
        c59226TkU.sslFingerprint = null;
        c59226TkU.tcpFingerprint = null;
        c59226TkU.assetIDs = mapA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59226TkU;
    }

    @Override // p000X.C15A
    public byte[] AIT(Boolean bool, Integer num, String str, List list, List list2) {
        LinkedList linkedList;
        LinkedList linkedList2;
        C58962lG c58962lGA0e = ECI.A0e();
        LinkedList linkedList3 = null;
        if (list != null) {
            Iterator it = list.iterator();
            linkedList = null;
            linkedList2 = null;
            while (it.hasNext()) {
                SubscribeTopic subscribeTopic = (SubscribeTopic) it.next();
                String str2 = subscribeTopic.A01;
                Object obj = C0C5.A01.get(str2);
                if (obj != null) {
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                    }
                    linkedList.add(obj);
                } else {
                    if (linkedList2 == null) {
                        linkedList2 = new LinkedList();
                    }
                    Integer numValueOf = Integer.valueOf(subscribeTopic.A00);
                    C59191Tjt c59191Tjt = new C59191Tjt();
                    c59191Tjt.topicName = str2;
                    c59191Tjt.qualityOfService = numValueOf;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    linkedList2.add(c59191Tjt);
                }
            }
        } else {
            linkedList = null;
            linkedList2 = null;
        }
        LinkedList linkedList4 = null;
        for (Object obj2 : list2) {
            Object obj3 = C0C5.A01.get(obj2);
            if (obj3 != null) {
                if (linkedList3 == null) {
                    linkedList3 = new LinkedList();
                }
                linkedList3.add(obj3);
            } else {
                if (linkedList4 == null) {
                    linkedList4 = new LinkedList();
                }
                linkedList4.add(obj2);
            }
        }
        C59221TkP c59221TkP = new C59221TkP();
        c59221TkP.inForegroundApp = bool;
        c59221TkP.inForegroundDevice = null;
        c59221TkP.keepAliveTimeout = num;
        c59221TkP.subscribeTopics = linkedList;
        c59221TkP.subscribeGenericTopics = linkedList2;
        c59221TkP.unsubscribeTopics = linkedList3;
        c59221TkP.unsubscribeGenericTopics = linkedList4;
        c59221TkP.requestId = null;
        c59221TkP.clientRequestId = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            byte[] bArrA00 = c58962lGA0e.A00(new C5GC(null));
            byte[] bArrA002 = c58962lGA0e.A00(c59221TkP);
            int length = bArrA00.length;
            int length2 = bArrA002.length;
            byte[] bArrCopyOf = Arrays.copyOf(bArrA00, length + length2);
            System.arraycopy(bArrA002, 0, bArrCopyOf, length, length2);
            return bArrCopyOf;
        } catch (C79233mE e) {
            AbstractC19000nL.A04("ThriftPayloadEncoder", "Failed to serialize foreground state with subscription to thrift payload", e);
            return null;
        }
    }

    @Override // p000X.C15A
    public int BQ7(C262214g c262214g, DataOutputStream dataOutputStream) throws IOException {
        List listA0r;
        C262614k c262614k = c262214g.A00;
        C262514j c262514j = (C262514j) c262214g.A02;
        C262314h c262314h = (C262314h) c262214g.A01;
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
        String str = c262314h.A01;
        String str2 = c262314h.A05;
        String str3 = c262314h.A04;
        C59226TkU c59226TkUA00 = A00(c262314h);
        String str4 = c262314h.A02;
        Map map = c262314h.A00.A0L;
        String str5 = c262314h.A03;
        C59209TkD c59209TkD = new C59209TkD();
        c59209TkD.hostName = str5;
        c59209TkD.port = 0;
        c59209TkD.hostIpAddress = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C59222TkQ c59222TkQ = new C59222TkQ();
        c59222TkQ.clientIdentifier = str;
        c59222TkQ.willTopic = str2;
        c59222TkQ.willMessage = str3;
        c59222TkQ.clientInfo = c59226TkUA00;
        c59222TkQ.password = str4;
        c59222TkQ.getDiffsRequests = null;
        c59222TkQ.proxygenInfo = null;
        c59222TkQ.combinedPublishes = listA0r;
        c59222TkQ.zeroRatingTokenHash = null;
        c59222TkQ.appSpecificInfo = map;
        c59222TkQ.phpOverride = c59209TkD;
        c59222TkQ.tokenBindingMessage = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            byte[] bArrA00 = AbstractC12580aL.A00(ECI.A0e().A00(c59222TkQ));
            int length = bArrA00.length;
            int i = length + 12;
            dataOutputStream.writeByte(AnonymousClass159.A01(c262614k));
            int iA02 = AnonymousClass159.A02(dataOutputStream, i) + 1;
            dataOutputStream.writeByte(0);
            dataOutputStream.writeByte(6);
            dataOutputStream.writeByte(77);
            dataOutputStream.writeByte(81);
            dataOutputStream.writeByte(84);
            dataOutputStream.writeByte(84);
            dataOutputStream.writeByte(111);
            dataOutputStream.writeByte(84);
            dataOutputStream.write(c262514j.A01);
            dataOutputStream.write(AnonymousClass159.A00(c262514j));
            dataOutputStream.writeShort(c262514j.A00);
            dataOutputStream.write(bArrA00, 0, length);
            dataOutputStream.flush();
            return iA02 + i;
        } catch (C79233mE e) {
            throw new IOException(e);
        }
    }
}
