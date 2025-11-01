package p000X;

import java.util.LinkedHashMap;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KkP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43741KkP extends C0RQ implements Function0 {
    public static final C43741KkP A00 = new C43741KkP();

    public C43741KkP() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        EnumEntries enumEntries = EnumC39890IwZ.A01;
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(enumEntries));
        for (Object obj : enumEntries) {
            linkedHashMapA0s.put(((EnumC39890IwZ) obj).appName, obj);
        }
        return linkedHashMapA0s;
    }
}
