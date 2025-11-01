package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.BackgroundColorSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.tagging.model.TaggingProfile;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hji, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37164Hji extends BackgroundColorSpan implements InterfaceC44467Kx9 {
    public static final String A0C = AbstractC10760Rg.A0Z(String.valueOf('\u200e'), String.valueOf('\u200b'));
    public int A00;
    public int A01;
    public Context A02;
    public FbUserSession A03;
    public C0M4 A04;
    public InterfaceC90164Io A05;
    public TaggingProfile A06;
    public CharSequence A07;
    public ArrayList A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public C37164Hji(Context context, FbUserSession fbUserSession, TaggingProfile taggingProfile, CharSequence charSequence, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        InterfaceC09250Jq interfaceC09250JqA01;
        super(z2 ? i2 : 0);
        this.A04 = AbstractC36436HSr.A0c();
        this.A03 = fbUserSession;
        this.A01 = i;
        this.A00 = i2;
        this.A0B = z;
        this.A0A = z3;
        this.A09 = z4;
        this.A06 = taggingProfile;
        this.A08 = AnonymousClass001.A0t();
        this.A02 = context;
        this.A05 = C1CO.A08();
        this.A07 = charSequence;
        if (taggingProfile.A04 == null && (interfaceC09250JqA01 = ((C51155Ol7) C272118f.A01(99493)).A01("invalid_mention_profile_type", "MetionSpan")) != null) {
            interfaceC09250JqA01.A8c("datasource", taggingProfile.A09);
            interfaceC09250JqA01.A8b("id", taggingProfile.A01);
            interfaceC09250JqA01.A8c("type", taggingProfile.A0H);
            interfaceC09250JqA01.report();
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static int A00(Editable editable, C41607JkN c41607JkN, C37164Hji c37164Hji, boolean z) {
        int i;
        int spanEnd = editable.getSpanEnd(c41607JkN);
        InterfaceC90164Io interfaceC90164Io = c37164Hji.A05;
        return (interfaceC90164Io == null || (((i = spanEnd + (-1)) < 0 || i >= editable.length() || !((editable.charAt(i) == ' ' || editable.charAt(i) == '\n') && C18N.A1X(interfaceC90164Io, 36312943471761547L))) && !(z && C18N.A1X(interfaceC90164Io, 36312943472613516L)))) ? spanEnd : i;
    }

    public static C37182Hk0 A01(C37164Hji c37164Hji) {
        boolean z = c37164Hji.A0B;
        int i = C01892.fb_ic_app_whatsapp_outline_20;
        if (z) {
            i = C01892.fb_ic_app_whatsapp_outline_24;
        }
        Drawable drawableA02 = ((C45801zo) c37164Hji.A04.get()).A02(i, AbstractC22353AkE.A03(c37164Hji.A02, c37164Hji.A01 == -1 ? EnumC41571rt.A1Z : EnumC41571rt.A1X));
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.getPaint().setColor(c37164Hji.A00);
        LayerDrawable layerDrawableA0F = AbstractC22358AkJ.A0F(shapeDrawable, drawableA02);
        Rect rect = new Rect(0, 0, drawableA02.getIntrinsicWidth(), drawableA02.getIntrinsicHeight());
        layerDrawableA0F.setBounds(rect);
        shapeDrawable.setBounds(rect);
        drawableA02.setBounds(rect);
        return new C37182Hk0(layerDrawableA0F);
    }

    public static void A02(Editable editable, C37164Hji c37164Hji, C37182Hk0 c37182Hk0, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) A0C);
        int iA06 = AbstractC22358AkJ.A06(spannableStringBuilder.toString());
        if (editable.charAt(i) == '\u200e' && editable.charAt(i + 1) == '\u200b' && A04(c37164Hji.A06.A04)) {
            editable.setSpan(c37182Hk0, i, iA06 + i, 33);
        }
    }

    public static boolean A03(Editable editable, C37164Hji c37164Hji) {
        ArrayList arrayList = c37164Hji.A08;
        if (arrayList.size() >= 2 && (c37164Hji.A06.A04 != TaggingProfile.Type.PAGE_WHATSAPP_NUMBER || arrayList.size() != 2)) {
            int spanEnd = editable.getSpanEnd(arrayList.get(0));
            int i = 1;
            while (true) {
                ArrayList arrayList2 = c37164Hji.A08;
                if (i >= arrayList2.size()) {
                    break;
                }
                int spanStart = editable.getSpanStart(arrayList2.get(i));
                if (spanStart < 0 || spanStart >= editable.length() || spanEnd < 0 || spanEnd >= editable.length() || editable.charAt(spanEnd) != ' ' || spanStart - spanEnd != 1) {
                    break;
                }
                spanEnd = editable.getSpanEnd(c37164Hji.A08.get(i));
                i++;
            }
            return false;
        }
        return true;
    }

    public static boolean A04(TaggingProfile.Type type) {
        return type == TaggingProfile.Type.PAGE_WHATSAPP_NUMBER && C18N.A1X(C1CO.A08(), 36320000096616327L);
    }

    public String A05() {
        TaggingProfile.Type type = this.A06.A04;
        if (type == null) {
            return null;
        }
        int iOrdinal = type.ordinal();
        return iOrdinal != 4 ? iOrdinal != 9 ? iOrdinal != 13 ? iOrdinal != 14 ? "User" : "PageWhatsAppNumber" : "Hashtag" : "Group" : "Page";
    }

    public void A06(Editable editable, int i, int i2) {
        this.A08 = AnonymousClass001.A0t();
        String string = editable.toString();
        boolean zIsLowerCase = false;
        for (int i3 = 0; i3 < string.length() && !(zIsLowerCase = Character.isLowerCase(string.charAt(i3))); i3++) {
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((Object) this.A07);
        String strA0e = AnonymousClass001.A0e(this.A06.A05.A00(), sbA0k);
        if (!zIsLowerCase) {
            strA0e = strA0e.toUpperCase(AbstractC36440HSv.A0J().A04());
        }
        int length = 0;
        for (String str : strA0e.split(" ")) {
            int length2 = i + length + str.length();
            if (length2 > i2) {
                return;
            }
            C41607JkN c41607JkN = new C41607JkN(this, this, str);
            int i4 = i + length;
            int i5 = 17;
            if (this.A08.size() == 0) {
                i5 = 33;
            }
            editable.setSpan(c41607JkN, i4, length2, i5);
            this.A08.add(c41607JkN);
            length += str.length() + 1;
        }
    }

    @Override // p000X.InterfaceC44467Kx9
    public int Am6(Editable editable) {
        ArrayList arrayList = this.A08;
        if (arrayList.isEmpty()) {
            return -1;
        }
        return editable.getSpanEnd(arrayList.get(ECF.A06(arrayList)));
    }

    @Override // p000X.InterfaceC44467Kx9
    public int BF8(Editable editable) {
        ArrayList arrayList = this.A08;
        if (arrayList.isEmpty()) {
            return -1;
        }
        return editable.getSpanStart(arrayList.get(0));
    }

    @Override // android.text.style.BackgroundColorSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.A01);
        textPaint.setUnderlineText(this.A0B);
        if (this.A0A) {
            textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        textPaint.setFakeBoldText(this.A09);
    }
}
