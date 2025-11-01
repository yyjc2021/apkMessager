package p000X;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.7wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169867wf implements InterfaceC22233AiB {
    public final ThreadKey A01;
    public final C149226xN A02;
    public final Context A03;
    public final FbUserSession A04;
    public final Integer A05 = C0RG.A15;
    public final C273418w A00 = C273318u.A00(68511);

    public C169867wf(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C149226xN c149226xN) {
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A01 = threadKey;
        this.A02 = c149226xN;
    }

    @Override // p000X.InterfaceC22233AiB
    public boolean Adm() {
        return false;
    }

    @Override // p000X.InterfaceC22233AiB
    public Integer Av2() {
        return this.A05;
    }

    @Override // p000X.InterfaceC22233AiB
    public /* synthetic */ EnumC78663l7 Avx() {
        return null;
    }

    @Override // p000X.InterfaceC22233AiB
    public int BEc(Context context, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(interfaceC164647mX, 1);
        C24750yX.A0G(interfaceC22179Ah8, 2);
        C6EC c6ec = (C6EC) interfaceC164647mX.B09(C1296068l.A00);
        return (c6ec == null || !c6ec.A04) ? ((C1280561j) this.A00.A00.get()).A01(this.A01) ? interfaceC22179Ah8.AWu(context) : interfaceC22179Ah8.BEe(context) : interfaceC22179Ah8.Amj(context);
    }

    @Override // p000X.InterfaceC22233AiB
    public CharSequence BEd(final InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        C1280561j c1280561j = (C1280561j) this.A00.A00.get();
        ThreadKey threadKey = this.A01;
        if (!c1280561j.A01(threadKey)) {
            return C18N.A0t(this.A03, 2132021953);
        }
        C5O2 c5o2Aid = ((C67F) AbstractC29061Hl.A06(this.A04, 68553)).Aid(threadKey);
        final C189048vV c189048vV = new C189048vV(c5o2Aid.A01, c5o2Aid);
        final boolean z = ((C131016Ek) interfaceC21908AcS).A01.A03;
        String string = this.A03.getString(z ? 2132023525 : 2132021953);
        C24750yX.A0F(string);
        SpannableString spannableString = new SpannableString(string);
        ClickableSpan clickableSpan = new ClickableSpan(this) { // from class: X.8v7
            public final /* synthetic */ C169867wf A00;

            {
                this.A00 = this;
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                C189048vV c189048vV2 = c189048vV;
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                C24750yX.A0G(interfaceC164647mX, 0);
                C130496Cd c130496Cd = (C130496Cd) c189048vV2.A01.A02.get();
                if (c130496Cd == null) {
                    c130496Cd = C130496Cd.A01;
                }
                Map map = c130496Cd.A00;
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                String str = abstractC187088rA.A08;
                C130996Ei c130996Ei = (C130996Ei) map.get(str);
                if (c130996Ei == null) {
                    String str2 = abstractC187088rA.A0A;
                    c130996Ei = new C130996Ei();
                    c130996Ei.A00 = str;
                    c130996Ei.A01 = str2;
                    c130996Ei.A02 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                boolean z2 = !c130996Ei.A02;
                String str3 = c130996Ei.A00;
                String str4 = c130996Ei.A01;
                C130996Ei c130996Ei2 = new C130996Ei();
                c130996Ei2.A00 = str3;
                c130996Ei2.A01 = str4;
                c130996Ei2.A02 = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LinkedHashMap linkedHashMapA0x = AbstractC165637oT.A0x(map);
                if (str != null) {
                    linkedHashMapA0x.put(str, c130996Ei2);
                }
                c189048vV2.A00.A00(new C130496Cd(C05A.A0A(linkedHashMapA0x)));
                C169867wf c169867wf = this.A00;
                boolean z3 = z;
                C149226xN c149226xN = c169867wf.A02;
                if (c149226xN != null) {
                    C149226xN.A00(c169867wf.A01, c149226xN, interfaceC164647mX, !z3 ? "display_edit_history" : "hide_edit_history", AbstractC22351AkC.A00(603), 0L);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                C24750yX.A0G(textPaint, 0);
                textPaint.setUnderlineText(false);
            }
        };
        StyleSpan styleSpan = new StyleSpan(1);
        int length = string.length();
        spannableString.setSpan(styleSpan, 0, length, 33);
        spannableString.setSpan(clickableSpan, 0, length, 33);
        return spannableString;
    }

    @Override // p000X.InterfaceC22233AiB
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        C6EC c6ec = (C6EC) interfaceC164647mX.B09(C1296068l.A00);
        return ((interfaceC164647mX instanceof C131196Ff) ^ true) && c6ec != null && (c6ec.A00 > 0 || c6ec.A04);
    }

    @Override // p000X.InterfaceC22233AiB
    public /* synthetic */ void C7B() {
    }
}
