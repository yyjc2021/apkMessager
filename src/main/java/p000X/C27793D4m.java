package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.text.method.LinkMovementMethod;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.xapp.messaging.aibot.logging.events.OnAINuxInlineDisclosureImpression;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.D4m */
/* loaded from: classes6.dex */
public final class C27793D4m {
    public int A00;
    public C23052Aw7 A01;
    public InterfaceC880948m A02;
    public final Context A04;
    public final LifecycleOwner A05;
    public final FbUserSession A06;
    public final C273418w A07;
    public final C273418w A09;
    public final InterfaceC875945w A0A;
    public final MailboxThreadSourceKey A0B;
    public final C273418w A08 = AbstractC22354AkF.A0H();
    public final C0K4 A0C = C22387Akn.A00(C0RG.A0C, this, 47);
    public boolean A03 = true;

    public C27793D4m(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, InterfaceC875945w interfaceC875945w, MailboxThreadSourceKey mailboxThreadSourceKey) {
        this.A04 = context;
        this.A05 = lifecycleOwner;
        this.A0B = mailboxThreadSourceKey;
        this.A06 = fbUserSession;
        this.A0A = interfaceC875945w;
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 82700);
        this.A07 = C273318u.A01(context, 82658);
    }

    public static final void A00(C27793D4m c27793D4m, long j) {
        C23052Aw7 c23052Aw7 = c27793D4m.A01;
        if (c23052Aw7 == null || !c27793D4m.A03 || c27793D4m.A00 == 0) {
            return;
        }
        c23052Aw7.clearAnimation();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(c27793D4m.A00, 0);
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.setStartDelay(j);
        valueAnimatorOfInt.addUpdateListener(new DBJ(c23052Aw7, valueAnimatorOfInt, 1));
        valueAnimatorOfInt.addListener(new DBF(c27793D4m, c23052Aw7, 3));
        C0ID.A00(valueAnimatorOfInt);
        c27793D4m.A03 = false;
    }

    public final C23052Aw7 A01() {
        if (AbstractC22357AkI.A0Q(this.A08).A0J()) {
            return null;
        }
        Context context = this.A04;
        C23052Aw7 c23052Aw7 = new C23052Aw7(context, null, 0);
        FbTextView fbTextView = new FbTextView(context);
        c23052Aw7.A00 = fbTextView;
        c23052Aw7.addView(fbTextView, new FrameLayout.LayoutParams(-1, -2));
        fbTextView.setGravity(17);
        fbTextView.setMovementMethod(LinkMovementMethod.getInstance());
        fbTextView.setHighlightColor(0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c23052Aw7;
        C0M4 c0m4 = this.A07.A00;
        C143036mS c143036mS = (C143036mS) c0m4.get();
        FbUserSession fbUserSession = this.A06;
        C23947BRy c23947BRyA0H = c143036mS.A0H(context, fbUserSession, CKV.A0C);
        CharSequence charSequence = (CharSequence) c23947BRyA0H.A01;
        if (charSequence == null || charSequence.length() == 0) {
            this.A03 = false;
        } else {
            boolean z = c23947BRyA0H.A05;
            C23052Aw7 c23052Aw72 = this.A01;
            if (c23052Aw72 != null && charSequence.length() != 0) {
                Resources resources = c23052Aw72.getResources();
                C24750yX.A0C(resources);
                c23052Aw72.setPadding(AbstractC81593qX.A03(resources), AbstractC81593qX.A04(resources, 12.0f), AbstractC81593qX.A03(resources), 0);
                c23052Aw72.A00.setText(charSequence);
            }
            C23052Aw7 c23052Aw73 = this.A01;
            if (c23052Aw73 != null) {
                AbstractC210139zO.A01(c23052Aw73.A00, C0RG.A1G, C0RG.A0e, false);
            }
            C23052Aw7 c23052Aw74 = this.A01;
            if (c23052Aw74 != null) {
                c23052Aw74.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC27931DFe(c23052Aw74, this, 1));
            }
            ((C143036mS) c0m4.get()).A0P(context, fbUserSession, EnumC25928CKa.A0N, C5On.A00, z, false);
            this.A0A.Cjl(OnAINuxInlineDisclosureImpression.A00);
        }
        this.A02 = AbstractC42681u7.A02(null, null, new C22589Ao8(this, null, 15), (C4D0) this.A0C.getValue(), 3);
        return this.A01;
    }
}
