package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.call.gen.CallModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.8Rg */
/* loaded from: classes5.dex */
public final class C177158Rg {
    public C174358Cc A00;
    public final C177148Rf A01;
    public final C177138Re A02;

    public C177158Rg(C177138Re c177138Re) {
        this.A02 = c177138Re;
        this.A01 = c177138Re.A00;
    }

    public static C174358Cc A00(C177158Rg c177158Rg) {
        C174358Cc c174358Cc = c177158Rg.A00;
        if (c174358Cc != null) {
            return c174358Cc;
        }
        C174358Cc c174358CcA00 = c177158Rg.A01.A00();
        c177158Rg.A00 = c174358CcA00;
        return c174358CcA00;
    }

    public int A01() {
        C174358Cc c174358CcA00 = this.A00;
        if (c174358CcA00 == null) {
            c174358CcA00 = this.A01.A00();
            this.A00 = c174358CcA00;
        }
        return c174358CcA00.A01;
    }

    public int A02() {
        C174358Cc c174358CcA00 = this.A00;
        if (c174358CcA00 == null) {
            c174358CcA00 = this.A01.A00();
            this.A00 = c174358CcA00;
        }
        return c174358CcA00.A02;
    }

    public Integer A03() {
        int i = A00(this).A00;
        if (i > 0) {
            return Integer.valueOf(i);
        }
        return null;
    }

    public void A04(int i) {
        A00(this).A01 = i;
    }

    public void A05(int i) {
        A00(this).A02 = i;
    }

    public void A06(Integer num) {
        C174358Cc c174358CcA00 = A00(this);
        if (num != null) {
            c174358CcA00.A00 = num.intValue();
        }
    }

    public boolean A07() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316057316829709L);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A08() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A0A;
        if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(c1do, 36313587710565791L)) {
            AbstractC272018e.A05(66454);
            if (!C123995sc.A00() || !((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do, 36313587710500254L)) {
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0G(contextA00, 0);
                PackageManager packageManager = contextA00.getPackageManager();
                if (packageManager != null) {
                    String[] strArr = {"com.facebook.stella", "com.facebook.stella_debug"};
                    int i = 0;
                    do {
                        try {
                            if (packageManager.getPackageInfo(strArr[i], 0) != null) {
                                break;
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        i++;
                    } while (i < 2);
                    if (!AbstractC95784e6.A00(FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02)) {
                        break;
                    }
                    return false;
                }
                if (!AbstractC95784e6.A00(FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02)) {
                }
            }
        }
        return true;
    }

    public boolean A09() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316057316698636L);
    }

    public boolean A0A(FbUserSession fbUserSession, boolean z) {
        long jA00 = C8R2.A00((CallModel) ((C40561pr) C1C7.A04(fbUserSession, 68177)).A01().A05(CallModel.CONVERTER));
        AbstractC272018e.A05(66454);
        C1BN.A0A();
        if (jA00 > C18N.A0A(C1DO.A0A, C1CO.A08(), 36592979628590215L)) {
            return false;
        }
        ImmutableList immutableListAdI = ((C4FH) C1C7.A04(fbUserSession, 65714)).AdI();
        EnumC177128Rd enumC177128Rd = EnumC177128Rd.INTERACTIVE_MULTIPLAYER;
        C4GG it = immutableListAdI.iterator();
        while (it.hasNext()) {
            C8MC c8mc = (C8MC) it.next();
            if (C8MF.A02(enumC177128Rd, c8mc) && C8MF.A03(c8mc)) {
                return ((C123995sc) AbstractC272018e.A05(66454)).A01(z);
            }
        }
        return false;
    }

    public C177158Rg() {
    }
}
