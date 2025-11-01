package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.User;
import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.GDq */
/* loaded from: classes7.dex */
public final class C34229GDq {
    public Context A00;
    public View.OnClickListener A01;
    public View.OnClickListener A02;
    public View.OnClickListener A03;
    public InputMethodManager A04;
    public FbUserSession A05;
    public FbUserSession A06;
    public C45761zk A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C41681s6 A0C;
    public C89744Gn A0D;
    public LithoView A0E;
    public LithoView A0F;
    public C33855Fwy A0G;
    public C33860Fx7 A0H;
    public C33862FxB A0I;
    public C32989Fgn A0J;
    public C33949Fyi A0K;
    public AbstractC93944aY A0L;
    public AbstractC93944aY A0M;
    public TokenizedAutoCompleteTextView A0N;
    public String A0O;
    public boolean A0P;
    public boolean A0Q;
    public LithoView A0R;

    public static void A00(C34229GDq c34229GDq) {
        ImmutableList immutableListM411of;
        LithoView lithoView = c34229GDq.A0R;
        C41681s6 c41681s6 = c34229GDq.A0C;
        C32013ExZ c32013ExZ = new C32013ExZ();
        C31834Eu9 c31834Eu9 = new C31834Eu9(c32013ExZ, c41681s6, 0, 0);
        c31834Eu9.A03 = new String[]{"fbUserSession", "listener", "titleText"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c31834Eu9.A02 = bitSetA1D;
        c31834Eu9.A01 = c32013ExZ;
        c31834Eu9.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32013ExZ.A00 = c34229GDq.A05;
        bitSetA1D.set(0);
        c32013ExZ.A01 = c34229GDq.A0G;
        bitSetA1D.set(1);
        c32013ExZ.A03 = c34229GDq.A0O;
        bitSetA1D.set(2);
        if (c34229GDq.A0Q) {
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(c34229GDq.A00, 66203);
            if (c34229GDq.A0M == null) {
                c34229GDq.A0M = ((C142916mG) c34229GDq.A0B.get()).A00(EnumC168497uK.CALL_REQUEST_BUTTON, c34229GDq.A05, null, migColorScheme, new C35899H6l(c34229GDq, 0), false);
            }
            if (((C34331dm) C272118f.A01(67365)).A03(c34229GDq.A06, 37)) {
                C114015Wm c114015WmA00 = ((C142906mF) c34229GDq.A0A.get()).A00(c34229GDq.A05, null, migColorScheme, new C35899H6l(c34229GDq, 1));
                c34229GDq.A0L = c114015WmA00;
                immutableListM411of = ImmutableList.m412of((Object) c34229GDq.A0M, (Object) c114015WmA00);
            } else {
                immutableListM411of = ImmutableList.m411of((Object) c34229GDq.A0M);
            }
            if (immutableListM411of != null) {
                C32013ExZ c32013ExZ2 = c31834Eu9.A01;
                if (c32013ExZ2.A04.isEmpty()) {
                    c32013ExZ2.A04 = immutableListM411of;
                } else {
                    c32013ExZ2.A04.addAll(immutableListM411of);
                }
            }
        }
        c31834Eu9.A01.A02 = (MigColorScheme) AbstractC272018e.A07(c34229GDq.A00, 66203);
        AbstractC88894Cm.A03(c31834Eu9.A02, c31834Eu9.A03);
        c31834Eu9.A0D();
        lithoView.A10(c31834Eu9.A01);
    }

    public View A01(LayoutInflater layoutInflater, ViewGroup viewGroup) throws Resources.NotFoundException {
        int color;
        C33949Fyi c33949Fyi = this.A0K;
        FbUserSession fbUserSession = this.A06;
        Context context = this.A00;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        Absent absent = Absent.INSTANCE;
        C24750yX.A0C(absent);
        if (absent.isPresent()) {
            absent.get();
            throw null;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C0DE.A03(context, R.attr._name_removed__res_0x7f040dca, C01942._name_removed__res_0x7f1f06ac), new int[]{android.R.attr.background});
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        int iA00 = drawable instanceof ColorDrawable ? C0BV.A00(((ColorDrawable) drawable).getColor(), 0.8f) : 0;
        Context context2 = c33949Fyi.A00;
        context2.getResources();
        int iA01 = C0DE.A01(context, android.R.attr.statusBarColor, -6710887);
        Context contextThemeWrapper = context;
        Optional optionalA0B = C0DE.A0B(context, R.attr._name_removed__res_0x7f04001a);
        if (optionalA0B.isPresent()) {
            Object obj = optionalA0B.get();
            C24750yX.A0C(obj);
            contextThemeWrapper = new ContextThemeWrapper(context, AnonymousClass001.A01(obj));
        }
        context2.getResources();
        int iA012 = C0DE.A01(contextThemeWrapper, R.attr._name_removed__res_0x7f04023f, -1);
        int iA03 = C0DE.A03(context, R.attr._name_removed__res_0x7f040d7d, C01942._name_removed__res_0x7f1f036a);
        context2.getResources();
        int iA013 = C0DE.A01(context, R.attr._name_removed__res_0x7f040de3, 1308622847);
        context2.getResources();
        int iA014 = C0DE.A01(context, R.attr._name_removed__res_0x7f040de4, -1);
        int iA015 = C0DE.A01(context, R.attr._name_removed__res_0x7f040de0, -1);
        C32989Fgn c32989Fgn = new C32989Fgn();
        c32989Fgn.A07 = drawable;
        c32989Fgn.A02 = iA013;
        c32989Fgn.A03 = iA014;
        c32989Fgn.A00 = iA015;
        c32989Fgn.A04 = iA012;
        c32989Fgn.A06 = iA03;
        c32989Fgn.A05 = iA01;
        c32989Fgn.A01 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0J = c32989Fgn;
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(this.A00, 66203);
        Context context3 = viewGroup.getContext();
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0544, viewGroup, false);
        C18P.A11(viewInflate, migColorScheme);
        this.A0R = (LithoView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0fcb);
        this.A0F = (LithoView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b172f);
        this.A0E = (LithoView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b172e);
        A00(this);
        LithoView lithoView = this.A0F;
        C41681s6 c41681s6 = this.A0C;
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o.A2q(this.A00.getResources().getString(2132029541));
        c2heA0o.A2c();
        c2heA0o.A2V();
        c2heA0o.A2p((MigColorScheme) AbstractC272018e.A07(this.A00, 66203));
        c2heA0o.A2A("omnipicker_token_picker");
        lithoView.A10(c2heA0o.A2N());
        LithoView lithoView2 = this.A0E;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
        shapeDrawableA0G.getPaint().setColor(((MigColorScheme) AbstractC272018e.A07(this.A00, 66203)).BCJ());
        c49312FhA05.A2S(new LayerDrawable(new Drawable[]{shapeDrawableA0G, AbstractC22356AkH.A09(EnumC34131dQ.A5n, this.A07, (MigColorScheme) AbstractC272018e.A07(this.A00, 66203))}));
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        c49312FhA05.A0p(AbstractC165607oQ.A02(enumC45451zD));
        c49312FhA05.A0a(AbstractC165607oQ.A02(enumC45451zD));
        c49312FhA05.A17(2132029540);
        AbstractC165607oQ.A1M(c49312FhA05);
        c49312FhA05.A1a(this.A0D);
        lithoView2.A10(c49312FhA05.A2N());
        this.A0N = (TokenizedAutoCompleteTextView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b056d);
        Context context4 = this.A00;
        String strA0v = ECG.A0v(context4, 2132029541);
        Resources resources = context4.getResources();
        this.A08.get();
        String string = resources.getString(GJT.A00(this.A06) ? 2132029489 : 2132029491);
        if (Build.VERSION.SDK_INT >= 30) {
            this.A0N.setStateDescription(AbstractC165617oR.A0t(context4.getResources(), strA0v, string, 2132029490));
        }
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = this.A0N;
        this.A08.get();
        tokenizedAutoCompleteTextView.setHint(GJT.A00(this.A06) ? 2132029489 : 2132029491);
        this.A0N.setHintTextColor(migColorScheme.B5o());
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView2 = this.A0N;
        Integer num = C0RG.A00;
        Preconditions.checkNotNull(num);
        if (tokenizedAutoCompleteTextView2.A0D != num) {
            tokenizedAutoCompleteTextView2.A0D = num;
            TokenizedAutoCompleteTextView.A04(tokenizedAutoCompleteTextView2);
        }
        this.A0N.A03 = migColorScheme.B7S();
        this.A0N.A0G(C0RG.A0C);
        this.A0N.A02 = migColorScheme.BHB();
        AbstractC22355AkG.A16(this.A0N, migColorScheme);
        this.A0N.setTextSize(C2IH.A07.textSizeSp);
        this.A0N.setTypeface(C2I4.A04.A00(context4));
        this.A0N.A05 = C2I4.A03.A00(context4);
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView3 = this.A0N;
        tokenizedAutoCompleteTextView3.A0E = C0RG.A01;
        tokenizedAutoCompleteTextView3.setMinHeight(context3.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a));
        this.A0N.setMaxHeight(context3.getResources().getDimensionPixelSize(R.dimen._name_removed__res_0x7f070050));
        this.A0N.setVerticalFadingEdgeEnabled(zA0Q);
        Preconditions.checkNotNull(this.A0N);
        this.A09.get();
        Context context5 = this.A00;
        C24750yX.A0G(context5, 0);
        boolean zA00 = AbstractC31971Xk.A00(context5);
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView4 = this.A0N;
        if (zA00 || (color = this.A0J.A01) == 0) {
            color = context5.getColor(C01872._name_removed__res_0x7f1800cd);
        }
        tokenizedAutoCompleteTextView4.A04 = new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[]{android.R.attr.state_pressed}, new int[0]}, new int[]{C0BV.A00(color, 0.8f), C0BV.A00(color, 0.8f), color});
        TokenizedAutoCompleteTextView.A05(tokenizedAutoCompleteTextView4, false);
        return viewInflate;
    }

    public String A02() {
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = this.A0N;
        if (tokenizedAutoCompleteTextView == null) {
            return "";
        }
        return tokenizedAutoCompleteTextView.A0B.A01(tokenizedAutoCompleteTextView.getText()).toString();
    }

    public void A03(User user) {
        Preconditions.checkNotNull(this.A0N);
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = this.A0N;
        ImmutableList.Builder builder = ImmutableList.builder();
        for (AbstractC37191Hk9 abstractC37191Hk9 : TokenizedAutoCompleteTextView.A09(tokenizedAutoCompleteTextView)) {
            builder.add((Object) abstractC37191Hk9.A03);
        }
        Iterator it = tokenizedAutoCompleteTextView.A0G.iterator();
        while (it.hasNext()) {
            builder.add(it.next());
        }
        C4GG it2 = builder.build().iterator();
        while (it2.hasNext()) {
            J8G j8g = (J8G) it2.next();
            if ((j8g instanceof FGA) && ((AbstractC39269Iky) j8g).A00.A0n.equals(user.A0n)) {
                this.A0N.A0E(j8g);
                return;
            }
        }
    }
}
