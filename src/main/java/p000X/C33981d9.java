package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Random;

/* renamed from: X.1d9 */
/* loaded from: classes2.dex */
public final class C33981d9 {
    public final C0M4 A0C = new C271818c(16655);
    public Boolean A09 = null;
    public Boolean A00 = null;
    public Boolean A0B = null;
    public Boolean A03 = null;
    public Integer A06 = null;
    public Boolean A08 = null;
    public Boolean A0A = null;
    public Boolean A01 = null;
    public Integer A04 = null;
    public Boolean A02 = null;
    public Integer A05 = null;
    public Boolean A07 = null;

    public static boolean A00() {
        return EndToEnd.A04() || EndToEnd.isRunningEndToEndTest() || EndToEnd.A05();
    }

    public boolean A01() {
        Boolean boolValueOf = this.A07;
        if (boolValueOf == null) {
            this.A0C.get();
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            boolValueOf = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875476586391L));
            this.A07 = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public boolean A02() {
        Boolean boolValueOf = this.A08;
        if (boolValueOf == null) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            this.A0C.get();
            boolValueOf = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875474227081L));
            this.A08 = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03() {
        Boolean boolValueOf = this.A09;
        if (boolValueOf == null) {
            C0M4 c0m4 = this.A0C;
            c0m4.get();
            if (C33991dA.A00()) {
                c0m4.get();
                if (C33991dA.A01()) {
                    c0m4.get();
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    C1BN.A06(interfaceC90234Iy);
                    int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350450539244L);
                    if (iAxI >= 10) {
                        boolean z = new Random().nextInt(iAxI) == 0;
                        boolValueOf = Boolean.valueOf(z);
                        this.A09 = boolValueOf;
                    }
                }
            }
        }
        return boolValueOf.booleanValue();
    }

    public boolean A04() {
        Boolean boolValueOf = this.A0A;
        if (boolValueOf == null) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            this.A0C.get();
            boolValueOf = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875474358154L));
            this.A0A = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public boolean A05() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        Boolean boolValueOf = this.A00;
        if (boolValueOf == null) {
            this.A0C.get();
            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552));
            boolValueOf = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875473637254L));
            this.A00 = boolValueOf;
        }
        return boolValueOf.booleanValue() || A03() || A06() || A02() || A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A06() {
        Boolean boolValueOf = this.A0B;
        if (boolValueOf == null) {
            C0M4 c0m4 = this.A0C;
            c0m4.get();
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875473702791L)) {
                c0m4.get();
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552));
                int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350450473707L);
                boolean z = iAxI >= 1 && new Random().nextInt(iAxI) == 0;
                boolValueOf = Boolean.valueOf(z);
                this.A0B = boolValueOf;
            }
        }
        return boolValueOf.booleanValue();
    }
}
