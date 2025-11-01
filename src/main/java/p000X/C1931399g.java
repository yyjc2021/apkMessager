package p000X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.games.interfaces.GamesStartConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.messagelist.item.adminmessage.CoalescedAdminMessageGameUpdateView;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.99g */
/* loaded from: classes5.dex */
public final class C1931399g extends ClickableSpan {

    /* renamed from: $t */
    public final int f656$t;
    public final Object A00;

    @NeverInline
    public C1931399g(Object obj, int i) {
        this.f656$t = i;
        this.A00 = obj;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        InterfaceC21998Adv interfaceC21998Adv;
        switch (this.f656$t) {
            case 4:
                ((C195739Ku) this.A00).A01.A00.Buc();
                return;
            case 5:
                CoalescedAdminMessageGameUpdateView coalescedAdminMessageGameUpdateView = (CoalescedAdminMessageGameUpdateView) this.A00;
                FbUserSession fbUserSession = coalescedAdminMessageGameUpdateView.A01;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                AEF aef = coalescedAdminMessageGameUpdateView.A06;
                if (aef == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                boolean z = aef.A03;
                boolean z2 = !z;
                if (z == z2 || (interfaceC21998Adv = coalescedAdminMessageGameUpdateView.A05) == null) {
                    return;
                }
                interfaceC21998Adv.DFM(aef.A02, z2);
                if (z2) {
                    C208969wT c208969wT = (C208969wT) C273418w.A0D(coalescedAdminMessageGameUpdateView.A03);
                    AEF aef2 = coalescedAdminMessageGameUpdateView.A06;
                    if (aef2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ThreadKey threadKey = aef2.A01;
                    String str = aef2.A00.A09;
                    String str2 = ((FbUserSessionImpl) fbUserSession).A00;
                    AbstractC62122ri abstractC62122riA3q = C9Ad.A00((C35291fi) C273418w.A0D(c208969wT.A02)).A00.A3q("game_coalesced_admin_message_expanded");
                    if (abstractC62122riA3q.A0C()) {
                        abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "messenger_game");
                        abstractC62122riA3q.A09("recipient_id", str2);
                        abstractC62122riA3q.A08("thread_id", threadKey.A0w());
                        abstractC62122riA3q.A09("group_game_name", str);
                        abstractC62122riA3q.A03();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                CoalescedAdminMessageGameUpdateView coalescedAdminMessageGameUpdateView2 = (CoalescedAdminMessageGameUpdateView) this.A00;
                AEF aef3 = coalescedAdminMessageGameUpdateView2.A06;
                if (aef3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                InterfaceC22328Ajp interfaceC22328Ajp = (InterfaceC22328Ajp) AbstractC93744aC.A0g(aef3.A02.A00, r1.size() - 1);
                if (interfaceC22328Ajp != null) {
                    AEF aef4 = coalescedAdminMessageGameUpdateView2.A06;
                    if (aef4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    GamesStartConfig gamesStartConfig = new GamesStartConfig(null, aef4.A01, null, null, null, null, null, null, null, null, null, null, aef4.A00.A0A, null, AbstractC47194Me2.A00(C0RG.A01), null, interfaceC22328Ajp.Az3().A1f, null, null, null, null, true, false);
                    HRU hru = coalescedAdminMessageGameUpdateView2.A04;
                    if (hru == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    hru.DCE(AbstractC93734aB.A0B(coalescedAdminMessageGameUpdateView2), gamesStartConfig);
                    return;
                }
                return;
            case 7:
                ((C2JG) this.A00).A05(C21833Ab8.A00);
                return;
            default:
                ((Function0) this.A00).invoke();
                return;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        switch (this.f656$t) {
            case 4:
                C24750yX.A0G(textPaint, 0);
                textPaint.setColor(((C195739Ku) this.A00).A02.B7S());
                break;
            case 5:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setColor(CoalescedAdminMessageGameUpdateView.A00((CoalescedAdminMessageGameUpdateView) this.A00));
                textPaint.setUnderlineText(false);
                break;
            case 6:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setColor(CoalescedAdminMessageGameUpdateView.A00((CoalescedAdminMessageGameUpdateView) this.A00));
                textPaint.setUnderlineText(false);
                break;
        }
    }
}
