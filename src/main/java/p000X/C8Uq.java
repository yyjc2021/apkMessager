package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.BitSet;

/* renamed from: X.8Uq, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8Uq extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC10740Re A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC182638if A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C177408Us A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC28011By A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC30148EAi A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C53062Yh A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    public C8Uq() {
        super("ContextBannerComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01e2  */
    /* JADX WARN: Type inference failed for: r0v45, types: [X.3i2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.text.Spannable, android.text.SpannableStringBuilder] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        String string;
        boolean booleanValue;
        InterfaceC182638if interfaceC182638if = this.A04;
        InterfaceC78183kB interfaceC78183kB = this.A0D;
        C53062Yh c53062Yh = this.A0B;
        ThreadKey threadKey = this.A08;
        ThreadSummary threadSummary = this.A09;
        final User user = this.A0C;
        Capabilities capabilities = this.A0E;
        EnumC28011By enumC28011By = this.A07;
        InterfaceC187048r6 interfaceC187048r6 = this.A06;
        final C0X0 c0x0 = this.A02;
        C0X0 c0x02 = this.A01;
        final FbUserSession fbUserSession = this.A03;
        boolean z = this.A0G;
        boolean z2 = this.A0H;
        String str = this.A0F;
        C177408Us c177408Us = this.A05;
        InterfaceC30148EAi interfaceC30148EAi = this.A0A;
        AbstractC10740Re abstractC10740Re = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 12);
        final C8V7 c8v7 = (C8V7) AbstractC272018e.A05(66597);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        if (interfaceC182638if == null) {
            C24750yX.A0F(interfaceC182638if);
        }
        C24750yX.A0G(interfaceC182638if, 4);
        ?? spannableStringBuilder = "";
        if (!ThreadKey.A0k(threadKey)) {
            C125465vQ c125465vQ = c8v7.A00;
            C24750yX.A0F(c53062Yh);
            string = c125465vQ.A01(c53062Yh, 3).toString();
            if (string != null) {
            }
            C8VA c8va = new C8VA(c41681s6, new C8V9());
            C8V9 c8v9 = c8va.A01;
            c8v9.A0E = spannableStringBuilder;
            BitSet bitSet = c8va.A02;
            bitSet.set(12);
            c8v9.A04 = interfaceC182638if;
            bitSet.set(2);
            if (interfaceC78183kB == null) {
                C24750yX.A0F(interfaceC78183kB);
            }
            c8v9.A0C = interfaceC78183kB;
            bitSet.set(10);
            if (threadKey == null) {
                C24750yX.A0F(threadKey);
            }
            c8v9.A08 = threadKey;
            bitSet.set(8);
            c8v9.A09 = threadSummary;
            bitSet.set(9);
            c8v9.A0B = user;
            bitSet.set(7);
            if (capabilities == null) {
                C24750yX.A0F(capabilities);
            }
            c8v9.A0D = capabilities;
            bitSet.set(0);
            if (enumC28011By == null) {
                C24750yX.A0F(enumC28011By);
            }
            c8v9.A07 = enumC28011By;
            bitSet.set(4);
            if (interfaceC187048r6 == null) {
                C24750yX.A0F(interfaceC187048r6);
            }
            c8v9.A06 = interfaceC187048r6;
            bitSet.set(11);
            c8v9.A05 = c177408Us;
            if (c0x0 == null) {
                C24750yX.A0F(c0x0);
            }
            c8v9.A02 = c0x0;
            bitSet.set(5);
            if (c0x02 == null) {
                C24750yX.A0F(c0x02);
            }
            c8v9.A01 = c0x02;
            bitSet.set(1);
            c8v9.A0G = z;
            c8v9.A0H = z2;
            c8v9.A0F = str;
            c8v9.A0A = interfaceC30148EAi;
            bitSet.set(6);
            c8v9.A03 = fbUserSession;
            bitSet.set(3);
            c8v9.A00 = abstractC10740Re;
            AbstractC88894Cm.A05(bitSet, c8va.A03, 13);
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c8va.A0D();
            }
            return c8v9;
        }
        string = "";
        if (string.length() != 0) {
            spannableStringBuilder = new SpannableStringBuilder(string);
            ((InterfaceC77103i2) c8v7.A03.A00.get()).A6A(spannableStringBuilder);
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (threadSummary != null && threadSummary.A1B.size() <= 2 && ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36319793939562153L)) {
                booleanValue = C8V7.A00(threadSummary, user);
            } else if (interfaceC182638if instanceof C85T) {
                booleanValue = ((C85T) interfaceC182638if).A00.getBooleanValue(1565553213);
            } else if (interfaceC182638if instanceof C8V8) {
                booleanValue = ((C8V8) interfaceC182638if).A03;
            }
            if (booleanValue) {
                Drawable drawableA0A = c8v7.A01.A0A(EnumC34131dQ.A0x, AbstractC93754aD.A0Y(context).BMz());
                C24750yX.A0F(drawableA0A);
                HT1 ht1 = c8v7.A05;
                float f = ht1.getDisplayMetrics().density;
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawableA0A});
                layerDrawable.setLayerInset(0, 0, Math.round(2.0f * f), 0, Math.round((-2.0f) * f));
                spannableStringBuilder.append("\u00a0\u00a0");
                int iApplyDimension = (int) TypedValue.applyDimension(1, 24.0f, ht1.getDisplayMetrics());
                layerDrawable.setBounds(0, 0, iApplyDimension, iApplyDimension);
                int iA06 = AbstractC165627oS.A06(spannableStringBuilder, new ImageSpan(layerDrawable, 1), spannableStringBuilder.length() - 1);
                if (C18N.A1X(interfaceC90164IoA08, 36319793939234471L)) {
                    final String string2 = context.getString(2132034505);
                    AbstractC165607oQ.A1H(spannableStringBuilder, new AbstractC30254EFd(string2) { // from class: X.9W8
                        @Override // android.text.style.ClickableSpan
                        public void onClick(View view) {
                            C24750yX.A0G(view, 0);
                            C0X0 c0x03 = c0x0;
                            User user2 = user;
                            if (c0x03 != null) {
                                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                                N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.bloks.nme.education.verification_education.bottom_sheet_msg");
                                if (user2 != null) {
                                    n3iA0D.A02("profile_owner_id", user2.A17);
                                }
                                c44827L7jA06.A0A(AbstractC93734aB.A0B(view), c0x03, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D.A00(), 66, 80);
                            }
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public void updateDrawState(TextPaint textPaint) {
                            C24750yX.A0G(textPaint, 0);
                            super.updateDrawState(textPaint);
                            textPaint.setUnderlineText(false);
                        }
                    }, spannableStringBuilder.length() - 1, iA06);
                }
            }
        }
        C8VA c8va2 = new C8VA(c41681s6, new C8V9());
        C8V9 c8v92 = c8va2.A01;
        c8v92.A0E = spannableStringBuilder;
        BitSet bitSet2 = c8va2.A02;
        bitSet2.set(12);
        c8v92.A04 = interfaceC182638if;
        bitSet2.set(2);
        if (interfaceC78183kB == null) {
        }
        c8v92.A0C = interfaceC78183kB;
        bitSet2.set(10);
        if (threadKey == null) {
        }
        c8v92.A08 = threadKey;
        bitSet2.set(8);
        c8v92.A09 = threadSummary;
        bitSet2.set(9);
        c8v92.A0B = user;
        bitSet2.set(7);
        if (capabilities == null) {
        }
        c8v92.A0D = capabilities;
        bitSet2.set(0);
        if (enumC28011By == null) {
        }
        c8v92.A07 = enumC28011By;
        bitSet2.set(4);
        if (interfaceC187048r6 == null) {
        }
        c8v92.A06 = interfaceC187048r6;
        bitSet2.set(11);
        c8v92.A05 = c177408Us;
        if (c0x0 == null) {
        }
        c8v92.A02 = c0x0;
        bitSet2.set(5);
        if (c0x02 == null) {
        }
        c8v92.A01 = c0x02;
        bitSet2.set(1);
        c8v92.A0G = z;
        c8v92.A0H = z2;
        c8v92.A0F = str;
        c8v92.A0A = interfaceC30148EAi;
        bitSet2.set(6);
        c8v92.A03 = fbUserSession;
        bitSet2.set(3);
        c8v92.A00 = abstractC10740Re;
        AbstractC88894Cm.A05(bitSet2, c8va2.A03, 13);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
        }
        return c8v92;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A0E, this.A01, this.A04, this.A03, this.A07, this.A02, this.A0A, C18N.A0g(), Boolean.valueOf(this.A0G), this.A05, this.A0C, Boolean.valueOf(this.A0H), this.A08, this.A0B, this.A09, this.A0D, this.A06, this.A0F};
    }
}
