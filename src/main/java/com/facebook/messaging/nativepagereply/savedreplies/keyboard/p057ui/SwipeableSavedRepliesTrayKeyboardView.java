package com.facebook.messaging.nativepagereply.savedreplies.keyboard.p057ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.expandablecomponent.ExpandableBottomSheetContainer;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;
import com.facebook.messaging.nativepagereply.savedreplies.keyboard.model.SavedRepliesKeyboardOpenParams;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import p000X.AbstractC07540Bh;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36439HSu;
import p000X.AbstractC39182Ii6;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C0ID;
import p000X.C0RG;
import p000X.C1C7;
import p000X.C1Dq;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C27801Bb;
import p000X.C28301Dr;
import p000X.C34406GPw;
import p000X.C34422GQo;
import p000X.C36130HFu;
import p000X.C36458HTw;
import p000X.C36749Hce;
import p000X.C39189IiE;
import p000X.C40213J5b;
import p000X.C40852JVe;
import p000X.C42529KBb;
import p000X.C42533KBf;
import p000X.C4MP;
import p000X.ECF;
import p000X.G5I;
import p000X.HTU;
import p000X.InterfaceC44272Ktt;
import p000X.J3O;
import p000X.JNU;
import p000X.K09;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class SwipeableSavedRepliesTrayKeyboardView extends AbstractC39182Ii6 {
    public EditText A00;
    public EditText A01;
    public C39189IiE A02;
    public MigColorScheme A03;

    public SwipeableSavedRepliesTrayKeyboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context);
    }

    /* JADX WARN: Finally extract failed */
    private void A00(Context context) {
        FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(this);
        C39189IiE c39189IiE = new C39189IiE(context);
        c39189IiE.A08 = new C40852JVe(c39189IiE);
        c39189IiE.A02 = C271818c.A00(100955);
        c39189IiE.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c39189IiE;
        c39189IiE.A00 = fbUserSessionA0I;
        c39189IiE.A05 = C271918d.A00(596);
        c39189IiE.A03 = C271918d.A00(594);
        c39189IiE.A04 = C271918d.A00(595);
        c39189IiE.A01 = AbstractC93744aC.A0F();
        c39189IiE.A0E = false;
        Context context2 = c39189IiE.getContext();
        c39189IiE.A0C = ((ThreadViewColorScheme) AbstractC272018e.A07(context2, 66153)).A0E;
        c39189IiE.A0T(C01932._name_removed__res_0x7f1e077f);
        C4MP c4mpA0t = AbstractC36435HSq.A0t(c39189IiE.A04);
        C40852JVe c40852JVe = c39189IiE.A08;
        MigColorScheme migColorScheme = c39189IiE.A0C;
        AbstractC272018e.A0F(c4mpA0t);
        try {
            G5I g5i = new G5I();
            g5i.A03 = C271818c.A00(100955);
            g5i.A01 = C271918d.A00(100695);
            g5i.A02 = C271818c.A00(100696);
            g5i.A00 = fbUserSessionA0I;
            g5i.A06 = migColorScheme;
            g5i.A04 = (LithoView) AbstractC07540Bh.A02(c39189IiE, R.id._name_removed__res_0x7f0b1621);
            g5i.A05 = c40852JVe;
            Integer num = C0RG.A00;
            g5i.A07 = num;
            G5I.A00(fbUserSessionA0I, g5i);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c39189IiE.A09 = g5i;
            C4MP c4mpA0W = AbstractC36436HSr.A0W(c39189IiE.A05);
            MigColorScheme migColorScheme2 = c39189IiE.A0C;
            FbUserSession fbUserSession = c39189IiE.A00;
            Preconditions.checkNotNull(fbUserSession);
            AbstractC272018e.A0F(c4mpA0W);
            C34406GPw c34406GPw = new C34406GPw();
            c34406GPw.A08 = C271918d.A00(83105);
            c34406GPw.A04 = C271918d.A00(100695);
            c34406GPw.A05 = C271818c.A00(100696);
            c34406GPw.A07 = C271818c.A00(100955);
            c34406GPw.A01 = new C36749Hce(c34406GPw, 3);
            c34406GPw.A0F = new C36130HFu(c34406GPw, 2);
            c34406GPw.A00 = context2;
            C27801Bb c27801BbA0U = ECF.A0U(context2, 65619);
            c34406GPw.A06 = C271918d.A00(68401);
            c34406GPw.A0D = migColorScheme2;
            c34406GPw.A02 = fbUserSession;
            C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(c27801BbA0U.get()), new HTU(c34406GPw, 5), "saved_replies_cache_updated");
            c34406GPw.A03 = c28301DrA0N;
            c28301DrA0N.Cm1();
            ((C34422GQo) C1C7.A04(c34406GPw.A02, 83014)).A04();
            c34406GPw.A0C = c40852JVe;
            c34406GPw.A09 = (LithoView) AbstractC07540Bh.A02(c39189IiE, R.id._name_removed__res_0x7f0b161c);
            c34406GPw.A0A = (LithoView) AbstractC07540Bh.A02(c39189IiE, R.id._name_removed__res_0x7f0b161d);
            C34406GPw.A01(c34406GPw);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c39189IiE.A0A = c34406GPw;
            C4MP c4mpA0t2 = AbstractC36435HSq.A0t(c39189IiE.A03);
            MigColorScheme migColorScheme3 = c39189IiE.A0C;
            AbstractC272018e.A0F(c4mpA0t2);
            C40213J5b c40213J5b = new C40213J5b();
            c40213J5b.A02 = C271818c.A00(100955);
            c40213J5b.A04 = migColorScheme3;
            c40213J5b.A00 = context2;
            SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = (SwipeableSavedRepliesTrayCreationView) AbstractC07540Bh.A02(c39189IiE, R.id._name_removed__res_0x7f0b161f);
            c40213J5b.A03 = swipeableSavedRepliesTrayCreationView;
            swipeableSavedRepliesTrayCreationView.A08 = c40852JVe;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c39189IiE.A07 = c40213J5b;
            c39189IiE.A0V(num);
            C39189IiE c39189IiE2 = this.A02;
            c39189IiE2.A0B = new JNU(this);
            View viewFindViewById = c39189IiE2.findViewById(R.id._name_removed__res_0x7f0b138a);
            Preconditions.checkNotNull(viewFindViewById);
            this.A00 = (EditText) viewFindViewById;
            View viewFindViewById2 = this.A02.findViewById(R.id._name_removed__res_0x7f0b138b);
            Preconditions.checkNotNull(viewFindViewById2);
            this.A01 = (EditText) viewFindViewById2;
            A0Z(this.A02, this.A02.findViewById(R.id._name_removed__res_0x7f0b1621));
            C42529KBb c42529KBb = new C42529KBb(this, 1);
            ExpandableBottomSheetContainer expandableBottomSheetContainer = ((AbstractC39182Ii6) this).A04;
            if (expandableBottomSheetContainer != null) {
                expandableBottomSheetContainer.A01 = c42529KBb;
            }
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static void A01(SavedRepliesKeyboardOpenParams savedRepliesKeyboardOpenParams, SwipeableSavedRepliesTrayKeyboardView swipeableSavedRepliesTrayKeyboardView) {
        C39189IiE c39189IiE = swipeableSavedRepliesTrayKeyboardView.A02;
        if (c39189IiE != null) {
            Integer num = savedRepliesKeyboardOpenParams.A00;
            if (num != null) {
                c39189IiE.A0V(num);
            }
            C39189IiE c39189IiE2 = swipeableSavedRepliesTrayKeyboardView.A02;
            String str = savedRepliesKeyboardOpenParams.A01;
            c39189IiE2.A0V(C0RG.A01);
            c39189IiE2.A0E = true;
            c39189IiE2.A0U(new C42533KBf(c39189IiE2, null, null, str, null, null));
        }
    }

    @Override // p000X.AbstractC39182Ii6
    public void A0b(InterfaceC44272Ktt interfaceC44272Ktt, boolean z) {
        super.A0b(interfaceC44272Ktt, z);
        J3O j3o = this.A02.A0A.A0B;
        if (j3o != null) {
            boolean z2 = !z;
            View view = j3o.A01;
            ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R(view.getLayoutParams() != null ? view.getLayoutParams().height : j3o.A00, z2 ? 0 : j3o.A00);
            valueAnimatorA0R.setDuration(100L);
            C36458HTw.A03(valueAnimatorA0R, j3o, 24);
            C0ID.A00(valueAnimatorA0R);
        }
    }

    @Override // p000X.AbstractC39182Ii6
    public void A0c(MigColorScheme migColorScheme) throws Resources.NotFoundException {
        super.A0c(migColorScheme);
        if (Objects.equal(this.A03, migColorScheme)) {
            return;
        }
        this.A03 = migColorScheme;
        C39189IiE c39189IiE = this.A02;
        if (c39189IiE == null || Objects.equal(c39189IiE.A0C, migColorScheme)) {
            return;
        }
        c39189IiE.A0C = migColorScheme;
        G5I g5i = c39189IiE.A09;
        if (g5i != null) {
            FbUserSession fbUserSession = c39189IiE.A00;
            Preconditions.checkNotNull(fbUserSession);
            MigColorScheme migColorScheme2 = c39189IiE.A0C;
            if (!Objects.equal(g5i.A06, migColorScheme2)) {
                g5i.A06 = migColorScheme2;
                G5I.A00(fbUserSession, g5i);
            }
        }
        C34406GPw c34406GPw = c39189IiE.A0A;
        if (c34406GPw != null) {
            c34406GPw.A0D = c39189IiE.A0C;
            C34406GPw.A01(c34406GPw);
        }
        C40213J5b c40213J5b = c39189IiE.A07;
        if (c40213J5b != null) {
            FbUserSession fbUserSession2 = c39189IiE.A00;
            Preconditions.checkNotNull(fbUserSession2);
            MigColorScheme migColorScheme3 = c39189IiE.A0C;
            if (Objects.equal(c40213J5b.A04, migColorScheme3)) {
                return;
            }
            c40213J5b.A04 = migColorScheme3;
            SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = c40213J5b.A03;
            if (swipeableSavedRepliesTrayCreationView == null || Objects.equal(swipeableSavedRepliesTrayCreationView.A09, migColorScheme3)) {
                return;
            }
            swipeableSavedRepliesTrayCreationView.A09 = migColorScheme3;
            SwipeableSavedRepliesTrayCreationView.A01(fbUserSession2, swipeableSavedRepliesTrayCreationView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeableSavedRepliesTrayKeyboardView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        ((AbstractC39182Ii6) this).A02 = K09.A00(this, 55);
        AbstractC39182Ii6.A06(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeableSavedRepliesTrayKeyboardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        ((AbstractC39182Ii6) this).A02 = K09.A00(this, 55);
        AbstractC39182Ii6.A06(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00(context);
    }
}
