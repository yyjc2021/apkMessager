package p000X;

import com.facebook.messenger.orca.ChildResultSetUtils;

/* renamed from: X.67O, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C67O implements InterfaceC163117jv {
    public static final C67O A00 = new C67O();

    @Override // p000X.InterfaceC163117jv
    public /* bridge */ /* synthetic */ Object AWM(Object obj, int i) {
        InterfaceC165077nI interfaceC165077nI = (InterfaceC165077nI) obj;
        C24750yX.A0G(interfaceC165077nI, 0);
        if (interfaceC165077nI instanceof C6DI) {
            return null;
        }
        if (!(interfaceC165077nI instanceof C6FL)) {
            return ChildResultSetUtils.getOrcaTempMessageEditHistoryListFromOrcaTempMessageList((C112385Of) interfaceC165077nI, i);
        }
        ((C6FL) interfaceC165077nI).A00.get(i);
        return null;
    }
}
