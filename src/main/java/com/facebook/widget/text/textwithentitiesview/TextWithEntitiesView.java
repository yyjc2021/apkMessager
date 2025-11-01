package com.facebook.widget.text.textwithentitiesview;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.model.GraphQLEntity;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.orca.R$color.C01872;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36439HSu;
import p000X.AbstractC41008Jaf;
import p000X.AbstractC43441vY;
import p000X.AbstractC879047q;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C37159Hjd;
import p000X.C37160Hje;
import p000X.C37420HqL;
import p000X.C37871HzL;
import p000X.C39251IkV;
import p000X.C39252IkW;
import p000X.C39265Iku;
import p000X.C39266Ikv;
import p000X.C40924JYd;
import p000X.C41662JlL;
import p000X.C4GG;
import p000X.C56523SCf;
import p000X.C56524SCg;
import p000X.C58462jc;
import p000X.ECF;
import p000X.ECG;
import p000X.EnumC40034Iz0;
import p000X.HT4;
import p000X.HZX;
import p000X.InterfaceC44354KvH;
import p000X.InterfaceC50589Ob5;
import p000X.J08;
import p000X.J5J;
import p000X.SCV;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class TextWithEntitiesView extends BetterTextView implements CallerContextable {
    public C37159Hjd A00;
    public C0M4 A01;
    public C0M4 A02;
    public boolean A03;
    public int A04;
    public C39251IkV A05;
    public final int A06;
    public static final Comparator A08 = new HZX(8);
    public static final CallerContext A07 = CallerContext.A06(TextWithEntitiesView.class);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextWithEntitiesView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A02 = AbstractC36439HSu.A0Q();
        this.A01 = C271818c.A00(115043);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2R);
        typedArrayObtainStyledAttributes.getColor(2, getCurrentTextColor());
        this.A04 = AbstractC36437HSs.A0A(getContext(), typedArrayObtainStyledAttributes, C01872._name_removed__res_0x7f18019c, 0);
        this.A06 = typedArrayObtainStyledAttributes.getInt(1, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void A00(Spannable spannable, TextWithEntitiesView textWithEntitiesView, int i, int i2) {
        spannable.setSpan(new ForegroundColorSpan(textWithEntitiesView.A04), i, i2, 18);
        int i3 = textWithEntitiesView.A06;
        if (i3 >= 0) {
            spannable.setSpan(new StyleSpan(i3), i, i2, 18);
        }
    }

    public void A01() {
        C39251IkV c39251IkV = new C39251IkV(this);
        ((C37420HqL) c39251IkV).A02 = true;
        ((C37420HqL) c39251IkV).A00 = this;
        ((C37420HqL) c39251IkV).A01 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((C39252IkW) c39251IkV).A00 = this;
        c39251IkV.A00 = this;
        C37420HqL.A04 = -1;
        ((C37420HqL) c39251IkV).A02 = false;
        this.A05 = c39251IkV;
        C0AH.A0B(this, c39251IkV);
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x00fd  */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(FbUserSession fbUserSession, GraphQLTextWithEntities graphQLTextWithEntities, float f) {
        SCV scvA0Y;
        String strA0T;
        int iOffsetByCodePoints;
        int iOffsetByCodePoints2;
        GraphQLEntity graphQLEntityA0W;
        CharSequence charSequenceA0T = graphQLTextWithEntities.A0T(3556653);
        if (AbstractC29281Ij.A0A(charSequenceA0T)) {
            C37159Hjd c37159Hjd = this.A00;
            if (c37159Hjd != null) {
                if (this == c37159Hjd.A01) {
                    c37159Hjd.A01 = null;
                }
                c37159Hjd.A01();
            }
            this.A00 = null;
            setText(charSequenceA0T);
            return;
        }
        C37871HzL c37871HzL = new C37871HzL(charSequenceA0T);
        C4GG it = graphQLTextWithEntities.A0X().iterator();
        while (it.hasNext()) {
            C56524SCg c56524SCg = (C56524SCg) it.next();
            try {
                int iA0F = c56524SCg.A0F(-1019779949);
                int iA0F2 = c56524SCg.A0F(-1106363674);
                try {
                    iOffsetByCodePoints = Character.offsetByCodePoints(charSequenceA0T, 0, iA0F);
                    iOffsetByCodePoints2 = Character.offsetByCodePoints(charSequenceA0T, iOffsetByCodePoints, iA0F2) - iOffsetByCodePoints;
                    graphQLEntityA0W = c56524SCg.A0W();
                } catch (IndexOutOfBoundsException unused) {
                    throw new J08();
                }
            } catch (J08 e) {
                C18960nH.A0J("TextWithEntitiesView", e.getMessage(), e);
            }
            if (graphQLEntityA0W != null) {
                String strA0T2 = graphQLEntityA0W.A0T(116079);
                if (!Platform.stringIsNullOrEmpty(strA0T2)) {
                    int i = iOffsetByCodePoints + iOffsetByCodePoints2;
                    c37871HzL.setSpan(new C39266Ikv(this, strA0T2), iOffsetByCodePoints, i, 18);
                    A00(c37871HzL, this, iOffsetByCodePoints, i);
                    c37871HzL.setSpan(new ForegroundColorSpan(getLinkTextColors().getDefaultColor()), iOffsetByCodePoints, i, 18);
                }
            }
            A00(c37871HzL, this, iOffsetByCodePoints, iOffsetByCodePoints + iOffsetByCodePoints2);
        }
        C37160Hje c37160Hje = C37160Hje.A00;
        if (c37160Hje == null) {
            c37160Hje = new C37160Hje();
            C37160Hje.A00 = c37160Hje;
        }
        setMovementMethod(c37160Hje);
        C4GG it2 = graphQLTextWithEntities.A0N(-288113398, C56523SCf.class, -1165848237).iterator();
        while (it2.hasNext()) {
            BaseModelWithTree baseModelWithTree = (BaseModelWithTree) it2.next();
            try {
                C40924JYd c40924JYdA01 = AbstractC41008Jaf.A01(charSequenceA0T, baseModelWithTree.A0F(-1019779949), baseModelWithTree.A0F(-1106363674));
                int i2 = c40924JYdA01.A01;
                int i3 = i2 + c40924JYdA01.A00;
                EnumC40034Iz0 enumC40034Iz0 = (EnumC40034Iz0) baseModelWithTree.A0P(EnumC40034Iz0.A03, 728566923);
                if (enumC40034Iz0 != null) {
                    int iOrdinal = enumC40034Iz0.ordinal();
                    int i4 = 1;
                    if (iOrdinal != 2) {
                        i4 = 2;
                        if (iOrdinal != 15) {
                            i4 = 0;
                        }
                    }
                    c37871HzL.setSpan(new StyleSpan(i4), i2, i3, 18);
                }
            } catch (J08 e2) {
                C18960nH.A0J("TextWithEntitiesView", e2.getMessage(), e2);
            }
        }
        TreeSet treeSet = new TreeSet(C41662JlL.A01);
        int i5 = (int) f;
        C4GG it3 = graphQLTextWithEntities.A0W().iterator();
        while (it3.hasNext()) {
            BaseModelWithTree baseModelWithTree2 = (BaseModelWithTree) it3.next();
            C56524SCg c56524SCg2 = (C56524SCg) baseModelWithTree2.A0M(C56524SCg.class, -1473853826, 1413379967);
            if (c56524SCg2 != null && (scvA0Y = c56524SCg2.A0Y(100313435)) != null && (strA0T = scvA0Y.A0T(116076)) != null) {
                try {
                    C40924JYd c40924JYdA012 = AbstractC41008Jaf.A01(charSequenceA0T, baseModelWithTree2.A0F(-1019779949), baseModelWithTree2.A0F(-1106363674));
                    Uri uriA04 = C0C4.A04(strA0T);
                    int iA0F3 = scvA0Y.A0F(113126854);
                    int iA0F4 = scvA0Y.A0F(-1221029593);
                    if (iA0F3 <= 0 || iA0F4 <= 0) {
                        iA0F3 = -1;
                    } else if (i5 != iA0F4) {
                        iA0F3 = (iA0F3 * i5) / iA0F4;
                    }
                    C24750yX.A0G(uriA04, 1);
                    J5J j5j = new J5J();
                    j5j.A02 = uriA04;
                    j5j.A03 = c40924JYdA012;
                    j5j.A01 = iA0F3;
                    j5j.A00 = i5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    treeSet.add(j5j);
                } catch (J08 e3) {
                    C18960nH.A0J("TextWithEntitiesView", e3.getMessage(), e3);
                }
            }
        }
        Iterator it4 = treeSet.iterator();
        while (it4.hasNext()) {
            J5J j5j2 = (J5J) it4.next();
            C41662JlL c41662JlL = (C41662JlL) this.A01.get();
            CallerContext callerContext = A07;
            AbstractC93754aD.A1K(fbUserSession, j5j2);
            Uri uri = j5j2.A02;
            int i6 = j5j2.A01;
            int i7 = j5j2.A00;
            C40924JYd c40924JYd = j5j2.A03;
            C24750yX.A0G(c40924JYd, 6);
            c41662JlL.A00(uri, fbUserSession, callerContext, c40924JYd, null, c37871HzL, i6, i7, 1, true);
        }
        setText(c37871HzL);
        this.A00 = c37871HzL;
        if (this.A03) {
            c37871HzL.A02(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A03(InterfaceC50589Ob5 interfaceC50589Ob5, InterfaceC44354KvH interfaceC44354KvH) {
        C37160Hje c37160Hje;
        HT4 ht4 = (HT4) interfaceC50589Ob5;
        ImmutableList immutableListA0c = ht4.A0c(-938283306, C58462jc.class, -378253412);
        if (immutableListA0c.isEmpty()) {
            setText(ht4.A0k());
            c37160Hje = null;
        } else {
            String strA0k = ht4.A0k();
            SpannableString spannableStringValueOf = SpannableString.valueOf(strA0k);
            ArrayList arrayListA0v = AnonymousClass001.A0v(immutableListA0c);
            Collections.sort(arrayListA0v, A08);
            Iterator it = arrayListA0v.iterator();
            while (it.hasNext()) {
                C58462jc c58462jcA0S = ECF.A0S(it);
                C58462jc c58462jcA0K = C18N.A0K(c58462jcA0S, -1298275357, 2012351341);
                if (c58462jcA0K != null && c58462jcA0K.getTypeName() != null) {
                    try {
                        C40924JYd c40924JYdA01 = AbstractC41008Jaf.A01(strA0k, ECG.A02(c58462jcA0S), ECG.A01(c58462jcA0S));
                        int i = c40924JYdA01.A01;
                        int i2 = i + c40924JYdA01.A00;
                        C39265Iku c39265Iku = new C39265Iku();
                        c39265Iku.A01 = interfaceC44354KvH;
                        c39265Iku.A00 = c58462jcA0K;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        spannableStringValueOf.setSpan(c39265Iku, i, i2, 18);
                        A00(spannableStringValueOf, this, i, i2);
                    } catch (J08 e) {
                        C18960nH.A0J("TextWithEntitiesView", e.getMessage(), e);
                    }
                }
            }
            setText(spannableStringValueOf);
            c37160Hje = C37160Hje.A00;
            if (c37160Hje == null) {
                c37160Hje = new C37160Hje();
                C37160Hje.A00 = c37160Hje;
            }
        }
        setMovementMethod(c37160Hje);
    }

    @Override // com.facebook.widget.text.BetterTextView, com.facebook.resources.p103ui.FbTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1822698873);
        super.onAttachedToWindow();
        this.A03 = true;
        C37159Hjd c37159Hjd = this.A00;
        if (c37159Hjd != null) {
            c37159Hjd.A02(this);
        }
        C0DX.A0C(-1453411180, iA06);
    }

    @Override // com.facebook.widget.text.BetterTextView, com.facebook.resources.p103ui.FbTextView, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1016064172);
        this.A03 = false;
        C37159Hjd c37159Hjd = this.A00;
        if (c37159Hjd != null) {
            if (this == c37159Hjd.A01) {
                c37159Hjd.A01 = null;
            }
            c37159Hjd.A01();
        }
        super.onDetachedFromWindow();
        C0DX.A0C(1063532413, iA06);
    }

    @Override // com.facebook.widget.text.BetterTextView, android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        this.A03 = true;
        C37159Hjd c37159Hjd = this.A00;
        if (c37159Hjd != null) {
            c37159Hjd.A02(this);
        }
    }

    @Override // com.facebook.widget.text.BetterTextView, android.view.View
    public void onStartTemporaryDetach() {
        this.A03 = false;
        C37159Hjd c37159Hjd = this.A00;
        if (c37159Hjd != null) {
            if (this == c37159Hjd.A01) {
                c37159Hjd.A01 = null;
            }
            c37159Hjd.A01();
        }
        super.onStartTemporaryDetach();
    }

    @Override // com.facebook.widget.text.BetterTextView, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C24750yX.A0G(charSequence, 0);
        super.onTextChanged(charSequence, i, i2, i3);
        C37159Hjd c37159Hjd = this.A00;
        if (c37159Hjd != null) {
            if (this == c37159Hjd.A01) {
                c37159Hjd.A01 = null;
            }
            c37159Hjd.A01();
        }
        this.A00 = null;
    }

    @Override // com.facebook.widget.text.BetterTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(1628336431);
        if (this.A05 != null) {
            if (getLayout() == null) {
                C0DX.A0B(92433979, iA05);
                return false;
            }
            if (AbstractC879047q.A00(getContext()) && motionEvent.getAction() != 1) {
                this.A05.A0r();
            }
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-599668142, iA05);
        return zOnTouchEvent;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        C39251IkV c39251IkV = this.A05;
        if (c39251IkV == null || i != 16) {
            return super.performAccessibilityAction(i, bundle);
        }
        c39251IkV.A0r();
        return true;
    }

    public TextWithEntitiesView(Context context) {
        this(context, null, 0);
    }

    public TextWithEntitiesView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
