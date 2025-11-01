package p000X;

import com.facebook.messenger.orca.ChildResultSetUtils;

/* renamed from: X.67M, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C67M implements InterfaceC163117jv {
    public static final C67M A00 = new C67M();

    @Override // p000X.InterfaceC163117jv
    public /* bridge */ /* synthetic */ Object AWM(Object obj, int i) {
        InterfaceC165077nI interfaceC165077nI = (InterfaceC165077nI) obj;
        C24750yX.A0G(interfaceC165077nI, 0);
        if (interfaceC165077nI instanceof C112385Of) {
            return ChildResultSetUtils.getOrcaTempMessageReactionsV2CountListFromOrcaTempMessageList((C112385Of) interfaceC165077nI, i);
        }
        return null;
    }
}
