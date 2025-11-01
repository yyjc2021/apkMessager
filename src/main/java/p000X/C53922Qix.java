package p000X;

import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.facebook.wearable.airshield.security.PrivateKey;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.wearable.applinks.AppLinkLinkInfoRequest;
import com.facebook.wearable.applinks.AppLinkRegisterRequest;
import com.meta.common.monad.railway.Result;
import com.oculus.applinks.LinkAppLinkInfoRequest;
import com.oculus.applinks.LinkAppRegisterRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qix */
/* loaded from: classes10.dex */
public final class C53922Qix {
    public final Context A00;
    public final JZ8 A01;
    public final InterfaceC55838Rql A02;
    public final Executor A03;
    public final /* synthetic */ C51251OoY A04;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53922Qix(Context context, JZ8 jz8, InterfaceC55838Rql interfaceC55838Rql, Executor executor) {
        boolean z;
        AbstractC22360AkL.A1N(context, interfaceC55838Rql);
        Object systemService = context.getSystemService(AbstractC165597oP.A00(76));
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        BluetoothManager bluetoothManager = (BluetoothManager) systemService;
        C53275QAb c53275QAb = new C53275QAb();
        C43081up c43081upA02 = AbstractC42831uN.A02(AbstractC42501to.A00);
        boolean zA1Z = AbstractC22357AkI.A1Z(bluetoothManager);
        C51251OoY c51251OoY = new C51251OoY();
        c51251OoY.A02 = context;
        c51251OoY.A01 = bluetoothManager;
        c51251OoY.A0B = executor;
        c51251OoY.A00 = 2;
        c51251OoY.A06 = interfaceC55838Rql;
        c51251OoY.A05 = jz8;
        c51251OoY.A04 = c53275QAb;
        c51251OoY.A0L = c43081upA02;
        c51251OoY.A07 = AbstractC50863Ofy.A11();
        c51251OoY.A08 = new ConcurrentHashMap(2);
        c51251OoY.A0A = new ConcurrentHashMap(2);
        c51251OoY.A09 = new ConcurrentHashMap(2);
        if (!A01(A00(context, AnonymousClass000.A00(44)))) {
            z = A01(A00(context, AnonymousClass000.A00(19)));
        }
        c51251OoY.A0M = z;
        Plm.A00 = jz8.A01 == zA1Z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c51251OoY;
        this.A00 = context;
        this.A03 = executor;
        this.A02 = interfaceC55838Rql;
        this.A01 = jz8;
    }

    public static final List A00(Context context, String str) {
        List listA0N;
        try {
            PackageInfo packageInfo = Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L)) : context.getPackageManager().getPackageInfo(str, 128);
            AbstractC51209Omj.A00("lam:CompanionAppUtil", AbstractC10760Rg.A0Z("versionName=", packageInfo.versionName));
            String str2 = packageInfo.versionName;
            if (str2 != null && (listA0N = AbstractC18130li.A0N(str2, new String[]{"."}, 0)) != null) {
                ArrayList arrayListA1R = AnonymousClass177.A1R(listA0N);
                Iterator it = listA0N.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    AnonymousClass001.A1J(arrayListA1R, strA0h.length() == 0 ? 0 : Integer.parseInt(strA0h));
                }
                return arrayListA1R;
            }
        } catch (PackageManager.NameNotFoundException | NumberFormatException unused) {
        }
        return null;
    }

    public static final boolean A01(List list) {
        return (list == null || list.isEmpty() || (AbstractC93754aD.A06(list, 0) <= 126 && (AbstractC93754aD.A06(list, 0) != 126 || list.size() < 5 || AbstractC93754aD.A06(list, 4) < 20))) ? false : true;
    }

    public void A02() {
        PrivateKey privateKey;
        StringBuilder sbA0k;
        C51251OoY c51251OoY = this.A04;
        InterfaceC55838Rql interfaceC55838Rql = c51251OoY.A06;
        if (interfaceC55838Rql == null || (privateKey = interfaceC55838Rql.getAppPrivateKey()) == null) {
            AbstractC51209Omj.A00("lam:LinkedAppManager", "getAppPrivateKey: Generating new one");
            privateKey = new PrivateKey();
            privateKey.generate();
            if (interfaceC55838Rql != null) {
                interfaceC55838Rql.saveAppPrivateKey(privateKey);
            }
        }
        PublicKey publicKeyRecoverPublicKey = privateKey.recoverPublicKey();
        PW4 pw4NewBuilder = LinkAppRegisterRequest.newBuilder();
        byte[] bArrSerialize = publicKeyRecoverPublicKey.serialize();
        ((LinkAppRegisterRequest) pw4NewBuilder.A00).appPublicKey_ = AbstractC51238Oo2.A02(pw4NewBuilder, bArrSerialize, bArrSerialize.length);
        AppLinkRegisterRequest appLinkRegisterRequest = new AppLinkRegisterRequest((LinkAppRegisterRequest) pw4NewBuilder.A01());
        AbstractC51209Omj.A00("lam:LinkedAppManager", "start:");
        NRA nra = new NRA(appLinkRegisterRequest, c51251OoY, 2);
        JZ8 jz8 = c51251OoY.A05;
        if (jz8 != null && jz8.A02) {
            Intent intent = new Intent("com.facebook.wearable.applinks.AppLinkService.BIND");
            AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0Z(intent, "Attempting to bind family service using intent: ", AnonymousClass001.A0k()));
            try {
                Context context = c51251OoY.A02;
                C24750yX.A0G(context, 3);
                Object objA01 = M0s.A01.A01(M0s.A00);
                C24750yX.A0C(objA01);
                AbstractC51209Omj.A00("lam:LinkedAppManager", AbstractC10760Rg.A1D("Attempt to bind family service returned: ", ((C09a) objA01).A0B().A0C(context, intent, nra, 1)));
                return;
            } catch (SecurityException e) {
                C18960nH.A0H("lam:LinkedAppManager", AbstractC10760Rg.A1C("SecurityException when binding to family service: ", e), e);
                return;
            }
        }
        Intent intent2 = new Intent("com.facebook.wearable.applinks.InsecureAppLinkService.BIND").setPackage(AnonymousClass000.A00(44));
        C24750yX.A0C(intent2);
        AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0Z(intent2, "Attempting to bind prod service: ", AnonymousClass001.A0k()));
        Context context2 = c51251OoY.A02;
        if (context2.bindService(intent2, nra, 1)) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Attempt to bind prod service ");
            sbA0k.append(intent2);
            sbA0k.append(" successful");
        } else {
            Intent intent3 = new Intent("com.facebook.wearable.applinks.InsecureAppLinkService.BIND").setPackage(AnonymousClass000.A00(19));
            AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0Z(intent3, "Attempt to bind prod service failed, failing over to debug: ", AnonymousClass001.A0k()));
            boolean zBindService = context2.bindService(intent3, nra, 1);
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Attempt to bind debug service ");
            sbA0k.append(intent3);
            sbA0k.append(" returned: ");
            sbA0k.append(zBindService);
        }
        AbstractC51209Omj.A00("lam:LinkedAppManager", sbA0k.toString());
    }

    public void A03() {
        C51251OoY c51251OoY = this.A04;
        AbstractC51209Omj.A00("lam:LinkedAppManager", "stop:");
        AbstractC51209Omj.A00("lam:LinkedAppManager", "releaseMwaResources");
        if (c51251OoY.A0M) {
            C51254Ooc c51254OocNewBuilder = LinkAppLinkInfoRequest.newBuilder();
            EnumC51253Ooa enumC51253Ooa = EnumC51253Ooa.RELEASE;
            ((LinkAppLinkInfoRequest) AbstractC51198OmT.A00(c51254OocNewBuilder)).requestType_ = enumC51253Ooa.getNumber();
            AppLinkLinkInfoRequest appLinkLinkInfoRequest = new AppLinkLinkInfoRequest((LinkAppLinkInfoRequest) c51254OocNewBuilder.A01());
            AbstractC42681u7.A02(null, null, new C36564HYr(appLinkLinkInfoRequest, c51251OoY, (InterfaceC09350Kg) null, 47), c51251OoY.A0L, 3);
        }
        C51251OoY.A03(c51251OoY);
    }

    public void A04(EnumC39879IwO enumC39879IwO, UUID uuid, Function1 function1) {
        EnumC39776Iuj enumC39776Iuj;
        C51134Oki c51134Oki;
        int i;
        Object next;
        Object next2;
        Object c0ak;
        C24750yX.A0G(uuid, 0);
        C51251OoY c51251OoY = this.A04;
        C52722PsF c52722PsF = (C52722PsF) c51251OoY.A0A.get(uuid);
        if (c52722PsF == null) {
            AbstractC50864Ofz.A1Q(AnonymousClass001.A0Z(uuid, "switchLink: linkedDeviceManager is null for serviceUUID=", AnonymousClass001.A0k()));
            function1.invoke(enumC39879IwO.ordinal() != 1 ? EnumC52208Pfx.A08 : EnumC52208Pfx.A07);
            return;
        }
        if (enumC39879IwO.ordinal() != 1) {
            enumC39776Iuj = EnumC39776Iuj.A04;
            c51134Oki = new C51134Oki(26);
            i = 4;
        } else {
            enumC39776Iuj = EnumC39776Iuj.A03;
            c51134Oki = new C51134Oki(25);
            i = 3;
        }
        C59818TyA c59818TyA = new C59818TyA(i, uuid, function1, c51251OoY, enumC39879IwO);
        AbstractC51209Omj.A00("lam:LinkedDeviceManager", AnonymousClass001.A0Z(enumC39776Iuj, "switchLink transportType=", AnonymousClass001.A0k()));
        C53914QiW c53914QiW = c52722PsF.A03;
        if (c53914QiW == null) {
            c59818TyA.invoke();
            return;
        }
        C55045RYi c55045RYi = new C55045RYi(9, c53914QiW, c51134Oki, c52722PsF);
        C55043RYg c55043RYg = new C55043RYg(c59818TyA, 18);
        C54049Qn5 c54049Qn5 = c53914QiW.A01;
        if (c54049Qn5 == null) {
            throw AnonymousClass001.A0P("LinkManager is null");
        }
        Iterator itA1D = AbstractC50864Ofz.A1D(c54049Qn5.A08);
        while (true) {
            if (!itA1D.hasNext()) {
                next = null;
                break;
            } else {
                next = itA1D.next();
                if (((AbstractC52734PsS) next).A00() == enumC39776Iuj) {
                    break;
                }
            }
        }
        AbstractC52734PsS abstractC52734PsS = (AbstractC52734PsS) next;
        ConcurrentHashMap concurrentHashMap = c54049Qn5.A07;
        Iterator itA1D2 = AbstractC50864Ofz.A1D(concurrentHashMap);
        while (true) {
            if (!itA1D2.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = itA1D2.next();
                if (((AbstractC52734PsS) next2).A00() == enumC39776Iuj) {
                    break;
                }
            }
        }
        if (abstractC52734PsS == null || next2 == null) {
            abstractC52734PsS = null;
        } else {
            try {
                c0ak = Integer.valueOf((abstractC52734PsS instanceof P70 ? ((P70) abstractC52734PsS).A01 : ((P71) abstractC52734PsS).A03).available());
            } catch (Throwable th) {
                c0ak = new C0AK(th);
            }
            if (c0ak instanceof C0AK) {
                c0ak = -1;
            }
            if (AnonymousClass001.A01(c0ak) == -1) {
                c54049Qn5.A08.remove(C54049Qn5.A01(abstractC52734PsS));
                concurrentHashMap.remove(C54049Qn5.A00(abstractC52734PsS));
                abstractC52734PsS = null;
            }
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("switchLink: Switching to linkType=");
        AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0b(abstractC52734PsS != null ? abstractC52734PsS.A00() : null, sbA0k));
        if (abstractC52734PsS == null) {
            c55043RYg.invoke();
            return;
        }
        Result resultA00 = C53914QiW.A00(abstractC52734PsS, null, c54049Qn5, c53914QiW, EnumC52261PjT.READY);
        resultA00.A06(new C55046RYj(c55045RYi, 24));
        resultA00.A05(new C55046RYj(c55043RYg, 25));
    }
}
