package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TbJ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58707TbJ implements InterfaceC60141UAh {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C58718TbV A02;
    public final /* synthetic */ C58602TZa A03;
    public final /* synthetic */ Map A04;
    public final /* synthetic */ Function1 A05;
    public final /* synthetic */ Function1 A06;

    public C58707TbJ(C58718TbV c58718TbV, C58602TZa c58602TZa, Map map, Function1 function1, Function1 function12, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A04 = map;
        this.A06 = function1;
        this.A02 = c58718TbV;
        this.A03 = c58602TZa;
        this.A05 = function12;
    }

    @Override // p000X.InterfaceC60141UAh
    public Map AYY() {
        return this.A04;
    }

    @Override // p000X.InterfaceC60141UAh
    public Function1 BBU() {
        return this.A06;
    }

    @Override // p000X.InterfaceC60141UAh
    public void ChG() {
        Function1 function1;
        AbstractC56446S6v abstractC56446S6v;
        if (!this.A02.BZ2() || (abstractC56446S6v = this.A03.A0E.A0a.A05.A00) == null) {
            function1 = this.A05;
            abstractC56446S6v = this.A03.A0E.A0a.A05;
        } else {
            function1 = this.A05;
        }
        function1.invoke(abstractC56446S6v.A08);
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
