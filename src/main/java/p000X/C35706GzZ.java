package p000X;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.GzZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35706GzZ implements InterfaceC15950gF {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ FU1 A02;

    public C35706GzZ(Context context, Uri uri, FU1 fu1) {
        this.A02 = fu1;
        this.A01 = uri;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC15950gF
    public final boolean Bd4(Context context, Uri uri) {
        C24750yX.A0G(uri, 0);
        String strA03 = C24750yX.A03(uri);
        if (C24750yX.A0W("https://www.messenger.com/privacy_flow_trigger_close", 1, strA03)) {
            boolean zAreEqual = C24750yX.areEqual(uri.getQueryParameter("outcome"), "APPROVED");
            FU1 fu1 = this.A02;
            Function1 function1 = fu1.A01;
            if (!zAreEqual) {
                function1.invoke(EnumC32433FKa.A03);
                fu1.A00.A01(false, false);
                return true;
            }
            function1.invoke(EnumC32433FKa.A02);
            fu1.A00.A01(true, false);
        } else {
            if (strA03.equals(this.A01.toString())) {
                return false;
            }
            new C14530dk().Bd4(this.A00, C0C4.A04(uri.toString()));
            FU1 fu12 = this.A02;
            fu12.A01.invoke(EnumC32433FKa.A04);
            Function0 function0 = fu12.A00.A09;
            if (function0 != null) {
                function0.invoke();
                return true;
            }
        }
        return true;
    }
}
