package p000X;

import com.facebook.messenger.msg_pinned_messages.ChildResultSetUtils;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.CQLResultSetImpl;
import com.facebook.msys.mci.JQLResultSet;

/* renamed from: X.67K, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C67K implements InterfaceC163117jv {
    public static final C67K A00 = new C67K();

    @Override // p000X.InterfaceC163117jv
    public /* bridge */ /* synthetic */ Object AWM(Object obj, int i) {
        Object obj2 = (InterfaceC165077nI) obj;
        C24750yX.A0G(obj2, 0);
        if (obj2 instanceof C6DI) {
            ChildResultSetUtils childResultSetUtils = ChildResultSetUtils.sInstance;
            CQLResultSet cQLResultSet = ((ECS) obj2).mResultSet;
            CQLResultSet cQLResultSetA02 = cQLResultSet instanceof JQLResultSet ? ((JQLResultSet) cQLResultSet).A02("replyAttachments", i) : ChildResultSetUtils.m94xbbcd18ca((CQLResultSetImpl) cQLResultSet, i);
            if (cQLResultSetA02 != null) {
                return new C130766Df(cQLResultSetA02);
            }
            return null;
        }
        if (!(obj2 instanceof C112385Of)) {
            return null;
        }
        com.facebook.messenger.orca.ChildResultSetUtils childResultSetUtils2 = com.facebook.messenger.orca.ChildResultSetUtils.sInstance;
        CQLResultSet cQLResultSet2 = ((ECS) obj2).mResultSet;
        CQLResultSet cQLResultSetA022 = cQLResultSet2 instanceof JQLResultSet ? ((JQLResultSet) cQLResultSet2).A02("replyAttachments", i) : com.facebook.messenger.orca.ChildResultSetUtils.m97xf64ca9ce((CQLResultSetImpl) cQLResultSet2, i);
        if (cQLResultSetA022 != null) {
            return new C130766Df(cQLResultSetA022);
        }
        return null;
    }
}
