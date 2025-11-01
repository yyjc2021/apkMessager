package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.7br */
/* loaded from: classes4.dex */
public final class C158437br implements OXY {
    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        C0SJ c0sj;
        C117585fq c117585fq = (C117585fq) C1C7.A04(fbUserSession, 49696);
        synchronized (c117585fq) {
            C0SJ c0sj2 = c117585fq.A01;
            c0sj = new C0SJ(0);
            if (c0sj2 != null) {
                c0sj.A09(c0sj2);
            }
        }
        if (c0sj.isEmpty()) {
            return null;
        }
        StringBuilder sbA0o = AnonymousClass001.A0o("\n");
        for (int i = 0; i < c0sj.size(); i++) {
            sbA0o.append("  ");
            Object objA06 = c0sj.A06(i);
            Preconditions.checkNotNull(objA06);
            sbA0o.append(((MarkThreadFields) objA06).A00());
            sbA0o.append("\n");
        }
        return ImmutableMap.m424of((Object) "ReadThreadRetry", (Object) sbA0o.toString());
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() {
        return null;
    }

    @Override // p000X.OXY
    public String getName() {
        return "ReadThreadRetry";
    }
}
