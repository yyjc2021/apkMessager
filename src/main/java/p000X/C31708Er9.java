package p000X;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.shortcuts.creation.BusinessInboxShortcutCreator$ShortcutMadeIntentReceiver;
import java.util.Map;

/* renamed from: X.Er9, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31708Er9 extends AbstractC37843Hyi {
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ Drawable A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C121695oB A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ Integer A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ Map A09;

    public C31708Er9(Intent intent, Drawable drawable, FbUserSession fbUserSession, C121695oB c121695oB, Integer num, Integer num2, String str, String str2, String str3, Map map) {
        this.A03 = c121695oB;
        this.A00 = intent;
        this.A07 = str;
        this.A02 = fbUserSession;
        this.A05 = num;
        this.A06 = str2;
        this.A01 = drawable;
        this.A04 = num2;
        this.A09 = map;
        this.A08 = str3;
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) throws Resources.NotFoundException {
        C121695oB c121695oB = this.A03;
        Intent intent = this.A00;
        String str = this.A07;
        c121695oB.A06(intent, c121695oB.A05(this.A05, this.A06), this.A01, BusinessInboxShortcutCreator$ShortcutMadeIntentReceiver.class, this.A04, str, "com.facebook.messaging.nativepagereply.shortcuts.creation.CREATE_SHORTCUT", this.A08, this.A09, true);
    }

    @Override // p000X.AbstractC37843Hyi
    public void A05(Bitmap bitmap) throws Resources.NotFoundException {
        C121695oB c121695oB = this.A03;
        Intent intent = this.A00;
        String str = this.A07;
        c121695oB.A06(intent, c121695oB.A03(bitmap, this.A05, this.A06), this.A01, BusinessInboxShortcutCreator$ShortcutMadeIntentReceiver.class, this.A04, str, "com.facebook.messaging.nativepagereply.shortcuts.creation.CREATE_SHORTCUT", this.A08, this.A09, true);
    }
}
