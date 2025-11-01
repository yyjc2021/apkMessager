package p000X;

import com.facebook.messenger.msg_pinned_messages.ChildResultSetUtils;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.CQLResultSetImpl;
import com.facebook.msys.mci.JQLResultSet;

/* renamed from: X.67L, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C67L implements InterfaceC163117jv {
    public static final C67L A00 = new C67L();

    @Override // p000X.InterfaceC163117jv
    public /* bridge */ /* synthetic */ Object AWM(Object obj, int i) {
        Object obj2 = (InterfaceC165077nI) obj;
        C24750yX.A0G(obj2, 0);
        if (obj2 instanceof C6DI) {
            ChildResultSetUtils childResultSetUtils = ChildResultSetUtils.sInstance;
            CQLResultSet cQLResultSet = ((ECS) obj2).mResultSet;
            CQLResultSet cQLResultSetA02 = cQLResultSet instanceof JQLResultSet ? ((JQLResultSet) cQLResultSet).A02("reactions", i) : ChildResultSetUtils.getOrcaTempMessageReactionListFromOrcaPinnedMessageListNative((CQLResultSetImpl) cQLResultSet, i);
            if (cQLResultSetA02 != null) {
                return new C1283762p(cQLResultSetA02);
            }
            return null;
        }
        if (obj2 instanceof C112385Of) {
            return com.facebook.messenger.orca.ChildResultSetUtils.getOrcaTempMessageReactionListFromOrcaTempMessageList((C112385Of) obj2, i);
        }
        if (!(obj2 instanceof C6FL)) {
            return null;
        }
        ((C6FL) obj2).A00.get(i);
        return null;
    }
}
