package p000X;

import android.content.Context;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ct4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27345Ct4 {
    public final Context A00;
    public final Drawable A01;
    public final Drawable A02;
    public final C27434Cv2 A03;
    public final C23021Ava A04;
    public final Function0 A05;
    public volatile C6F9 A06;
    public volatile C6F9 A07;

    public C27345Ct4(Context context, Function0 function0) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A05 = function0;
        this.A03 = new C27434Cv2();
        Drawable drawableAK9 = C1075053c.A01().AK9(null);
        this.A02 = drawableAK9;
        this.A01 = C1075053c.A01().AK9(null);
        C24750yX.A0G(drawableAK9, 1);
        C23021Ava c23021Ava = new C23021Ava();
        c23021Ava.A01 = new Path();
        c23021Ava.A02 = drawableAK9;
        c23021Ava.A00 = 1.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c23021Ava;
    }
}
