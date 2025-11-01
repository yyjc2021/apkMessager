package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.aibot.rpg.ScenesRPGIntroActivity;

/* renamed from: X.Cal, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26276Cal {
    public static final Intent A00(Context context, EnumC25904CJc enumC25904CJc, Long l, long j) {
        C24750yX.A0G(context, 0);
        Intent intentA0E = C18N.A0E(context, ScenesRPGIntroActivity.class);
        intentA0E.putExtra("ScenesRPGIntroActivity.activity_id", j);
        intentA0E.putExtra("ScenesRPGIntroActivity.info_type", enumC25904CJc.name());
        intentA0E.putExtra("ScenesRPGIntroActivity.thread_fb_id", l);
        return intentA0E;
    }
}
