package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TbH, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58705TbH implements InterfaceC60141UAh {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ Map A02;
    public final /* synthetic */ Function1 A03;

    public C58705TbH(Map map, Function1 function1, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = map;
        this.A03 = function1;
    }

    @Override // p000X.InterfaceC60141UAh
    public Map AYY() {
        return this.A02;
    }

    @Override // p000X.InterfaceC60141UAh
    public Function1 BBU() {
        return this.A03;
    }

    @Override // p000X.InterfaceC60141UAh
    public void ChG() {
    }

    @Override // p000X.InterfaceC60141UAh
    public int getHeight() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60141UAh
    public int getWidth() {
        return this.A01;
    }
}
