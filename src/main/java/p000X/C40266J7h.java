package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.J7h */
/* loaded from: classes8.dex */
public final class C40266J7h {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public InterfaceC44109KrF A03;
    public C38916IcM A04;
    public C36600HaB A05;
    public L00 A06;
    public String A07;
    public boolean A08;

    public C118825ig A00(Context context) {
        this.A01 = context;
        C36600HaB c36600HaB = this.A05;
        C36598Ha9 c36598Ha9 = new C36598Ha9(this.A03, this.A04, c36600HaB, (C41967Jsc) C28231Dh.A01(ECF.A0A(c36600HaB.A00), 114763));
        FbUserSession fbUserSession = this.A02;
        String str = this.A07;
        L00 l00 = this.A06;
        C118825ig c118825igA05 = AbstractC42032JuC.A05(context, fbUserSession, c36598Ha9, null, l00, str, str, this.A08);
        l00.ASM(110, this.A00);
        return c118825igA05;
    }
}
