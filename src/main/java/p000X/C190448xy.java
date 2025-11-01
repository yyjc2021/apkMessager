package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.net.Uri;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.impl.emojireactions.ParticipantEmojiReactionOverlayView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.model.UserKey;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.checkedimagebutton.CheckedImageButton;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8xy */
/* loaded from: classes5.dex */
public final class C190448xy extends CustomFrameLayout implements InterfaceC22321Aji, InterfaceC21973AdW {
    public static final C53F A0T;
    public static final InterfaceC21974AdX A0U;
    public Uri A00;
    public View A01;
    public Animation A02;
    public Animation A03;
    public LinearLayout A04;
    public I04 A05;
    public FbRelativeLayout A06;
    public C43961wV A07;
    public C43961wV A08;
    public C43961wV A09;
    public C43961wV A0A;
    public C43961wV A0B;
    public C43961wV A0C;
    public C43961wV A0D;
    public C43961wV A0E;
    public List A0F;
    public boolean A0G;
    public View A0H;
    public final FbUserSession A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C98C A0O;
    public final C0K4 A0P;
    public final boolean A0Q;
    public final C36753Hcj A0R;
    public static final CallerContext A0S = CallerContext.A0B("ParticipantViewImpl");
    public static final InterfaceC21974AdX A0V = ADN.A00;

    static {
        C53G c53gA0Q = AbstractC165627oS.A0Q();
        c53gA0Q.A0J = true;
        A0T = new C53F(c53gA0Q);
        A0U = ADM.A00;
    }

    public C190448xy(Context context, UserKey userKey, int i, boolean z) {
        super(context);
        this.A0Q = z;
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "ParticipantViewImpl");
        this.A0I = fbUserSessionA01;
        this.A0L = C273318u.A01(context, 82152);
        this.A0J = C273318u.A01(context, 66204);
        this.A0M = AbstractC29061Hl.A02(fbUserSessionA01, 69056);
        this.A0N = C273518x.A00(82059);
        this.A0P = AnonymousClass016.A00(C0RG.A0C, new C22500Ame(i, 8, context, this));
        this.A0K = C273518x.A00(82058);
        this.A0G = true;
        this.A0R = new C36753Hcj();
        this.A0O = new C98C(this);
        if (!C41549JjR.A01) {
            C41549JjR.A00(getContext().getApplicationContext());
        }
        A0T(C01932._name_removed__res_0x7f1e05f2);
        setImportantForAccessibility(1);
        Context context2 = getContext();
        this.A02 = AnimationUtils.loadAnimation(context2, R.anim._name_removed__res_0x7f010029);
        this.A03 = AnimationUtils.loadAnimation(context2, R.anim._name_removed__res_0x7f01002a);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b10ae);
        if (viewFindViewById == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A01 = viewFindViewById;
        C43961wV c43961wVA0e = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b1098);
        this.A0B = c43961wVA0e;
        c43961wVA0e.A02 = new AHZ(this, 1);
        C43961wV c43961wVA0e2 = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b07e2);
        this.A08 = c43961wVA0e2;
        c43961wVA0e2.A02 = new AHZ(this, 2);
        this.A04 = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0362);
        this.A06 = (FbRelativeLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b109d);
        this.A0D = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b109f);
        C43961wV c43961wVA0e3 = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b10b0);
        this.A0C = c43961wVA0e3;
        c43961wVA0e3.A02 = new AHZ(this, 3);
        this.A09 = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b080d);
        this.A07 = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b079b);
        this.A0A = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b0963);
        this.A0E = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b153b);
        if (userKey != null) {
            D2Z(userKey);
        }
    }

    private final void A00() {
        C43961wV c43961wV = this.A0A;
        if (c43961wV == null) {
            throw AnonymousClass001.A0O();
        }
        if (c43961wV.A05()) {
            AbstractC1286864n.A02(AbstractC07540Bh.A02(c43961wV.A01(), R.id._name_removed__res_0x7f0b10ac));
        }
    }

    private final void A01(C186858qj c186858qj, InterfaceC21974AdX interfaceC21974AdX, C43961wV c43961wV) {
        if (interfaceC21974AdX != null) {
            interfaceC21974AdX.ABY(AbstractC93744aC.A09(c43961wV), c186858qj);
        }
        if (c43961wV.A06()) {
            return;
        }
        c43961wV.A04();
        if (this.A0G) {
            View viewA01 = c43961wV.A01();
            if (viewA01 == null) {
                throw AnonymousClass001.A0O();
            }
            viewA01.startAnimation(this.A02);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x019b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(C186858qj c186858qj, boolean z) {
        List<C98L> list;
        boolean z2;
        boolean zA05;
        View viewA00;
        View viewA01;
        Integer num;
        boolean z3;
        C36757Hcn c36757Hcn;
        if ((z || c186858qj != null) && (list = this.A0F) != null) {
            boolean z4 = false;
            for (C98L c98l : list) {
                if (!z && !z4) {
                    if (c186858qj == null) {
                        throw AnonymousClass001.A0O();
                    }
                    boolean z5 = c98l instanceof C9R6;
                    if (z5) {
                        zA05 = c186858qj.A0B;
                    } else if (c98l instanceof C9R5) {
                        zA05 = !c186858qj.A0B;
                    } else if (c98l instanceof C98M) {
                        C98M c98m = (C98M) c98l;
                        if (C8JG.A03(AbstractC79973nY.A02(((C98L) c98m).A01)) && !c186858qj.A0B && C8J0.A00(c98m.A01)) {
                            zA05 = ((C40601pw) c98m.A03.getValue()).A05();
                        }
                    } else {
                        C9R7 c9r7 = (C9R7) c98l;
                        boolean zA03 = C8JG.A03(AbstractC79973nY.A02(((C98L) c9r7).A01));
                        boolean z6 = c186858qj.A0M;
                        if (zA03 && z6 && (c186858qj.A03 != 1 || !C8J0.A00(c9r7.A02))) {
                            viewA00 = c98l.A00();
                            Context context = getContext();
                            C24750yX.A0C(context);
                            viewA01 = c98l.A01(context, c186858qj);
                            if (viewA00 == null) {
                                addView(viewA01, 0);
                                this.A0H = viewA01;
                                viewA01.setVisibility(0);
                                if (!(c98l instanceof C9R5) ? !z5 : (!C8r5.A00(AbstractC79973nY.A02(c98l.A01)))) {
                                    if (this.A0G) {
                                        viewA01.startAnimation(this.A02);
                                    }
                                }
                            }
                            if (!(c98l instanceof C9R5) || z5 || !(c98l instanceof C9R7) || C8J0.A00(((C9R7) c98l).A02)) {
                                if (c186858qj.A0H) {
                                    num = C0RG.A0C;
                                } else {
                                    int i = c186858qj.A03;
                                    num = (i == 2 || !c186858qj.A0E || i == 4) ? C0RG.A01 : C0RG.A00;
                                }
                                int i2 = c186858qj.A04;
                                boolean z7 = viewA01.getForeground() != null;
                                if (viewA01.getLayoutParams() != null) {
                                    throw AnonymousClass001.A0O();
                                }
                                if (num != C0RG.A0C) {
                                    if (num == C0RG.A01) {
                                        if (z7) {
                                            viewA01.setForeground(null);
                                        }
                                        z3 = true;
                                        C0K4 c0k4 = this.A0P;
                                        if (((C176128Kb) c0k4.getValue()).A0f.A04 == 2) {
                                            boolean zAreEqual = C24750yX.areEqual(((C176128Kb) c0k4.getValue()).A0d(), C93R.A00);
                                            int i3 = C01903.rounded_corner_outline_fsv;
                                            if (!zAreEqual) {
                                                i3 = C01903.rounded_corner_outline;
                                            }
                                            viewA01.setBackgroundResource(i3);
                                            viewA01.setClipToOutline(z3);
                                        }
                                    } else if (!z7) {
                                        viewA01.setBackgroundResource(0);
                                        viewA01.setClipToOutline(false);
                                        c36757Hcn = new C36757Hcn(i2, ((MigColorScheme) this.A0J.A00.get()).Abf());
                                        viewA01.setForeground(c36757Hcn);
                                    }
                                } else if (z7) {
                                    c36757Hcn = null;
                                    viewA01.setForeground(c36757Hcn);
                                } else {
                                    z3 = false;
                                    viewA01.setBackgroundResource(0);
                                    viewA01.setClipToOutline(z3);
                                }
                            }
                            z4 = true;
                        }
                    }
                    if (zA05) {
                        viewA00 = c98l.A00();
                        Context context2 = getContext();
                        C24750yX.A0C(context2);
                        viewA01 = c98l.A01(context2, c186858qj);
                        if (viewA00 == null) {
                        }
                        if (!(c98l instanceof C9R5)) {
                            if (c186858qj.A0H) {
                            }
                            int i22 = c186858qj.A04;
                            if (viewA01.getForeground() != null) {
                            }
                            if (viewA01.getLayoutParams() != null) {
                            }
                        }
                    }
                }
                View viewA002 = c98l.A00();
                if (viewA002 != null) {
                    if ((z2 = c98l instanceof C9R5)) {
                        if (this.A0G) {
                            viewA002.startAnimation(this.A03);
                        }
                        viewA002.setVisibility(8);
                        try {
                            removeView(viewA002);
                        } catch (NullPointerException unused) {
                        }
                        if (viewA002.equals(this.A0H)) {
                            this.A0H = null;
                        }
                        if (!z2) {
                            ((C9R5) c98l).A00 = null;
                        } else if (c98l instanceof C9R6) {
                            ((C9R6) c98l).A00 = null;
                        } else if (c98l instanceof C9R7) {
                            ((C9R7) c98l).A00 = null;
                        } else {
                            ((C98M) c98l).A00 = null;
                        }
                    } else {
                        if (this.A0G) {
                        }
                        viewA002.setVisibility(8);
                        removeView(viewA002);
                        if (viewA002.equals(this.A0H)) {
                        }
                        if (!z2) {
                        }
                    }
                }
            }
        }
    }

    private final void A03(C43961wV c43961wV, boolean z) {
        if (c43961wV.A06()) {
            if (z && this.A0G) {
                c43961wV.A01().startAnimation(this.A03);
            }
            c43961wV.A03();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x01a8 A[Catch: all -> 0x02a1, PHI: r1
      0x01a8: PHI (r1v4 int) = (r1v3 int), (r1v9 int) binds: [B:203:0x0148, B:211:0x0157] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x02a1, blocks: (B:150:0x0010, B:152:0x0017, B:154:0x001b, B:155:0x0021, B:161:0x0030, B:163:0x0034, B:165:0x003a, B:170:0x005b, B:172:0x005f, B:174:0x0063, B:176:0x006e, B:177:0x007d, B:179:0x008b, B:181:0x008f, B:183:0x009b, B:184:0x00ea, B:192:0x011a, B:194:0x0127, B:237:0x01db, B:239:0x01df, B:241:0x01e3, B:243:0x01e7, B:244:0x01f3, B:246:0x01f7, B:248:0x01fb, B:250:0x01ff, B:251:0x020b, B:253:0x020f, B:255:0x0213, B:257:0x0230, B:258:0x023a, B:259:0x0242, B:261:0x024b, B:263:0x024f, B:267:0x0264, B:281:0x029c, B:282:0x02a0, B:264:0x0255, B:270:0x026f, B:265:0x025a, B:271:0x0274, B:272:0x0279, B:266:0x025f, B:273:0x027e, B:198:0x0133, B:200:0x013b, B:202:0x0141, B:212:0x0159, B:230:0x01ba, B:232:0x01c4, B:235:0x01d0, B:236:0x01d8, B:228:0x01ab, B:229:0x01b4, B:213:0x015e, B:215:0x0162, B:216:0x0177, B:217:0x017b, B:218:0x017c, B:220:0x0183, B:222:0x018d, B:224:0x0193, B:225:0x01a3, B:226:0x01a7, B:227:0x01a8, B:274:0x0283, B:275:0x0287, B:276:0x0288, B:277:0x028c, B:195:0x012b, B:278:0x028d, B:187:0x00f1, B:188:0x00fd, B:279:0x0292, B:167:0x0042, B:169:0x0056, B:189:0x0102, B:190:0x010d, B:280:0x0297, B:156:0x0024, B:158:0x0028), top: B:286:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01c4 A[Catch: all -> 0x02a1, TryCatch #0 {all -> 0x02a1, blocks: (B:150:0x0010, B:152:0x0017, B:154:0x001b, B:155:0x0021, B:161:0x0030, B:163:0x0034, B:165:0x003a, B:170:0x005b, B:172:0x005f, B:174:0x0063, B:176:0x006e, B:177:0x007d, B:179:0x008b, B:181:0x008f, B:183:0x009b, B:184:0x00ea, B:192:0x011a, B:194:0x0127, B:237:0x01db, B:239:0x01df, B:241:0x01e3, B:243:0x01e7, B:244:0x01f3, B:246:0x01f7, B:248:0x01fb, B:250:0x01ff, B:251:0x020b, B:253:0x020f, B:255:0x0213, B:257:0x0230, B:258:0x023a, B:259:0x0242, B:261:0x024b, B:263:0x024f, B:267:0x0264, B:281:0x029c, B:282:0x02a0, B:264:0x0255, B:270:0x026f, B:265:0x025a, B:271:0x0274, B:272:0x0279, B:266:0x025f, B:273:0x027e, B:198:0x0133, B:200:0x013b, B:202:0x0141, B:212:0x0159, B:230:0x01ba, B:232:0x01c4, B:235:0x01d0, B:236:0x01d8, B:228:0x01ab, B:229:0x01b4, B:213:0x015e, B:215:0x0162, B:216:0x0177, B:217:0x017b, B:218:0x017c, B:220:0x0183, B:222:0x018d, B:224:0x0193, B:225:0x01a3, B:226:0x01a7, B:227:0x01a8, B:274:0x0283, B:275:0x0287, B:276:0x0288, B:277:0x028c, B:195:0x012b, B:278:0x028d, B:187:0x00f1, B:188:0x00fd, B:279:0x0292, B:167:0x0042, B:169:0x0056, B:189:0x0102, B:190:0x010d, B:280:0x0297, B:156:0x0024, B:158:0x0028), top: B:286:0x0010 }] */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        FbRelativeLayout fbRelativeLayout;
        ViewGroup.LayoutParams layoutParams;
        Activity activityA00;
        Resources resources;
        int i;
        C186858qj c186858qj = (C186858qj) interfaceC21880Abz;
        C24750yX.A0G(c186858qj, 0);
        C02M.A05("ParticipantViewImpl.render", 519706384);
        try {
            A02(c186858qj, false);
            if (c186858qj.A0E) {
                fbRelativeLayout = this.A06;
                if (fbRelativeLayout != null) {
                    fbRelativeLayout.setBackgroundResource(C01903.rtc_participant_info_gradient);
                }
            } else {
                fbRelativeLayout = this.A06;
                if (fbRelativeLayout != null) {
                    fbRelativeLayout.setBackground(null);
                }
            }
            C43961wV c43961wV = this.A0A;
            if (c43961wV == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Uri uri = c186858qj.A05;
            if (uri == null) {
                this.A00 = null;
                A03(c43961wV, true);
                A00();
            } else if (!c43961wV.A06() || !uri.equals(this.A00)) {
                this.A00 = uri;
                if ("true".equals(System.getProperty(AnonymousClass000.A00(128)))) {
                    A01(c186858qj, A0U, c43961wV);
                } else {
                    A0U.ABY(AbstractC93744aC.A09(c43961wV), c186858qj);
                }
            }
            C43961wV c43961wV2 = this.A0B;
            if (c43961wV2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            boolean z = c186858qj.A0K;
            if (z) {
                A01(c186858qj, null, c43961wV2);
                String str = c186858qj.A09;
                Context context = getContext();
                String string = str != null ? context.getResources().getString(2132032246, str) : context.getResources().getString(2132032247);
                C24750yX.A0F(string);
                c43961wV2.A01().setContentDescription(string);
                if (c186858qj.A0B && c186858qj.A0J) {
                    C206289qU c206289qU = (C206289qU) C273418w.A0D(this.A0M);
                    if (!c206289qU.A00) {
                        c206289qU.A00 = true;
                        View viewA09 = AbstractC93744aC.A09(c43961wV2);
                        Context contextA0B = AbstractC93734aB.A0B(viewA09);
                        JWD jwd = (JWD) AbstractC272018e.A07(contextA0B, 101325);
                        Resources resources2 = viewA09.getResources();
                        I04 i04A01 = jwd.A01(contextA0B);
                        this.A05 = i04A01;
                        int dimensionPixelSize = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                        int dimensionPixelSize2 = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                        I04.A00(i04A01).setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
                        i04A01.A03 = MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS;
                        i04A01.A0G(C0RG.A00);
                        i04A01.A0H(false);
                        i04A01.A0K();
                        i04A01.A0A(viewA09);
                        i04A01.A0F(AbstractC93744aC.A0k(resources2, 2132023536));
                        i04A01.A08();
                    }
                }
            } else {
                A03(c43961wV2, true);
            }
            int i2 = c186858qj.A02;
            C43961wV c43961wV3 = this.A08;
            if (c43961wV3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (i2 != 0) {
                A01(c186858qj, null, c43961wV3);
                ((CheckedImageButton) c43961wV3.A01()).setChecked(AnonymousClass001.A1P(i2, 2));
            } else {
                A03(c43961wV3, true);
            }
            if (z || i2 != 0) {
                int i3 = c186858qj.A01;
                boolean z2 = c186858qj.A0G;
                LinearLayout linearLayout = this.A04;
                if (linearLayout == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                if (layoutParams2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = 0;
                int i4 = 8388693;
                if (i3 == 0) {
                    layoutParams3.gravity = i4;
                    layoutParams = c43961wV3.A02().getLayoutParams();
                    if (layoutParams != null) {
                        Resources resources3 = getResources();
                        int i5 = C01882._name_removed__res_0x7f190091;
                        if (i3 == 2) {
                            i5 = C01882._name_removed__res_0x7f19014c;
                        }
                        int dimensionPixelSize3 = resources3.getDimensionPixelSize(i5);
                        layoutParams.height = dimensionPixelSize3;
                        layoutParams.width = dimensionPixelSize3;
                    }
                    linearLayout.requestLayout();
                } else {
                    if (i3 != 1) {
                        if (i3 != 3) {
                            i4 = 8388629;
                            if (i3 == 4) {
                                layoutParams3.gravity = 8388629;
                                resources = getResources();
                                i = C01882._name_removed__res_0x7f19000b;
                            } else if (i3 != 5) {
                                layoutParams3.gravity = 17;
                            }
                        } else {
                            layoutParams3.gravity = 8388693;
                            if (fbRelativeLayout == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            int height = fbRelativeLayout.getHeight();
                            resources = getResources();
                            ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = height + resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190008);
                            i = 2132344832;
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = resources.getDimensionPixelSize(i);
                    } else {
                        layoutParams3.gravity = 8388661;
                        if (z2 && (activityA00 = C0A0.A00(AbstractC93734aB.A0B(this))) != null) {
                            Window window = activityA00.getWindow();
                            if (window == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            View decorView = window.getDecorView();
                            C24750yX.A0C(decorView);
                            AbstractC41631rz.A00(decorView, new C42385K5n(layoutParams3, 1));
                        }
                    }
                    layoutParams = c43961wV3.A02().getLayoutParams();
                    if (layoutParams != null) {
                    }
                    linearLayout.requestLayout();
                }
            }
            C43961wV c43961wV4 = this.A0D;
            if (c43961wV4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c186858qj.A0L) {
                String str2 = c186858qj.A09;
                if (str2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                A01(c186858qj, null, c43961wV4);
                ((FbTextView) c43961wV4.A01()).setText(str2);
            } else {
                A03(c43961wV4, true);
            }
            C43961wV c43961wV5 = this.A0C;
            if (c43961wV5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (!c186858qj.A0A || c186858qj.A0C) {
                A03(c43961wV5, true);
            } else {
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A0N);
                A01(c186858qj, null, c43961wV5);
                c0m4A0I.get();
            }
            C43961wV c43961wV6 = this.A07;
            if (c43961wV6 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            final C189558wN c189558wN = c186858qj.A06;
            if (c189558wN != null) {
                A01(c186858qj, null, c43961wV6);
                ParticipantEmojiReactionOverlayView participantEmojiReactionOverlayView = (ParticipantEmojiReactionOverlayView) c43961wV6.A01();
                final FbUserSession fbUserSession = this.A0I;
                final boolean z3 = c186858qj.A0H;
                final C1928597z c1928597z = new C1928597z(this);
                C24750yX.A0G(fbUserSession, 0);
                if (!C24750yX.areEqual(participantEmojiReactionOverlayView.A00, c189558wN)) {
                    participantEmojiReactionOverlayView.A00 = c189558wN;
                    participantEmojiReactionOverlayView.A10(new C479929i());
                }
                participantEmojiReactionOverlayView.A10(new C1H4(fbUserSession, c189558wN, c1928597z, z3) { // from class: X.980
                    public final FbUserSession A00;
                    public final C189558wN A01;
                    public final C1928597z A02;
                    public final boolean A03;

                    {
                        this.A00 = fbUserSession;
                        this.A01 = c189558wN;
                        this.A03 = z3;
                        this.A02 = c1928597z;
                    }

                    private final C25190Brv A05(FbUserSession fbUserSession2, C1928597z c1928597z2, String str3, int i6, boolean z4, boolean z5, boolean z6) {
                        C29Y c29y = C29X.A02;
                        C29X c29xA00 = C61682qx.A00(null, C0RG.A0I, 0, (z4 || i6 == 3) ? AbstractC205149oG.A02 : (i6 != 0 || z6) ? AbstractC205149oG.A01 : AbstractC205149oG.A00);
                        int iIntValue = this.A01.A01.intValue();
                        return new C25190Brv(fbUserSession2, AbstractC165637oT.A0T(C61692qy.A01(c29xA00, C0RG.A00, iIntValue != 2 ? iIntValue != 1 ? C28u.FLEX_START : C28u.CENTER : C28u.FLEX_END, 1), C0RG.A01, false), null, str3, new C22819AsD(c1928597z2, 43), z4 ? AbstractC205149oG.A05 : i6 == 3 ? AbstractC205149oG.A03 : AbstractC205149oG.A04, z5, true);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
                    
                        if (r6 != false) goto L11;
                     */
                    @Override // p000X.C1H4
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C1GB render(C479229a c479229a) {
                        FbUserSession fbUserSession2;
                        int i6;
                        boolean z4;
                        boolean z5;
                        boolean z6;
                        C1928597z c1928597z2;
                        C24750yX.A0G(c479229a, 0);
                        C189558wN c189558wN2 = this.A01;
                        String str3 = c189558wN2.A02;
                        AbstractC272018e.A05(67458);
                        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
                        int iIntValue = c189558wN2.A01.intValue();
                        C28u c28u = iIntValue != 2 ? iIntValue != 1 ? C28u.FLEX_START : C28u.CENTER : C28u.FLEX_END;
                        C41681s6 c41681s6 = c479229a.A06;
                        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                        boolean z7 = c189558wN2.A04;
                        if (z7 && !c189558wN2.A06) {
                            fbUserSession2 = this.A00;
                            z6 = this.A03;
                            c1928597z2 = this.A02;
                            i6 = c189558wN2.A00;
                            z4 = c189558wN2.A05;
                            z5 = c189558wN2.A06;
                            str3 = "270B";
                            c2h4A0V.A00(A05(fbUserSession2, c1928597z2, str3, i6, z4, z5, z6));
                        } else if (str3 != null) {
                            fbUserSession2 = this.A00;
                            i6 = c189558wN2.A00;
                            z4 = c189558wN2.A05;
                            z5 = c189558wN2.A03;
                            z6 = this.A03;
                            c1928597z2 = this.A02;
                            c2h4A0V.A00(A05(fbUserSession2, c1928597z2, str3, i6, z4, z5, z6));
                        }
                        return C2H5.A0m(c41681s6, c2h4A0V, null, c28u, enumC49622Gn);
                    }
                });
            } else {
                A03(c43961wV6, true);
            }
            setContentDescription(c186858qj.A08);
            C43961wV c43961wV7 = this.A0E;
            if (c43961wV7 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c186858qj.A0I) {
                A01(c186858qj, A0V, c43961wV7);
            } else {
                A03(c43961wV7, true);
            }
            C02M.A00(49809057);
        } catch (Throwable th) {
            C02M.A00(-754628897);
            throw th;
        }
    }

    @Override // p000X.InterfaceC21973AdW
    public void D2Z(UserKey userKey) {
        InterfaceC22199AhX anonymousClass981;
        C02M.A05("ParticipantViewImpl.setParticipantKey", 568311490);
        try {
            C176128Kb c176128Kb = (C176128Kb) this.A0P.getValue();
            C98E c98e = c176128Kb.A0f;
            if (!AbstractC54002ao.A01(c98e.A06, userKey)) {
                if (!C24750yX.areEqual(c98e.A06, userKey)) {
                    c98e.A06 = userKey;
                }
                if (((UserKey) C273418w.A0D(c176128Kb.A0K)) == null) {
                    C78343kV.A03.A06("ParticipantPresenter", "mLoggedInUserKey is null", new Object[0]);
                }
                C8M8 c8m8 = (C8M8) C273418w.A0D(c176128Kb.A0J);
                String str = userKey.f3830id;
                C24750yX.A0C(str);
                c98e.A07 = C24750yX.areEqual(c8m8.A00(), str);
                C78353kW c78353kW = C78343kV.A03;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("id=");
                sbA0k.append(userKey.f3830id);
                sbA0k.append(", forSelf=");
                sbA0k.append(c98e.A07);
                AbstractC165607oQ.A1T(c78353kW, "ParticipantPresenter", sbA0k.toString());
                if (c98e.A07) {
                    anonymousClass981 = (C98W) c176128Kb.A0m.getValue();
                } else {
                    C273418w.A0G(c176128Kb.A0N);
                    anonymousClass981 = new AnonymousClass981(c176128Kb.A06, c176128Kb.A07, userKey.f3830id, ((AbstractC191338zW) c176128Kb).A01);
                }
                c176128Kb.A03 = anonymousClass981;
                C98D c98dA03 = C176128Kb.A03(c176128Kb);
                c98dA03.A0D = c98e.A07;
                c98dA03.A07 = userKey;
                Boolean boolA05 = C176128Kb.A05(c176128Kb);
                if (boolA05 != null) {
                    c98dA03.A0B = boolA05.booleanValue();
                }
                C186858qj.A00(c98dA03, c176128Kb);
                C176128Kb.A08(c176128Kb);
            }
            C02M.A00(45189017);
        } catch (Throwable th) {
            C02M.A00(-534132977);
            throw th;
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        C98L c98m;
        int iA06 = C0DX.A06(-779960692);
        C02M.A05("ParticipantViewImpl.onAttachedToWindow", -1591435715);
        try {
            super.onAttachedToWindow();
            List listA0j = this.A0F;
            if (listA0j == null) {
                int[] iArr = {2, 3, 0, 1};
                ArrayList arrayListA0u = AnonymousClass001.A0u(4);
                int i = 0;
                do {
                    int i2 = iArr[i];
                    String strA01 = C8J1.A01(this);
                    Context context = getContext();
                    C98C c98c = this.A0O;
                    boolean z = this.A0Q;
                    if (i2 == 0) {
                        C24750yX.A0G(context, 1);
                        C24750yX.A0G(c98c, 2);
                        c98m = new C98M(context, c98c, strA01, z);
                    } else if (i2 == 1) {
                        C24750yX.A0G(context, 1);
                        C24750yX.A0G(c98c, 2);
                        c98m = new C9R5(context, c98c, strA01, z);
                    } else if (i2 == 2) {
                        C24750yX.A0G(context, 1);
                        C24750yX.A0G(c98c, 2);
                        c98m = z ? new C9R7(context, c98c, strA01) : null;
                    } else {
                        if (i2 != 3) {
                            throw C18O.A0T("No implementation bound to key: %s", new Object[]{Integer.valueOf(i2)});
                        }
                        C24750yX.A0G(context, 1);
                        C24750yX.A0G(c98c, 2);
                        c98m = new C9R6(context, c98c, strA01, z);
                    }
                    arrayListA0u.add(c98m);
                    i++;
                } while (i < 4);
                listA0j = AbstractC12100Xa.A0j(arrayListA0u);
            }
            this.A0F = listA0j;
            ((C176128Kb) this.A0P.getValue()).A0Z(this);
            List<C98L> list = this.A0F;
            if (list != null) {
                for (C98L c98l : list) {
                    if (c98l instanceof C9R7) {
                        C9R7 c9r7 = (C9R7) c98l;
                        c9r7.A01 = AbstractC79973nY.A02(((C98L) c9r7).A01).A01(new C22690Apq(c9r7, 47), true);
                    }
                }
            }
            C02M.A00(-11028595);
            C0DX.A0C(-2079929960, iA06);
        } catch (Throwable th) {
            C02M.A00(-864281032);
            C0DX.A0C(-314793771, iA06);
            throw th;
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1672967273);
        C02M.A05("ParticipantViewImpl.onDetachedFromWindow", 1970393198);
        try {
            ((C176128Kb) this.A0P.getValue()).A0X();
            A00();
            C43961wV c43961wV = this.A0A;
            if (c43961wV == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A0C(-2136745700, iA06);
                throw illegalStateExceptionA0O;
            }
            A03(c43961wV, false);
            A02(null, true);
            List<C98L> list = this.A0F;
            if (list != null) {
                for (C98L c98l : list) {
                    if (c98l instanceof C9R7) {
                        C9R7 c9r7 = (C9R7) c98l;
                        Function0 function0 = c9r7.A01;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        c9r7.A01 = null;
                    }
                }
            }
            super.onDetachedFromWindow();
            C02M.A00(-1678618817);
            C0DX.A0C(-1249618231, iA06);
        } catch (Throwable th) {
            C02M.A00(1226340743);
            C0DX.A0C(-1450905202, iA06);
            throw th;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(738267505);
        super.onSizeChanged(i, i2, i3, i4);
        C0DX.A0C(2021650308, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0086  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int iA05 = C0DX.A05(387737019);
        C24750yX.A0G(motionEvent, 0);
        C176128Kb c176128Kb = (C176128Kb) this.A0P.getValue();
        if (c176128Kb.A0f.A07) {
            z = ((C8HQ) C176128Kb.A02(c176128Kb)).A07 >= 2;
        }
        boolean z2 = false;
        if (z) {
            C8HU c8huA0O = AbstractC165627oS.A0O(c176128Kb.A0D);
            EffectItem effectItem = c8huA0O.A00;
            if (effectItem != null && effectItem.A13 && c8huA0O.A0C()) {
                C273418w.A0G(c176128Kb.A0F);
                if (!C18N.A1X(C1CO.A0A(c176128Kb.A07), 36325222776854729L) || AbstractC165627oS.A0h(c176128Kb.A0E).A09 || C176128Kb.A02(c176128Kb).D8x()) {
                }
            } else if (AbstractC165627oS.A0h(c176128Kb.A0E).A0P()) {
                TGW tgw = c176128Kb.A02;
                if (tgw == null || !tgw.A03(motionEvent, 0)) {
                }
            }
        } else {
            GestureDetector gestureDetector = c176128Kb.A01;
            if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
                z2 = true;
            }
        }
        C0DX.A0B(1959753157, iA05);
        return z2;
    }
}
