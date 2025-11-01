package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DQk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28212DQk implements InterfaceC36322HNx {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C27809D5j A01;
    public final /* synthetic */ C22614AoY A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ Function0 A04;

    public C28212DQk(FbUserSession fbUserSession, C27809D5j c27809D5j, C22614AoY c22614AoY, String str, Function0 function0) {
        this.A01 = c27809D5j;
        this.A02 = c22614AoY;
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A04 = function0;
    }

    @Override // p000X.InterfaceC36322HNx
    public final void CIh(InterfaceC36411HRl interfaceC36411HRl) {
        C27809D5j c27809D5j = this.A01;
        C21D c21d = c27809D5j.A07;
        C22614AoY c22614AoY = this.A02;
        c21d.A07(c22614AoY, true);
        c27809D5j.A07(this.A00, c22614AoY.A06, this.A03, null, null);
        D5Q d5q = c27809D5j.A08;
        if (d5q != null) {
            d5q.A01();
        }
        c27809D5j.A08 = null;
        this.A04.invoke();
    }
}
