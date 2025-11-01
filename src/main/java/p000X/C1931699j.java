package p000X;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.mentions.model.TextMentionRange;
import redex.C$StoreFenceHelper;

/* renamed from: X.99j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1931699j extends ClickableSpan {

    /* renamed from: $t */
    public final int f658$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C1931699j(int i, Object obj, Object obj2, Object obj3) {
        this.f658$t = i;
        this.A00 = obj3;
        this.A02 = obj;
        this.A01 = obj2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C0X0 c0x0BjJ;
        switch (this.f658$t) {
            case 0:
                C183918l3 c183918l3 = (C183918l3) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                c183918l3.A00.CJX(((C207719tS) this.A01).A02);
                C0M4 c0m4 = c183918l3.A01;
                ((C6UO) c0m4.get()).A02(fbUserSession, LBH.A0S, LBI.UNDERLINE_TRIGGER, LBJ.A01);
                C6UO c6uo = (C6UO) c0m4.get();
                MZp mZpA04 = C45074LNr.A04("custom");
                mZpA04.A01(MLA.A0h);
                mZpA04.A05("underline_trigger_click");
                c6uo.A06(mZpA04);
                break;
            case 1:
                C24750yX.A0G(view, 0);
                C186018pJ c186018pJ = ((C186028pK) this.A02).A01;
                TextMentionRange textMentionRange = (TextMentionRange) this.A01;
                String str = textMentionRange.A04;
                String str2 = textMentionRange.A03;
                EnumC134246Ry enumC134246RyA00 = textMentionRange.A00();
                String str3 = ((AbstractC187088rA) this.A00).A08;
                C24750yX.A0G(str3, 4);
                ThreadKey threadKey = c186018pJ.A02;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_message_click");
                if (c62112rgA0A.isSampled()) {
                    C9BC c9bc = new C9BC();
                    c9bc.A01(EnumC125845w6.A09, "type");
                    C9BB c9bb = new C9BB();
                    c9bb.A01(C83W.CLICK, "category");
                    C9BD c9bd = new C9BD();
                    c9bd.A07("id", str3);
                    C9BE c9be = new C9BE();
                    c9be.A07("id", C18O.A0g(threadKey));
                    c9be.A07("key", threadKey.A0z());
                    c9be.A01(AbstractC77253iK.A00(threadKey), "type");
                    AbstractC165637oT.A18(c9bb, c9bc, c9be, c9bd, c62112rgA0A);
                    c62112rgA0A.Beo();
                }
                EnumC134246Ry enumC134246Ry = EnumC134246Ry.A03;
                if (enumC134246RyA00 != enumC134246Ry) {
                    if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && (c0x0BjJ = c186018pJ.A04.BjJ()) != null) {
                        C1CP c1cp = new C1CP();
                        c1cp.A04(str);
                        c1cp.A0v = str2;
                        c1cp.A1W = threadKey.A14() ? "AiBot" : null;
                        User user = new User(c1cp);
                        Context context = c186018pJ.A00;
                        FbUserSession fbUserSession2 = c186018pJ.A01;
                        C201219gh c201219gh = new C201219gh();
                        c201219gh.A00 = context;
                        c201219gh.A01 = fbUserSession2;
                        c201219gh.A07 = user;
                        c201219gh.A05 = C273318u.A00(66275);
                        c201219gh.A06 = C273318u.A01(context, 65790);
                        c201219gh.A04 = C273318u.A00(66214);
                        c201219gh.A03 = C273318u.A00(82505);
                        c201219gh.A02 = C273518x.A00(66944);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (c186018pJ.A05.intValue() != 1) {
                            C1518378o c1518378o = new C1518378o();
                            User user2 = c201219gh.A07;
                            c1518378o.A02 = user2.A0a.A00();
                            GSX gsx = new GSX();
                            gsx.A02 = 1;
                            C1518378o.A00(gsx, c1518378o, 2132025646);
                            if (!C273418w.A0K(c201219gh.A05) && !user2.A2E && !user2.A0B()) {
                                GSX gsx2 = new GSX();
                                gsx2.A02 = 0;
                                C1518378o.A00(gsx2, c1518378o, 2132025647);
                            }
                            if (!c1518378o.A03.isEmpty()) {
                                c1518378o.A04 = true;
                                MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
                                User user3 = c201219gh.A07;
                                Context context2 = c201219gh.A00;
                                C24750yX.A0H(user3, 0, context2);
                                menuDialogFragmentA06.A02 = new ACB(1, c201219gh, threadKey, c0x0BjJ, user3, context2);
                                menuDialogFragmentA06.A1G(new C0A7(c0x0BjJ), AbstractC93724aA.A00(399), true);
                                break;
                            }
                        } else {
                            c201219gh.A00(c0x0BjJ, threadKey, C0RG.A00);
                            break;
                        }
                    }
                } else {
                    C4H5 c4h5 = c186018pJ.A03;
                    if (c4h5 != null) {
                        AbstractC165647oU.A1B(c4h5, enumC134246Ry, null);
                        break;
                    }
                }
                break;
            default:
                super.onClick(view);
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (1 - this.f658$t != 0) {
            super.updateDrawState(textPaint);
        } else {
            C24750yX.A0G(textPaint, 0);
            textPaint.setUnderlineText(false);
        }
    }
}
