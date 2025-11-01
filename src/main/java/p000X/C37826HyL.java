package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.HyL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37826HyL extends C36821iQ {
    public final FbUserSession A00;
    public final /* synthetic */ J4I A01;

    public C37826HyL(FbUserSession fbUserSession, J4I j4i) {
        this.A01 = j4i;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        ImmutableList immutableList = (ImmutableList) obj2;
        C24750yX.A0I(obj, immutableList);
        JME jme = this.A01.A02;
        if (jme != null) {
            J6S j6s = jme.A00;
            C42553KBz c42553KBz = j6s.A05;
            c42553KBz.CzC(j6s.A01, immutableList);
            c42553KBz.A06 = new C42550KBw(j6s);
        }
    }
}
