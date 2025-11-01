package p000X;

import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.facebook.wearable.airshield.security.PrivateKey;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.wearable.applinks.AppLinkDeviceIdentityRequest;
import com.facebook.wearable.applinks.AppLinkLinkInfoRequest;
import com.facebook.wearable.applinks.AppLinkRegisterRequest;
import com.facebook.wearable.applinks.IAppLinkServiceV2$Stub$Proxy;
import com.oculus.applinks.LinkAppDeviceIdentityRequest;
import com.oculus.applinks.LinkAppLinkInfoRequest;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.OoY */
/* loaded from: classes10.dex */
public final class C51251OoY {
    public int A00;
    public BluetoothManager A01;
    public Context A02;
    public IAppLinkServiceV2$Stub$Proxy A03;
    public C53275QAb A04;
    public JZ8 A05;
    public InterfaceC55838Rql A06;
    public ArrayDeque A07;
    public ConcurrentHashMap A08;
    public ConcurrentHashMap A09;
    public ConcurrentHashMap A0A;
    public Executor A0B;
    public Function0 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public Function1 A0G;
    public Function1 A0H;
    public Function1 A0I;
    public Function1 A0J;
    public Function2 A0K;
    public C4D0 A0L;
    public boolean A0M;

    public static final C52859Puf A00(C51251OoY c51251OoY, UUID uuid, byte[] bArr) {
        PrivateKey privateKey;
        InterfaceC55838Rql interfaceC55838Rql = c51251OoY.A06;
        if (interfaceC55838Rql == null || (privateKey = interfaceC55838Rql.getAppPrivateKey()) == null) {
            AbstractC51209Omj.A00("lam:LinkedAppManager", "getAppPrivateKey: Generating new one");
            privateKey = new PrivateKey();
            privateKey.generate();
            if (interfaceC55838Rql != null) {
                interfaceC55838Rql.saveAppPrivateKey(privateKey);
            }
        }
        PublicKey publicKey = new PublicKey(null);
        publicKey.setRaw(bArr);
        C52859Puf c52859Puf = new C52859Puf();
        c52859Puf.A00 = privateKey;
        c52859Puf.A01 = publicKey;
        c52859Puf.A02 = uuid;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52859Puf;
    }

    public static final void A01(AppLinkRegisterRequest appLinkRegisterRequest, C51251OoY c51251OoY) {
        if (c51251OoY.A0M) {
            AbstractC42681u7.A02(null, null, new C36564HYr(appLinkRegisterRequest, c51251OoY, (InterfaceC09350Kg) null, 46), c51251OoY.A0L, 3);
        } else {
            IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("Please update to MWA v127+ to use applinks");
            C18960nH.A0H("lam:LinkedAppManager", "registerLinkableAppService: unsupported", illegalStateExceptionA0P);
            throw illegalStateExceptionA0P;
        }
    }

    public static final void A02(C52859Puf c52859Puf, C51251OoY c51251OoY, EnumC39879IwO enumC39879IwO, UUID uuid, Function1 function1, Function1 function12) {
        if (!c51251OoY.A0M) {
            C18960nH.A0H("lam:LinkedAppManager", "getDeviceLinkInfo: Security not enabled.", null);
            function12.invoke(Pg1.A07);
            return;
        }
        AbstractC51209Omj.A00("lam:LinkedAppManager", AbstractC10760Rg.A0Z("getDeviceLinkInfo: transportType=", enumC39879IwO.name()));
        EnumC52270Pjc enumC52270Pjc = enumC39879IwO == EnumC39879IwO.A04 ? EnumC52270Pjc.IPV4 : EnumC52270Pjc.BTC;
        C51254Ooc c51254OocNewBuilder = LinkAppLinkInfoRequest.newBuilder();
        ((LinkAppLinkInfoRequest) c51254OocNewBuilder.A00).serviceUUID_ = AbstractC51238Oo2.A02(c51254OocNewBuilder, QTK.A01(uuid), 16);
        ((LinkAppLinkInfoRequest) AbstractC51198OmT.A00(c51254OocNewBuilder)).linkType_ = enumC52270Pjc.getNumber();
        ((LinkAppLinkInfoRequest) AbstractC51198OmT.A00(c51254OocNewBuilder)).requestType_ = EnumC51253Ooa.ACQUIRE.getNumber();
        AbstractC42681u7.A02(null, null, new C22715AqH(c51251OoY, new AppLinkLinkInfoRequest((LinkAppLinkInfoRequest) c51254OocNewBuilder.A01()), function12, uuid, function1, c52859Puf, (InterfaceC09350Kg) null, 15), c51251OoY.A0L, 3);
    }

    public static final void A03(C51251OoY c51251OoY) {
        AbstractC51209Omj.A00("lam:LinkedAppManager", "releaseLamResources");
        c51251OoY.A09.clear();
        ArrayDeque arrayDeque = c51251OoY.A07;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            try {
                ((Function0) it.next()).invoke();
            } catch (Throwable th) {
                C0AX.A00(th);
            }
        }
        arrayDeque.clear();
        c51251OoY.A0E = null;
        c51251OoY.A0D = null;
        c51251OoY.A0G = null;
        c51251OoY.A0I = null;
        c51251OoY.A0J = null;
        c51251OoY.A0H = null;
        c51251OoY.A0F = null;
    }

    public static final void A04(final C51251OoY c51251OoY, final EnumC39879IwO enumC39879IwO, UUID uuid, final Function1 function1, final Function2 function2) {
        C52859Puf c52859Puf = (C52859Puf) c51251OoY.A09.get(uuid);
        if (c52859Puf != null) {
            A02(c52859Puf, c51251OoY, enumC39879IwO, uuid, new C55044RYh(c52859Puf, function2, 8), new C55044RYh(function1, c51251OoY, 9));
        } else {
            A05(c51251OoY, uuid, new C55046RYj(function1, 20), new Function2() { // from class: X.RYw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C51251OoY c51251OoY2 = this.A00;
                    EnumC39879IwO enumC39879IwO2 = enumC39879IwO;
                    Function2 function22 = function2;
                    Function1 function12 = function1;
                    UUID uuid2 = (UUID) obj;
                    byte[] bArr = (byte[]) obj2;
                    C18O.A1N(uuid2, 4, bArr);
                    C52859Puf c52859PufA00 = C51251OoY.A00(c51251OoY2, uuid2, bArr);
                    c51251OoY2.A09.put(uuid2, c52859PufA00);
                    C51251OoY.A02(c52859PufA00, c51251OoY2, enumC39879IwO2, uuid2, new C55044RYh(c52859PufA00, function22, 6), new C55044RYh(function12, c51251OoY2, 7));
                    return C0Es.A00;
                }
            });
        }
    }

    public static final void A05(C51251OoY c51251OoY, UUID uuid, Function1 function1, Function2 function2) {
        if (!c51251OoY.A0M) {
            C18960nH.A0H("lam:LinkedAppManager", "getDeviceIdentity: Security not enabled.", null);
            function1.invoke(Pg1.A08);
            return;
        }
        AbstractC51209Omj.A00("lam:LinkedAppManager", "getDeviceIdentity: Security enabled.");
        PW1 pw1NewBuilder = LinkAppDeviceIdentityRequest.newBuilder();
        ((LinkAppDeviceIdentityRequest) pw1NewBuilder.A00).serviceUUID_ = AbstractC51238Oo2.A02(pw1NewBuilder, QTK.A01(uuid), 16);
        AppLinkDeviceIdentityRequest appLinkDeviceIdentityRequest = new AppLinkDeviceIdentityRequest((LinkAppDeviceIdentityRequest) pw1NewBuilder.A01());
        AbstractC42681u7.A02(null, null, new C29049DmB(appLinkDeviceIdentityRequest, c51251OoY, function1, function2, null, 48), c51251OoY.A0L, 3);
    }

    @NeverInline
    public static final void A06(C51251OoY c51251OoY, Function0 function0) {
        Object c0ak;
        try {
            c0ak = function0.invoke();
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        Throwable thA00 = C0AW.A00(c0ak);
        if (thA00 != null) {
            C18960nH.A0H("lam:LinkedAppManager", "runSafely: error", thA00);
            Function1 function1 = c51251OoY.A0D;
            if (function1 != null) {
                function1.invoke(thA00);
            }
        }
    }
}
