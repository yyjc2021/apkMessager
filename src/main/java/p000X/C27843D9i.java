package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.NoteTypeEnum;

/* renamed from: X.D9i, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27843D9i {
    public static final C27843D9i A00 = new C27843D9i();

    public static final int A00(Context context) {
        return AbstractC480629q.A05(context) ? 28 : 16;
    }

    public static final StaticLayout A01(NoteTypeEnum noteTypeEnum, String str, float f) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(16.0f * f);
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, (int) (((AbstractC56632gB.A00(noteTypeEnum) ? 220 : 160) - 28) * f)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(22.0f, 0.0f).setIncludePad(true).build();
        C24750yX.A0F(staticLayoutBuild);
        return staticLayoutBuild;
    }

    public final float A02(FbUserSession fbUserSession, NoteTypeEnum noteTypeEnum, String str, float f) {
        int length;
        C24750yX.A0G(fbUserSession, 0);
        if (str == null || (length = str.length()) == 0 || noteTypeEnum == null || AbstractC56632gB.A00(noteTypeEnum)) {
            return 14.0f;
        }
        StaticLayout staticLayoutA01 = A01(noteTypeEnum, str, f);
        boolean zBbq = false;
        if (length <= 6 && !AbstractC18130li.A0V(str, " ", false)) {
            zBbq = AbstractC165627oS.A0x().Bbq(str, 3);
        }
        if (staticLayoutA01.getLineCount() == 1 && zBbq) {
            return 20.0f;
        }
        return staticLayoutA01.getLineCount() == 1 ? 16.0f : 14.0f;
    }
}
