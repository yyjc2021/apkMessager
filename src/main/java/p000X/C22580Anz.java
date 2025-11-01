package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.games.dmaconsent.optoutbottomsheet.FBGamingDMAOptoutSheetActivity;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSComponent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Anz */
/* loaded from: classes6.dex */
public final class C22580Anz extends ClickableSpan {

    /* renamed from: $t */
    public final int f975$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C22580Anz(MigColorScheme migColorScheme, Function0 function0, int i) {
        this.f975$t = i;
        if (20 - i != 0) {
            this.A00 = function0;
            this.A01 = migColorScheme;
        } else {
            this.A01 = function0;
            this.A00 = migColorScheme;
        }
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) throws NumberFormatException {
        Intent intent;
        C10E c10eA02;
        C41681s6 c41681s6A0R;
        Intent intent2;
        Object obj;
        Context context;
        C10E c10eA022;
        switch (this.f975$t) {
            case 0:
                Dialog dialog = J1L.A00;
                if (dialog != null) {
                    dialog.dismiss();
                }
                ((Dialog) this.A01).show();
                return;
            case 1:
                IOQ.A05((IOQ) this.A01);
                return;
            case 2:
                FBGamingDMAOptoutSheetActivity fBGamingDMAOptoutSheetActivity = (FBGamingDMAOptoutSheetActivity) this.A01;
                if (fBGamingDMAOptoutSheetActivity.A00 != null) {
                    String strA0v = C18N.A0v(C1CO.A08(), 36874038040854814L);
                    if (strA0v == null || strA0v.length() == 0) {
                        return;
                    }
                    intent2 = new Intent("android.intent.action.VIEW", C0C4.A04(strA0v));
                    c10eA022 = AbstractC22359AkK.A0q().A02();
                    context = fBGamingDMAOptoutSheetActivity;
                    c10eA022.A0B(context, intent2);
                    return;
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            case 3:
                GamingLoginNativeToSComponent.A0A(AbstractC22354AkF.A03(this.A00), (GamingLoginNativeToSComponent) this.A01, "https://facebook.com/privacy/policy");
                return;
            case 4:
                ((View.OnClickListener) this.A01).onClick(view);
                return;
            case 5:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 23:
            default:
                obj = this.A00;
                AbstractC22352AkD.A1R(obj);
                return;
            case 6:
                C24750yX.A0G(view, 0);
                EVi eVi = (EVi) this.A01;
                ThreadKey threadKey = (ThreadKey) eVi.requireActivity().getIntent().getParcelableExtra("thread_key");
                if (threadKey != null) {
                    C112495Pa c112495Pa = (C112495Pa) C273418w.A0D(eVi.A02);
                    FbUserSession fbUserSession = eVi.A00;
                    if (fbUserSession != null) {
                        c112495Pa.A05(fbUserSession, threadKey, "navigate_to_bubbles_settings_os_from_bubbles_inbox");
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                C06I c06iA0q = AbstractC22359AkK.A0q();
                C272118f.A01(82921);
                Context contextA0B = AbstractC93734aB.A0B(view);
                intent2 = GPT.A00(contextA0B);
                c10eA022 = c06iA0q.A01();
                context = contextA0B;
                c10eA022.A0B(context, intent2);
                return;
            case 7:
                ((C27491Cw0) AbstractC272018e.A05(82250)).A00(AbstractC480329m.A00((InterfaceC881248q) this.A01), (FbUserSession) this.A00, "https://transparency.meta.com/policies/community-standards/");
                return;
            case 8:
                C24885Bn0 c24885Bn0 = (C24885Bn0) this.A01;
                C24885Bn0.A05(c24885Bn0.A00, (C479229a) this.A00);
                return;
            case 16:
            case 19:
                intent = new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H("https://www.messenger.com/help/863157058843539"));
                c10eA02 = ((C06I) C272118f.A01(3)).A02();
                c41681s6A0R = (C41681s6) this.A00;
                c10eA02.A0B(c41681s6A0R.A0C, intent);
                return;
            case 17:
                intent = AbstractC93734aB.A0D(AbstractC93734aB.A0F("https://www.facebook.com/help/196419427651178"));
                c10eA02 = C09a.A00().A0A();
                c41681s6A0R = AbstractC22353AkE.A0R(this.A00);
                c10eA02.A0B(c41681s6A0R.A0C, intent);
                return;
            case 18:
                ((C2JG) this.A00).A05(E1J.A00);
                C25234Bsl c25234Bsl = (C25234Bsl) this.A01;
                C29T c29t = C25234Bsl.A06;
                C31757Es4 c31757Es4 = c25234Bsl.A02;
                C27543Cx4 c27543Cx4 = c31757Es4.A01;
                if (c27543Cx4 != null) {
                    c27543Cx4.A00(c31757Es4);
                    return;
                }
                return;
            case 20:
                obj = this.A01;
                AbstractC22352AkD.A1R(obj);
                return;
            case 21:
                ((GTB) ((C27752D2n) this.A00).A00.get()).A0B(view.getContext(), C0C4.A04("https://www.facebook.com/help/messenger-app/4203418376387602?ref=bugreporter"), (FbUserSession) this.A01);
                return;
            case 22:
                C24750yX.A0G(view, 0);
                C22586Ao5 c22586Ao5 = ((C190458xz) this.A01).A00;
                String str = ((AbstractC187088rA) this.A00).A08;
                C24750yX.A0G(str, 1);
                C190488y4 c190488y4 = c22586Ao5.A01;
                ThreadKey threadKey2 = c22586Ao5.A02;
                c190488y4.A05(threadKey2, str);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA00.Baj()) {
                    AbstractC26433CdO.A00(interfaceC875145mA00, threadKey2, "thread details");
                    c190488y4.A04(c22586Ao5.A00, threadKey2, "magic word");
                    return;
                }
                return;
            case 24:
                Context context2 = (Context) this.A00;
                MigColorScheme migColorSchemeA0h = AbstractC22354AkF.A0h(context2, 66205);
                C48198Mvn c48198Mvn = new C48198Mvn();
                c48198Mvn.A03 = migColorSchemeA0h;
                C49946O5f c49946O5f = new C49946O5f(c48198Mvn);
                HXU.A00(context2);
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                HashMap mapA0w3 = AnonymousClass001.A0w();
                new BitSet(0);
                HashMap mapA01 = C3K5.A01(mapA0w);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                HashMap mapA0w4 = AnonymousClass001.A0w();
                mapA0w4.putAll(mapA0w3);
                L7Y.A02(context2, c49946O5f, "com.bloks.www.bloks.carriermon.tosbottomsheetcontroller", arrayListA0t, mapA0w4, mapA0w2, mapA01);
                return;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int color;
        boolean z;
        int iA03;
        boolean z2;
        MigColorScheme migColorScheme;
        boolean z3;
        Object obj;
        switch (this.f975$t) {
            case 0:
                color = ((C41761Jn6) this.A00).A00.getColor(C01872._name_removed__res_0x7f180269);
                textPaint.setColor(color);
                z = false;
                textPaint.setUnderlineText(z);
                break;
            case 1:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(z);
                break;
            case 2:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                iA03 = AbstractC22353AkE.A03((Context) this.A00, EnumC41571rt.A0B);
                textPaint.setColor(iA03);
                break;
            case 3:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(((C41681s6) this.A00).A0C.getColor(C01872._name_removed__res_0x7f180003));
                z2 = true;
                textPaint.setFakeBoldText(z2);
                break;
            case 4:
                super.updateDrawState(textPaint);
                color = -16226561;
                textPaint.setColor(color);
                z = false;
                textPaint.setUnderlineText(z);
                break;
            case 5:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                migColorScheme = ((C24329Be2) this.A01).A03;
                textPaint.setColor(migColorScheme.AwF());
                textPaint.setUnderlineText(z);
                break;
            case 6:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(((MigColorScheme) this.A00).AwF());
                textPaint.setTypeface(Typeface.create(textPaint.getTypeface(), 1));
                break;
            case 7:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(z);
                break;
            case 8:
                z2 = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(AbstractC22353AkE.A03(((C479229a) this.A00).A06.A0C, EnumC41571rt.A0B));
                textPaint.setFakeBoldText(z2);
                break;
            case 9:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                migColorScheme = ((C24211Bc8) this.A01).A02;
                textPaint.setColor(migColorScheme.AwF());
                textPaint.setUnderlineText(z);
                break;
            case 10:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                migColorScheme = ((C24214BcB) this.A01).A02;
                textPaint.setColor(migColorScheme.AwF());
                textPaint.setUnderlineText(z);
                break;
            case 11:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                migColorScheme = ((C24215BcC) this.A01).A02;
                textPaint.setColor(migColorScheme.AwF());
                textPaint.setUnderlineText(z);
                break;
            case 12:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                migColorScheme = ((C24216BcD) this.A01).A02;
                textPaint.setColor(migColorScheme.AwF());
                textPaint.setUnderlineText(z);
                break;
            case 13:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                migColorScheme = ((C24497Bgk) this.A01).A02;
                textPaint.setColor(migColorScheme.AwF());
                textPaint.setUnderlineText(z);
                break;
            case 14:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                migColorScheme = ((C24367Bee) this.A01).A03;
                textPaint.setColor(migColorScheme.AwF());
                textPaint.setUnderlineText(z);
                break;
            case 15:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                migColorScheme = ((C25230Bsh) this.A01).A03;
                textPaint.setColor(migColorScheme.AwF());
                textPaint.setUnderlineText(z);
                break;
            case 16:
                super.updateDrawState(textPaint);
                z3 = false;
                textPaint.setUnderlineText(z3);
                obj = this.A01;
                iA03 = ((MigColorScheme) obj).AwF();
                textPaint.setColor(iA03);
                break;
            case 17:
                C24750yX.A0G(textPaint, 0);
                textPaint.setFakeBoldText(false);
                iA03 = ((C24738Bkd) this.A01).A06.CsG(C29V.A07);
                textPaint.setColor(iA03);
                break;
            case 18:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setFakeBoldText(true);
                C25234Bsl c25234Bsl = (C25234Bsl) this.A01;
                C29T c29t = C25234Bsl.A06;
                iA03 = c25234Bsl.A03.AwF();
                textPaint.setColor(iA03);
                break;
            case 19:
                z3 = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(z3);
                obj = this.A01;
                iA03 = ((MigColorScheme) obj).AwF();
                textPaint.setColor(iA03);
                break;
            case 20:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setFakeBoldText(true);
                textPaint.setUnderlineText(false);
                obj = this.A00;
                iA03 = ((MigColorScheme) obj).AwF();
                textPaint.setColor(iA03);
                break;
            case 21:
            default:
                super.updateDrawState(textPaint);
                break;
            case 22:
                z = false;
                C24750yX.A0G(textPaint, 0);
                textPaint.setUnderlineText(z);
                break;
            case 23:
                C24750yX.A0G(textPaint, 0);
                textPaint.setUnderlineText(false);
                iA03 = ((MigColorScheme) this.A01).B7S();
                textPaint.setColor(iA03);
                break;
            case 24:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                iA03 = ((MigColorScheme) this.A01).B7L();
                textPaint.setColor(iA03);
                break;
        }
    }

    public C22580Anz(Object obj, Object obj2, int i) {
        this.f975$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }
}
