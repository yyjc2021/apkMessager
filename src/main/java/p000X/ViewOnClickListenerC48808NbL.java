package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.NbL, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48808NbL implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2833$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;

    public ViewOnClickListenerC48808NbL(FbUserSession fbUserSession, ThreadKey threadKey, LBl lBl, S1Z s1z, C140416hc c140416hc, String str, int i, int i2) {
        this.f2833$t = i2;
        this.A05 = lBl;
        this.A03 = fbUserSession;
        this.A06 = str;
        this.A01 = c140416hc;
        this.A00 = i;
        this.A04 = threadKey;
        this.A02 = s1z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f2833$t) {
            case 0:
                iA05 = C0DX.A05(-251972326);
                LBl lBl = (LBl) this.A05;
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                String str = this.A06;
                ECS ecs = (ECS) this.A01;
                int i2 = this.A00;
                long j = ecs.mResultSet.getLong(i2, 24);
                String string = ecs.mResultSet.getString(i2, 58);
                C24750yX.A0C(string);
                LBl.A00(lBl.A03, fbUserSession, (ThreadKey) this.A04, lBl, (S1Z) this.A02, str, string, j);
                i = -2146539398;
                break;
            case 1:
                iA05 = C0DX.A05(1159082835);
                LBl lBl2 = (LBl) this.A05;
                FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                String str2 = this.A06;
                ECS ecs2 = (ECS) this.A01;
                int i3 = this.A00;
                long j2 = ecs2.mResultSet.getLong(i3, 9);
                String string2 = ecs2.mResultSet.getString(i3, 58);
                C24750yX.A0C(string2);
                LBl.A00(lBl2.A03, fbUserSession2, (ThreadKey) this.A04, lBl2, (S1Z) this.A02, str2, string2, j2);
                i = 1441590725;
                break;
            default:
                iA05 = C0DX.A05(-611014279);
                LBl lBl3 = (LBl) this.A05;
                FbUserSession fbUserSession3 = (FbUserSession) this.A03;
                String str3 = this.A06;
                ECS ecs3 = (ECS) this.A01;
                int i4 = this.A00;
                long j3 = ecs3.mResultSet.getLong(i4, 15);
                String string3 = ecs3.mResultSet.getString(i4, 58);
                C24750yX.A0C(string3);
                LBl.A00(lBl3.A03, fbUserSession3, (ThreadKey) this.A04, lBl3, (S1Z) this.A02, str3, string3, j3);
                i = 1200636125;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
