package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.CsH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27302CsH {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final void A00(ViewGroup viewGroup, FbUserSession fbUserSession, S2B s2b, MigColorScheme migColorScheme, String str, boolean z) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, viewGroup);
        int iA03 = AbstractC22357AkI.A03(s2b, migColorScheme, 4);
        View childAt = viewGroup.getChildAt(zA0Q ? 1 : 0);
        C24750yX.A0K(childAt, "null cannot be cast to non-null type com.facebook.litho.LithoView");
        LithoView lithoView = (LithoView) childAt;
        BX8 bx8A05 = C25390Bvq.A05(lithoView.A0A);
        C25390Bvq c25390Bvq = bx8A05.A01;
        c25390Bvq.A00 = fbUserSession;
        BitSet bitSet = bx8A05.A02;
        bitSet.set(3);
        c25390Bvq.A04 = z;
        bitSet.set(4);
        c25390Bvq.A03 = str;
        bitSet.set(2);
        c25390Bvq.A01 = s2b;
        bitSet.set(0);
        c25390Bvq.A02 = migColorScheme;
        bitSet.set(zA0Q ? 1 : 0);
        AbstractC88894Cm.A05(bitSet, bx8A05.A03, iA03);
        bx8A05.A0D();
        lithoView.A10(bx8A05.A01);
    }
}
