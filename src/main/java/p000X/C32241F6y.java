package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.p070ui.facepile.FaceView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.F6y */
/* loaded from: classes7.dex */
public final class C32241F6y extends AEU implements CallerContextable {
    public static final String __redex_internal_original_name = "JoinableGroupStyleRenderer";
    public final C140926iV A00 = AbstractC22359AkK.A0d();

    private final boolean A00(C118265hN c118265hN) {
        I8V i8vBHs = c118265hN.BHs();
        HT4 ht4A0J = i8vBHs != null ? C18N.A0J(i8vBHs, C58462jc.class, -1784134474, 1802654215) : null;
        return (ht4A0J == null || ht4A0J.A0L(-775936925, C58462jc.class, 338091187) == null) ? false : true;
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 0);
        Context context = viewGroup.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0379, viewGroup, false);
        AbstractC22357AkI.A1P(viewInflate);
        C32238F6v c32238F6v = new C32238F6v(viewInflate);
        View view = ((JO0) c32238F6v).A00;
        c32238F6v.A02 = AbstractC93764aE.A0P(view, R.id._name_removed__res_0x7f0b0999);
        c32238F6v.A03 = AbstractC93764aE.A0P(view, R.id._name_removed__res_0x7f0b099e);
        c32238F6v.A01 = AbstractC93764aE.A0P(view, R.id._name_removed__res_0x7f0b0997);
        c32238F6v.A00 = (FaceView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0801);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ViewOnClickListenerC34508Gag.A00(c32238F6v.A01, AbstractC165637oT.A0G(context), this, 26);
        return c32238F6v;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x01de  */
    @Override // p000X.AEU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) throws Resources.NotFoundException {
        int i;
        int i2;
        String strA0k;
        Context contextA0B;
        I8V i8vBHs;
        int iA00;
        HT4 ht4A0J;
        int i3;
        int i4;
        Object[] objArr;
        Object[] objArr2;
        I8V i8vBHs2;
        HT4 ht4A0J2;
        TreeJNI treeJNIA0L;
        I8V i8vBHs3;
        HT4 ht4A0J3;
        C58462jc c58462jcA0K;
        ImmutableList immutableListA1K;
        String strA0m;
        String strA0t;
        C32238F6v c32238F6v = (C32238F6v) jo0;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c32238F6v);
        C24750yX.A0G(interfaceC22304AjR, 2);
        View view = ((JO0) c32238F6v).A00;
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        view.setVisibility(c118265hNBG0 == null ? 8 : 0);
        if (c118265hNBG0 == null) {
            throw AnonymousClass001.A0O();
        }
        BetterTextView betterTextView = c32238F6v.A02;
        String strA0q = c118265hNBG0.A0q();
        betterTextView.setText(strA0q);
        if (strA0q != null) {
            i = strA0q.length() == 0 ? 8 : 0;
        }
        betterTextView.setVisibility(i);
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        if (A00(c118265hNBG0) && (i8vBHs3 = c118265hNBG0.BHs()) != null && (ht4A0J3 = C18N.A0J(i8vBHs3, C58462jc.class, -1784134474, 1802654215)) != null && (c58462jcA0K = C18N.A0K(ht4A0J3, -775936925, 338091187)) != null && (immutableListA1K = c58462jcA0K.A1K(96356950, 1781812277)) != null) {
            Iterator<E> it = immutableListA1K.iterator();
            while (it.hasNext()) {
                HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it), C58462jc.class, -1393810871);
                if (ht4A0N != null && (strA0m = ht4A0N.A0m()) != null && strA0m.length() != 0 && (strA0t = ht4A0N.A0t(-160985414)) != null && strA0t.length() != 0) {
                    builder.add((Object) C18N.A0a(ht4A0N.A0m()));
                    builder2.add((Object) String.valueOf(ht4A0N.A0t(-160985414)));
                }
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        boolean zIsEmpty = immutableListA01.isEmpty();
        FaceView faceView = c32238F6v.A00;
        if (zIsEmpty) {
            i2 = 8;
        } else {
            C37118Hip c37118Hip = faceView.A00;
            if (c37118Hip == null) {
                C24750yX.A0O("facePileDrawable");
                throw C0RU.createAndThrow();
            }
            c37118Hip.A01(fbUserSession, immutableListA01);
            faceView.requestLayout();
            i2 = 0;
        }
        faceView.setVisibility(i2);
        ImmutableList immutableListA012 = C1C4.A01(builder2);
        int iA01 = (!A00(c118265hNBG0) || (i8vBHs2 = c118265hNBG0.BHs()) == null || (ht4A0J2 = C18N.A0J(i8vBHs2, C58462jc.class, -1784134474, 1802654215)) == null || (treeJNIA0L = ht4A0J2.A0L(-775936925, C58462jc.class, 338091187)) == null) ? 0 : AbstractC22354AkF.A01(treeJNIA0L);
        boolean z = true;
        if (immutableListA012.isEmpty() || iA01 <= 0) {
            C183048jR c183048jRA0x = c118265hNBG0.A0x();
            strA0k = null;
            if (c183048jRA0x != null) {
                strA0k = c183048jRA0x.A0k();
            }
            BetterTextView betterTextView2 = c32238F6v.A03;
            betterTextView2.setText(strA0k);
            betterTextView2.setVisibility(z ? 8 : 0);
            contextA0B = AbstractC93734aB.A0B(view);
            i8vBHs = c118265hNBG0.BHs();
            if (i8vBHs != null || (ht4A0J = C18N.A0J(i8vBHs, C58462jc.class, -1784134474, 1802654215)) == null) {
                iA00 = ECI.A00(contextA0B, R.attr._name_removed__res_0x7f04023a);
            } else {
                HT4 ht4A0J4 = C18N.A0J(ht4A0J, C58462jc.class, -1829477990, 673781220);
                iA00 = 0;
                if (ht4A0J4 != null) {
                    try {
                        iA00 = Color.parseColor(AbstractC10760Rg.A0N(ht4A0J4.A0t(-1220750365), '#'));
                    } catch (IllegalArgumentException unused) {
                    }
                    if (iA00 == 0) {
                    }
                }
            }
            BetterTextView betterTextView3 = c32238F6v.A01;
            betterTextView3.setTextColor(iA00);
            betterTextView3.setTag(c118265hNBG0.A0o());
        }
        Resources resources = view.getResources();
        if (iA01 == zA0Q) {
            i3 = 2132027547;
            objArr2 = new Object[]{immutableListA012.get(0)};
        } else {
            i3 = 2132027546;
            String strValueOf = String.valueOf(iA01);
            C24750yX.A0F(resources);
            C24750yX.A0G(resources, 0);
            int size = immutableListA012.size();
            if (size <= 0) {
                throw C18N.A0k();
            }
            if (size == zA0Q) {
                i4 = 2132027543;
                objArr = new Object[]{immutableListA012.get(0)};
            } else if (size != 2) {
                i4 = 2132027544;
                objArr = new Object[]{immutableListA012.get(0), immutableListA012.get(zA0Q ? 1 : 0), immutableListA012.get(2)};
            } else {
                i4 = 2132027545;
                objArr = new Object[]{immutableListA012.get(0), immutableListA012.get(zA0Q ? 1 : 0)};
            }
            String string = resources.getString(i4, objArr);
            C24750yX.A0F(string);
            objArr2 = new Object[]{strValueOf, string};
        }
        strA0k = resources.getString(i3, objArr2);
        if (strA0k != null && strA0k.length() != 0) {
            z = false;
        }
        BetterTextView betterTextView22 = c32238F6v.A03;
        betterTextView22.setText(strA0k);
        betterTextView22.setVisibility(z ? 8 : 0);
        contextA0B = AbstractC93734aB.A0B(view);
        i8vBHs = c118265hNBG0.BHs();
        if (i8vBHs != null) {
            iA00 = ECI.A00(contextA0B, R.attr._name_removed__res_0x7f04023a);
        }
        BetterTextView betterTextView32 = c32238F6v.A01;
        betterTextView32.setTextColor(iA00);
        betterTextView32.setTag(c118265hNBG0.A0o());
    }
}
