package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ParagraphStyle;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbui.widget.text.ImageWithTextView;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.inboxads.common.InboxAdsImage;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.messaging.business.inboxads.mediaviewer.GalleryItemView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Htt */
/* loaded from: classes8.dex */
public final class C37620Htt extends C0X5 {
    public FbUserSession A00;
    public JLS A01;
    public List A02;

    @Override // p000X.C0X5
    public int A0D() {
        return this.A02.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.text.Spannable] */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.text.SpannableString, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r21v0, types: [android.view.View, android.view.ViewGroup] */
    @Override // p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        ?? ValueOf;
        int length;
        Integer num;
        List list = this.A02;
        if (list == null) {
            return AnonymousClass001.A0S();
        }
        FbUserSession fbUserSession = this.A00;
        Context context = viewGroup.getContext();
        C39241IkE c39241IkE = new C39241IkE(context);
        c39241IkE.A02 = (C37855Hyu) AbstractC272018e.A07(context, 114913);
        c39241IkE.A03 = (InboxAdsMediaInfo) list.get(i);
        Integer num2 = C0RG.A00;
        c39241IkE.A07 = num2;
        c39241IkE.setContentView(C01932._name_removed__res_0x7f1e02a1);
        c39241IkE.A01 = new GestureDetector(c39241IkE.getContext(), new C37210HkS(fbUserSession, c39241IkE));
        InboxAdsImage inboxAdsImage = c39241IkE.A03.A05;
        if (inboxAdsImage != null) {
            String string = inboxAdsImage.A00().toString();
            c39241IkE.A04 = (GalleryItemView) AbstractC07540Bh.A02(c39241IkE, R.id._name_removed__res_0x7f0b114a);
            InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(string, null);
            GalleryItemView galleryItemView = c39241IkE.A04;
            C24750yX.A0G(galleryItemView, 1);
            C111895Mg c111895Mg = new C111895Mg(new C42434K7k(galleryItemView));
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A0C = new C37098HiV();
            c111895Mg.A02 = InterfaceC84623wX.A05;
            c111895Mg.A04.A02 = 2.0f;
            ((HTF) c53gA0E).A01 = c111895Mg;
            GalleryItemView galleryItemView2 = c39241IkE.A04;
            galleryItemView2.A01 = c111895Mg;
            galleryItemView2.A00 = c39241IkE.A01;
            C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
            CallerContext callerContext = C39241IkE.A08;
            C24750yX.A0G(interfaceC162197iLA02, 0);
            AbstractC33491c8.A02(galleryItemView2, null, c53fA0G, interfaceC162197iLA02, callerContext);
            if (c39241IkE.A07 == C0RG.A0C) {
                c39241IkE.A04.setAlpha(0.6f);
            }
        }
        c39241IkE.A06 = AbstractC93764aE.A0P(c39241IkE, R.id._name_removed__res_0x7f0b0696);
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(c39241IkE.A03.A0G);
        String string2 = c39241IkE.getResources().getString(2132026179);
        C24750yX.A0G(string2, 4);
        C37171Hjp c37171Hjp = new C37171Hjp();
        c37171Hjp.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int length2 = spannableStringBuilderA0A.length();
        SpannableString spannableStringValueOf = SpannableString.valueOf(string2);
        int length3 = string2.length();
        spannableStringValueOf.setSpan(c37171Hjp, 0, length3, 33);
        int length4 = spannableStringBuilderA0A.length();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length4) {
                if (length2 > 140) {
                    String strA05 = C24750yX.A05(spannableStringBuilderA0A.toString(), 0, 140);
                    int length5 = strA05.length() - 1;
                    int i4 = 0;
                    boolean z = false;
                    while (i4 <= length5) {
                        int i5 = length5;
                        if (!z) {
                            i5 = i4;
                        }
                        boolean zA1K = AbstractC93764aE.A1K(strA05, i5);
                        if (z) {
                            if (!zA1K) {
                                break;
                            }
                            length5--;
                        } else if (zA1K) {
                            i4++;
                        } else {
                            z = true;
                        }
                    }
                    length = AbstractC93754aD.A0o(length5, i4, strA05).length();
                    if (length3 + length >= length2) {
                    }
                }
                ValueOf = 0;
            } else {
                if (spannableStringBuilderA0A.charAt(i2) == '\n' && (i3 = i3 + 1) >= 3) {
                    length = Math.min(i2, 140);
                    break;
                }
                i2++;
            }
        }
        ValueOf = SpannableString.valueOf(TextUtils.concat(AbstractC40472JFr.A00(length, spannableStringBuilderA0A), "", "...", " ", spannableStringValueOf));
        C24750yX.A0C(ValueOf);
        C09U c09uA00 = C09T.A00(ValueOf.getSpans(0, ValueOf.length(), ParagraphStyle.class));
        while (c09uA00.hasNext()) {
            Object next = c09uA00.next();
            int spanEnd = ValueOf.getSpanEnd(next);
            int length6 = ValueOf.length();
            while (spanEnd < length6 && ValueOf.charAt(spanEnd) != '\n') {
                spanEnd++;
            }
            ValueOf.setSpan(next, ValueOf.getSpanStart(next), spanEnd, ValueOf.getSpanFlags(next));
        }
        c39241IkE.A00 = ValueOf;
        if (c39241IkE.A07 != C0RG.A0C) {
            if (ValueOf == 0) {
                num = num2;
            } else {
                spannableStringBuilderA0A = ValueOf;
                num = C0RG.A01;
            }
            c39241IkE.A07 = num;
        }
        c39241IkE.A06.setText(spannableStringBuilderA0A);
        if (c39241IkE.A07 != num2) {
            K09.A01(c39241IkE.A06, c39241IkE, 40);
        }
        ImageWithTextView imageWithTextView = (ImageWithTextView) AbstractC07540Bh.A02(c39241IkE, R.id._name_removed__res_0x7f0b060f);
        if (!C65H.A00(c39241IkE.A03) || c39241IkE.A03.A04 == null) {
            imageWithTextView.setVisibility(8);
        } else {
            if (!C18N.A1X(C1CO.A08(), 36310731569497368L)) {
                imageWithTextView.A04(false);
            }
            imageWithTextView.setVisibility(0);
            AdCallToAction adCallToAction = c39241IkE.A03.A04;
            imageWithTextView.setText(adCallToAction != null ? adCallToAction.A00() : "");
            K09.A01(imageWithTextView, c39241IkE, 41);
            AbstractC36435HSq.A1S(imageWithTextView);
        }
        c39241IkE.A05 = new C40719JPm(this, i);
        c39241IkE.setTag(AbstractC10760Rg.A0Z("InboxAdsMediaViewerGalleryPagerTag", Integer.toString(i)));
        viewGroup.addView(c39241IkE);
        return c39241IkE;
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        viewGroup.removeView((View) obj);
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        return view == obj;
    }
}
