package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.PtA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52774PtA {
    public long A00;
    public InterfaceC56011RuG A01;
    public Map A02;
    public Function0 A03;

    public final C52685Prd A00(String str, String str2) {
        Object objComputeIfAbsent = this.A02.computeIfAbsent(str, new HGV(new C55323RfW(str, str2, 3), 5));
        C24750yX.A0C(objComputeIfAbsent);
        return (C52685Prd) objComputeIfAbsent;
    }
}
