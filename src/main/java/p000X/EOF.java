package p000X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.messaging.blocking.ManageBlockingParam;

/* loaded from: classes7.dex */
public final class EOF extends ClickableSpan {

    /* renamed from: $t */
    public final int f1700$t;
    public final Object A00;

    public EOF(Object obj, int i) {
        this.f1700$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0082  */
    @Override // android.text.style.ClickableSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        C125665vm c125665vm;
        GQH gqh;
        String str;
        String str2;
        C62112rg c62112rgA0A;
        boolean z;
        boolean z2;
        switch (this.f1700$t) {
            case 0:
                c125665vm = (C125665vm) this.A00;
                gqh = (GQH) c125665vm.A0F.get();
                str = c125665vm.A0I.A08;
                str2 = "see_more_click";
                c62112rgA0A = C18O.A0A(GQH.A00(gqh), C18M.A00(1793));
                if (c62112rgA0A.isSampled()) {
                    ECF.A1N(c62112rgA0A, str);
                    c62112rgA0A.A7f("expand_source", str2);
                    c62112rgA0A.Beo();
                }
                z = true;
                c125665vm.A0R = true;
                z2 = true;
                c125665vm.A0N = z;
                C34107G5o c34107G5o = c125665vm.A0H;
                c34107G5o.A01 = z2;
                EWA.A03(c34107G5o.A00.A00);
                C125665vm.A01(c125665vm);
                break;
            case 1:
                c125665vm = (C125665vm) this.A00;
                gqh = (GQH) c125665vm.A0F.get();
                str = c125665vm.A0I.A08;
                str2 = "see_caption_click";
                c62112rgA0A = C18O.A0A(GQH.A00(gqh), C18M.A00(1793));
                if (c62112rgA0A.isSampled()) {
                }
                z = true;
                c125665vm.A0R = true;
                z2 = true;
                c125665vm.A0N = z;
                C34107G5o c34107G5o2 = c125665vm.A0H;
                c34107G5o2.A01 = z2;
                EWA.A03(c34107G5o2.A00.A00);
                C125665vm.A01(c125665vm);
                break;
            case 2:
                c125665vm = (C125665vm) this.A00;
                GQH gqh2 = (GQH) c125665vm.A0F.get();
                String str3 = c125665vm.A0I.A08;
                C62112rg c62112rgA0A2 = C18O.A0A(GQH.A00(gqh2), "mn_story_ads_caption_collapse");
                if (c62112rgA0A2.isSampled()) {
                    ECF.A1N(c62112rgA0A2, str3);
                    c62112rgA0A2.A7f("collapse_source", "see_less_click");
                    c62112rgA0A2.Beo();
                }
                c125665vm.A0R = false;
                z2 = false;
                z = true;
                c125665vm.A0N = z;
                C34107G5o c34107G5o22 = c125665vm.A0H;
                c34107G5o22.A01 = z2;
                EWA.A03(c34107G5o22.A00.A00);
                C125665vm.A01(c125665vm);
                break;
            default:
                G1C g1c = ((C33948Fyh) this.A00).A00;
                ManageBlockingParam manageBlockingParam = ManageBlockingParam.A00;
                C24750yX.A0D(manageBlockingParam);
                g1c.A00.CDh(manageBlockingParam);
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        switch (this.f1700$t) {
            case 0:
            case 2:
                textPaint.setColor(((C125665vm) this.A00).A00);
                textPaint.setAlpha(204);
                break;
            case 1:
                textPaint.setColor(((C125665vm) this.A00).A00);
                break;
            default:
                super.updateDrawState(textPaint);
                return;
        }
        textPaint.setUnderlineText(true);
    }
}
