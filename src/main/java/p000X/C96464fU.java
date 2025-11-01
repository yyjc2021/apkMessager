package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;

/* renamed from: X.4fU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96464fU extends LD1 {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;

    @Override // p000X.LD1
    public Context A00() {
        return this.A00;
    }

    @Override // p000X.LD1
    public ImmutableList A01() {
        return ImmutableList.m411of((Object) "DEFAULT_LAUNCH");
    }

    @Override // p000X.LD1
    public void A02() {
        if (((FbUserSessionImpl) this.A01).A04) {
            return;
        }
        super.A02();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    @Override // p000X.LD1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(GraphQLResult graphQLResult) {
        InterfaceC165307ni interfaceC165307ni;
        Object obj;
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null || !((FbUserSessionImpl) fbUserSession).A04) {
            C97244gu c97244gu = (C97244gu) AbstractC272018e.A05(49452);
            if (graphQLResult == null || (obj = ((AbstractC1519679d) graphQLResult).A03) == null) {
                interfaceC165307ni = null;
            } else {
                C96714fw c96714fw = (C96714fw) obj;
                if (c96714fw.A0w() != null) {
                    interfaceC165307ni = (InterfaceC165307ni) c96714fw.A0w().A0L(1034957566, C97274gx.class, -978886642);
                }
            }
            c97244gu.A02(interfaceC165307ni, super.A00);
            if (interfaceC165307ni == null || !interfaceC165307ni.BRx()) {
                return;
            }
            int iBLH = interfaceC165307ni.BLH();
            String str = ((FbUserSessionImpl) fbUserSession).A00;
            C28051Cd c28051Cd = (C28051Cd) AbstractC96454fT.A02.A06(str);
            C28051Cd c28051Cd2 = (C28051Cd) AbstractC96454fT.A01.A06(str);
            C48c c48cEdit = ((FbSharedPreferences) this.A03.get()).edit();
            c48cEdit.Ck8(c28051Cd, iBLH);
            c48cEdit.CkB(c28051Cd2, ((InterfaceC17960lN) this.A02.get()).now());
            c48cEdit.commit();
        }
    }
}
