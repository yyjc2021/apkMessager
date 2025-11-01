package p000X;

import com.facebook.messenger.orca.ChildResultSetUtils;

/* renamed from: X.67J, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C67J implements InterfaceC163117jv {
    public static final C67J A00 = new C67J();

    @Override // p000X.InterfaceC163117jv
    public /* bridge */ /* synthetic */ Object AWM(Object obj, int i) {
        InterfaceC165077nI interfaceC165077nI = (InterfaceC165077nI) obj;
        C24750yX.A0G(interfaceC165077nI, 0);
        if ((interfaceC165077nI instanceof C6DI) || !(interfaceC165077nI instanceof C112385Of)) {
            return null;
        }
        return ChildResultSetUtils.getOrcaTempMessageAttachmentItemListFromOrcaTempMessageList((C112385Of) interfaceC165077nI, i);
    }
}
