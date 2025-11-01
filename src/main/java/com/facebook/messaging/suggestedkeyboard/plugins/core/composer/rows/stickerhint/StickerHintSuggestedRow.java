package com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.stickerhint;

import android.text.Editable;
import android.view.ViewStub;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.views.SuggestedRowTitleView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC18130li;
import p000X.C273418w;
import p000X.C42018Jtu;
import p000X.C59235Tke;
import p000X.C59238Tkh;

/* loaded from: classes11.dex */
public final class StickerHintSuggestedRow {
    public int A00;
    public ViewStub A01;
    public EditText A02;
    public FbUserSession A03;
    public C273418w A04;
    public ThreadKey A05;
    public C59238Tkh A06;
    public SuggestedRowTitleView A07;
    public C59235Tke A08;
    public C42018Jtu A09;
    public Function0 A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(StickerHintSuggestedRow stickerHintSuggestedRow) {
        String string;
        boolean z;
        Editable text;
        String str = (String) stickerHintSuggestedRow.A0A.invoke();
        EditText editText = stickerHintSuggestedRow.A02;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        if (stickerHintSuggestedRow.A0C && string.length() == 0 && ((!stickerHintSuggestedRow.A0B || !stickerHintSuggestedRow.A0D) && !AbstractC18130li.A0Q(str))) {
            z = true;
            if (((List) ((StickerSuggestionsController) C273418w.A0D(stickerHintSuggestedRow.A04)).A01.A01).isEmpty()) {
            }
        } else {
            z = false;
        }
        stickerHintSuggestedRow.A07.setVisibility(z ? 0 : 8);
        stickerHintSuggestedRow.A01.setVisibility(z ? 0 : 8);
    }
}
