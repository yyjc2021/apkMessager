package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.media.attachment.Kaleidoscope;

/* loaded from: classes9.dex */
public final class NjA implements CallerContextable {
    public static final CallerContext A04 = CallerContext.A06(NjA.class);
    public static final String __redex_internal_original_name = "QuicksilverShortcutCreationUtil";
    public C0M4 A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public final void A00(Context context, InterfaceC44125KrV interfaceC44125KrV, String str, String str2, String str3, int i) {
        C24750yX.A0G(context, 0);
        C273418w.A0G(this.A02);
        if (NPR.A03()) {
            return;
        }
        C2CD c2cdA01 = C2CD.A01(str3);
        if (c2cdA01 == null) {
            C18960nH.A0G(__redex_internal_original_name, "Could not generate ImageRequest from URI");
            return;
        }
        C4AG c4agA09 = ((C2DT) C273418w.A0D(this.A01)).A09(c2cdA01, A04);
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setClassName(context, "com.facebook.quicksilver.shortcut.QuicksilverShortcutExternalActivity");
        intentA03.setAction("android.intent.action.VIEW");
        intentA03.putExtra("app_id", str);
        intentA03.putExtra("game_type", i);
        intentA03.addFlags(Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        c4agA09.DDv(new Lp2(intentA03, AbstractC93764aE.A08(context), interfaceC44125KrV, this, str, str2), C85753z1.A00);
    }
}
