package p000X;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.rtc.fragments.statusbar.CallStatusBarViewState;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8n6 */
/* loaded from: classes5.dex */
public final class C185058n6 extends C62082rd implements InterfaceC21975AdY, HRL {
    public static final String __redex_internal_original_name = "CallStatusBarFragment";
    public ObjectAnimator A00;
    public View A02;
    public ViewStub A03;
    public TextView A04;
    public TextView A05;
    public Function0 A06;
    public ImageView A07;
    public View.OnClickListener A01 = new C8r4(this, 39);
    public final C0K4 A0B = AnonymousClass016.A01(new C186638qM(this, 37));
    public final C0K4 A0D = AnonymousClass016.A01(new C186638qM(this, 39));
    public final C273418w A09 = C273318u.A00(147967);
    public final C273418w A0A = AbstractC29061Hl.A02((AnonymousClass473) this.A0B.getValue(), 67152);
    public final C273418w A08 = C273318u.A02(this, 66203);
    public final C0K4 A0F = AnonymousClass016.A01(new C186638qM(this, 41));
    public final C0K4 A0E = AnonymousClass016.A01(new C186638qM(this, 40));
    public final C0K4 A0C = AnonymousClass016.A01(new C186638qM(this, 38));

    private final void A01(CallStatusBarViewState callStatusBarViewState) {
        this.A07 = (ImageView) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b039e);
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        ImageView imageView = this.A07;
        if (imageView != null) {
            boolean z = callStatusBarViewState.A03;
            int i = callStatusBarViewState.A00;
            imageView.setImageResource(c45761zk.A05(i == 4 ? z ? EnumC34131dQ.A1a : EnumC34131dQ.A5c : i == 2 ? z ? EnumC34131dQ.A1X : EnumC34131dQ.A5a : z ? EnumC34131dQ.A1U : EnumC34131dQ.A5X, EnumC45771zl.SIZE_32));
        }
        TextView textView = (TextView) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b0397);
        this.A04 = textView;
        if (textView != null) {
            textView.setText(callStatusBarViewState.A01);
        }
        View viewA02 = AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b03a5);
        if (callStatusBarViewState.A00 != 7) {
            ObjectAnimator objectAnimator = this.A00;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewA02, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
            this.A00 = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            }
            ObjectAnimator objectAnimator2 = this.A00;
            if (objectAnimator2 != null) {
                objectAnimator2.setRepeatMode(2);
            }
            ObjectAnimator objectAnimator3 = this.A00;
            if (objectAnimator3 != null) {
                objectAnimator3.setDuration(800L);
            }
            ObjectAnimator objectAnimator4 = this.A00;
            if (objectAnimator4 != null) {
                C0ID.A00(objectAnimator4);
            }
        }
        C0K4 c0k4 = this.A0C;
        if (((Boolean) c0k4.getValue()).booleanValue()) {
            View view = this.A02;
            if (view != null) {
                view.setBackgroundColor(-14384340);
            }
            TextView textView2 = this.A05;
            if (textView2 != null) {
                textView2.setTextColor(((MigColorScheme) this.A08.A00.get()).BOd());
            }
            ImageView imageView2 = this.A07;
            if (imageView2 != null) {
                imageView2.setColorFilter(((MigColorScheme) this.A08.A00.get()).BOd());
            }
        }
        if (this.A06 == null) {
            C43341vO c43341vO = (C43341vO) this.A0F.getValue();
            FbUserSession fbUserSession = (FbUserSession) this.A0B.getValue();
            int i2 = ((Boolean) c0k4.getValue()).booleanValue() ? -14384340 : -13421772;
            EnumC185118nD enumC185118nD = EnumC185118nD.A02;
            C24750yX.A0G(fbUserSession, 0);
            Number number = (Number) c43341vO.A05.put(enumC185118nD, Integer.valueOf(i2));
            if (number == null || number.intValue() != i2) {
                C43341vO.A00(fbUserSession, c43341vO);
            }
            this.A06 = new C61922rM(9, fbUserSession, enumC185118nD, c43341vO);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x00cc  */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        Function0 function0;
        float f;
        CallStatusBarViewState callStatusBarViewState = (CallStatusBarViewState) interfaceC21880Abz;
        C24750yX.A0G(callStatusBarViewState, 0);
        if (!callStatusBarViewState.A04) {
            View view = this.mView;
            if (view == null || this.A05 == null || view.getVisibility() != 0) {
                return;
            }
            requireView().setVisibility(8);
            return;
        }
        if (this.A05 == null) {
            ViewStub viewStub = this.A03;
            this.A02 = viewStub != null ? viewStub.inflate() : null;
            this.A05 = (TextView) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b03a4);
            if (((Boolean) this.A0E.getValue()).booleanValue()) {
                A01(callStatusBarViewState);
            } else {
                TextView textView = this.A05;
                if (textView != null) {
                    textView.setTextColor(AbstractC165627oS.A0o(this.A08).Abh());
                }
                View view2 = this.A02;
                if (view2 != null) {
                    view2.setBackgroundResource(C01903.voip_call_status_bar_background_green);
                }
                TextView textView2 = this.A05;
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                }
                TextView textView3 = this.A05;
                if (textView3 != null) {
                    textView3.setHorizontalFadingEdgeEnabled(true);
                }
                TextView textView4 = this.A05;
                if (textView4 != null) {
                    textView4.setMarqueeRepeatLimit(-1);
                }
                TextView textView5 = this.A05;
                if (textView5 != null) {
                    textView5.setHorizontallyScrolling(true);
                }
                float f2 = AbstractC93744aC.A05(this).getConfiguration().fontScale;
                C273418w.A0G(this.A09);
                TextView textView6 = this.A05;
                if (f2 > 1.3f) {
                    if (textView6 != null) {
                        f = 11.0f;
                        textView6.setTextSize(2, f);
                    }
                } else if (textView6 != null) {
                    f = 14.0f;
                    textView6.setTextSize(2, f);
                }
            }
            TextView textView7 = this.A05;
            if (textView7 != null) {
                textView7.setFocusable(true);
            }
            TextView textView8 = this.A05;
            if (textView8 != null) {
                textView8.setSingleLine(true);
            }
            TextView textView9 = this.A05;
            if (textView9 != null) {
                textView9.setSelected(true);
            }
            View view3 = this.A02;
            if (view3 != null) {
                view3.setOnClickListener(this.A01);
            }
        }
        View viewRequireView = this.mView;
        if (viewRequireView == null) {
            viewRequireView = requireView();
        }
        viewRequireView.setVisibility(0);
        C185128nE c185128nE = (C185128nE) this.A0A.A00.get();
        C24750yX.A0G(this.A0B.getValue(), 0);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A04, "room_status_bar_banner_impression");
        if (c62112rgA00.isSampled()) {
            C9BV c9bv = new C9BV();
            String strA00 = C185128nE.A01(c185128nE).A00();
            if (strA00 == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC165647oU.A0z(c9bv, c62112rgA00, C185128nE.A02(c9bv, c185128nE, strA00));
        }
        TextView textView10 = this.A05;
        if (textView10 == null) {
            throw AnonymousClass001.A0O();
        }
        textView10.setText(callStatusBarViewState.A02);
        TextView textView11 = this.A04;
        if (textView11 == null) {
            function0 = this.A06;
            if (function0 != null) {
                function0.invoke();
            }
            this.A06 = null;
        } else {
            String str = callStatusBarViewState.A01;
            if (str != null) {
                textView11.setText(str);
            } else {
                textView11.setVisibility(8);
                function0 = this.A06;
                if (function0 != null) {
                }
                this.A06 = null;
            }
        }
        if (((Boolean) this.A0E.getValue()).booleanValue()) {
            A01(callStatusBarViewState);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1714279724);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e07f4, viewGroup, false);
        C24750yX.A0C(viewInflate);
        C0DX.A08(122699201, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-2022149866);
        super.onDestroyView();
        ObjectAnimator objectAnimator = this.A00;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.A00 = null;
        this.A03 = null;
        this.A02 = null;
        this.A05 = null;
        this.A04 = null;
        this.A07 = null;
        C0DX.A08(839990870, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() throws Resources.NotFoundException, NumberFormatException {
        int iA02 = C0DX.A02(-532274646);
        super.onStart();
        ((C8r3) this.A0D.getValue()).A0Z(this);
        C0DX.A08(-887971477, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(288733283);
        super.onStop();
        C8r3.A0R(this.A0D);
        Function0 function0 = this.A06;
        if (function0 != null) {
            function0.invoke();
        }
        this.A06 = null;
        C0DX.A08(-817748892, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        boolean zBooleanValue = ((Boolean) this.A0E.getValue()).booleanValue();
        int i = R.id._name_removed__res_0x7f0b03a1;
        if (zBooleanValue) {
            i = R.id._name_removed__res_0x7f0b03a2;
        }
        this.A03 = (ViewStub) AbstractC07540Bh.A02(this.mView, i);
    }
}
