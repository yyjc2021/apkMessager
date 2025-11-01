package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import com.facebook.messaging.memories.plugins.inboxuibadge.badgeconfig.MemoriesBadgeImplementation;
import com.facebook.messaging.memories.plugins.inboxuibadge.seen.MemoriesBadgeSeenImplementation;
import com.facebook.messaging.montage.plugins.badge.stories.StoryUploadFailedBadgeImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AHe, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21322AHe implements InterfaceC53942ai {

    /* renamed from: $t */
    public final int f808$t;
    public final Object A00;

    @NeverInline
    public C21322AHe(MigColorScheme migColorScheme, int i) {
        this.f808$t = i;
        this.A00 = migColorScheme;
    }

    @Override // p000X.InterfaceC53942ai
    public Drawable AJZ(Context context, C53612aB c53612aB) {
        Drawable drawable;
        int iBB9;
        switch (this.f808$t) {
            case 0:
                C24750yX.A0G(context, 0);
                drawable = context.getDrawable(AbstractC165617oR.A0D(MemoriesBadgeImplementation.A00).A04(EnumC34131dQ.A22));
                C24750yX.A0F(drawable);
                iBB9 = ((MigColorScheme) this.A00).B8D();
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawable, iBB9);
                return drawable;
            case 1:
                C24750yX.A0G(context, 0);
                drawable = context.getDrawable(AbstractC165617oR.A0D(MemoriesBadgeSeenImplementation.A00).A04(EnumC34131dQ.A22));
                C24750yX.A0F(drawable);
                iBB9 = ((MigColorScheme) this.A00).BB9();
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawable, iBB9);
                return drawable;
            case 2:
                C24750yX.A0G(context, 0);
                drawable = context.getDrawable(AbstractC165617oR.A0D(StoryUploadFailedBadgeImplementation.A00).A05(EnumC34131dQ.A76, EnumC45771zl.SIZE_16));
                if (drawable == null) {
                    throw AnonymousClass001.A0O();
                }
                iBB9 = ((MigColorScheme) this.A00).BB8();
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawable, iBB9);
                return drawable;
            case 3:
                C24750yX.A0G(context, 0);
                drawable = context.getDrawable(AbstractC93754aD.A0O().A04(EnumC34131dQ.A22));
                if (drawable == null) {
                    throw AnonymousClass001.A0O();
                }
                iBB9 = ((MigColorScheme) this.A00).B8D();
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawable, iBB9);
                return drawable;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC53942ai
    public int Ab1() {
        return 0;
    }

    @Override // p000X.InterfaceC53942ai
    public float Ab2() {
        return 0.0f;
    }
}
