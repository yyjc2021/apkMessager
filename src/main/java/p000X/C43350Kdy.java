package p000X;

import android.content.res.Resources;
import androidx.appcompat.widget.SwitchCompat;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kdy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final /* synthetic */ class C43350Kdy extends C0L1 implements Function2 {
    public static final C43350Kdy A00 = new C43350Kdy();

    public C43350Kdy() {
        super(2, C37392HpU.class, "setTextOff", "setTextOff(Ljava/lang/CharSequence;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        SwitchCompat switchCompat = (SwitchCompat) obj;
        C24750yX.A0G(switchCompat, 0);
        switchCompat.A08((CharSequence) obj2);
        return C0Es.A00;
    }
}
