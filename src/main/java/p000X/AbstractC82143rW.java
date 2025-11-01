package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.3rW */
/* loaded from: classes3.dex */
public abstract class AbstractC82143rW {
    public static final C81973rA A05 = new C81973rA();
    public static final Function0 A06 = C81983rB.A00;
    public final C1HA A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final Map A04;

    public AbstractC82143rW(C1HA c1ha, String str, String str2, String str3, Map map) {
        this.A03 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A00 = c1ha;
        this.A04 = map;
    }

    public String toString() {
        return AbstractC18280lx.A0n(AbstractC10760Rg.A18("\n      |[DebugEvent]\n      |  type = '", this.A03, "',\n      |  renderStateId = '", this.A01, "',\n      |  thread = '", this.A02, "',\n      |  attributes = ", AbstractC12100Xa.A0b(",\n", "{\n", "\n|  }", this.A04.entrySet(), C4YT.A00, -1), "\n    "));
    }
}
