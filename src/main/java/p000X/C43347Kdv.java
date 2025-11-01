package p000X;

import android.widget.CompoundButton;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kdv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final /* synthetic */ class C43347Kdv extends C0L1 implements Function2 {
    public static final C43347Kdv A00 = new C43347Kdv();

    public C43347Kdv() {
        super(2, C37392HpU.class, "setChecked", "setChecked(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        CompoundButton compoundButton = (CompoundButton) obj;
        compoundButton.setChecked(AbstractC22360AkL.A1a(obj2, compoundButton));
        return C0Es.A00;
    }
}
