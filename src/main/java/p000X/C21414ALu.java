package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.ALu, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21414ALu implements C68G {
    public final Context A00;
    public final FbUserSession A01;
    public final InterfaceC21907AcR A02 = AM3.A00;

    public C21414ALu(FbUserSession fbUserSession, Context context) {
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return this.A02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        C18O.A1O(interfaceC21890AcA, 3, c6d4);
        Integer numA09 = ((C6D5) C273318u.A05(this.A00, 67097)).A09(interfaceC21890AcA, c6d4.A01);
        if (numA09 == null) {
            return null;
        }
        EnumC182658ij enumC182658ijA01 = C5SX.A01(((ECS) interfaceC21890AcA).mResultSet.getLong(numA09.intValue(), 23));
        if (enumC182658ijA01 != null) {
            return new C9IU(enumC182658ijA01);
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
