package p000X;

import android.content.res.Resources;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Map;
import kotlin.Deprecated;

/* renamed from: X.4MQ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4MQ implements MobileConfigUnsafeContext, InterfaceC88924Cq {
    public final InterfaceC88754Bt A00;
    public final /* synthetic */ InterfaceC88924Cq A01;

    public C4MQ(InterfaceC88754Bt interfaceC88754Bt) {
        this.A01 = interfaceC88754Bt;
        this.A00 = interfaceC88754Bt;
    }

    @Override // p000X.InterfaceC88924Cq
    public void A5Y(C4EA c4ea) {
        C24750yX.A0G(c4ea, 0);
        this.A00.A5Y(c4ea);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public boolean Ac4(long j) {
        return this.A00.Ac4(j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    @Deprecated(message = "Deprecated in Java")
    public boolean Ac5(long j, boolean z) {
        return this.A00.Ac5(j, z);
    }

    @Override // p000X.InterfaceC88924Cq
    public boolean Ac6(C28471Ev c28471Ev) {
        C24750yX.A0G(c28471Ev, 0);
        return this.A01.Ac6(c28471Ev);
    }

    @Override // p000X.InterfaceC88924Cq
    @Deprecated(message = "Deprecated in Java")
    public boolean Ac9(C28471Ev c28471Ev) {
        return this.A01.Ac9(c28471Ev);
    }

    @Override // p000X.InterfaceC88924Cq
    public boolean AcC(C28471Ev c28471Ev, C1DO c1do) {
        C24750yX.A0G(c28471Ev, 0);
        C24750yX.A0G(c1do, 1);
        return this.A01.AcC(c28471Ev, c1do);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public boolean AcD(C1DO c1do, long j) {
        C24750yX.A0G(c1do, 1);
        return this.A00.AcD(c1do, j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    @Deprecated(message = "Deprecated in Java")
    public boolean AcE(C1DO c1do, long j, boolean z) {
        C24750yX.A0G(c1do, 2);
        return this.A00.AcE(c1do, j, z);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public double AkJ(long j) {
        return this.A00.AkJ(j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    @Deprecated(message = "Deprecated in Java")
    public double AkK(long j, double d) {
        return this.A00.AkK(j, d);
    }

    @Override // p000X.InterfaceC88924Cq
    @Deprecated(message = "Deprecated in Java")
    public double AkN(C28471Ev c28471Ev) {
        return this.A01.AkN(c28471Ev);
    }

    @Override // p000X.InterfaceC88924Cq
    public double AkT(C28471Ev c28471Ev, C1DO c1do) {
        C24750yX.A0I(c28471Ev, c1do);
        return this.A01.AkT(c28471Ev, c1do);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    @Deprecated(message = "Deprecated in Java")
    public double AkU(C1DO c1do, double d, long j) {
        C24750yX.A0G(c1do, 2);
        return this.A00.AkU(c1do, d, j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public double AkV(C1DO c1do, long j) {
        C24750yX.A0G(c1do, 1);
        return this.A00.AkV(c1do, j);
    }

    @Override // p000X.InterfaceC88924Cq
    @Deprecated(message = "Deprecated in Java")
    public double AkW(C28471Ev c28471Ev, C1DO c1do, double d) {
        C24750yX.A0H(c28471Ev, 0, c1do);
        return this.A01.AkW(c28471Ev, c1do, d);
    }

    @Override // p000X.InterfaceC88924Cq
    public Map Ala() {
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public long AxI(long j) {
        return this.A00.AxI(j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    @Deprecated(message = "Deprecated in Java")
    public long AxJ(long j, long j2) {
        return this.A00.AxJ(j, j2);
    }

    @Override // p000X.InterfaceC88924Cq
    public long AxK(C28471Ev c28471Ev) {
        C24750yX.A0G(c28471Ev, 0);
        return this.A01.AxK(c28471Ev);
    }

    @Override // p000X.InterfaceC88924Cq
    @Deprecated(message = "Deprecated in Java")
    public long AxL(C28471Ev c28471Ev, long j) {
        return this.A01.AxL(c28471Ev, j);
    }

    @Override // p000X.InterfaceC88924Cq
    public long AxS(C28471Ev c28471Ev, C1DO c1do) {
        C24750yX.A0I(c28471Ev, c1do);
        return this.A01.AxS(c28471Ev, c1do);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    @Deprecated(message = "Deprecated in Java")
    public long AxT(C1DO c1do, long j, long j2) {
        C24750yX.A0G(c1do, 2);
        return this.A00.AxT(c1do, j, j2);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public long AxU(C1DO c1do, long j) {
        C24750yX.A0G(c1do, 1);
        return this.A00.AxU(c1do, j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGD(long j) {
        String strBGD = this.A00.BGD(j);
        C24750yX.A0C(strBGD);
        return strBGD;
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGE(long j, String str) {
        C24750yX.A0G(str, 1);
        String strBGE = this.A00.BGE(j, str);
        C24750yX.A0C(strBGE);
        return strBGE;
    }

    @Override // p000X.InterfaceC88924Cq
    public String BGF(C28471Ev c28471Ev) {
        C24750yX.A0G(c28471Ev, 0);
        String strBGF = this.A01.BGF(c28471Ev);
        C24750yX.A0C(strBGF);
        return strBGF;
    }

    @Override // p000X.InterfaceC88924Cq
    public String BGG(C28471Ev c28471Ev, String str) {
        C24750yX.A0I(c28471Ev, str);
        String strBGG = this.A01.BGG(c28471Ev, str);
        C24750yX.A0C(strBGG);
        return strBGG;
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGK(Resources resources, int i, long j) {
        C24750yX.A0G(resources, 2);
        String strBGK = this.A00.BGK(resources, i, j);
        C24750yX.A0C(strBGK);
        return strBGK;
    }

    @Override // p000X.InterfaceC88924Cq
    public String BGT(C28471Ev c28471Ev, C1DO c1do) {
        C24750yX.A0I(c28471Ev, c1do);
        String strBGT = this.A01.BGT(c28471Ev, c1do);
        C24750yX.A0C(strBGT);
        return strBGT;
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGU(C1DO c1do, long j) {
        C24750yX.A0G(c1do, 1);
        String strBGU = this.A00.BGU(c1do, j);
        C24750yX.A0C(strBGU);
        return strBGU;
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGV(C1DO c1do, String str, long j) {
        C18P.A1I(str, c1do);
        String strBGV = this.A00.BGV(c1do, str, j);
        C24750yX.A0C(strBGV);
        return strBGV;
    }

    @Override // p000X.InterfaceC88924Cq
    public boolean BV7(long j) {
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public void Bfl(long j) {
        this.A00.Bfl(j);
    }
}
