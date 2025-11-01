package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.msys.cql.dataclasses.XmaContentRefDataclassAdapter;

/* renamed from: X.68W, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C68W implements C68G {
    public static final C68W A00 = new C68W();
    public static final InterfaceC21907AcR A01 = C68X.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        if (c6dj == null) {
            return null;
        }
        C130766Df c130766Df = (C130766Df) c6dj;
        if (c130766Df.mResultSet.getCount() == 0 || c6dj.AZp(0) != 7 || c6dj.BPX() == null) {
            return null;
        }
        Integer numBPX = c6dj.BPX();
        if (numBPX == null) {
            throw C18N.A0j();
        }
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C138996f9 c138996f9 = C138996f9.A00;
        XmaContentRefDataclassAdapter xmaContentRefDataclassAdapter = c130766Df.A01;
        if (xmaContentRefDataclassAdapter == null) {
            xmaContentRefDataclassAdapter = new XmaContentRefDataclassAdapter();
            c130766Df.A01 = xmaContentRefDataclassAdapter;
        }
        if (c138996f9.A00(fbUserSessionA06, c6dj.BPU(), (InterfaceC138806en) xmaContentRefDataclassAdapter.getNullableAdaptedObject(0, new C63842us(c130766Df, 7)), numBPX)) {
            return C139856gb.A00;
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
