package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import java.util.EnumSet;

/* renamed from: X.Gde, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34686Gde implements CallerContextable, InterfaceC36418HRy {
    public static final CallerContext A0B = CallerContext.A06(C34686Gde.class);
    public static final String __redex_internal_original_name = "NeueContactPickerMontageAudienceLoader";
    public Context A00;
    public FbUserSession A01;
    public C475727j A02;
    public C4G2 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C36051h5 A0A;

    @Override // p000X.C4EX
    public void AEA() {
        C36051h5 c36051h5 = this.A0A;
        if (c36051h5 != null) {
            c36051h5.AEA();
        }
        C475727j c475727j = this.A02;
        if (c475727j != null) {
            c475727j.A00(true);
        }
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A03 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        this.A05.get();
        C24750yX.A0G(this.A01, 0);
        EnumSet enumSetOf = EnumSet.of(EnumC36031h3.A03);
        C24750yX.A0C(enumSetOf);
        C36051h5 c36051h5A02 = C36021h2.A02(enumSetOf, -1, true);
        this.A0A = c36051h5A02;
        c36051h5A02.A01 = new EXm(this, obj, 2);
        c36051h5A02.A0A();
    }
}
