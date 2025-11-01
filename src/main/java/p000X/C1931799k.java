package p000X;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.messaging.blocking.ManageBlockingParam;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.99k */
/* loaded from: classes5.dex */
public final class C1931799k extends ClickableSpan {

    /* renamed from: $t */
    public final int f659$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C1931799k(int i, Object obj, Object obj2, Object obj3) {
        this.f659$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C1GB c1gb;
        C89744Gn c89744Gn;
        switch (this.f659$t) {
            case 0:
                InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) this.A02;
                if (interfaceC1519178w != null) {
                    C41681s6 c41681s6 = (C41681s6) this.A00;
                    String str = interfaceC1519178w.AX7().actionName;
                    C24750yX.A0I(c41681s6, str);
                    CtaClickEvent ctaClickEventA00 = AbstractC202649jM.A00(str);
                    if (ctaClickEventA00 == null || (c1gb = c41681s6.A02) == null || (c89744Gn = ((C9Q9) c1gb).A01) == null) {
                        return;
                    }
                    C170877yM.A00(c89744Gn, ctaClickEventA00);
                    return;
                }
                return;
            case 1:
                G1C g1c = (G1C) this.A00;
                ManageBlockingParam manageBlockingParam = ManageBlockingParam.A00;
                C24750yX.A0D(manageBlockingParam);
                g1c.A00.CDh(manageBlockingParam);
                return;
            case 2:
                ((G1C) this.A00).A00.CUS();
                return;
            case 3:
                C6ZF c6zf = (C6ZF) this.A01;
                Context contextA00 = C41681s6.A00((C41681s6) this.A00);
                boolean zA1O = C18P.A1O();
                C6ZE c6ze = c6zf.A00;
                if (!C18N.A1X(C1CO.A08(), 36326622936718519L) || !zA1O) {
                    C273318u.A06(((CZQ) c6ze.A0A.get()).A00.A00.A00, 69540);
                    C210059z8.A00(contextA00, C9ZN.UPSELL);
                    return;
                }
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                if (AbstractC93734aB.A1D(0).nextClearBit(0) < 0) {
                    throw AbstractC165607oQ.A0z();
                }
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC21105A8m.A00);
                }
                new C48944Ndo(true, "com.bloks.www.screen_query.creator_messaging.BloksMessageAccessControlScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true).A01(contextA00, new LFO(null, null, null, null, null, false), AbstractC40364JBh.A00(contextA00, null, true));
                return;
            default:
                ((Function0) this.A00).invoke();
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006f A[PHI: r0
      0x006f: PHI (r0v11 com.facebook.mig.scheme.interfaces.MigColorScheme) = (r0v10 com.facebook.mig.scheme.interfaces.MigColorScheme), (r0v17 com.facebook.mig.scheme.interfaces.MigColorScheme) binds: [B:31:0x006d, B:28:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007a  */
    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateDrawState(TextPaint textPaint) {
        MigColorScheme migColorSchemeB0P;
        switch (this.f659$t) {
            case 0:
                C24750yX.A0G(textPaint, 0);
                textPaint.linkColor = ((MigColorScheme) this.A01).AwF();
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setTypeface(C2I4.A03.A00(C41681s6.A00((C41681s6) this.A00)));
                break;
            case 1:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                migColorSchemeB0P = ((InterfaceC187048r6) this.A02).B0P();
                int iB7S = migColorSchemeB0P != null ? migColorSchemeB0P.B7S() : -16089857;
                textPaint.setColor(iB7S);
                textPaint.setUnderlineText(false);
                break;
            case 2:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                migColorSchemeB0P = ((InterfaceC187048r6) this.A02).B0P();
                if (migColorSchemeB0P != null) {
                }
                textPaint.setColor(iB7S);
                textPaint.setUnderlineText(false);
                break;
            case 3:
                C24750yX.A0G(textPaint, 0);
                textPaint.linkColor = ((MigColorScheme) this.A02).AwF();
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setTypeface(C2I4.A03.A00(C41681s6.A00((C41681s6) this.A00)));
                break;
            default:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setColor(((C195619Ki) this.A02).A01.BHJ(AbstractC480329m.A00((InterfaceC881248q) this.A01)));
                textPaint.setUnderlineText(false);
                textPaint.setFakeBoldText(true);
                break;
        }
    }
}
