package p000X;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Eww, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31992Eww extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C31051EgG A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34400GPo A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C31992Eww() {
        super("MSGRSupportInboxDetailBodyComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x010e  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        String strA0o;
        MigColorScheme migColorScheme = this.A03;
        C31051EgG c31051EgG = this.A01;
        C34400GPo c34400GPo = this.A02;
        C18Q.A0J(0, c41681s6, migColorScheme, c31051EgG, c34400GPo);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C4GG c4ggA0h = AbstractC93754aD.A0h(c31051EgG, C31049EgE.class, -828980257, 1374185900);
        C24750yX.A0C(c4ggA0h);
        while (c4ggA0h.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
            if (ht4A0V != null && ht4A0V.A0k() != null) {
                SpannableString spannableString = new SpannableString(ht4A0V.A0k());
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0V, C31048EgD.class, -938283306, -207360087);
                if (!immutableListA0x.isEmpty()) {
                    E e = immutableListA0x.get(0);
                    C24750yX.A0F(e);
                    if (((HT4) e).A0L(-1298275357, C31047EgC.class, 1164922213) != null) {
                        E e2 = immutableListA0x.get(0);
                        C24750yX.A0F(e2);
                        strA0o = ECI.A0I((HT4) e2, C31047EgC.class, -1298275357, 1164922213).A0o();
                        if (strA0o != null) {
                        }
                        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, spannableString, 0);
                        c2heA0f.A2V();
                        c2heA0f.A2Z();
                        c2heA0f.A2p(migColorScheme);
                        c2heA0f.A1t(AnonymousClass277.START, 20.0f);
                        c2heA0f.A1t(AnonymousClass277.END, 20.0f);
                        c2heA0f.A0s(8.0f);
                        c2heA0f.A2s(true);
                        AbstractC165607oQ.A1L(c26uA01, c2heA0f);
                    } else {
                        strA0o = "";
                    }
                    if (strA0o.length() != 0) {
                        ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4A0V, C31048EgD.class, -938283306, -207360087);
                        String strA03 = C24750yX.A03(spannableString);
                        E e3 = immutableListA0x2.get(0);
                        C24750yX.A0F(e3);
                        int intValue = ((TreeJNI) e3).getIntValue(-1019779949);
                        E e4 = immutableListA0x2.get(0);
                        C24750yX.A0F(e4);
                        int intValue2 = ((TreeJNI) e4).getIntValue(-1019779949);
                        E e5 = immutableListA0x2.get(0);
                        C24750yX.A0F(e5);
                        String strA05 = C24750yX.A05(strA03, intValue, intValue2 + ECG.A01((TreeJNI) e5));
                        Context context = c41681s6.A0C;
                        C0DK c0dkA0D = AbstractC22361AkM.A0D(context, strA03);
                        AbstractC30254EFd abstractC30254EFdA01 = AbstractC165627oS.A0p().A01(context, new ViewOnClickListenerC34481GaB(strA0o, c34400GPo, 2), migColorScheme, C0RG.A00);
                        TextPaint textPaint = new TextPaint();
                        textPaint.setColor(migColorScheme.AwF());
                        textPaint.setUnderlineText(false);
                        abstractC30254EFdA01.updateDrawState(textPaint);
                        c0dkA0D.A06(abstractC30254EFdA01, strA05, strA05, 33);
                        spannableString = c0dkA0D.A00();
                    }
                    C2HE c2heA0f2 = AbstractC22353AkE.A0f(c41681s6, spannableString, 0);
                    c2heA0f2.A2V();
                    c2heA0f2.A2Z();
                    c2heA0f2.A2p(migColorScheme);
                    c2heA0f2.A1t(AnonymousClass277.START, 20.0f);
                    c2heA0f2.A1t(AnonymousClass277.END, 20.0f);
                    c2heA0f2.A0s(8.0f);
                    c2heA0f2.A2s(true);
                    AbstractC165607oQ.A1L(c26uA01, c2heA0f2);
                }
            }
        }
        c26uA01.A0x(29.0f);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A01, this.A02};
    }
}
