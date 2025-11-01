package com.facebook.multiusermqtt;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.auth.viewercontext.ViewerContextDeserializer;
import com.facebook.mqtt.debug.MqttStats;
import com.facebook.multiusermqtt.utils.ClientSubscriptionCollector;
import com.facebook.push.multiusermqtt.ipc.IMultiuserMqttConnectionCallback$Stub$Proxy;
import com.facebook.push.multiusermqtt.ipc.MultiuserMqttPublishListener;
import com.facebook.push.multiusermqtt.ipc.MultiuserMqttPublishListener$Stub$Proxy;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.google.common.base.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeoutException;
import p000X.AbstractC07770Ce;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC57659Ssg;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0C1;
import p000X.C0C8;
import p000X.C0DX;
import p000X.C0Js;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C13J;
import p000X.C13P;
import p000X.C14F;
import p000X.C14T;
import p000X.C14W;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C255211o;
import p000X.C255811u;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C40269J7o;
import p000X.C48J;
import p000X.C49Y;
import p000X.C57161ShR;
import p000X.C57188SiK;
import p000X.C57189SiL;
import p000X.C58518TKo;
import p000X.C58527TKy;
import p000X.C59151TjF;
import p000X.C59152TjG;
import p000X.C59155TjJ;
import p000X.C59157TjL;
import p000X.HTL;
import p000X.RunnableC59595Tta;
import p000X.RunnableC59596Ttb;
import p000X.RunnableC59597Ttc;
import p000X.RunnableC59667Tux;
import p000X.RunnableC59695Tvh;
import p000X.RunnableC59696Tvi;
import p000X.SLN;
import p000X.TB0;
import p000X.TB1;
import p000X.TB2;
import p000X.TB3;
import p000X.TMN;
import p000X.TtZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class MultiuserMqttService extends Service {
    public Handler A00;
    public HTL A01;
    public final Map A02 = AbstractC50863Ofy.A15();
    public final ConcurrentHashMap A03 = AbstractC50863Ofy.A15();
    public final TB2 A05 = new TB2();
    public final BinderC01861 A04 = new BinderC01861();

    public static void A00(FbUserSession fbUserSession, MultiuserMqttService multiuserMqttService, String str, String str2) {
        String str3;
        ViewerContext viewerContext;
        String str4;
        ConcurrentHashMap concurrentHashMap = multiuserMqttService.A03;
        if (concurrentHashMap.get(str) == null) {
            try {
                viewerContext = (ViewerContext) new ViewerContextDeserializer().A0P(multiuserMqttService.A05.A00.A05(str2), null);
            } catch (Exception e) {
                C18960nH.A0R("VCUtils", e, "decodeViewerContext: failure");
            }
            if (viewerContext != null) {
                HTL htl = multiuserMqttService.A01;
                if (htl != null) {
                    TB0 tb0 = new TB0(multiuserMqttService);
                    AbstractC272018e.A0F(htl);
                    try {
                        TMN tmn = new TMN();
                        C58518TKo c58518TKo = (C58518TKo) C272118f.A01(147588);
                        tmn.A0J = c58518TKo;
                        HTL htlA0s = AbstractC36435HSq.A0s(421);
                        tmn.A05 = htlA0s;
                        HTL htlA0s2 = AbstractC36435HSq.A0s(420);
                        tmn.A06 = htlA0s2;
                        tmn.A04 = (C0Js) C272118f.A01(65750);
                        C271818c c271818cA0G = AbstractC93744aC.A0G();
                        tmn.A09 = c271818cA0G;
                        tmn.A0D = (C59155TjJ) C272118f.A01(115518);
                        tmn.A0C = (MqttStats) C272118f.A01(114923);
                        Set setA02 = C272118f.A02(16969);
                        tmn.A0X = setA02;
                        tmn.A0A = C271918d.A00(16420);
                        tmn.A0B = C271818c.A00(16431);
                        C58527TKy c58527TKy = (C58527TKy) C272118f.A01(131446);
                        tmn.A0K = c58527TKy;
                        HTL htlA0s3 = AbstractC36435HSq.A0s(419);
                        tmn.A08 = htlA0s3;
                        SLN sln = new SLN();
                        tmn.A0E = sln;
                        tmn.A0U = new TtZ(tmn);
                        tmn.A0V = new RunnableC59595Tta(tmn);
                        C0C8 c0c8 = C0C8.DISCONNECTED;
                        tmn.A0T = c0c8;
                        tmn.A0Z = false;
                        tmn.A0Y = null;
                        tmn.A0R = new C59152TjG(tmn);
                        tmn.A01 = fbUserSession;
                        tmn.A00 = multiuserMqttService;
                        HTL htlA0s4 = AbstractC36435HSq.A0s(115482);
                        tmn.A07 = htlA0s4;
                        tmn.A03 = (C49Y) C28231Dh.A01(multiuserMqttService, 65622);
                        tmn.A0W = str;
                        tmn.A02 = viewerContext;
                        tmn.A0G = tb0;
                        AbstractC272018e.A0F(htlA0s);
                        try {
                            C57188SiK c57188SiK = new C57188SiK();
                            c57188SiK.A02 = C271818c.A00(131446);
                            c57188SiK.A01 = C271818c.A00(148442);
                            c57188SiK.A03 = C271818c.A00(65750);
                            c57188SiK.A05 = str;
                            c57188SiK.A04 = c0c8;
                            c57188SiK.A06 = false;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            tmn.A0I = c57188SiK;
                            Map map = c58518TKo.A00;
                            synchronized (c57188SiK) {
                                try {
                                    str4 = c57188SiK.A05;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            map.put(str4, c57188SiK);
                            String str5 = viewerContext.mAuthToken;
                            AbstractC272018e.A0F(htlA0s3);
                            C59151TjF c59151TjF = new C59151TjF();
                            c59151TjF.A00 = AbstractC93744aC.A0F();
                            c59151TjF.A01 = C271918d.A00(16988);
                            c59151TjF.A02 = str;
                            c59151TjF.A03 = str5;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            C40269J7o c40269J7oA17 = htlA0s4.A17(multiuserMqttService, c59151TjF);
                            tmn.A0F = c40269J7oA17;
                            C13P c13p = new C13P();
                            c40269J7oA17.A00(tmn.A00, fbUserSession, tmn.A0E, tmn.A0R, c13p, C0RG.A0j);
                            tmn.A0S = c13p;
                            C255811u c255811u = c13p.A0C;
                            tmn.A0P = c255811u;
                            RealtimeSinceBootClock realtimeSinceBootClock = c13p.A04;
                            tmn.A0M = realtimeSinceBootClock;
                            C255211o c255211o = c13p.A0A;
                            tmn.A0N = c255211o;
                            tmn.A0Q = c13p.A0J;
                            tmn.A0O = c13p.A0B;
                            C0NH c0nh = (C0NH) c271818cA0G.get();
                            C57189SiL c57189SiL = new C57189SiL();
                            c57189SiL.A01 = sln;
                            c57189SiL.A02 = c58527TKy;
                            c57189SiL.A04 = c255811u;
                            c57189SiL.A05 = setA02;
                            c57189SiL.A03 = realtimeSinceBootClock;
                            c57189SiL.A00 = c0nh;
                            c57189SiL.A06 = c255211o;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tmn.A0L = c57189SiL;
                            Integer num = C0RG.A0u;
                            TMN.A00(tmn);
                            tmn.A0E.A0K(num, "UserMqttConnection");
                            TB1 tb1 = new TB1(tmn);
                            AbstractC272018e.A0F(htlA0s2);
                            C57161ShR c57161ShR = new C57161ShR();
                            ClientSubscriptionCollector clientSubscriptionCollector = (ClientSubscriptionCollector) C272118f.A01(49703);
                            c57161ShR.A02 = clientSubscriptionCollector;
                            c57161ShR.A03 = AnonymousClass001.A0t();
                            c57161ShR.A00 = (C48J) AbstractC272018e.A05(16444);
                            c57161ShR.A01 = tb1;
                            TB3 tb3 = new TB3(c57161ShR);
                            clientSubscriptionCollector.A02.add(tb3);
                            ((Handler) clientSubscriptionCollector.A00.get()).post(new RunnableC59667Tux(tb3, clientSubscriptionCollector));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            tmn.A0H = c57161ShR;
                            c57161ShR.A00.execute(new RunnableC59597Ttc(c57161ShR));
                            sln.A0D();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            concurrentHashMap.put(str, tmn);
                            return;
                        } catch (Throwable th2) {
                            AbstractC272018e.A0D();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        AbstractC272018e.A0D();
                        throw th3;
                    }
                }
                str3 = "mUserMqttConnectionProvider is null";
            } else {
                str3 = "Cannot init connection for user, unable to decode VC";
            }
            C18960nH.A0E("MultiuserMqttService", str3);
        }
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("[ MultiuserMqttService ]");
        for (TMN tmn : this.A03.values()) {
            printWriter.println("[ UserMqttConnection ]");
            printWriter.println(AbstractC10760Rg.A0Z("userId=", tmn.A0W));
            C14F c14f = tmn.A0E.A12;
            printWriter.println(AbstractC10760Rg.A0Z("connection state= ", (c14f == null ? C0C8.DISCONNECTED : c14f.A0d).name()));
            SLN sln = tmn.A0E;
            long j = ((C13J) sln).A04;
            printWriter.println(AbstractC10760Rg.A0Z("networkChangedTime=", j > 0 ? new Date(j).toString() : String.valueOf(j)));
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("subscribedTopics=");
            printWriter.println(AnonymousClass001.A0b(sln.A09(), sbA0k));
            if (!(!tmn.A0S.A06.A02)) {
                sln.A0H(printWriter);
                printWriter.println("[ MqttHealthStats ]");
                printWriter.println(tmn.A02());
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.A04;
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, -1436814870);
        int iA04 = C0DX.A04(77088787);
        super.onCreate();
        this.A00 = (Handler) C272118f.A01(32856);
        this.A01 = AbstractC36435HSq.A0s(418);
        C0DX.A0A(-832482712, iA04);
        AbstractC07770Ce.A02(1006236819, iA00);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iA01 = AbstractC07770Ce.A01(this, 208497090);
        C0DX.A0A(-1476710303, C0DX.A04(-2039523787));
        AbstractC07770Ce.A03(-99302660, iA01);
        return 1;
    }

    /* renamed from: com.facebook.multiusermqtt.MultiuserMqttService$1 */
    public final class BinderC01861 extends Binder implements IInterface {
        public BinderC01861() {
            this();
            C0DX.A09(-277713920, C0DX.A03(-475454648));
        }

        public static MultiuserMqttPublishListener A00(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.push.multiusermqtt.ipc.MultiuserMqttPublishListener");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof MultiuserMqttPublishListener)) {
                return (MultiuserMqttPublishListener) iInterfaceQueryLocalInterface;
            }
            MultiuserMqttPublishListener$Stub$Proxy multiuserMqttPublishListener$Stub$Proxy = new MultiuserMqttPublishListener$Stub$Proxy();
            int iA03 = C0DX.A03(229831391);
            multiuserMqttPublishListener$Stub$Proxy.A00 = iBinder;
            C0DX.A09(-1299855951, iA03);
            return multiuserMqttPublishListener$Stub$Proxy;
        }

        private void A01(String str) {
            int i;
            int iA03 = C0DX.A03(632551804);
            ConcurrentHashMap concurrentHashMap = MultiuserMqttService.this.A03;
            TMN tmn = (TMN) concurrentHashMap.get(str);
            if (tmn == null) {
                C18960nH.A0F("MultiuserMqttService", "disconnect - Cannot find connection for user");
                i = 983966115;
            } else {
                concurrentHashMap.remove(str);
                C14T c14t = C14T.A0M;
                TMN.A00(tmn);
                tmn.A0E.A0B(c14t);
                tmn.A0Z = true;
                ScheduledFuture scheduledFuture = tmn.A0Y;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    tmn.A0Y = null;
                }
                tmn.A0S.A00.post(new RunnableC59596Ttb(tmn));
                C58518TKo c58518TKo = tmn.A0J;
                c58518TKo.A00.remove(tmn.A0W);
                i = 1725796793;
            }
            C0DX.A09(i, iA03);
        }

        private boolean A02(MultiuserMqttPublishListener multiuserMqttPublishListener, String str, String str2, String str3, byte[] bArr, long j, long j2) throws RemoteException {
            C59157TjL c59157TjL;
            int i;
            int iA03 = C0DX.A03(1175703604);
            TMN tmn = (TMN) MultiuserMqttService.this.A03.get(str);
            boolean zA0P = false;
            if (tmn == null) {
                C18960nH.A0F("MultiuserMqttService", "publishAndWaitForAckWithRefCode - Cannot find connection for user");
                i = 1816982335;
            } else {
                try {
                    SLN sln = tmn.A0E;
                    if (multiuserMqttPublishListener != null) {
                        String str4 = tmn.A0W;
                        c59157TjL = new C59157TjL();
                        c59157TjL.A00 = multiuserMqttPublishListener;
                        c59157TjL.A01 = str4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        c59157TjL = null;
                    }
                    zA0P = sln.A0P(c59157TjL, str2, str3, bArr, j, j2);
                    i = -382185010;
                } catch (C14W | InterruptedException | ExecutionException | TimeoutException e) {
                    C18960nH.A0K("MultiuserMqttService", "send/publish/exception; topic=%s", e, str2);
                    RemoteException remoteException = new RemoteException(e.toString());
                    C0DX.A09(403959828, iA03);
                    throw remoteException;
                }
            }
            C0DX.A09(i, iA03);
            return zA0P;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            C0DX.A09(-738998523, C0DX.A03(-1796144151));
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x016d  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x01a3  */
        /* JADX WARN: Type inference failed for: r25v0, types: [android.os.Parcel] */
        /* JADX WARN: Type inference failed for: r5v14, types: [boolean] */
        /* JADX WARN: Type inference failed for: r5v20, types: [int] */
        /* JADX WARN: Type inference failed for: r5v21 */
        /* JADX WARN: Type inference failed for: r5v35 */
        /* JADX WARN: Type inference failed for: r5v36 */
        /* JADX WARN: Type inference failed for: r5v37 */
        @Override // android.os.Binder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws ExecutionException, InterruptedException, TimeoutException, RemoteException {
            int i3;
            int iA03;
            String strA00;
            int i4;
            int i5;
            int iA032;
            C59157TjL c59157TjL;
            int i6;
            int i7;
            int iA033;
            int i8;
            boolean zA02;
            int iA07;
            ?? A02;
            int iA034;
            int i9;
            IInterface iInterface;
            int iA035 = C0DX.A03(1266515741);
            if (i >= 1) {
                if (i <= 16777215) {
                    parcel.enforceInterface("com.facebook.push.multiusermqtt.ipc.IMultiuserMqttPushService");
                    switch (i) {
                        case 1:
                            String string = parcel.readString();
                            IBinder strongBinder = parcel.readStrongBinder();
                            if (strongBinder != null) {
                                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.facebook.push.multiusermqtt.ipc.IMultiuserMqttConnectionCallback");
                                if (iInterfaceQueryLocalInterface != null) {
                                    boolean z = iInterfaceQueryLocalInterface instanceof IMultiuserMqttConnectionCallback$Stub$Proxy;
                                    iInterface = iInterfaceQueryLocalInterface;
                                    if (!z) {
                                        IMultiuserMqttConnectionCallback$Stub$Proxy iMultiuserMqttConnectionCallback$Stub$Proxy = new IMultiuserMqttConnectionCallback$Stub$Proxy();
                                        int iA036 = C0DX.A03(-1820680736);
                                        iMultiuserMqttConnectionCallback$Stub$Proxy.A00 = strongBinder;
                                        C0DX.A09(-528521946, iA036);
                                        iInterface = iMultiuserMqttConnectionCallback$Stub$Proxy;
                                    }
                                }
                                C0DX.A09(i3, iA035);
                                return true;
                            }
                            iInterface = null;
                            iA034 = C0DX.A03(-2035176955);
                            Map map = MultiuserMqttService.this.A02;
                            map.put(string, iInterface);
                            map.size();
                            i9 = -182701586;
                            C0DX.A09(i9, iA034);
                            parcel2.writeNoException();
                            i3 = -286339070;
                            C0DX.A09(i3, iA035);
                            return true;
                        case 2:
                            String string2 = parcel.readString();
                            iA034 = C0DX.A03(1312854252);
                            Map map2 = MultiuserMqttService.this.A02;
                            map2.remove(string2);
                            map2.size();
                            i9 = 1093571721;
                            C0DX.A09(i9, iA034);
                            parcel2.writeNoException();
                            i3 = -286339070;
                            C0DX.A09(i3, iA035);
                            return true;
                        case 3:
                            String string3 = parcel.readString();
                            String string4 = parcel.readString();
                            iA034 = C0DX.A03(-666041479);
                            FbUserSession fbUserSessionA02 = C18O.A0C().A02();
                            MultiuserMqttService multiuserMqttService = MultiuserMqttService.this;
                            Integer num = C0RG.A0u;
                            MultiuserMqttService.A00(fbUserSessionA02, multiuserMqttService, string3, string4);
                            TMN tmn = (TMN) multiuserMqttService.A03.get(string3);
                            if (tmn == null) {
                                C18960nH.A0F("MultiuserMqttService", "connectWithReason - Cannot find connection for user");
                            } else {
                                TMN.A00(tmn);
                                tmn.A0E.A0K(num, "UserMqttConnection");
                            }
                            i9 = 1485234885;
                            C0DX.A09(i9, iA034);
                            parcel2.writeNoException();
                            i3 = -286339070;
                            C0DX.A09(i3, iA035);
                            return true;
                        case 4:
                            String string5 = parcel.readString();
                            parcel.readString();
                            A01(string5);
                            parcel2.writeNoException();
                            i3 = -286339070;
                            C0DX.A09(i3, iA035);
                            return true;
                        case 5:
                            String string6 = parcel.readString();
                            String string7 = parcel.readString();
                            iA034 = C0DX.A03(-1776975757);
                            MultiuserMqttService multiuserMqttService2 = MultiuserMqttService.this;
                            ConcurrentHashMap concurrentHashMap = multiuserMqttService2.A03;
                            if (concurrentHashMap.get(string6) != null) {
                                C18960nH.A0F("MultiuserMqttService", "reconnect - Cannot find connection for user");
                                try {
                                    A01(string6);
                                } catch (RemoteException e) {
                                    C18960nH.A0K("MultiuserMqttService", "reconnect exception", e, e);
                                }
                            }
                            FbUserSession fbUserSessionA022 = C18O.A0C().A02();
                            Integer num2 = C0RG.A07;
                            MultiuserMqttService.A00(fbUserSessionA022, multiuserMqttService2, string6, string7);
                            TMN tmn2 = (TMN) concurrentHashMap.get(string6);
                            if (tmn2 == null) {
                                C18960nH.A0F("MultiuserMqttService", "connectWithReason - Cannot find connection for user");
                            } else {
                                TMN.A00(tmn2);
                                tmn2.A0E.A0K(num2, "UserMqttConnection");
                            }
                            i9 = 949318945;
                            C0DX.A09(i9, iA034);
                            parcel2.writeNoException();
                            i3 = -286339070;
                            C0DX.A09(i3, iA035);
                            return true;
                        case 6:
                            String string8 = parcel.readString();
                            iA032 = C0DX.A03(-241350913);
                            TMN tmn3 = (TMN) MultiuserMqttService.this.A03.get(string8);
                            if (tmn3 == null) {
                                C18960nH.A0F("MultiuserMqttService", "isConnectedOrConnecting - Cannot find connection for user");
                                i7 = 2021100064;
                                C0DX.A09(i7, iA032);
                                A02 = 0;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -286339070;
                                C0DX.A09(i3, iA035);
                                return true;
                            }
                            C14F c14f = tmn3.A0E.A12;
                            if (c14f != null) {
                                int i10 = c14f.A07() ? 1 : 0;
                                i6 = 310575485;
                                iA07 = i10;
                                C0DX.A09(i6, iA032);
                                A02 = iA07;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -286339070;
                            }
                            C0DX.A09(i3, iA035);
                            return true;
                        case 7:
                            String string9 = parcel.readString();
                            iA032 = C0DX.A03(1610514921);
                            TMN tmn4 = (TMN) MultiuserMqttService.this.A03.get(string9);
                            if (tmn4 == null) {
                                C18960nH.A0F("MultiuserMqttService", "isConnected - Cannot find connection for user");
                                i7 = -42570684;
                                C0DX.A09(i7, iA032);
                                A02 = 0;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -286339070;
                                C0DX.A09(i3, iA035);
                                return true;
                            }
                            C14F c14f2 = tmn4.A0E.A12;
                            if (c14f2 != null) {
                                int i11 = c14f2.A06() ? 1 : 0;
                                i6 = 2123329037;
                                iA07 = i11;
                                C0DX.A09(i6, iA032);
                                A02 = iA07;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -286339070;
                            }
                            C0DX.A09(i3, iA035);
                            return true;
                        case 8:
                            String string10 = parcel.readString();
                            String string11 = parcel.readString();
                            long j = parcel.readLong();
                            iA032 = C0DX.A03(-46558796);
                            FbUserSession fbUserSessionA023 = C18O.A0C().A02();
                            MultiuserMqttService multiuserMqttService3 = MultiuserMqttService.this;
                            MultiuserMqttService.A00(fbUserSessionA023, multiuserMqttService3, string10, string11);
                            TMN tmn5 = (TMN) multiuserMqttService3.A03.get(string10);
                            if (tmn5 == null) {
                                C18960nH.A0F("MultiuserMqttService", "connectAndWaitForAcknowledgement - Cannot find connection for user");
                                i7 = 1172675622;
                                C0DX.A09(i7, iA032);
                                A02 = 0;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -286339070;
                                C0DX.A09(i3, iA035);
                                return true;
                            }
                            ?? A0O = tmn5.A0E.A0O(j);
                            i6 = 1859439812;
                            iA07 = A0O;
                            C0DX.A09(i6, iA032);
                            A02 = iA07;
                            parcel2.writeNoException();
                            parcel2.writeInt(A02);
                            i3 = -286339070;
                            C0DX.A09(i3, iA035);
                            return true;
                        case 9:
                            String string12 = parcel.readString();
                            ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(SubscribeTopic.CREATOR);
                            iA033 = C0DX.A03(-1700969836);
                            RunnableC59695Tvh runnableC59695Tvh = new RunnableC59695Tvh(this, string12, arrayListCreateTypedArrayList);
                            Handler handler = MultiuserMqttService.this.A00;
                            Preconditions.checkNotNull(handler);
                            boolean zPost = handler.post(runnableC59695Tvh);
                            i8 = -855610892;
                            zA02 = zPost;
                            C0DX.A09(i8, iA033);
                            A02 = zA02;
                            parcel2.writeNoException();
                            parcel2.writeInt(A02);
                            i3 = -286339070;
                            C0DX.A09(i3, iA035);
                            return true;
                        case 10:
                            String string13 = parcel.readString();
                            ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(SubscribeTopic.CREATOR);
                            iA033 = C0DX.A03(1165867417);
                            RunnableC59696Tvi runnableC59696Tvi = new RunnableC59696Tvi(this, string13, arrayListCreateTypedArrayList2);
                            Handler handler2 = MultiuserMqttService.this.A00;
                            Preconditions.checkNotNull(handler2);
                            boolean zPost2 = handler2.post(runnableC59696Tvi);
                            i8 = -306756720;
                            zA02 = zPost2;
                            C0DX.A09(i8, iA033);
                            A02 = zA02;
                            parcel2.writeNoException();
                            parcel2.writeInt(A02);
                            i3 = -286339070;
                            C0DX.A09(i3, iA035);
                            return true;
                        case 11:
                            String string14 = parcel.readString();
                            String string15 = parcel.readString();
                            byte[] bArrCreateByteArray = parcel.createByteArray();
                            int i12 = parcel.readInt();
                            MultiuserMqttPublishListener multiuserMqttPublishListenerA00 = A00(parcel.readStrongBinder());
                            iA032 = C0DX.A03(683920730);
                            TMN tmn6 = (TMN) MultiuserMqttService.this.A03.get(string14);
                            if (tmn6 == null) {
                                C18960nH.A0F("MultiuserMqttService", "publish - Cannot find connection for user");
                                i7 = -1422268279;
                                C0DX.A09(i7, iA032);
                                A02 = 0;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -286339070;
                                C0DX.A09(i3, iA035);
                                return true;
                            }
                            try {
                                Integer numA01 = C0C1.A01(i12);
                                SLN sln = tmn6.A0E;
                                if (multiuserMqttPublishListenerA00 != null) {
                                    String str = tmn6.A0W;
                                    c59157TjL = new C59157TjL();
                                    c59157TjL.A00 = multiuserMqttPublishListenerA00;
                                    c59157TjL.A01 = str;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    c59157TjL = null;
                                }
                                i6 = -1306222364;
                                iA07 = sln.A07(c59157TjL, numA01, string15, bArrCreateByteArray);
                                C0DX.A09(i6, iA032);
                                A02 = iA07;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -286339070;
                                C0DX.A09(i3, iA035);
                                return true;
                            } catch (C14W e2) {
                                RemoteException remoteException = new RemoteException(e2.toString());
                                C0DX.A09(-2136727074, iA032);
                                throw remoteException;
                            }
                        case 12:
                            String string16 = parcel.readString();
                            String string17 = parcel.readString();
                            byte[] bArrCreateByteArray2 = parcel.createByteArray();
                            long j2 = parcel.readLong();
                            MultiuserMqttPublishListener multiuserMqttPublishListenerA002 = A00(parcel.readStrongBinder());
                            long j3 = parcel.readLong();
                            iA033 = C0DX.A03(-1828822982);
                            try {
                                i8 = 430935511;
                                zA02 = A02(multiuserMqttPublishListenerA002, string16, string17, null, bArrCreateByteArray2, j2, j3);
                                C0DX.A09(i8, iA033);
                                A02 = zA02;
                                parcel2.writeNoException();
                                parcel2.writeInt(A02);
                                i3 = -286339070;
                                C0DX.A09(i3, iA035);
                                return true;
                            } catch (Exception e3) {
                                RemoteException remoteException2 = new RemoteException(e3.toString());
                                C0DX.A09(-1727876556, iA033);
                                throw remoteException2;
                            }
                        case 13:
                            A02 = A02(A00(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createByteArray(), parcel.readLong(), parcel.readLong());
                            parcel2.writeNoException();
                            parcel2.writeInt(A02);
                            i3 = -286339070;
                            C0DX.A09(i3, iA035);
                            return true;
                        case 14:
                            String string18 = parcel.readString();
                            iA03 = C0DX.A03(14937624);
                            TMN tmn7 = (TMN) MultiuserMqttService.this.A03.get(string18);
                            if (tmn7 == null) {
                                C18960nH.A0F("MultiuserMqttService", "getConnectionState - Cannot find connection for user");
                                i5 = 678462169;
                                C0DX.A09(i5, iA03);
                                strA00 = "";
                                parcel2.writeNoException();
                                parcel2.writeString(strA00);
                                i3 = -286339070;
                                C0DX.A09(i3, iA035);
                                return true;
                            }
                            C14F c14f3 = tmn7.A0E.A12;
                            strA00 = (c14f3 == null ? C0C8.DISCONNECTED : c14f3.A0d).name();
                            i4 = 2138397443;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            parcel2.writeString(strA00);
                            i3 = -286339070;
                            C0DX.A09(i3, iA035);
                            return true;
                        case 15:
                            String string19 = parcel.readString();
                            iA03 = C0DX.A03(996706971);
                            TMN tmn8 = (TMN) MultiuserMqttService.this.A03.get(string19);
                            if (tmn8 == null) {
                                C18960nH.A0F("MultiuserMqttService", "getMqttHealthStats - Cannot find connection for user");
                                i5 = -1042319771;
                                C0DX.A09(i5, iA03);
                                strA00 = "";
                                parcel2.writeNoException();
                                parcel2.writeString(strA00);
                                i3 = -286339070;
                                C0DX.A09(i3, iA035);
                                return true;
                            }
                            try {
                                strA00 = tmn8.A02();
                                i4 = -1454055012;
                                C0DX.A09(i4, iA03);
                            } catch (Throwable th) {
                                strA00 = th.toString();
                                C0DX.A09(1821156804, iA03);
                            }
                            parcel2.writeNoException();
                            parcel2.writeString(strA00);
                            i3 = -286339070;
                            C0DX.A09(i3, iA035);
                            return true;
                        case 16:
                            String string20 = parcel.readString();
                            iA03 = C0DX.A03(1129585848);
                            TMN tmn9 = (TMN) MultiuserMqttService.this.A03.get(string20);
                            if (tmn9 != null) {
                                strA00 = AbstractC57659Ssg.A00(tmn9.A0F.A0L.A01());
                                i4 = -622233732;
                                C0DX.A09(i4, iA03);
                                parcel2.writeNoException();
                                parcel2.writeString(strA00);
                                i3 = -286339070;
                                C0DX.A09(i3, iA035);
                                return true;
                            }
                            C18960nH.A0F("MultiuserMqttService", "getBackgroundRestrictionDetectionResult - Cannot find connection for user");
                            i5 = -1985682445;
                            C0DX.A09(i5, iA03);
                            strA00 = "";
                            parcel2.writeNoException();
                            parcel2.writeString(strA00);
                            i3 = -286339070;
                            C0DX.A09(i3, iA035);
                            return true;
                    }
                }
                if (i == 1598968902) {
                    parcel2.writeString("com.facebook.push.multiusermqtt.ipc.IMultiuserMqttPushService");
                    i3 = -1818046280;
                    C0DX.A09(i3, iA035);
                    return true;
                }
            }
            boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            C0DX.A09(1818464928, iA035);
            return zOnTransact;
        }

        public BinderC01861() {
            int iA03 = C0DX.A03(-930226025);
            attachInterface(this, "com.facebook.push.multiusermqtt.ipc.IMultiuserMqttPushService");
            C0DX.A09(-2128246633, iA03);
        }
    }
}
