package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.IkQ */
/* loaded from: classes8.dex */
public final class C39248IkQ extends AbstractC37033HhS {
    public FbUserSession A00;
    public C41720JmQ A01;

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable = super.A00.getDrawable(i);
        if (drawable != null) {
            this.A01.A01(drawable, i);
        }
        return drawable;
    }
}
