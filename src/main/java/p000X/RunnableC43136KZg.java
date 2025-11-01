package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.KZg */
/* loaded from: classes8.dex */
public final class RunnableC43136KZg implements Runnable {
    public static final String __redex_internal_original_name = "FDSListCell$render$$inlined$traceRender$1";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ C38565IQg A01;
    public final /* synthetic */ C479229a A02;
    public final /* synthetic */ C89744Gn A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ C03G A05;
    public final /* synthetic */ boolean A06;

    public RunnableC43136KZg(C41797Jnk c41797Jnk, C38565IQg c38565IQg, C479229a c479229a, C89744Gn c89744Gn, String str, C03G c03g, boolean z) {
        this.A00 = c41797Jnk;
        this.A05 = c03g;
        this.A02 = c479229a;
        this.A01 = c38565IQg;
        this.A03 = c89744Gn;
        this.A06 = z;
        this.A04 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EnumC39791Iuy enumC39791Iuy;
        EnumC39861Iw6 enumC39861Iw6;
        Integer num;
        try {
            C41797Jnk c41797Jnk = this.A00;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "FDSListCellKComponent");
            c41797Jnk.A00();
            C03G c03g = this.A05;
            C479229a c479229a = this.A02;
            C41681s6 c41681s6 = c479229a.A06;
            I1F i1fA00 = JCK.A00(c41681s6);
            C38565IQg c38565IQg = this.A01;
            int iIntValue = c38565IQg.A0A.intValue();
            if (iIntValue == 0) {
                enumC39791Iuy = EnumC39791Iuy.A04;
            } else {
                if (iIntValue != 1) {
                    throw C18N.A16();
                }
                enumC39791Iuy = EnumC39791Iuy.A05;
            }
            i1fA00.A0s(enumC39791Iuy);
            JWT jwt = c38565IQg.A07;
            if (jwt != null) {
                i1fA00.A09 = new C37938I1i(jwt.A00());
            }
            JW1 jw1 = c38565IQg.A06;
            if (jw1 != null) {
                i1fA00.A08 = new C37937I1h(jw1.A00());
            }
            BTQ btq = c38565IQg.A08;
            if (btq != null) {
                i1fA00.A0A = new C37939I1j(btq.A01());
            }
            i1fA00.A0B = this.A03;
            InterfaceC44238KtK interfaceC44238KtK = c38565IQg.A04;
            i1fA00.A01 = interfaceC44238KtK != null ? interfaceC44238KtK.Bdh(c41681s6, c38565IQg.A0F) : null;
            EnumC39860Iw5 enumC39860Iw5 = c38565IQg.A03.alignment;
            C24750yX.A0G(enumC39860Iw5, 0);
            i1fA00.A02 = enumC39860Iw5;
            InterfaceC44239KtL interfaceC44239KtL = c38565IQg.A05;
            i1fA00.A05 = interfaceC44239KtL != null ? interfaceC44239KtL.Cst(c41681s6, c38565IQg.A0F, this.A06) : null;
            int iIntValue2 = c38565IQg.A0D.intValue();
            boolean z = false;
            if (iIntValue2 != 0) {
                if (iIntValue2 == 1) {
                    z = true;
                } else if (iIntValue2 != 2) {
                    throw C18N.A16();
                }
            }
            i1fA00.A0F = z;
            i1fA00.A0E = c38565IQg.A0F;
            int iIntValue3 = c38565IQg.A0C.intValue();
            if (iIntValue3 == 0) {
                enumC39861Iw6 = EnumC39861Iw6.A02;
            } else {
                if (iIntValue3 != 1) {
                    throw C18N.A16();
                }
                enumC39861Iw6 = EnumC39861Iw6.A03;
            }
            i1fA00.A03 = enumC39861Iw6;
            EnumC41571rt enumC41571rt = c38565IQg.A01;
            if (enumC41571rt != null) {
                i1fA00.A06 = new C41673JlX(enumC41571rt);
            }
            int iIntValue4 = c38565IQg.A0B.intValue();
            if (iIntValue4 == 0) {
                num = C0RG.A00;
            } else {
                if (iIntValue4 != 1) {
                    throw C18N.A16();
                }
                num = C0RG.A01;
            }
            C24750yX.A0G(num, 0);
            i1fA00.A0C = num;
            i1fA00.A0D = this.A04;
            i1fA00.A0b(c38565IQg.A09 == null ? null : AbstractC165607oQ.A0b(new C43993Koo(36, c38565IQg, c479229a)));
            I1L i1l = c38565IQg.A02;
            i1fA00.A0c(i1l != null ? i1l.A01 : null);
            ((AbstractC37931I1b) i1fA00).A01 = false;
            CallerContext callerContext = c38565IQg.A00;
            if (callerContext == null) {
                callerContext = CallerContext.A08;
            }
            c03g.element = i1fA00.A0T(callerContext);
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(this.A00);
            throw th;
        }
    }
}
