package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.G5w */
/* loaded from: classes7.dex */
public final class C34110G5w {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C51S A03;
    public C30415EMd A04;
    public C31351Sk A05;
    public G6C A06;
    public EnumC32454FKw A07;
    public C35389GrD A08;
    public C34127G8d A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0025, code lost:
    
        if (r3 != r0) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(EnumC32454FKw enumC32454FKw, C34110G5w c34110G5w) {
        EnumC32454FKw enumC32454FKw2;
        C34127G8d c34127G8d;
        InterfaceC36404HRe interfaceC36404HRe;
        G6B g6bB0n;
        EnumC32454FKw enumC32454FKw3;
        EnumC32454FKw enumC32454FKw4;
        EnumC32454FKw enumC32454FKw5;
        int iOrdinal = c34110G5w.A07.ordinal();
        if (iOrdinal == 0) {
            enumC32454FKw2 = EnumC32454FKw.NULL_STATE;
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    enumC32454FKw5 = EnumC32454FKw.SEARCH_LOADED;
                } else if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        return;
                    }
                    enumC32454FKw2 = EnumC32454FKw.EXITED;
                } else {
                    enumC32454FKw5 = EnumC32454FKw.SEARCH_LOADING;
                }
                if (enumC32454FKw != enumC32454FKw5) {
                    enumC32454FKw4 = EnumC32454FKw.NULL_STATE;
                }
                c34110G5w.A07 = enumC32454FKw;
                c34127G8d = c34110G5w.A09;
                if (c34127G8d == null) {
                    int iOrdinal2 = enumC32454FKw.ordinal();
                    if (iOrdinal2 == 1) {
                        c34127G8d.A00(EnumC32454FKw.NULL_STATE, C18N.A0c());
                        return;
                    }
                    if (iOrdinal2 == 2) {
                        interfaceC36404HRe = c34127G8d.A00.A02;
                        g6bB0n = interfaceC36404HRe.B0n();
                        enumC32454FKw3 = EnumC32454FKw.SEARCH_LOADING;
                    } else {
                        if (iOrdinal2 != 3) {
                            return;
                        }
                        interfaceC36404HRe = c34127G8d.A00.A02;
                        g6bB0n = interfaceC36404HRe.B0n();
                        enumC32454FKw3 = EnumC32454FKw.SEARCH_LOADED;
                    }
                    g6bB0n.A0H = enumC32454FKw3;
                    InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
                    return;
                }
                return;
            }
            enumC32454FKw4 = EnumC32454FKw.SEARCH_LOADING;
        }
        if (enumC32454FKw != enumC32454FKw2) {
            return;
        }
        c34110G5w.A07 = enumC32454FKw;
        c34127G8d = c34110G5w.A09;
        if (c34127G8d == null) {
        }
    }
}
