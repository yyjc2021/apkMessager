package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.TypefaceSpan;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.composer.aibot.event.AiHideComposerBarUpdateEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyLoggingEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplySendEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyTapLoggingEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyTappedFromPreviewEvent;
import com.facebook.xapp.messaging.composer.text.event.AllowFocusOnTextFieldShowingEvent;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.9OY */
/* loaded from: classes5.dex */
public final class C9OY extends C1H4 {
    public static final Set A0C = AbstractC23750vr.A07(C9YZ.A0B, C9YZ.A0C, C9YZ.A0A, C9YZ.A0D, C9YZ.A0E);
    public final Drawable A00;
    public final FbUserSession A01;
    public final C194919Hg A02;
    public final C9HX A03;
    public final EBF A04;
    public final Function1 A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final InterfaceC22548AnS A09;
    public final C51R A0A;
    public final boolean A0B;

    public C9OY(Drawable drawable, FbUserSession fbUserSession, C194919Hg c194919Hg, InterfaceC22548AnS interfaceC22548AnS, C51R c51r, C9HX c9hx, EBF ebf, Function1 function1, boolean z, boolean z2, boolean z3, boolean z4) {
        C18Q.A0W(fbUserSession, c9hx, interfaceC22548AnS);
        AbstractC93744aC.A1L(function1, 8, c194919Hg);
        this.A01 = fbUserSession;
        this.A03 = c9hx;
        this.A09 = interfaceC22548AnS;
        this.A0B = z;
        this.A07 = z2;
        this.A06 = z3;
        this.A04 = ebf;
        this.A05 = function1;
        this.A0A = c51r;
        this.A02 = c194919Hg;
        this.A00 = drawable;
        this.A08 = z4;
    }

    public static final C26T A05(InterfaceC881248q interfaceC881248q, C9OY c9oy, C9HX c9hx, Integer num, Function1 function1, int i) {
        AnonymousClass271 anonymousClass271A0Y;
        C1GB c1gbA2N;
        C1GB c1gbA0X;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        EnumC78663l7 enumC78663l7 = c9hx.A03;
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A0C;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num2, false, 2));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(num != null ? num.intValue() : c9oy.A02.A09);
        C194919Hg c194919Hg = c9oy.A02;
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(c194919Hg.A09);
        C29X c29xA00 = C61682qx.A00(c29xA0d, C0RG.A07, 0, Double.doubleToRawLongBits(c194919Hg.A0A));
        Integer num3 = C0RG.A1G;
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA00, num3, 0, jDoubleToRawLongBits), C0RG.A02, 0, jDoubleToRawLongBits2);
        Integer num4 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(AbstractC165637oT.A0R(c29xA002, num4, 2, true), num4, 100.0f, 0), num3, new C22549AnT(43, function1, c9hx, c9oy), 2);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        if (c194919Hg.A0O) {
            C29X c29xA003 = C61682qx.A00(null, C0RG.A0D, 0, AbstractC165627oS.A0B());
            C41681s6 c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            String str = c9hx.A09;
            long jA0A = AbstractC165637oT.A0A(12.0f);
            int iCsH = c9oy.A09.CsH(C0RG.A0g);
            long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(20.0d);
            Typeface typeface = Typeface.DEFAULT;
            long jA04 = AbstractC165617oR.A04();
            C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V2.A00, str, 0, iCsH);
            AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 1, jA0A);
            AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
            c2imA0Y.A30(null);
            AbstractC165647oU.A16(c2imA0Y, 1, false);
            c2imA0Y.A2Y(AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA04));
            c2imA0Y.A01.A03 = AbstractC165617oR.A02(c2h4A0V2, jDoubleToRawLongBits3);
            c2imA0Y.A2S();
            AbstractC165637oT.A1I(c2imA0Y, false);
            AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y);
            anonymousClass271A0Y = C2H5.A0Y(c41681s6, c2h4A0V2, c29xA003);
        } else {
            anonymousClass271A0Y = null;
        }
        c2h4A0V.A00(anonymousClass271A0Y);
        if (enumC78663l7 != null || c194919Hg.A0N) {
            Integer num5 = C0RG.A00;
            C29X c29xA0Q = AbstractC165647oU.A0Q(null, num5, num4, 100.0f, 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            if (enumC78663l7 != null) {
                C41681s6 c41681s63 = c2h4A0V3.A00;
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s63, 0);
                c49312FhA05.A2T(ImageView.ScaleType.CENTER);
                AbstractC165607oQ.A1O(c41681s63);
                c49312FhA05.A2S(C86N.A00(enumC78663l7, num2, num5));
                c49312FhA05.A1t(AnonymousClass277.END, C8t6.A00(num2));
                AbstractC165607oQ.A1Q(c2h4A0V3, c49312FhA05);
                c1gbA2N = c9oy.A07(c2h4A0V3, c9hx.A0B, i);
            } else {
                c2h4A0V3.A00(c9oy.A07(c2h4A0V3, c9hx.A0B, i));
                C49312Fh c49312FhA052 = C49302Fg.A05(c2h4A0V3.A00, 0);
                c49312FhA052.A2T(ImageView.ScaleType.CENTER);
                c49312FhA052.A2S(c45761zkA0O.A0A(EnumC34131dQ.A1u, c9oy.A09.CsH(C0RG.A0R)));
                c1gbA2N = c49312FhA052.A2N();
            }
            c2h4A0V3.A00(c1gbA2N);
            c1gbA0X = C2H5.A0X(c41681s62, c2h4A0V3, c29xA0Q);
        } else {
            String str2 = c9hx.A0B;
            String str3 = c194919Hg.A0K;
            CharSequence charSequence = str2;
            if (str3 != null) {
                SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(AbstractC10760Rg.A0b(str3, str2, ' '));
                Object typefaceSpan = new TypefaceSpan(AbstractC22351AkC.A00(14));
                int length = str3.length();
                spannableStringBuilderA0A.setSpan(typefaceSpan, 0, length, 33);
                AbstractC165607oQ.A1H(spannableStringBuilderA0A, new TypefaceSpan(AbstractC36434HSp.A00(24)), length + 1, 33);
                charSequence = spannableStringBuilderA0A;
            }
            c1gbA0X = c9oy.A07(c2h4A0V, charSequence, i);
        }
        c2h4A0V.A00(c1gbA0X);
        return C2H5.A09(c41681s6AgU, c2h4A0V, c29xA01);
    }

    public static final C6G4 A06(Drawable drawable, InterfaceC881248q interfaceC881248q, C9OY c9oy) {
        int iCsH;
        C6G4 c6g4A05 = C6G3.A05(interfaceC881248q.AgU());
        c6g4A05.A1s(AnonymousClass277.ALL, 0.0f);
        C194919Hg c194919Hg = c9oy.A02;
        c6g4A05.A2S(c194919Hg.A03);
        c6g4A05.A2i(true);
        c6g4A05.A2U(c194919Hg.A00);
        if (drawable != null) {
            c6g4A05.A01.A09 = drawable;
            return c6g4A05;
        }
        Integer num = c194919Hg.A0F;
        if (num != null) {
            iCsH = num.intValue();
        } else {
            iCsH = c9oy.A09.CsH(c9oy.A0B ? C0RG.A0l : C0RG.A01);
        }
        c6g4A05.A2W(iCsH);
        return c6g4A05;
    }

    private final C2IK A07(InterfaceC881248q interfaceC881248q, CharSequence charSequence, int i) {
        InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
        C194919Hg c194919Hg = this.A02;
        int i2 = c194919Hg.A0C;
        CharSequence charSequenceBjF = interfaceC77103i2A0x.BjF(AbstractC165617oR.A02(interfaceC881248q, Float.floatToRawIntBits(i2 + 2) | 9221683186994511872L), charSequence);
        int i3 = c194919Hg.A0D;
        int i4 = c194919Hg.A0B;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(20.0d);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0h = AbstractC165607oQ.A0h(interfaceC881248q.AgU(), charSequenceBjF, 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(i4);
        AbstractC165627oS.A1M(c2imA0h, interfaceC881248q.BAl(), i3, Float.floatToRawIntBits(i2) | 9221683186994511872L);
        AbstractC165647oU.A0s(typeface, c2imA0h, interfaceC881248q, jA04);
        c2imA0h.A30(null);
        AbstractC165647oU.A16(c2imA0h, i, false);
        AbstractC165637oT.A1H(c2imA0h, interfaceC881248q, jA04);
        c2imA0h.A01.A03 = C2H6.A00(interfaceC881248q.BAl(), jDoubleToRawLongBits);
        c2imA0h.A2S();
        AbstractC165637oT.A1I(c2imA0h, false);
        return AbstractC165607oQ.A0i(null, c2imA0h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList A08(C9OY c9oy, C9HX c9hx, boolean z) {
        InterfaceC872644c aiHideComposerBarUpdateEvent;
        EBF ebf;
        String string;
        QuickReplySendEvent quickReplySendEvent;
        QuickReplySendEvent quickReplySendEvent2;
        int iOrdinal = c9hx.A04.ordinal();
        Integer num = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? C0RG.A1O : C0RG.A0j : C0RG.A0C : C0RG.A0N;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int iIntValue = num.intValue();
        if (iIntValue != 5) {
            String str = c9hx.A0B;
            C51R c51r = c9oy.A0A;
            if (iIntValue != 2) {
                string = c51r != null ? c51r.toString() : null;
                String strValueOf = String.valueOf(c9hx.A01);
                String str2 = c9hx.A08;
                C24750yX.A0G(str, 1);
                QuickReplySendEvent quickReplySendEvent3 = new QuickReplySendEvent();
                quickReplySendEvent3.A03 = str;
                quickReplySendEvent3.A05 = string;
                quickReplySendEvent3.A01 = num;
                quickReplySendEvent3.A04 = strValueOf;
                quickReplySendEvent3.A02 = str2;
                quickReplySendEvent3.A00 = c9hx;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (z) {
                    QuickReplyTappedFromPreviewEvent quickReplyTappedFromPreviewEvent = new QuickReplyTappedFromPreviewEvent();
                    quickReplyTappedFromPreviewEvent.A00 = quickReplySendEvent3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    quickReplySendEvent2 = quickReplyTappedFromPreviewEvent;
                } else {
                    quickReplySendEvent2 = quickReplySendEvent3;
                }
                arrayListA0t.add(quickReplySendEvent2);
                arrayListA0t.add(new QuickReplyTapLoggingEvent(c9hx, c9oy.A06, false, z));
                ebf = c9oy.A04;
                if (ebf != null) {
                    arrayListA0t.add(new QuickReplyLoggingEvent(ebf, "tray_item_tap"));
                }
                return arrayListA0t;
            }
            string = c51r != null ? c51r.toString() : null;
            String str3 = c9hx.A08;
            C24750yX.A0G(str, 1);
            QuickReplySendEvent quickReplySendEvent4 = new QuickReplySendEvent();
            quickReplySendEvent4.A03 = str;
            quickReplySendEvent4.A05 = string;
            quickReplySendEvent4.A01 = num;
            quickReplySendEvent4.A04 = str3;
            quickReplySendEvent4.A02 = str3;
            quickReplySendEvent4.A00 = c9hx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (z) {
                QuickReplyTappedFromPreviewEvent quickReplyTappedFromPreviewEvent2 = new QuickReplyTappedFromPreviewEvent();
                quickReplyTappedFromPreviewEvent2.A00 = quickReplySendEvent4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                quickReplySendEvent = quickReplyTappedFromPreviewEvent2;
            } else {
                quickReplySendEvent = quickReplySendEvent4;
            }
            arrayListA0t.add(quickReplySendEvent);
            aiHideComposerBarUpdateEvent = new AiHideComposerBarUpdateEvent();
        } else {
            arrayListA0t.add(new AiHideComposerBarUpdateEvent());
            arrayListA0t.add(AllowFocusOnTextFieldShowingEvent.A03);
            aiHideComposerBarUpdateEvent = FocusTextEvent.A03;
        }
        arrayListA0t.add(aiHideComposerBarUpdateEvent);
        arrayListA0t.add(new QuickReplyTapLoggingEvent(c9hx, c9oy.A06, false, z));
        ebf = c9oy.A04;
        if (ebf != null) {
        }
        return arrayListA0t;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        return new C81573qV(null, new C22595AoE(this, 8));
    }
}
