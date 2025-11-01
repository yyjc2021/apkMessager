package com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.recentemoji;

import android.text.Editable;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.views.SuggestedRowTitleView;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC18130li;
import p000X.AbstractC36439HSu;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1EO;
import p000X.C1ER;
import p000X.C1EZ;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C37819Hy1;
import p000X.C56456S8h;

/* loaded from: classes11.dex */
public final class RecentEmojiSuggestedRow {
    public EditText A00;
    public FbUserSession A01;
    public C273418w A02;
    public C56456S8h A03;
    public SuggestedRowTitleView A04;
    public Function0 A05;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(RecentEmojiSuggestedRow recentEmojiSuggestedRow) {
        boolean z;
        Editable text;
        EditText editText = recentEmojiSuggestedRow.A00;
        String string = (editText == null || (text = editText.getText()) == null) ? null : text.toString();
        boolean z2 = true;
        if (string != null) {
            z = AbstractC18130li.A0Q(string);
        }
        boolean zA1O = AnonymousClass001.A1O(((CharSequence) recentEmojiSuggestedRow.A05.invoke()).length());
        if (!z) {
            z2 = false;
        } else if (!zA1O) {
            C273418w.A0G(recentEmojiSuggestedRow.A02);
            if (!C18N.A1X(C1CO.A0B(recentEmojiSuggestedRow.A01, 0), 36321168328115556L)) {
            }
        }
        recentEmojiSuggestedRow.A04.setVisibility(z2 ? 0 : 8);
        C56456S8h c56456S8h = recentEmojiSuggestedRow.A03;
        c56456S8h.setVisibility(z2 ? 0 : 8);
        if (z2) {
            C1EZ c1ezA00 = C1ER.A00(C1EO.A00(C18N.A0G(), AbstractC36439HSu.A0H(c56456S8h), CallerContext.A06(C56456S8h.class), (BlueServiceOperationFactory) C273418w.A0D(c56456S8h.A00), C18M.A00(89), -92651550), true);
            C24750yX.A0C(c1ezA00);
            C273418w.A0J(c56456S8h.A01, new C37819Hy1(c56456S8h, 2), c1ezA00);
        }
    }
}
