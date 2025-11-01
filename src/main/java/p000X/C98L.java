package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.rtc.incall.shared.widgets.OutlinedFbTextView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.model.UserKey;
import com.facebook.widget.tiles.ThreadTileView;
import redex.C$StoreFenceHelper;

/* renamed from: X.98L, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C98L {
    public final C98C A00;
    public final String A01;
    public final boolean A02;
    public final Context A03;

    public C98L(Context context, C98C c98c, String str, boolean z) {
        this.A01 = str;
        this.A03 = context;
        this.A00 = c98c;
        this.A02 = z;
    }

    public View A00() {
        return this instanceof C9R6 ? ((C9R6) this).A00 : this instanceof C9R5 ? ((C9R5) this).A00 : this instanceof C98M ? ((C98M) this).A00 : ((C9R7) this).A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View A01(Context context, C186858qj c186858qj) {
        C197619To c197619To;
        C197609Tn c197609Tn;
        FbTextView fbTextView;
        C190378xr c190378xr;
        if (this instanceof C9R5) {
            C9R5 c9r5 = (C9R5) this;
            View view = c9r5.A00;
            if (view instanceof C190378xr) {
                C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.impl.widgets.audioparticipantview.AudioParticipantView");
                c190378xr = (C190378xr) view;
            } else {
                c190378xr = new C190378xr(context);
            }
            c190378xr.setImportantForAccessibility(c186858qj.A00);
            UserKey userKey = c186858qj.A07;
            C24750yX.A0C(userKey);
            BTN btn = new BTN(userKey, 18, c9r5.A02);
            C0K4 c0k4 = c190378xr.A08;
            ((C176118Ka) c0k4.getValue()).A0d(btn);
            int i = c186858qj.A03;
            C176118Ka c176118Ka = (C176118Ka) c0k4.getValue();
            if (c176118Ka.A01 != i) {
                c176118Ka.A01 = i;
                C176118Ka.A01(c176118Ka);
            }
            c9r5.A00 = c190378xr;
            return c190378xr;
        }
        if (this instanceof C9R6) {
            C9R6 c9r6 = (C9R6) this;
            KeyEvent.Callback c9rp = c9r6.A00;
            if (c9rp instanceof AbstractC197919Vn) {
                C24750yX.A0K(c9rp, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.shared.widgets.VideoParticipantView");
            } else {
                c9rp = c9r6.A02 ? new C9RP(context) : new C1929798o(context);
            }
            AbstractC197919Vn abstractC197919Vn = (AbstractC197919Vn) c9rp;
            UserKey userKey2 = c186858qj.A07;
            C24750yX.A0C(userKey2);
            abstractC197919Vn.A0U(userKey2);
            int i2 = c186858qj.A03;
            if (abstractC197919Vn instanceof C1929798o) {
                C8KZ c8kz = (C8KZ) ((C1929798o) abstractC197919Vn).A04.getValue();
                if (c8kz.A00 != i2) {
                    c8kz.A00 = i2;
                    C8KZ.A01(c8kz);
                    C8KZ.A03(c8kz);
                }
            } else {
                C8KY c8ky = (C8KY) ((C9RP) abstractC197919Vn).A03.getValue();
                if (c8ky.A00 != i2) {
                    c8ky.A00 = i2;
                    C8KY.A03(c8ky);
                }
            }
            c9r6.A00 = abstractC197919Vn;
            return abstractC197919Vn;
        }
        if (!(this instanceof C9R7)) {
            C98M c98m = (C98M) this;
            View view2 = c98m.A00;
            if (view2 instanceof C197619To) {
                C24750yX.A0K(view2, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.impl.widgets.audioparticipantview.AudioParticipantScreenSharingPipView");
                c197619To = (C197619To) view2;
            } else {
                c197619To = new C197619To(context);
                Integer num = C0RG.A0C;
                c197619To.A0B = C187138rF.A00(num, c197619To, 48);
                Context contextA0B = AbstractC93734aB.A0B(c197619To);
                c197619To.A05 = C273318u.A01(contextA0B, 66204);
                c197619To.A0C = C187138rF.A00(num, c197619To, 49);
                c197619To.A06 = AbstractC29061Hl.A02((AnonymousClass473) c197619To.A0B.getValue(), 66850);
                c197619To.A01 = new Path();
                c197619To.A02 = new RectF();
                c197619To.A00 = TypedValue.applyDimension(1, 4.0f, c197619To.getResources().getDisplayMetrics());
                View.inflate(contextA0B, C01932._name_removed__res_0x7f1e008a, c197619To);
                c197619To.setClipChildren(false);
                c197619To.A08 = (FbFrameLayout) c197619To.requireViewById(R.id._name_removed__res_0x7f0b1769);
                c197619To.A07 = (FbFrameLayout) c197619To.requireViewById(R.id._name_removed__res_0x7f0b02cc);
                c197619To.A03 = c197619To.requireViewById(R.id._name_removed__res_0x7f0b10a4);
                c197619To.A04 = c197619To.requireViewById(R.id._name_removed__res_0x7f0b10a6);
                c197619To.A0A = (ThreadTileView) c197619To.requireViewById(R.id._name_removed__res_0x7f0b10a5);
                boolean zA05 = ((C8J0) C273418w.A0D(c197619To.A06)).A05();
                int i3 = R.id._name_removed__res_0x7f0b13a8;
                if (zA05) {
                    i3 = R.id._name_removed__res_0x7f0b13a9;
                }
                FbTextView fbTextView2 = (FbTextView) c197619To.requireViewById(i3);
                c197619To.A09 = fbTextView2;
                if (fbTextView2 != null) {
                    fbTextView2.setVisibility(0);
                    FbTextView fbTextView3 = c197619To.A09;
                    if (fbTextView3 != null) {
                        fbTextView3.setTypeface(C43911wQ.A01(contextA0B, C0RG.A01));
                        FbTextView fbTextView4 = c197619To.A09;
                        if (fbTextView4 != null) {
                            fbTextView4.setTextColor(AbstractC165627oS.A0o(c197619To.A05).B7T());
                            FbTextView fbTextView5 = c197619To.A09;
                            if (fbTextView5 != null) {
                                if (fbTextView5 instanceof OutlinedFbTextView) {
                                    OutlinedFbTextView outlinedFbTextView = (OutlinedFbTextView) fbTextView5;
                                    outlinedFbTextView.D2N(((C8J0) C273418w.A0D(c197619To.A06)).A02());
                                    outlinedFbTextView.D2M(((C8J0) C273418w.A0D(c197619To.A06)).A04());
                                    AbstractC165627oS.A1C(fbTextView5, ((C8J0) C273418w.A0D(c197619To.A06)).A01(), AbstractC165617oR.A01(((C8J0) C273418w.A0D(c197619To.A06)).A03()));
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                        }
                    }
                }
                C24750yX.A0O("screenSharingTextView");
            }
            UserKey userKey3 = c186858qj.A07;
            C24750yX.A0C(userKey3);
            ((C176118Ka) c197619To.A0C.getValue()).A0d(new BTN(userKey3, 18, ((C98L) c98m).A02));
            int i4 = c186858qj.A03;
            C176118Ka c176118Ka2 = (C176118Ka) c197619To.A0C.getValue();
            if (c176118Ka2.A01 != i4) {
                c176118Ka2.A01 = i4;
                C176118Ka.A01(c176118Ka2);
            }
            c98m.A00 = c197619To;
            return c197619To;
        }
        C9R7 c9r7 = (C9R7) this;
        View view3 = c9r7.A00;
        if (view3 instanceof C197609Tn) {
            C24750yX.A0K(view3, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.shared.widgets.ScreenSharingParticipantView");
            c197609Tn = (C197609Tn) view3;
        } else {
            c197609Tn = new C197609Tn(context);
            c197609Tn.A04 = C273318u.A00(69124);
            Integer num2 = C0RG.A0C;
            c197609Tn.A0B = C187098rB.A00(num2, c197609Tn, 17);
            c197609Tn.A05 = C273518x.A00(114922);
            c197609Tn.A0A = C187098rB.A00(num2, c197609Tn, 16);
            c197609Tn.A08 = C187098rB.A00(num2, c197609Tn, 14);
            c197609Tn.A09 = C187098rB.A00(num2, c197609Tn, 15);
            Context context2 = c197609Tn.getContext();
            View.inflate(context2, C01932._name_removed__res_0x7f1e06f0, c197609Tn);
            c197609Tn.setClipChildren(false);
            c197609Tn.A03 = c197609Tn.requireViewById(R.id._name_removed__res_0x7f0b10a4);
            c197609Tn.A07 = (FbTextView) c197609Tn.requireViewById(R.id._name_removed__res_0x7f0b1589);
            boolean zA052 = ((C8J0) c197609Tn.A0A.getValue()).A05();
            int i5 = R.id._name_removed__res_0x7f0b0692;
            if (zA052) {
                i5 = R.id._name_removed__res_0x7f0b0693;
            }
            View viewRequireViewById = c197609Tn.requireViewById(i5);
            C24750yX.A0F(viewRequireViewById);
            FbTextView fbTextView6 = (FbTextView) viewRequireViewById;
            c197609Tn.A06 = fbTextView6;
            if (fbTextView6 != null) {
                fbTextView6.setVisibility(0);
                FbTextView fbTextView7 = c197609Tn.A06;
                if (fbTextView7 == null) {
                    C24750yX.A0O("descriptionLabelView");
                } else if (fbTextView7 instanceof OutlinedFbTextView) {
                    float fA02 = ((C8J0) c197609Tn.A0A.getValue()).A02();
                    int iA04 = ((C8J0) c197609Tn.A0A.getValue()).A04();
                    float fA01 = ((C8J0) c197609Tn.A0A.getValue()).A01();
                    int iA03 = ((C8J0) c197609Tn.A0A.getValue()).A03();
                    FbTextView fbTextView8 = c197609Tn.A06;
                    if (fbTextView8 != null) {
                        ((OutlinedFbTextView) fbTextView8).D2N(fA02);
                        FbTextView fbTextView9 = c197609Tn.A06;
                        if (fbTextView9 != null) {
                            ((OutlinedFbTextView) fbTextView9).D2M(iA04);
                            int iA01 = AbstractC165617oR.A01(iA03);
                            FbTextView fbTextView10 = c197609Tn.A06;
                            if (fbTextView10 != null) {
                                AbstractC165627oS.A1C(fbTextView10, fA01, iA01);
                                if (((C8J0) c197609Tn.A0A.getValue()).A06()) {
                                    FbTextView fbTextView11 = c197609Tn.A06;
                                    if (fbTextView11 != null) {
                                        fbTextView11.setTextAppearance(context2, C01942._name_removed__res_0x7f1f072c);
                                        FbTextView fbTextView12 = c197609Tn.A06;
                                        if (fbTextView12 != null) {
                                            fbTextView12.setTypeface(C43911wQ.A01(context2, C0RG.A01));
                                            FbTextView fbTextView13 = c197609Tn.A06;
                                            if (fbTextView13 != null) {
                                                ViewGroup.LayoutParams layoutParams = fbTextView13.getLayoutParams();
                                                C24750yX.A0K(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                                Resources resources = c197609Tn.getResources();
                                                marginLayoutParams.setMarginStart(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b));
                                                marginLayoutParams.setMarginEnd(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b));
                                                FbTextView fbTextView14 = c197609Tn.A06;
                                                if (fbTextView14 != null) {
                                                    fbTextView14.setLayoutParams(marginLayoutParams);
                                                    FbTextView fbTextView15 = c197609Tn.A07;
                                                    if (fbTextView15 != null) {
                                                        fbTextView15.setTextAppearance(context2, C01942._name_removed__res_0x7f1f072e);
                                                        FbTextView fbTextView16 = c197609Tn.A07;
                                                        if (fbTextView16 != null) {
                                                            fbTextView16.setBackgroundResource(C01903.screen_sharing_stop_button_background_alternative);
                                                            fbTextView16.setAllCaps(false);
                                                            fbTextView16.setTextSize(14.0f);
                                                            fbTextView = c197609Tn.A07;
                                                            if (fbTextView != null) {
                                                            }
                                                        }
                                                    }
                                                    C24750yX.A0O("stopScreenSharingButton");
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    fbTextView = c197609Tn.A07;
                                    if (fbTextView != null) {
                                        fbTextView.setTypeface(C43911wQ.A01(context2, num2));
                                        FbTextView fbTextView17 = c197609Tn.A07;
                                        if (fbTextView17 != null) {
                                            A8B.A01(fbTextView17, c197609Tn, 62);
                                            FbTextView fbTextView18 = c197609Tn.A07;
                                            if (fbTextView18 != null) {
                                                C2KC.A01(fbTextView18, C0RG.A01);
                                                c197609Tn.A01 = new Path();
                                                c197609Tn.A02 = new RectF();
                                                c197609Tn.A00 = c197609Tn.getResources().getDimensionPixelSize(2132344832);
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            }
                                        }
                                    }
                                    C24750yX.A0O("stopScreenSharingButton");
                                }
                            }
                        }
                    }
                    C24750yX.A0O("descriptionLabelView");
                } else if (((C8J0) c197609Tn.A0A.getValue()).A06()) {
                }
            }
        }
        UserKey userKey4 = c186858qj.A07;
        C24750yX.A0C(userKey4);
        ((C197369Rj) c197609Tn.A0B.getValue()).A0d(userKey4);
        int i6 = c186858qj.A03;
        C197369Rj c197369Rj = (C197369Rj) c197609Tn.A0B.getValue();
        if (c197369Rj.A00 != i6) {
            c197369Rj.A00 = i6;
            C197369Rj.A00(c197369Rj, AbstractC165637oT.A0k(c197369Rj.A06));
        }
        c9r7.A00 = c197609Tn;
        return c197609Tn;
        throw C0RU.createAndThrow();
    }
}
