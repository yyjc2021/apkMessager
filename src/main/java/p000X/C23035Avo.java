package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.channelcreation.chatsuggestioneducationtipsbottomsheet.ChatSuggestionsEducationTipsBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Avo */
/* loaded from: classes6.dex */
public final class C23035Avo extends ClickableSpan {

    /* renamed from: $t */
    public final int f1041$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C23035Avo(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f1041$t = i;
        this.A03 = str;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        switch (this.f1041$t) {
            case 0:
                C24750yX.A0G(view, 0);
                Number number = (Number) this.A00;
                String str = this.A03;
                AbstractC22357AkI.A0S((C273418w) this.A01).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(number.longValue()), str, null, null, "see_chat_suggestion_tips", "chat_suggestion_bottom_sheet", "see_chat_suggestion_tips", "channel_list", null, null));
                C23337B4h c23337B4h = ((C27437Cv5) this.A02).A00;
                int i = C23337B4h.A0i;
                LithoView lithoView = c23337B4h.A02;
                if (lithoView == null) {
                    AbstractC22352AkD.A12();
                    throw C0RU.createAndThrow();
                }
                AbstractC1072652a.A01(lithoView);
                ChatSuggestionsEducationTipsBottomSheetDialogFragment chatSuggestionsEducationTipsBottomSheetDialogFragment = new ChatSuggestionsEducationTipsBottomSheetDialogFragment();
                C0X0 c0x0A09 = AbstractC22352AkD.A09(c23337B4h);
                String strValueOf = String.valueOf(c23337B4h.A0A);
                String str2 = c23337B4h.A0G;
                C24750yX.A0G(strValueOf, 1);
                if (C0A8.A01(c0x0A09)) {
                    chatSuggestionsEducationTipsBottomSheetDialogFragment.A00 = strValueOf;
                    chatSuggestionsEducationTipsBottomSheetDialogFragment.A01 = str2;
                    chatSuggestionsEducationTipsBottomSheetDialogFragment.A0x(c0x0A09, "ChatSuggestionsEducationTipsBottomSheetDialogFragment");
                    return;
                }
                return;
            case 1:
                ((C06I) this.A02).A02().A0B(((C41681s6) this.A00).A0C, AbstractC27654CzP.A00(AbstractC93734aB.A0G(this.A03)));
                return;
            default:
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(this.A03);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                ((C06I) AbstractC165617oR.A0o(this.A02)).A02().A0B((Context) this.A00, AbstractC27654CzP.A00(uriA04));
                return;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C2I4 c2i4;
        Context contextA03;
        int i = this.f1041$t;
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        switch (i) {
            case 0:
                textPaint.setUnderlineText(false);
                return;
            case 1:
                textPaint.setUnderlineText(false);
                textPaint.setColor(((MigColorScheme) this.A01).Ac0());
                c2i4 = C2I4.A03;
                contextA03 = AbstractC22354AkF.A03(this.A00);
                break;
            default:
                textPaint.setUnderlineText(false);
                textPaint.setColor(((MigColorScheme) this.A01).Ac0());
                c2i4 = C2I4.A03;
                contextA03 = (Context) this.A00;
                break;
        }
        textPaint.setTypeface(c2i4.A00(contextA03));
    }
}
