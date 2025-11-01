package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;

/* renamed from: X.Nhg */
/* loaded from: classes9.dex */
public final class C49156Nhg implements OXY {
    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        ImmutableList immutableListCopyOf;
        N2G n2g = (N2G) C1C7.A04(fbUserSession, 131905);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\n");
        synchronized (n2g) {
            immutableListCopyOf = ImmutableList.copyOf((Collection) n2g.A03);
        }
        C4GG it = immutableListCopyOf.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            sbA0k.append("  ");
            AnonymousClass001.A1H(sbA0k, next);
            sbA0k.append('\n');
        }
        return ImmutableMap.m424of((Object) "Unfinished sync queue operations", (Object) sbA0k.toString());
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() {
        return null;
    }

    @Override // p000X.OXY
    public String getName() {
        return "MessageSyncOperations";
    }
}
