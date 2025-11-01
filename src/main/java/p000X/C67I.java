package p000X;

import com.facebook.messenger.orca.ChildResultSetUtils;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.CQLResultSetImpl;
import com.facebook.msys.mci.JQLResultSet;

/* renamed from: X.67I, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C67I implements InterfaceC163117jv {
    public static final C67I A00 = new C67I();

    @Override // p000X.InterfaceC163117jv
    public /* bridge */ /* synthetic */ Object AWM(Object obj, int i) {
        Object obj2 = (InterfaceC165077nI) obj;
        C24750yX.A0G(obj2, 0);
        if (!(obj2 instanceof C6DI)) {
            if (obj2 instanceof C112385Of) {
                return ChildResultSetUtils.getOrcaTempMessageAttachmentListFromOrcaTempMessageList((C112385Of) obj2, i);
            }
            return null;
        }
        com.facebook.messenger.msg_pinned_messages.ChildResultSetUtils childResultSetUtils = com.facebook.messenger.msg_pinned_messages.ChildResultSetUtils.sInstance;
        CQLResultSet cQLResultSet = ((ECS) obj2).mResultSet;
        CQLResultSet cQLResultSetA02 = cQLResultSet instanceof JQLResultSet ? ((JQLResultSet) cQLResultSet).A02("attachments", i) : com.facebook.messenger.msg_pinned_messages.ChildResultSetUtils.getOrcaTempMessageAttachmentListFromOrcaPinnedMessageListNative((CQLResultSetImpl) cQLResultSet, i);
        if (cQLResultSetA02 != null) {
            return new C130766Df(cQLResultSetA02);
        }
        return null;
    }
}
