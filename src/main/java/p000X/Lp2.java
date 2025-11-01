package p000X;

import android.content.Intent;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.quicksilver.util.QuicksilverShortcutCreationUtil$ShortcutMadeIntentReceiver;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class Lp2 extends AbstractC37843Hyi {
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC44125KrV A02;
    public final /* synthetic */ NjA A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public Lp2(Intent intent, FbUserSession fbUserSession, InterfaceC44125KrV interfaceC44125KrV, NjA njA, String str, String str2) {
        this.A02 = interfaceC44125KrV;
        this.A03 = njA;
        this.A01 = fbUserSession;
        this.A04 = str;
        this.A00 = intent;
        this.A05 = str2;
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        C18960nH.A0G(NjA.__redex_internal_original_name, "Failed to fetch icon image");
    }

    @Override // p000X.AbstractC37843Hyi
    public void A05(Bitmap bitmap) {
        if (bitmap != null) {
            NjA njA = this.A03;
            CallerContext callerContext = NjA.A04;
            C0M4 c0m4 = njA.A00;
            C121695oB c121695oB = (C121695oB) c0m4.get();
            Bitmap bitmapA00 = C121695oB.A00(bitmap, c121695oB, C0RG.A0C, c121695oB.A02());
            HashMap mapA0w = AnonymousClass001.A0w();
            String str = this.A04;
            mapA0w.put("shortcut_receiver_game_id", str);
            ((C121695oB) c0m4.get()).A06(this.A00, bitmapA00, null, QuicksilverShortcutCreationUtil$ShortcutMadeIntentReceiver.class, C0RG.A00, this.A05, "com.facebook.quicksilver.CREATE_SHORTCUT", null, mapA0w, false);
            C48c c48cA0A = C273418w.A0A(njA.A03);
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC22359AkK.A1Q(c48cA0A, C18O.A0K(AbstractC47627MlW.A06, str));
        }
    }
}
