package p000X;

import androidx.room.driver.SupportSQLitePooledConnection;
import kotlin.jvm.functions.Function2;

/* renamed from: X.4qD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102354qD implements InterfaceC165567oD {
    public final C102344qC A00;

    public C102354qD(C102344qC c102344qC) {
        this.A00 = c102344qC;
    }

    @Override // p000X.InterfaceC165567oD
    public Object DJv(InterfaceC09350Kg interfaceC09350Kg, Function2 function2, boolean z) {
        return function2.invoke(new SupportSQLitePooledConnection(new C103084ro(this.A00.A00.BP6())), interfaceC09350Kg);
    }

    @Override // p000X.InterfaceC165567oD, java.lang.AutoCloseable
    public void close() {
        this.A00.A00.close();
    }
}
