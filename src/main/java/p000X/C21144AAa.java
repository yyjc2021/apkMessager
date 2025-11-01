package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AAa, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21144AAa implements InterfaceC44421KwP {
    public final /* synthetic */ Function1 A00;
    public final /* synthetic */ Function1 A01;

    public C21144AAa(Function1 function1, Function1 function12) {
        this.A01 = function1;
        this.A00 = function12;
    }

    @Override // p000X.InterfaceC44421KwP
    public void CCN(String str, Throwable th) {
        this.A00.invoke(th);
    }

    @Override // p000X.InterfaceC44421KwP
    public void CCq(EffectItem effectItem) {
        C24750yX.A0G(effectItem, 0);
        this.A01.invoke(effectItem);
    }
}
