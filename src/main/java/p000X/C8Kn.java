package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Kn */
/* loaded from: classes5.dex */
public final class C8Kn extends C8r3 {
    public boolean A00;
    public final AbstractC1919993c A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final AbstractC200799fs A06;
    public final Context A07;
    public final FbUserSession A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8Kn(FbUserSession fbUserSession, Context context) {
        super("ExpressionListControlPresenter");
        int iA04 = AbstractC93754aD.A04(fbUserSession, context, 1);
        this.A08 = fbUserSession;
        this.A07 = context;
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 66075);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66018);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66475);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A06 = new C1916591g(this, iA04);
        this.A01 = new C191398zc(this, 7);
    }

    public static final void A00(C8Kn c8Kn) {
        C207439sw c207439sw;
        C0M4 c0m4 = c8Kn.A05.A00;
        ImmutableList immutableListA0F = AbstractC165607oQ.A0l(c0m4).A0F();
        C8I3 c8i3A0E = AbstractC165607oQ.A0l(c0m4).A0E();
        C0M4 c0m42 = c8Kn.A04.A00;
        EffectItem effectItem = ((C8HU) c0m42.get()).A00;
        if (effectItem == null || !effectItem.A05() || ((C8HU) c0m42.get()).A08 != C0RG.A0N) {
            c8Kn.A00 = false;
        } else if (!c8Kn.A00) {
            c8i3A0E = C8I3.INTERACTIVE;
            c8Kn.A00 = true;
        }
        int iIndexOf = immutableListA0F.indexOf(c8i3A0E);
        if (AbstractC165607oQ.A0l(c0m4).A02 == C8JC.A07) {
            iIndexOf = -2;
        }
        boolean z = immutableListA0F.size() > 1;
        if (C8r3.A0T(c8Kn)) {
            C21227ADi c21227ADi = (C21227ADi) C8r3.A0O(c8Kn);
            c207439sw = new C207439sw();
            c207439sw.A02 = AnonymousClass001.A0x();
            C2N6.A06(c21227ADi);
            c207439sw.A00 = c21227ADi.A00;
            c207439sw.A01 = c21227ADi.A01;
            c207439sw.A02 = C18N.A0y(c21227ADi.A02);
        } else {
            c207439sw = new C207439sw();
        }
        c207439sw.A01 = immutableListA0F;
        if (!c207439sw.A02.contains("tabList")) {
            HashSet hashSetA0y = C18N.A0y(c207439sw.A02);
            c207439sw.A02 = hashSetA0y;
            hashSetA0y.add("tabList");
        }
        c207439sw.A00 = iIndexOf;
        boolean z2 = C8I7.A05(c8Kn.A03) ? false : z;
        C21227ADi c21227ADi2 = new C21227ADi();
        c21227ADi2.A03 = z2;
        c21227ADi2.A00 = c207439sw.A00;
        c21227ADi2.A01 = c207439sw.A01;
        c21227ADi2.A02 = Collections.unmodifiableSet(c207439sw.A02);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c8Kn.A0a(c21227ADi2);
    }
}
