package p000X;

import android.text.Editable;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.genai.GenAiSearchSuggestedRow;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.Tkd */
/* loaded from: classes11.dex */
public final class C59234Tkd implements InterfaceC44601KzL {
    public final /* synthetic */ EditText A00;
    public final /* synthetic */ TFW A01;
    public final /* synthetic */ GenAiSearchSuggestedRow A02;

    public C59234Tkd(EditText editText, TFW tfw, GenAiSearchSuggestedRow genAiSearchSuggestedRow) {
        this.A02 = genAiSearchSuggestedRow;
        this.A00 = editText;
        this.A01 = tfw;
    }

    @Override // p000X.InterfaceC44601KzL
    public ThreadKey Ai0() {
        return this.A02.A07;
    }

    @Override // p000X.InterfaceC44601KzL
    public void CCK() {
        GenAiSearchSuggestedRow genAiSearchSuggestedRow = this.A02;
        GenAiSearchSuggestedRow.A02(genAiSearchSuggestedRow, false);
        GenAiSearchSuggestedRow.A01(genAiSearchSuggestedRow, C0RG.A00);
    }

    @Override // p000X.InterfaceC44601KzL
    public void CCc() {
        GenAiSearchSuggestedRow genAiSearchSuggestedRow = this.A02;
        GenAiSearchSuggestedRow.A02(genAiSearchSuggestedRow, true);
        GenAiSearchSuggestedRow.A01(genAiSearchSuggestedRow, C0RG.A01);
    }

    @Override // p000X.InterfaceC44601KzL
    public void CCi(int i) {
        Editable text;
        String string;
        EditText editText;
        Editable text2;
        String string2;
        GenAiSearchSuggestedRow genAiSearchSuggestedRow = this.A02;
        genAiSearchSuggestedRow.A00 = i;
        GenAiSearchSuggestedRow.A02(genAiSearchSuggestedRow, i > 0 || (C18N.A1X(C146606sq.A00((C146606sq) C273418w.A0D(genAiSearchSuggestedRow.A05)), 36319566307278269L) && ((editText = this.A00) == null || (text2 = editText.getText()) == null || (string2 = text2.toString()) == null || AbstractC18130li.A0Q(string2))));
        EditText editText2 = this.A00;
        GenAiSearchSuggestedRow.A01(genAiSearchSuggestedRow, (editText2 == null || (text = editText2.getText()) == null || (string = text.toString()) == null || AbstractC18130li.A0Q(string)) ? C0RG.A00 : C0RG.A0C);
    }

    @Override // p000X.InterfaceC44601KzL
    public void CER(MediaResource mediaResource) {
        if (mediaResource != null) {
            this.A01.A01(mediaResource);
        }
    }

    @Override // p000X.InterfaceC44601KzL
    public void CWg(Sticker sticker, EnumC39902Iwl enumC39902Iwl, String str, int i) {
        C24750yX.A0G(enumC39902Iwl, 3);
        TFW tfw = this.A01;
        int i2 = this.A02.A00;
        if (str == null) {
            str = "";
        }
        SIP.A00(tfw.A00).A03(sticker, str, i2, i);
    }

    @Override // p000X.InterfaceC44601KzL
    public void CWk(Sticker sticker, C5VY c5vy, EnumC39902Iwl enumC39902Iwl, String str, int i) {
        String str2 = str;
        C18O.A1L(sticker, 0, enumC39902Iwl);
        GenAiSearchSuggestedRow genAiSearchSuggestedRow = this.A02;
        ThreadKey threadKey = genAiSearchSuggestedRow.A07;
        int i2 = genAiSearchSuggestedRow.A00;
        if (str == null) {
            str2 = "";
        }
        Boolean boolValueOf = Boolean.valueOf(genAiSearchSuggestedRow.A0J);
        SIP sip = this.A01.A00;
        TEZ tez = sip.A0D;
        if (tez != null) {
            tez.A00(sticker);
        }
        C273418w.A0G(sip.A0B);
        if (!C174048Ar.A01(sticker)) {
            N0N n0n = (N0N) C273418w.A0D(sip.A0A);
            FbUserSession fbUserSession = sip.A02;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            n0n.A00(fbUserSession, sticker, new C59172Tja(sip));
        }
        SIP.A00(sip).A02(threadKey, sticker, enumC39902Iwl, boolValueOf, str2, i2, 0, i);
        sip.A0h();
    }
}
