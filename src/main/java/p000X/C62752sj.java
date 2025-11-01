package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.2sj */
/* loaded from: classes2.dex */
public final class C62752sj implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f195$t;

    public C62752sj(int i) {
        this.f195$t = i;
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        switch (this.f195$t) {
            case 0:
                return AbstractC272018e.A05(98392);
            case 1:
                return AbstractC272018e.A05(66265);
            case 2:
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                return C1C7.A04(C1BN.A06(interfaceC90234Iy), 16800);
            case 3:
                return C1C7.A04(C1BN.A01(), 32933);
            case 4:
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA00);
                return AbstractC272018e.A08(contextA00, null, 83205);
            case 5:
                return Long.valueOf(((C1GO) C272118f.A01(65725)).A0d);
            case 6:
                boolean z = C1FS.A00;
                return C272118f.A01(16500);
            case 7:
                boolean z2 = C1FS.A00;
                return C272118f.A01(16512);
            case 8:
            case 9:
                return C1FS.A00();
            case 10:
                boolean z3 = C1FS.A00;
                return C272118f.A02(57);
            case 11:
                boolean z4 = C1FS.A00;
                Set setA02 = C272118f.A02(59);
                Set set = (Set) AbstractC272018e.A08(null, null, 60);
                HashSet hashSet = new HashSet(setA02);
                hashSet.addAll(set);
                return hashSet;
            case 12:
                boolean z5 = C1FS.A00;
                return C272118f.A02(58);
            case 13:
                boolean z6 = C1FS.A00;
                return C272118f.A02(37);
            case 14:
                try {
                    File file = C1YU.A00;
                    return file != null ? AbstractC19550oF.A00(file) : "{\"REPORT_SOURCE_REF\":\"Unknown directory for this data.\"}";
                } catch (IOException unused) {
                    return "{\"REPORT_SOURCE_REF\":\"IOException\"}";
                }
            default:
                return null;
        }
    }
}
