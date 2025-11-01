package p000X;

import androidx.room.driver.SupportSQLitePooledConnection;
import kotlin.jvm.functions.Function1;

/* renamed from: X.4sE */
/* loaded from: classes4.dex */
public final class C103274sE implements InterfaceC50424OSc, InterfaceC50574Oap {
    public final /* synthetic */ SupportSQLitePooledConnection A00;

    public C103274sE(SupportSQLitePooledConnection supportSQLitePooledConnection) {
        this.A00 = supportSQLitePooledConnection;
    }

    @Override // p000X.InterfaceC50424OSc
    public InterfaceC50857OfT B8W() {
        return this.A00.A00;
    }

    @Override // p000X.InterfaceC161867ho
    public Object DK4(String str, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        return this.A00.DK4(str, interfaceC09350Kg, function1);
    }
}
