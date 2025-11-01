package com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.regularpowerup;

import android.text.Editable;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.views.SuggestedRowTitleView;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC18130li;
import p000X.C273418w;
import p000X.C6X6;
import p000X.D3Z;
import p000X.InterfaceC77103i2;
import p000X.TFW;

/* loaded from: classes11.dex */
public final class RegularPowerUpSuggestedRow {
    public EditText A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public LithoView A07;
    public ThreadKey A08;
    public D3Z A09;
    public TFW A0A;
    public SuggestedRowTitleView A0B;
    public Function0 A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    /* JADX WARN: Removed duplicated region for block: B:57:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(RegularPowerUpSuggestedRow regularPowerUpSuggestedRow) {
        String string;
        boolean z;
        int i;
        Editable text;
        String str = (String) regularPowerUpSuggestedRow.A0C.invoke();
        EditText editText = regularPowerUpSuggestedRow.A00;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        if (regularPowerUpSuggestedRow.A0E && string.length() == 0 && ((!regularPowerUpSuggestedRow.A0D || !regularPowerUpSuggestedRow.A0F) && !AbstractC18130li.A0Q(str) && !((InterfaceC77103i2) C273418w.A0D(regularPowerUpSuggestedRow.A03)).Bbp(str))) {
            z = true;
            if (regularPowerUpSuggestedRow.A09.A04.isEmpty()) {
            }
        } else {
            z = false;
        }
        SuggestedRowTitleView suggestedRowTitleView = regularPowerUpSuggestedRow.A0B;
        if (z) {
            C273418w.A0G(regularPowerUpSuggestedRow.A02);
            i = C6X6.A00() ? 0 : 8;
        }
        suggestedRowTitleView.setVisibility(i);
        regularPowerUpSuggestedRow.A07.setVisibility(z ? 0 : 8);
    }
}
