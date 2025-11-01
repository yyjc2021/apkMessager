package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.deletemessage.p040ui.UnsendMessageDialogFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8fV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181048fV {
    public int A00;
    public long A01;
    public C0X0 A02;
    public C34820Gfu A03;
    public ThreadSummary A04;
    public boolean A05;
    public final C1Ae A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C181068fX A0E;
    public final C181058fW A0F;
    public final C273418w A0G;

    public C181048fV(C1Ae c1Ae) {
        this.A06 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A0G = C273318u.A03(interfaceC76673fl, 67177);
        this.A0A = C273318u.A03(interfaceC76673fl, 68401);
        this.A0C = C273318u.A03(interfaceC76673fl, 131399);
        this.A0D = C273518x.A00(65687);
        this.A08 = C273518x.A00(131146);
        this.A07 = C273518x.A00(32879);
        this.A0B = C273518x.A00(32785);
        this.A09 = C273518x.A00(68559);
        this.A05 = true;
        this.A0F = new C181058fW(this);
        this.A0E = new C181068fX(this);
    }

    @NeverInline
    public static final Activity A00(Context context, C181048fV c181048fV) {
        if (context == null || !(context instanceof ContextWrapper)) {
            return null;
        }
        return context instanceof Activity ? (Activity) context : A00(((ContextWrapper) context).getBaseContext(), c181048fV);
    }

    @NeverInline
    public static final C1925596a A01(C181048fV c181048fV) {
        return (C1925596a) C273418w.A0D(c181048fV.A0G);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(Context context, FbUserSession fbUserSession, Message message, boolean z, boolean z2) {
        boolean z3;
        Capabilities capabilities;
        C24750yX.A0G(fbUserSession, 0);
        String str = message.A1f;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        if (this.A03 == null) {
            C32138Eze c32138Eze = (C32138Eze) C272118f.A01(100023);
            c32138Eze.A09(455613667);
            c32138Eze.A0D(AbstractC63092tJ.A04(c32138Eze).currentMonotonicTimestamp());
            GDQ gdq = (GDQ) AbstractC272018e.A07(context, 82473);
            int i = this.A00;
            if (i == 0) {
                C1925596a c1925596aA01 = A01(this);
                C273418w.A0G(c1925596aA01.A01);
                ThreadSummary threadSummary = c1925596aA01.A00;
                i = C143016mQ.A00(fbUserSession, threadSummary != null ? threadSummary.A0i : null) ? 2132025756 : 2132025973;
                this.A00 = i;
            }
            C34820Gfu c34820GfuA01 = gdq.A01(context, i);
            this.A03 = c34820GfuA01;
            c34820GfuA01.ABM();
            C1925596a c1925596aA012 = A01(this);
            ThreadKey threadKey = message.A0V;
            if (threadKey != null) {
                z3 = true;
                if (!threadKey.A1J() || (capabilities = message.A0i) == null || !capabilities.A00(223)) {
                    z3 = false;
                } else if (!C18N.A1V(C1DO.A09, C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990785657663L)) {
                }
            }
            C208079uG c208079uG = new C208079uG(context, fbUserSession, this, message, c32138Eze, str, z, z2);
            C200179dT c200179dT = (C200179dT) C273418w.A0D(c1925596aA012.A03);
            C208629vj c208629vj = new C208629vj(c208079uG);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "message_id");
            C06T.A00(c06tA0Q, Boolean.valueOf(z3), AbstractC22351AkC.A00(677));
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
            C273418w.A0G(c200179dT.A01);
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C9F9.class, "MessageUndoSend", null, "input", "fbandroid", -543647567, 384, 651600610L, 651600610L, false, true));
            AbstractC93734aB.A1N(c99824lLA02, 609375229767379L);
            C273418w.A0J(c200179dT.A02, new C8sM(c208629vj, 4), c1obA02.A04(c99824lLA02));
        }
    }

    public final void A03(C0X0 c0x0, Message message, ThreadSummary threadSummary, long j, boolean z) {
        ThreadKey threadKey;
        C24750yX.A0G(c0x0, 4);
        this.A02 = c0x0;
        this.A04 = threadSummary;
        this.A01 = j;
        A01(this).A00 = threadSummary;
        A01(this);
        this.A00 = 2132031535;
        A01(this);
        C181068fX c181068fX = this.A0E;
        C24750yX.A0G(c181068fX, 1);
        C181048fV c181048fV = c181068fX.A00;
        C0X0 c0x02 = c181048fV.A02;
        if (c0x02 == null || !C0A8.A01(c0x02)) {
            return;
        }
        AbstractC93744aC.A0O(c181048fV.A0D).flowMarkPoint(c181048fV.A01, "unsend_dialog_open");
        ThreadSummary threadSummary2 = c181048fV.A04;
        Long lA0j = null;
        if (threadSummary2 != null && (threadKey = threadSummary2.A0g) != null) {
            lA0j = AbstractC165617oR.A0j(threadKey);
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("message", new OpaqueParcelable(message));
        bundleA0G.putBoolean("is_action_chaining_eligible", z);
        bundleA0G.putLong(AbstractC93724aA.A00(8), AbstractC93754aD.A0A(lA0j));
        UnsendMessageDialogFragment unsendMessageDialogFragment = new UnsendMessageDialogFragment();
        unsendMessageDialogFragment.setArguments(bundleA0G);
        unsendMessageDialogFragment.A02 = c181048fV.A0F;
        unsendMessageDialogFragment.A0x(c0x02, "unsend_message_dialog_tag");
    }
}
