package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8sy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188028sy implements InterfaceC162707jE {

    /* renamed from: $t */
    public final int f550$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C188028sy(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f550$t = i;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A03 = obj4;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC162707jE
    public /* bridge */ /* synthetic */ Object get() {
        if (this.f550$t != 0) {
            C6BA c6ba = (C6BA) this.A02;
            C5W2 c5w2 = (C5W2) this.A01;
            String strA18 = AbstractC165607oQ.A18(c6ba, c5w2.A03);
            C87A c87a = (C87A) this.A03;
            FbUserSession fbUserSession = (FbUserSession) this.A00;
            int i = c5w2.A00;
            C87A c87a2 = C87A.A06;
            Function1 function1 = c87a.A02;
            String str = c5w2.A0A;
            C29Y c29y = C29X.A02;
            return new C8AE(fbUserSession, C61692qy.A01(null, C0RG.A0N, strA18, 0), strA18, str, function1, i);
        }
        C130856Dp c130856Dp = (C130856Dp) this.A01;
        C166057pI c166057pI = (C166057pI) this.A03;
        C41681s6 c41681s6 = (C41681s6) this.A00;
        CharSequence charSequence = (CharSequence) this.A02;
        String str2 = c130856Dp.A08;
        EnumC130866Dq enumC130866Dq = c130856Dp.A01;
        InterfaceC22036AeY interfaceC22036AeY = c166057pI.A02;
        InterfaceC1519178w interfaceC1519178w = c130856Dp.A00;
        InterfaceC22270Aiq interfaceC22270Aiq = c166057pI.A01;
        InterfaceC22290AjA interfaceC22290AjA = c166057pI.A05;
        Context contextA00 = C41681s6.A00(c41681s6);
        int iBHJ = interfaceC22290AjA.BHJ(contextA00);
        int iBHM = interfaceC22290AjA.BHM(contextA00);
        int iAb8 = interfaceC22290AjA.Ab8(contextA00);
        return new AnonymousClass857(c166057pI.A00, interfaceC22270Aiq, interfaceC1519178w, interfaceC22036AeY, c166057pI.A04, enumC130866Dq, charSequence, str2, c130856Dp.A03, iBHJ, iBHM, iAb8, interfaceC22290AjA.BK9(contextA00), interfaceC22290AjA.AYB(contextA00), c130856Dp.A04, c166057pI.A07, c166057pI.A06);
    }
}
