package com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.avatarpowerup;

import android.text.Editable;
import android.widget.EditText;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.views.SuggestedRowTitleView;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC18130li;
import p000X.C273418w;
import p000X.D3Z;
import p000X.InterfaceC77103i2;
import p000X.TFW;

/* loaded from: classes11.dex */
public final class AvatarPowerUpSuggestedRow {
    public EditText A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public LithoView A0A;
    public ThreadKey A0B;
    public D3Z A0C;
    public TFW A0D;
    public SuggestedRowTitleView A0E;
    public Function0 A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    /* JADX WARN: Removed duplicated region for block: B:55:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(AvatarPowerUpSuggestedRow avatarPowerUpSuggestedRow) {
        String string;
        boolean z;
        Editable text;
        String str = (String) avatarPowerUpSuggestedRow.A0F.invoke();
        EditText editText = avatarPowerUpSuggestedRow.A00;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        if (avatarPowerUpSuggestedRow.A0H && string.length() == 0 && ((!avatarPowerUpSuggestedRow.A0G || !avatarPowerUpSuggestedRow.A0I) && !AbstractC18130li.A0Q(str) && !((InterfaceC77103i2) C273418w.A0D(avatarPowerUpSuggestedRow.A06)).Bbp(str))) {
            z = true;
            if (avatarPowerUpSuggestedRow.A0C.A04.isEmpty()) {
            }
        } else {
            z = false;
        }
        avatarPowerUpSuggestedRow.A0E.setVisibility(z ? 0 : 8);
        avatarPowerUpSuggestedRow.A0A.setVisibility(z ? 0 : 8);
    }
}
