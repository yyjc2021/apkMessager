package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.memory.fbmemorymanager.FBMemoryManager;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;

/* renamed from: X.4Ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C90884Ma implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f352$t;
    public final Object A00;

    @NeverInline
    public C90884Ma(Object obj, int i) {
        this.f352$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        int i;
        C0M4 c0m4;
        switch (this.f352$t) {
            case 0:
                i = 81931;
                return AbstractC272018e.A05(i);
            case 1:
                i = 67192;
                return AbstractC272018e.A05(i);
            case 2:
                i = 100733;
                return AbstractC272018e.A05(i);
            case 3:
                return AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 114745);
            case 4:
                C1P4 c1p4 = (C1P4) ((FBMemoryManager) this.A00).A06.get();
                C80493oR c80493oR = new C80493oR();
                c80493oR.A00 = c1p4;
                C80503oS c80503oS = new C80503oS();
                c80503oS.A00 = c80493oR;
                return c80503oS;
            case 5:
                c0m4 = ((FBMemoryManager) this.A00).A0B;
                return c0m4.get();
            case 6:
                c0m4 = ((FBMemoryManager) this.A00).A03;
                return c0m4.get();
            case 7:
                return ((FbUserSessionImpl) ((FbUserSession) this.A00)).A00;
            case 8:
                c0m4 = ((FBMemoryManager) this.A00).A0A;
                return c0m4.get();
            case 9:
                c0m4 = ((FBMemoryManager) this.A00).A09;
                return c0m4.get();
            case 10:
                c0m4 = ((FBMemoryManager) this.A00).A02;
                return c0m4.get();
            case 11:
                return ((FBMemoryManager) this.A00).A00;
            case 12:
                try {
                    return AbstractC19550oF.A00(((FBMemoryManager) this.A00).A00.getDir("errorreporting", 0));
                } catch (IOException unused) {
                    return null;
                }
            case 13:
                i = 66265;
                return AbstractC272018e.A05(i);
            default:
                InterfaceC186898qn interfaceC186898qn = ((C8BY) this.A00).A06;
                if (interfaceC186898qn == null) {
                    throw AnonymousClass001.A0O();
                }
                return interfaceC186898qn;
        }
    }
}
