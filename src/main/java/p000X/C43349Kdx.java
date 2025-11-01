package p000X;

import android.content.res.Resources;
import androidx.appcompat.widget.SwitchCompat;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kdx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final /* synthetic */ class C43349Kdx extends C0L1 implements Function2 {
    public static final C43349Kdx A00 = new C43349Kdx();

    public C43349Kdx() {
        super(2, C37392HpU.class, "setTextOn", "setTextOn(Ljava/lang/CharSequence;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        SwitchCompat switchCompat = (SwitchCompat) obj;
        C24750yX.A0G(switchCompat, 0);
        switchCompat.A09((CharSequence) obj2);
        return C0Es.A00;
    }
}
