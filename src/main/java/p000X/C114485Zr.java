package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.vmasaver.VmaSaver;

/* renamed from: X.5Zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114485Zr extends AbstractC23570vN {
    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "MemoryRedFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        InterfaceC24090wu interfaceC24090wu;
        C19Z c19z = (C19Z) A05(C19Z.class);
        if (c19z == null || (interfaceC24090wu = (InterfaceC24090wu) c19z.A01.get()) == null || !((C114515Zu) interfaceC24090wu).A07.A00.A01()) {
            return;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        interfaceC24090wu.A6J(new C114565Zz(C1CO.A08()));
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552));
        final InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        interfaceC24090wu.A6J(new InterfaceC09840My(interfaceC90164IoA08) { // from class: X.5a3
            public final int A00;
            public final int A01;
            public final int A02;
            public final boolean A03;

            {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                mobileConfigUnsafeContext.Ac4(36316787463302776L);
                this.A03 = mobileConfigUnsafeContext.Ac4(36316787463106165L);
                this.A02 = (int) mobileConfigUnsafeContext.AxI(36598262440333775L);
                this.A00 = (int) mobileConfigUnsafeContext.AxI(36598262439678412L);
                this.A01 = (int) mobileConfigUnsafeContext.AxI(36598262440268238L);
            }

            @Override // p000X.InterfaceC09840My
            public void BoP(C04O c04o) {
                int iOrdinal = c04o.ordinal();
                if (iOrdinal == 1 || iOrdinal == 2) {
                    if (this.A03) {
                        VmaSaver.freeWebviewReservedMemory();
                    }
                    if (iOrdinal != 1) {
                        int i = this.A02;
                        if (i == 1 || i == 2) {
                            VmaSaver.freeCompactingGcSemiSpace(512L);
                        }
                        int i2 = this.A00;
                        if (i2 != 1 && i2 != 2) {
                            return;
                        }
                    } else {
                        if (this.A02 == 1) {
                            VmaSaver.freeCompactingGcSemiSpace(512L);
                        }
                        if (this.A00 != 1) {
                            return;
                        }
                    }
                    VmaSaver.shrinkArtRegionSpace(this.A01, 512);
                }
            }
        });
    }
}
