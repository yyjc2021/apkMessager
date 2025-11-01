package p000X;

import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.photos.editing.LayerEditText;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IXR extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C40618JLm A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A02;

    public IXR() {
        super("MentionSuggestionHScrollSection");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        Object obj2;
        Object obj3;
        C40224J5n c40224J5n;
        switch (c89744Gn.A01) {
            case -1351902487:
                C4AQ c4aq = c89744Gn.A00.A01;
                User user = (User) c89744Gn.A03[0];
                C40618JLm c40618JLm = ((IXR) c4aq).A01;
                C24750yX.A0G(user, 2);
                if (c40618JLm != null) {
                    C42041JuR c42041JuR = c40618JLm.A00;
                    C42348K4b c42348K4b = c42041JuR.A0o;
                    if (c42348K4b.A0P()) {
                        C38788IZq c38788IZq = (C38788IZq) C42348K4b.A08(c42348K4b, 0);
                        c38788IZq.A04.setText(user.A0a.A00());
                        c38788IZq.A06 = user;
                    } else if (c42348K4b.A0S() && (c40224J5n = ((C38806IaL) C42348K4b.A08(c42348K4b, 0)).A08) != null) {
                        LayerEditText layerEditText = c40224J5n.A01;
                        Editable text = layerEditText.getText();
                        int selectionEnd = layerEditText.getSelectionEnd();
                        int i = selectionEnd - 1;
                        while (true) {
                            if (i >= 0) {
                                if (text.charAt(i) == '@') {
                                    layerEditText.clearComposingText();
                                    SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(text);
                                    for (Object obj4 : spannableStringBuilderA0A.getSpans(i, selectionEnd, C42161Jyg.class)) {
                                        spannableStringBuilderA0A.removeSpan(obj4);
                                    }
                                    String strReplace = user.A0a.A00().replace(' ', '\u00a0');
                                    spannableStringBuilderA0A.replace(i + 1, selectionEnd, (CharSequence) AbstractC10760Rg.A0Z(strReplace, " "));
                                    C42161Jyg c42161Jyg = new C42161Jyg();
                                    c42161Jyg.A03 = user;
                                    c42161Jyg.A01 = AbstractC36435HSq.A0Y();
                                    c42161Jyg.A02 = new TextPaint();
                                    c42161Jyg.A00 = 1;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    int iA06 = AbstractC22358AkJ.A06(strReplace) + i + 1;
                                    spannableStringBuilderA0A.setSpan(c42161Jyg, i, iA06, 33);
                                    int i2 = 0;
                                    while (true) {
                                        LayerEditText layerEditText2 = c40224J5n.A01;
                                        if (i2 < layerEditText2.getLineCount()) {
                                            Layout layout = layerEditText2.getLayout();
                                            Preconditions.checkNotNull(layout);
                                            int lineStart = layout.getLineStart(i2);
                                            Layout layout2 = layerEditText2.getLayout();
                                            Preconditions.checkNotNull(layout2);
                                            int lineEnd = layout2.getLineEnd(i2);
                                            if (lineStart < i) {
                                                Object[] spans = spannableStringBuilderA0A.getSpans(lineStart, lineEnd, C42162Jyh.class);
                                                for (Object obj5 : spans) {
                                                    spannableStringBuilderA0A.removeSpan(obj5);
                                                }
                                                spannableStringBuilderA0A.setSpan(new C42162Jyh(), lineStart, lineStart + 1, 17);
                                                i2++;
                                            }
                                        }
                                    }
                                    layerEditText.setText(spannableStringBuilderA0A);
                                    layerEditText.setSelection(iA06 + 1);
                                } else {
                                    i--;
                                }
                            }
                        }
                    }
                    if (c42041JuR.A0o.A0P()) {
                        c42041JuR.A0h();
                        return null;
                    }
                }
                return null;
            case 239257522:
                C2QO c2qo = (C2QO) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C44101wk c44101wk = (C44101wk) c1gf.A00;
                User user2 = (User) c2qo.A01;
                int i3 = c2qo.A00;
                FbUserSession fbUserSession = ((IXR) c4aq2).A00;
                AbstractC93764aE.A13(c44101wk, fbUserSession, user2);
                C2Q5 c2q5 = new C2Q5();
                C89744Gn c89744GnA0F = AbstractC90174Ip.A0F(c44101wk, IXR.class, "MentionSuggestionHScrollSection", AnonymousClass001.A1a(user2, i3), -1351902487);
                C24248Bcj c24248Bcj = new C24248Bcj();
                c24248Bcj.A00 = fbUserSession;
                c24248Bcj.A02 = user2;
                c24248Bcj.A01 = c89744GnA0F;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC22354AkF.A0d(c24248Bcj, c2q5);
            case 851046848:
                C82803sj c82803sj = (C82803sj) obj;
                obj2 = c82803sj.A01;
                obj3 = c82803sj.A00;
                break;
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                obj2 = c2qd.A01;
                obj3 = c2qd.A00;
                break;
            default:
                return null;
        }
        C18P.A1I(obj2, obj3);
        return Boolean.valueOf(obj2.equals(obj3));
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A02;
        AbstractC93754aD.A1K(c44101wk, immutableList);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, immutableList);
        c2q1A0U.A05(AbstractC90174Ip.A0C(c44101wk, IXR.class, "MentionSuggestionHScrollSection"));
        c2q1A0U.A04(AbstractC90174Ip.A0A(c44101wk, IXR.class, "MentionSuggestionHScrollSection"));
        c2q1A0U.A03(AbstractC90174Ip.A0B(c44101wk, IXR.class, "MentionSuggestionHScrollSection"));
        c45131yYA0W.A00(c2q1A0U);
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                IXR ixr = (IXR) abstractC874845h;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = ixr.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                ImmutableList immutableList = this.A02;
                ImmutableList immutableList2 = ixr.A02;
                if (immutableList != null) {
                    if (!immutableList.equals(immutableList2)) {
                        return false;
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
                C40618JLm c40618JLm = this.A01;
                C40618JLm c40618JLm2 = ixr.A01;
                if (c40618JLm != null) {
                    if (!c40618JLm.equals(c40618JLm2)) {
                        return false;
                    }
                } else if (c40618JLm2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
