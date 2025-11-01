package p000X;

import android.graphics.Typeface;
import com.facebook.systrace.Systrace;

/* renamed from: X.KXi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43086KXi implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$$inlined$traceRender$1";
    public final /* synthetic */ C40334JAd A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ I14 A02;
    public final /* synthetic */ C03G A03;

    public RunnableC43086KXi(C40334JAd c40334JAd, C41797Jnk c41797Jnk, I14 i14, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A03 = c03g;
        this.A02 = i14;
        this.A00 = c40334JAd;
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x017f: IGET (r0 I:X.Jnk) = (r7 I:X.KXi) X.KXi.A01 X.Jnk, block:B:17:0x017f */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.KXi] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r7;
        C2IM c2im;
        try {
            C41797Jnk c41797Jnk = this.A01;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "fds_text_build");
            c41797Jnk.A00();
            C03G c03g = this.A03;
            I14 i14 = this.A02;
            CharSequence charSequence = i14.A06;
            if (charSequence == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            EnumC40022Iym enumC40022Iym = i14.A04;
            if (enumC40022Iym == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) i14.A0R().A01.get();
            if (interfaceC77103i2 == null) {
                c2im = null;
            } else {
                C40334JAd c40334JAd = this.A00;
                C41922Jrn c41922Jrn = c40334JAd.A04;
                C03G c03gA0x = AbstractC22352AkD.A0x();
                float fA00 = C18N.A00(AbstractC36435HSq.A1H(new RunnableC43107KYd(c41922Jrn, c41797Jnk, i14, enumC40022Iym, c03gA0x), "fds_text_calculate_size", c03gA0x));
                C03G c03gA0x2 = AbstractC22352AkD.A0x();
                int iA01 = AnonymousClass001.A01(AbstractC36435HSq.A1H(new RunnableC43089KXl(c41797Jnk, i14, c03gA0x2, fA00), "fds_text_size_to_pixels", c03gA0x2));
                C03G c03gA0x3 = AbstractC22352AkD.A0x();
                Typeface typeface = (Typeface) AbstractC36435HSq.A1H(new RunnableC43108KYe(c41922Jrn, c41797Jnk, i14, enumC40022Iym, c03gA0x3), "fds_text_get_typeface", c03gA0x3);
                C03G c03gA0x4 = AbstractC22352AkD.A0x();
                EnumC39830Ivb enumC39830Ivb = (EnumC39830Ivb) AbstractC36435HSq.A1H(new KWG(c41797Jnk, i14, c03gA0x4), "fds_text_get_parent_content_type", c03gA0x4);
                C03G c03gA0x5 = AbstractC22352AkD.A0x();
                IF9 if9 = (IF9) AbstractC36435HSq.A1H(new RunnableC43090KXm(c41797Jnk, i14, enumC39830Ivb, c03gA0x5), "fds_text_get_content_protection", c03gA0x5);
                C03G c03gA0x6 = AbstractC22352AkD.A0x();
                CharSequence charSequence2 = (CharSequence) AbstractC36435HSq.A1H(new KZM(c41797Jnk, i14, interfaceC77103i2, charSequence, c03gA0x6, iA01), "fds_text_emoji_processing", c03gA0x6);
                C03G c03gA0x7 = AbstractC22352AkD.A0x();
                c2im = (C2IM) AbstractC36435HSq.A1H(new RunnableC43159Ka3(typeface, c40334JAd, c41797Jnk, if9, i14, charSequence2, c03gA0x7, fA00), "fds_text_create_builder", c03gA0x7);
                C03G c03gA0x8 = AbstractC22352AkD.A0x();
                Systrace.A07(new RunnableC43109KYf(c41797Jnk, i14, c2im, AbstractC22352AkD.A0x(), C18N.A00(AbstractC36435HSq.A1H(new KZN(c41922Jrn, c41797Jnk, c41797Jnk, i14, enumC40022Iym, c03gA0x8), "fds_text_calculate_line_height", c03gA0x8))), "fds_text_apply_line_height");
                Systrace.A07(new RunnableC43087KXj(c41797Jnk, i14, c2im, AbstractC22352AkD.A0x()), "fds_text_apply_touch_options");
                Systrace.A07(new KZK(c40334JAd, c41797Jnk, i14, c2im, charSequence, AbstractC22352AkD.A0x()), "fds_text_apply_spannable_options");
                Systrace.A07(new KZL(typeface, c41797Jnk, i14, c2im, AbstractC22352AkD.A0x(), iA01), "fds_text_apply_cap_height_spacing");
                Systrace.A07(new RunnableC43088KXk(c41797Jnk, i14, c2im, AbstractC22352AkD.A0x()), "fds_text_apply_background");
                Systrace.A07(new RunnableC43106KYc(c41797Jnk, if9, i14, c2im, AbstractC22352AkD.A0x()), "fds_text_apply_content_protection");
            }
            c03g.element = c2im;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(r7.A01);
            throw th;
        }
    }
}
